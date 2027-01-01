package com.unity3d.ads.core.domain;

import defpackage.jg8;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import gatewayprotocol.v1.RequestPolicyKt;
import gatewayprotocol.v1.RequestRetryPolicyKt;
import gatewayprotocol.v1.RequestTimeoutPolicyKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0096\u0002¨\u0006\u0007"}, d2 = {"Lcom/unity3d/ads/core/domain/AndroidGetSafeguardedInitializationPolicy;", "Lcom/unity3d/ads/core/domain/GetSafeguardedInitializationPolicy;", "<init>", "()V", "invoke", "Lgatewayprotocol/v1/NativeConfigurationOuterClass$RequestPolicy;", "requestPolicy", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidGetSafeguardedInitializationPolicy implements GetSafeguardedInitializationPolicy {
    @Override // com.unity3d.ads.core.domain.GetSafeguardedInitializationPolicy
    @NotNull
    public NativeConfigurationOuterClass.RequestPolicy invoke(@NotNull NativeConfigurationOuterClass.RequestPolicy requestPolicy) {
        requestPolicy.getClass();
        RequestPolicyKt.Dsl.Companion companion = RequestPolicyKt.Dsl.INSTANCE;
        NativeConfigurationOuterClass.RequestPolicy.Builder builder = requestPolicy.toBuilder();
        builder.getClass();
        RequestPolicyKt.Dsl dsl_create = companion._create(builder);
        NativeConfigurationOuterClass.RequestRetryPolicy retryPolicy = dsl_create.getRetryPolicy();
        RequestRetryPolicyKt.Dsl.Companion companion2 = RequestRetryPolicyKt.Dsl.INSTANCE;
        NativeConfigurationOuterClass.RequestRetryPolicy.Builder builder2 = retryPolicy.toBuilder();
        builder2.getClass();
        RequestRetryPolicyKt.Dsl dsl_create2 = companion2._create(builder2);
        int maxDuration = dsl_create2.getMaxDuration();
        if (maxDuration < 5000) {
            maxDuration = 5000;
        }
        dsl_create2.setMaxDuration(maxDuration);
        int retryWaitBase = dsl_create2.getRetryWaitBase();
        if (retryWaitBase < 0) {
            retryWaitBase = 0;
        }
        dsl_create2.setRetryWaitBase(retryWaitBase);
        int retryMaxInterval = dsl_create2.getRetryMaxInterval();
        dsl_create2.setRetryMaxInterval(retryMaxInterval >= 0 ? retryMaxInterval : 0);
        float retryScalingFactor = dsl_create2.getRetryScalingFactor();
        if (retryScalingFactor < 0.1f) {
            retryScalingFactor = 0.1f;
        }
        dsl_create2.setRetryScalingFactor(retryScalingFactor);
        dsl_create2.setRetryJitterPct(jg8.c(dsl_create2.getRetryJitterPct(), 0.0f, 100.0f));
        dsl_create.setRetryPolicy(dsl_create2._build());
        NativeConfigurationOuterClass.RequestTimeoutPolicy timeoutPolicy = dsl_create.getTimeoutPolicy();
        RequestTimeoutPolicyKt.Dsl.Companion companion3 = RequestTimeoutPolicyKt.Dsl.INSTANCE;
        NativeConfigurationOuterClass.RequestTimeoutPolicy.Builder builder3 = timeoutPolicy.toBuilder();
        builder3.getClass();
        RequestTimeoutPolicyKt.Dsl dsl_create3 = companion3._create(builder3);
        int connectTimeoutMs = dsl_create3.getConnectTimeoutMs();
        if (connectTimeoutMs < 1000) {
            connectTimeoutMs = 1000;
        }
        dsl_create3.setConnectTimeoutMs(connectTimeoutMs);
        int readTimeoutMs = dsl_create3.getReadTimeoutMs();
        if (readTimeoutMs < 1000) {
            readTimeoutMs = 1000;
        }
        dsl_create3.setReadTimeoutMs(readTimeoutMs);
        int writeTimeoutMs = dsl_create3.getWriteTimeoutMs();
        if (writeTimeoutMs < 1000) {
            writeTimeoutMs = 1000;
        }
        dsl_create3.setWriteTimeoutMs(writeTimeoutMs);
        int overallTimeoutMs = dsl_create3.getOverallTimeoutMs();
        dsl_create3.setOverallTimeoutMs(overallTimeoutMs >= 1000 ? overallTimeoutMs : 1000);
        dsl_create.setTimeoutPolicy(dsl_create3._build());
        return dsl_create._build();
    }
}
