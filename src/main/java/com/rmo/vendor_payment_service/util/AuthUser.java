package com.rmo.vendor_payment_service.util;


import java.util.UUID;

public record AuthUser(UUID agentId, UUID operatorId) {
}