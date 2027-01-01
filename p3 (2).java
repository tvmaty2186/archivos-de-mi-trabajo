package io.adjoe.core.net;

import io.adjoe.executor.JoExecutorScope;
import io.adjoe.internal.lifecycle.AppStateNotifier;
import io.adjoe.johttp.JoHttp;
import io.adjoe.monitoring.SDKMonitor;
import io.adjoe.monitoring.SDKMonitoringMetadataProvider;
import io.adjoe.monitoring.SDKMonitoringRemoteConfigProvider;
import io.adjoe.storage.Storage;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class p3 extends Lambda implements Function0 {
    public static final p3 a = new p3();

    public p3() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new SDKMonitor((Storage) z3.f3070i.getValue(), (JoHttp) z3.l.getValue(), (SDKMonitoringMetadataProvider) z3.L.getValue(), (AppStateNotifier) z3.J.getValue(), (JoExecutorScope) g9.a.getValue(), (SDKMonitoringRemoteConfigProvider) z3.R.getValue());
    }
}
