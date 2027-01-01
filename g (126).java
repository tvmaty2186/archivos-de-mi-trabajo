package com.vungle.ads.internal.ui.view;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import com.vungle.ads.internal.presenter.f0;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import defpackage.iub;
import defpackage.px8;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class g implements Runnable {
    public final j a;

    public g(j jVar) {
        jVar.getClass();
        this.a = jVar;
    }

    public static final void a(g gVar) {
        gVar.getClass();
        gVar.run();
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView webView = this.a.b;
        if (webView == null) {
            return;
        }
        if (!Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())) {
            new Handler(Looper.getMainLooper()).post(new iub(this, 20));
            return;
        }
        try {
            try {
                px8 px8Var = Result.Companion;
                webView.onPause();
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                Result.m806constructorimpl(new Result.Failure(th));
            }
            try {
                webView.stopLoading();
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th2) {
                px8 px8Var3 = Result.Companion;
                Result.m806constructorimpl(new Result.Failure(th2));
            }
            Unit unit = null;
            try {
                webView.setWebChromeClient(null);
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th3) {
                px8 px8Var4 = Result.Companion;
                Result.m806constructorimpl(new Result.Failure(th3));
            }
            try {
                webView.setWebViewClient(new WebViewClient());
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th4) {
                px8 px8Var5 = Result.Companion;
                Result.m806constructorimpl(new Result.Failure(th4));
            }
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    webView.setWebViewRenderProcessClient(null);
                    Result.m806constructorimpl(Unit.a);
                } catch (Throwable th5) {
                    px8 px8Var6 = Result.Companion;
                    Result.m806constructorimpl(new Result.Failure(th5));
                }
            }
            try {
                webView.loadUrl(AndroidWebViewClient.BLANK_PAGE);
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th6) {
                px8 px8Var7 = Result.Companion;
                Result.m806constructorimpl(new Result.Failure(th6));
            }
            try {
                webView.clearHistory();
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th7) {
                px8 px8Var8 = Result.Companion;
                Result.m806constructorimpl(new Result.Failure(th7));
            }
            try {
                webView.removeAllViews();
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th8) {
                px8 px8Var9 = Result.Companion;
                Result.m806constructorimpl(new Result.Failure(th8));
            }
            try {
                this.a.removeAllViews();
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th9) {
                px8 px8Var10 = Result.Companion;
                Result.m806constructorimpl(new Result.Failure(th9));
            }
            try {
                String eventId = this.a.getEventId();
                if (eventId != null) {
                    f0.a(eventId);
                    unit = Unit.a;
                }
                Result.m806constructorimpl(unit);
            } catch (Throwable th10) {
                px8 px8Var11 = Result.Companion;
                Result.m806constructorimpl(new Result.Failure(th10));
            }
            try {
                webView.destroy();
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th11) {
                px8 px8Var12 = Result.Companion;
                Result.m806constructorimpl(new Result.Failure(th11));
            }
            this.a.b = null;
        } catch (Throwable th12) {
            boolean z = u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Destroy webview: ");
            sbA.append(th12.getMessage());
            t.b("MRAIDAdWidget", sbA.toString());
        }
    }
}
