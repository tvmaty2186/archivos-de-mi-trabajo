package io.adjoe.core.net;

import io.adjoe.executor.JoExecutorScope;
import io.adjoe.internal.lifecycle.AppStateNotifier;
import io.adjoe.johttp.JoHttp;
import io.adjoe.joshi.Joshi;
import io.adjoe.logging.SDKLoggingMetadataProvider;
import io.adjoe.logging.SDKLoggingRemoteConfigProvider;
import io.adjoe.utils.ActivityTracker;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class n3 extends Lambda implements Function0 {
    public static final n3 a = new n3();

    public n3() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new rd((Joshi) z3.f3069h.getValue(), (JoHttp) z3.l.getValue(), z3.a(), (AppStateNotifier) z3.J.getValue(), (JoExecutorScope) g9.a.getValue(), (SDKLoggingRemoteConfigProvider) z3.S.getValue(), (SDKLoggingMetadataProvider) z3.M.getValue(), (ActivityTracker) z3.d.getValue(), (ue) z3.Q.getValue());
    }
}
