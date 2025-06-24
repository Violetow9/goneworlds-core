package com.goneworlds.core.common.rabbitmq.consumer;

/**
 * Created by Violetow9 on 11/01/2025
 */

public class IncomingMessageConsumeException extends IllegalArgumentException {

    public IncomingMessageConsumeException(String message) {
        super(message);
    }

    public IncomingMessageConsumeException(String message, Throwable cause) {
        super(message, cause);
    }

    public IncomingMessageConsumeException(Throwable cause) {
        super(cause);
    }

    public IncomingMessageConsumeException() {
        super();
    }
}
