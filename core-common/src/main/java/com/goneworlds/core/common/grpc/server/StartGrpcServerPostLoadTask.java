package com.goneworlds.core.common.grpc.server;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.google.inject.Inject;
import io.grpc.Server;

/**
 * Created by Violetow9 (Paquito) on 02/04/2024
 */

public class StartGrpcServerPostLoadTask implements PostLoadTask {
    private final Server server;

    @Inject
    public StartGrpcServerPostLoadTask(Server server) {
        this.server = server;
    }

    @Override
    public void run() {
        try {
            this.server.start();
        } catch (Exception e) {
            throw new IllegalStateException(e.getMessage());
        }
    }
}
