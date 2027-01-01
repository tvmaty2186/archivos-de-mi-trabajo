package io.ktor.client.engine.android;

import io.ktor.client.HttpClientEngineContainer;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/client/engine/android/AndroidEngineContainer;", "Lio/ktor/client/HttpClientEngineContainer;", "<init>", "()V", "ktor-client-android"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidEngineContainer implements HttpClientEngineContainer {
    public final Android a = Android.a;

    @Override // io.ktor.client.HttpClientEngineContainer
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Android getA() {
        return this.a;
    }

    public final String toString() {
        return "Android";
    }
}
