package com.moloco.sdk.acm.http;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.fullscreen.FullscreenWebviewActivity;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.m;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.o;
import defpackage.ab6;
import defpackage.b73;
import defpackage.ep5;
import defpackage.f01;
import defpackage.ij5;
import defpackage.jp1;
import defpackage.mm9;
import defpackage.pz;
import defpackage.vd7;
import defpackage.ya9;
import defpackage.za9;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.plugins.HttpTimeoutKt;
import io.ktor.client.plugins.UserAgentConfig;
import io.ktor.client.plugins.UserAgentKt;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements Function1 {
    public final /* synthetic */ int a;

    public /* synthetic */ b(m mVar) {
        this.a = 19;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                HttpClientConfig httpClientConfig = (HttpClientConfig) obj;
                httpClientConfig.getClass();
                httpClientConfig.a(UserAgentKt.b, new b73(24));
                httpClientConfig.a(HttpTimeoutKt.b, new b73(24));
                return Unit.a;
            case 1:
                UserAgentConfig userAgentConfig = (UserAgentConfig) obj;
                userAgentConfig.getClass();
                String str = (String) ((com.moloco.sdk.xenoss.sdkdevkit.android.core.b) com.moloco.sdk.xenoss.sdkdevkit.android.core.a.a.getValue()).a.getValue();
                str.getClass();
                userAgentConfig.a = str;
                return Unit.a;
            case 2:
                com.moloco.sdk.internal.ortb.model.d dVar = (com.moloco.sdk.internal.ortb.model.d) obj;
                return dVar != null ? r.c(dVar) : r.c((com.moloco.sdk.internal.ortb.model.d) r.a.getValue());
            case 3:
                com.moloco.sdk.internal.ortb.model.d dVar2 = (com.moloco.sdk.internal.ortb.model.d) obj;
                return dVar2 != null ? r.c(dVar2) : r.c((com.moloco.sdk.internal.ortb.model.d) r.a.getValue());
            case 4:
                ij5 ij5Var = (ij5) obj;
                ij5Var.getClass();
                ij5Var.d = true;
                ij5Var.c = true;
                return Unit.a;
            case 5:
                za9 za9Var = (za9) obj;
                za9Var.getClass();
                ya9.a(za9Var, "Watermark Overlay");
                ya9.c(za9Var, "Watermark Overlay");
                return Unit.a;
            case 6:
                File file = (File) obj;
                file.getClass();
                return Long.valueOf(file.length());
            case 7:
                ((com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c) obj).getClass();
                return Unit.a;
            case 8:
                ((String) obj).getClass();
                return Unit.a;
            case 9:
                ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d) obj).getClass();
                return Unit.a;
            case 10:
                WeakReference weakReference = FullscreenWebviewActivity.y;
                ((vd7) obj).getClass();
                MolocoLogger.debug$default(MolocoLogger.INSTANCE, "FullscreenWebviewActivity", "Back press detected, but disabled", false, 4, null);
                return Unit.a;
            case 11:
                za9 za9Var2 = (za9) obj;
                za9Var2.getClass();
                ya9.a(za9Var2, "Ad Badge");
                ya9.c(za9Var2, "Ad Badge");
                return Unit.a;
            case 12:
                za9 za9Var3 = (za9) obj;
                za9Var3.getClass();
                ya9.a(za9Var3, "rewarded_countdown_timer");
                ya9.c(za9Var3, "rewarded_countdown_timer");
                return Unit.a;
            case 13:
                za9 za9Var4 = (za9) obj;
                za9Var4.getClass();
                ya9.a(za9Var4, "rewarded_countdown_timer_custom");
                ya9.c(za9Var4, "rewarded_countdown_timer_custom");
                return Unit.a;
            case 14:
                za9 za9Var5 = (za9) obj;
                za9Var5.getClass();
                ya9.a(za9Var5, "custom_countdown_timer_text");
                ya9.c(za9Var5, "custom_countdown_timer_text");
                return Unit.a;
            case 15:
                za9 za9Var6 = (za9) obj;
                za9Var6.getClass();
                ya9.a(za9Var6, "custom_timer_container");
                ya9.c(za9Var6, "custom_timer_container");
                return Unit.a;
            case 16:
                za9 za9Var7 = (za9) obj;
                za9Var7.getClass();
                ya9.a(za9Var7, "timer_container");
                ya9.c(za9Var7, "timer_container");
                return Unit.a;
            case 17:
                za9 za9Var8 = (za9) obj;
                za9Var8.getClass();
                ya9.a(za9Var8, "countdown_timer_text");
                ya9.c(za9Var8, "countdown_timer_text");
                return Unit.a;
            case 18:
                jp1 jp1Var = (jp1) obj;
                jp1Var.getClass();
                ep5 ep5Var = (ep5) jp1Var;
                f01 f01Var = ep5Var.a;
                float fD = mm9.d(f01Var.c()) / 2.0f;
                float fB = mm9.b(f01Var.c());
                pz pzVar = f01Var.b;
                long jA0 = pzVar.a0();
                pzVar.Y().o();
                ((pz) ((ab6) pzVar.a).b).Y().b(0.0f, 0.0f, fD, fB, 1);
                ep5Var.a();
                pzVar.Y().m();
                pzVar.o0(jA0);
                return Unit.a;
            case 19:
                List list = (List) obj;
                list.getClass();
                return m.b(list);
            case 20:
                za9 za9Var9 = (za9) obj;
                za9Var9.getClass();
                ya9.a(za9Var9, "mute_button");
                ya9.c(za9Var9, "mute_button");
                return Unit.a;
            default:
                return o.a.a((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c) obj);
        }
    }

    public /* synthetic */ b(int i2) {
        this.a = i2;
    }
}
