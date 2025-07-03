package com.goneworlds.core.common.grpc;

import io.grpc.*;
import lombok.RequiredArgsConstructor;

/**
 * Created by Violetow9 (Paquito) on 11/03/2024
 */

@RequiredArgsConstructor
public class GrpcClientInterceptor implements ClientInterceptor {
    private static final Metadata.Key<String> API_KEY_HEADER = Metadata.Key.of(
            "apikey",
            Metadata.ASCII_STRING_MARSHALLER
    );

    private final String apiKey;

    @Override
    public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
            MethodDescriptor<ReqT, RespT> method,
            CallOptions callOptions,
            Channel channel
    ) {
        ClientCall<ReqT, RespT> call = channel.newCall(method, callOptions);

        return new ForwardingClientCall.SimpleForwardingClientCall<>(call) {
            @Override
            public void start(Listener<RespT> responseListener, Metadata headers) {
                headers.put(API_KEY_HEADER, apiKey);
                super.start(responseListener, headers);
            }
        };
    }
}
