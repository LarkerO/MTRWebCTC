package cn.bg7qvu.mtrwebctc.common.gateway;

public final class GatewayTypes {
    public static final String HANDSHAKE = "handshake";
    public static final String HANDSHAKE_ACK = "handshake_ack";
    public static final String REQUEST = "request";
    public static final String RESPONSE = "response";
    public static final String PING = "ping";
    public static final String PONG = "pong";
    public static final String ERROR = "error";

    private GatewayTypes() {
    }
}
