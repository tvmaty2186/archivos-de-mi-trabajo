package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import com.moloco.sdk.acm.d;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.m;
import com.moloco.sdk.internal.publisher.w;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v;
import defpackage.abc;
import defpackage.nk1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/staticrenderer/StaticAdActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "com/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/staticrenderer/b", "moloco-sdk_release"}, k = 1, mv = {2, 0, 0})
public final class StaticAdActivity extends ComponentActivity {
    public static StaticAdActivity A;
    public static Function0 B;
    public static Function0 C;
    public static v E;
    public static com.moloco.sdk.acm.recorder.b F;
    public static Function1 G;
    public static com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b y;
    public static a z;
    public static final b x = new b();
    public static final f0 D = abc.d(Boolean.FALSE);

    public final void k(Throwable th) {
        MolocoLogger.error$default(MolocoLogger.INSTANCE, "StaticAdActivity", "Compose dependency not available, cannot show fullscreen static ad", th, false, 8, null);
        com.moloco.sdk.acm.recorder.b bVar = F;
        if (bVar != null) {
            ((com.moloco.sdk.acm.recorder.c) bVar).a(new d(com.moloco.sdk.internal.client_metrics_data.b.FullscreenAdComposeViewNotAvailable.c()));
        }
        Function1 function1 = G;
        if (function1 != null) {
            function1.invoke(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.b.FULLSCREEN_AD_COMPOSE_VIEW_NOT_AVAILABLE);
        }
        b.b(x);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        w.b(getApplicationContext());
        A = this;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b bVar = y;
        a aVar = z;
        b bVar2 = x;
        if (aVar == null) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "StaticAdActivity", "can't display ad: WebView is missing", null, false, 12, null);
            b.b(bVar2);
            return;
        }
        if (bVar == null) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "StaticAdActivity", "can't display ad: StaticRenderer is missing", null, false, 12, null);
            b.b(bVar2);
            return;
        }
        try {
            nk1.a(this, new androidx.compose.runtime.internal.a(-1596214, true, new m(this, 1, aVar, bVar)));
        } catch (ClassNotFoundException e) {
            k(e);
        } catch (NoClassDefFoundError e2) {
            k(e2);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        Function0 function0 = B;
        if (function0 != null) {
            function0.invoke();
        }
        A = null;
    }
}
