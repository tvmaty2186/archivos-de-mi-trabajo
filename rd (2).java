package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.internal.lifecycle.AppStateNotifier;
import io.adjoe.johttp.JoHttp;
import io.adjoe.joshi.Joshi;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.JoeLoggerExtKt;
import io.adjoe.logger.LogConfig;
import io.adjoe.logging.SDKLogging;
import io.adjoe.logging.SDKLoggingMetadataProvider;
import io.adjoe.logging.SDKLoggingRemoteConfigProvider;
import io.adjoe.logging.SDKLoggingService;
import io.adjoe.utils.ActivityTracker;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class rd {
    public final Joshi a;
    public final JoHttp b;
    public final Context c;
    public final AppStateNotifier d;
    public final JoExecutorScope e;
    public final SDKLoggingRemoteConfigProvider f;
    public final SDKLoggingMetadataProvider g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ActivityTracker f3063h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ue f3064i;

    public rd(Joshi joshi, JoHttp joHttp, Context context, AppStateNotifier appStateNotifier, JoExecutorScope joExecutorScope, SDKLoggingRemoteConfigProvider sDKLoggingRemoteConfigProvider, SDKLoggingMetadataProvider sDKLoggingMetadataProvider, ActivityTracker activityTracker, ue ueVar) {
        joshi.getClass();
        joHttp.getClass();
        context.getClass();
        appStateNotifier.getClass();
        joExecutorScope.getClass();
        sDKLoggingRemoteConfigProvider.getClass();
        sDKLoggingMetadataProvider.getClass();
        activityTracker.getClass();
        ueVar.getClass();
        this.a = joshi;
        this.b = joHttp;
        this.c = context;
        this.d = appStateNotifier;
        this.e = joExecutorScope;
        this.f = sDKLoggingRemoteConfigProvider;
        this.g = sDKLoggingMetadataProvider;
        this.f3063h = activityTracker;
        this.f3064i = ueVar;
    }

    public final void a() {
        Joshi joshi = this.a;
        JoHttp joHttp = this.b;
        Context context = this.c;
        AppStateNotifier appStateNotifier = this.d;
        JoExecutorScope joExecutorScope = this.e;
        SDKLoggingRemoteConfigProvider sDKLoggingRemoteConfigProvider = this.f;
        SDKLoggingMetadataProvider sDKLoggingMetadataProvider = this.g;
        Lazy lazy = e7.a;
        JoeLoggerExtKt.withCustomListener((JoeLogger) lazy.getValue(), pd.a, new qd(this, new SDKLogging(new SDKLoggingService(joshi, joHttp, context, joExecutorScope, appStateNotifier, sDKLoggingRemoteConfigProvider, sDKLoggingMetadataProvider, new LogConfig((JoeLogger) lazy.getValue(), f7.l), this.f3063h))));
    }
}
