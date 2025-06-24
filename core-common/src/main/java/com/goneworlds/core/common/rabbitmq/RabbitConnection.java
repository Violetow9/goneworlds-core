package com.goneworlds.core.common.rabbitmq;

import com.rabbitmq.client.*;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.concurrent.TimeoutException;

/**
 * Created by Violetow9 (Paquito) on 10/04/2024
 */

@RequiredArgsConstructor
public class RabbitConnection {
    private static final Logger LOGGER = LoggerFactory.getLogger(RabbitConnection.class);

    private final String serverId;
    private final ConnectionFactory connectionFactory;
    private final RabbitChannelPool channelPool;
    private final RabbitChannelHandler channelHandler;

    private Connection connection;

    public synchronized void initializeConnectionAndPool() throws IOException, TimeoutException {
        if (this.connection != null && this.connection.isOpen()) {
            LOGGER.info("RMQ Connection already initialized");
            return;
        }

        this.connection = connectionFactory.newConnection();
        this.connection.getClientProperties().put("connection_name", this.serverId);

        this.connection.addShutdownListener(cause -> {
            LOGGER.info("Connection shutdown event received");

            if (cause.isHardError()) {
                LOGGER.info("Connection has been closed due to a hard error");
            }

            if (cause.isInitiatedByApplication()) {
                LOGGER.info("Connection has been closed by application");
            }

            LOGGER.info("Shutting down channel pool");
            channelPool.shutdown();
        });

        if (this.connection instanceof RecoverableConnection recoverableConnection) {
            recoverableConnection.addRecoveryListener(new RecoveryListener() {
                @Override
                public void handleRecovery(Recoverable recoverable) {
                    LOGGER.info("Connection has been recovered");
                    refillChannelPool();
                }

                @Override
                public void handleRecoveryStarted(Recoverable recoverable) {
                    LOGGER.info("Connection recovery has started");
                }
            });
        }

        refillChannelPool();
    }

    public synchronized void refillChannelPool() {
        if (!this.connection.isOpen()) {
            LOGGER.error("Connection is closed, cannot refill channel pool");
            return;
        }

        for (int i = 0; i < this.channelPool.size(); i++) {
            try {
                Channel channel = createChannel();
                this.channelHandler.onCreation(channel);
                this.channelPool.returnChannel(channel);
            } catch (IOException e) {
                LOGGER.error("Failed to create channel", e);
            }
        }
    }

    public @NotNull Channel createChannel() throws IOException {
        Channel channel = this.connection.createChannel();
        channel.addShutdownListener(new ChannelShutdownListener(channel));
        return channel;
    }

    @RequiredArgsConstructor
    private class ChannelShutdownListener implements ShutdownListener {
        private final Channel channel;

        @Override
        public void shutdownCompleted(ShutdownSignalException cause) {
            LOGGER.info("Channel shutdown event received");

            if (cause.isHardError()) {
                LOGGER.info("Channel has been closed due to a hard error");
                return;
            }

            if (cause.isInitiatedByApplication()) {
                LOGGER.info("Channel has been closed by application");
                return;
            }

            try {
                this.channel.close();
            } catch (IOException | TimeoutException e) {
                LOGGER.error("Failed to close channel", e);
            } catch (AlreadyClosedException e) {
                LOGGER.debug("Channel already closed", e);
            } finally {
                channelPool.removeChannel(this.channel);
            }

            try {
                LOGGER.info("Creating new channel after channel shutdown");
                Channel newChannel = createChannel();
                channelHandler.onCreation(newChannel);
                channelPool.returnChannel(newChannel);
            } catch (IOException e) {
                LOGGER.error("Failed to create new channel after channel shutdown", e);
            }
        }
    }
}
