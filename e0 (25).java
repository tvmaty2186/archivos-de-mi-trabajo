package com.vungle.ads.internal.presenter;

import android.content.Context;
import android.webkit.WebView;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.px8;
import defpackage.y02;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e0 extends Lambda implements Function0 {
    public final /* synthetic */ Context a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(Context context) {
        super(0);
        this.a = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object objH;
        ReentrantLock reentrantLock = f0.a;
        Context context = this.a;
        try {
            px8 px8Var = Result.Companion;
            new WebView(context).loadData("<html><head></head><body></body></html>", "text/html", C.UTF8_NAME);
            boolean z = com.vungle.ads.internal.util.u.a;
            objH = Result.m806constructorimpl(Integer.valueOf(com.vungle.ads.internal.util.t.a("WebViewManager", "Prewarmed webview loaded blank html")));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            boolean z2 = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("WebViewManager", "Prewarm webview failed", thM809exceptionOrNullimpl);
            f0.c.set(false);
        }
        return Unit.a;
    }
}
