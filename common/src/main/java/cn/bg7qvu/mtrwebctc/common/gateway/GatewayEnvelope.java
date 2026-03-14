package cn.bg7qvu.mtrwebctc.common.gateway;

import java.util.Map;

public record GatewayEnvelope(
        String type,
        long timestamp,
        String connectionId,
        Map<String, Object> body
) {
}
