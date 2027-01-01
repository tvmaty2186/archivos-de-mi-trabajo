package io.ktor.client.engine.android;

import io.ktor.client.engine.HttpClientEngine;
import io.ktor.client.engine.HttpClientEngineFactory;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/client/engine/android/Android;", "Lio/ktor/client/engine/HttpClientEngineFactory;", "Lio/ktor/client/engine/android/AndroidEngineConfig;", "<init>", "()V", "ktor-client-android"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Android implements HttpClientEngineFactory<AndroidEngineConfig> {
    public static final Android a = new Android();

    private Android() {
    }

    @Override // io.ktor.client.engine.HttpClientEngineFactory
    public final HttpClientEngine a(Function1 function1) {
        function1.getClass();
        AndroidEngineConfig androidEngineConfig = new AndroidEngineConfig();
        function1.invoke(androidEngineConfig);
        return new AndroidClientEngine(androidEngineConfig);
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof Android);
    }

    public final int hashCode() {
        return 885084173;
    }

    public final String toString() {
        return "Android";
    }
}
