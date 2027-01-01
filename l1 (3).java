package io.adjoe.foundation;

import io.adjoe.executor.JoExecutorScope;
import io.adjoe.internal.lifecycle.AppStateNotifier;
import io.adjoe.johttp.JoHttp;
import io.adjoe.monitoring.SDKMonitoringMetadataProvider;
import io.adjoe.monitoring.SDKMonitoringRemoteConfigProvider;
import io.adjoe.storage.Storage;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class l1 extends Lambda implements Function0 {
    public final /* synthetic */ Storage a;
    public final /* synthetic */ JoHttp b;
    public final /* synthetic */ SDKMonitoringMetadataProvider c;
    public final /* synthetic */ AppStateNotifier d;
    public final /* synthetic */ JoExecutorScope e;
    public final /* synthetic */ SDKMonitoringRemoteConfigProvider f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(Storage storage, JoHttp joHttp, SDKMonitoringMetadataProvider sDKMonitoringMetadataProvider, AppStateNotifier appStateNotifier, JoExecutorScope joExecutorScope, SDKMonitoringRemoteConfigProvider sDKMonitoringRemoteConfigProvider) {
        super(0);
        this.a = storage;
        this.b = joHttp;
        this.c = sDKMonitoringMetadataProvider;
        this.d = appStateNotifier;
        this.e = joExecutorScope;
        this.f = sDKMonitoringRemoteConfigProvider;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Storage storage = this.a;
        JoHttp joHttp = this.b;
        SDKMonitoringMetadataProvider sDKMonitoringMetadataProvider = this.c;
        AppStateNotifier appStateNotifier = this.d;
        JoExecutorScope joExecutorScope = this.e;
        SDKMonitoringRemoteConfigProvider sDKMonitoringRemoteConfigProvider = this.f;
        storage.getClass();
        joHttp.getClass();
        sDKMonitoringMetadataProvider.getClass();
        appStateNotifier.getClass();
        joExecutorScope.getClass();
        sDKMonitoringRemoteConfigProvider.getClass();
        return new w1(new L0(), new M0(storage), new S0(joHttp, new C3020g0(sDKMonitoringMetadataProvider)), appStateNotifier, joExecutorScope, sDKMonitoringRemoteConfigProvider);
    }
}
