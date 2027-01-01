package com.moloco.sdk.acm.db;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.appevents.i;
import com.moloco.sdk.internal.publisher.g0;
import com.moloco.sdk.internal.publisher.i0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.H$b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.k;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.l;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.p;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.q;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.m;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.g;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.h;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.z;
import defpackage.d33;
import defpackage.h03;
import defpackage.ki1;
import defpackage.lu0;
import defpackage.mm4;
import defpackage.mm9;
import defpackage.nm4;
import defpackage.rq;
import defpackage.wl;
import defpackage.wm3;
import defpackage.ya9;
import defpackage.za9;
import io.ktor.client.plugins.HttpRequestRetryConfig;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(m mVar, com.moloco.sdk.common_adapter_internal.a aVar) {
        this.a = 11;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        int i3 = 0;
        boolean z = true;
        char c = 1;
        char c2 = 1;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                f fVar = (f) obj2;
                fVar.getClass();
                return i.f(fVar, (Continuation) obj);
            case 1:
                String str = (String) obj2;
                za9 za9Var = (za9) obj;
                za9Var.getClass();
                ya9.a(za9Var, str);
                ya9.c(za9Var, str);
                return Unit.a;
            case 2:
                com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c cVar = (com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c) obj;
                int i4 = com.moloco.sdk.internal.publisher.nativead.ui.c.a;
                cVar.getClass();
                ((q) ((p) obj2)).a(cVar);
                return Unit.a;
            case 3:
                ((Long) obj).getClass();
                return new d33(((i0) obj2).k.a());
            case 4:
                wl wlVar = (wl) obj2;
                h03 h03Var = (h03) obj;
                h03Var.getClass();
                Bitmap bitmap = wlVar.a;
                float width = bitmap.getWidth();
                float height = bitmap.getHeight();
                float fD = mm9.d(h03Var.c());
                float fB = mm9.b(h03Var.c());
                for (float f = 0.0f; f < fD; f += width) {
                    for (float f2 = 0.0f; f2 < fB; f2 += height) {
                        h03Var.f(wlVar, lu0.c(f, f2), wm3.a);
                    }
                }
                return Unit.a;
            case 5:
                String str2 = (String) obj;
                str2.getClass();
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.m mVar = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.e) obj2).e;
                g.a.getClass();
                ki1.C(mVar.b, null, null, new k.a(mVar, l.ClickThrough, null), 3);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.l lVar = mVar.d;
                if (lVar != null) {
                    lVar.a(str2);
                }
                return Unit.a;
            case 6:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c cVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c) obj;
                cVar2.getClass();
                ((g0) obj2).a(cVar2);
                return Unit.a;
            case 7:
                return H$b.a((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i) obj2, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c) obj);
            case 8:
                HttpRequestRetryConfig httpRequestRetryConfig = (HttpRequestRetryConfig) obj;
                httpRequestRetryConfig.getClass();
                httpRequestRetryConfig.c = new nm4(new com.moloco.sdk.publisher.c(3), i3);
                httpRequestRetryConfig.b = new mm4(c == true ? 1 : 0);
                rq rqVar = new rq(1);
                httpRequestRetryConfig.f = 10;
                httpRequestRetryConfig.a = rqVar;
                httpRequestRetryConfig.e = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.c) obj2, i3);
                return Unit.a;
            case 9:
                HttpRequestRetryConfig httpRequestRetryConfig2 = (HttpRequestRetryConfig) obj;
                httpRequestRetryConfig2.getClass();
                httpRequestRetryConfig2.c = new nm4(new com.moloco.sdk.publisher.c(4), i3);
                httpRequestRetryConfig2.b = new mm4(z);
                rq rqVar2 = new rq(1);
                httpRequestRetryConfig2.f = 10;
                httpRequestRetryConfig2.a = rqVar2;
                httpRequestRetryConfig2.e = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.d) obj2, c2 == true ? 1 : 0);
                return Unit.a;
            case 10:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.k kVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.k) obj;
                kVar.getClass();
                ((Function1) obj2).invoke(kVar);
                return Unit.a;
            case 11:
                List list = (List) obj;
                list.getClass();
                return m.a(list, (com.moloco.sdk.common_adapter_internal.a) obj2);
            case 12:
                Context context = (Context) obj;
                context.getClass();
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView((View) obj2, new ViewGroup.LayoutParams(-1, -1));
                return frameLayout;
            case 13:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.blur.b bVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.blur.b) obj2;
                ((Context) obj).getClass();
                return bVar;
            case 14:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f fVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f) obj2;
                if (((Boolean) obj).booleanValue()) {
                    h hVar = fVar2.E;
                    if (Integer.compare(hVar.e ^ Integer.MIN_VALUE, Integer.MIN_VALUE) > 0) {
                        hVar.a(((long) hVar.e) & 4294967295L);
                    }
                } else {
                    fVar2.a();
                }
                return Unit.a;
            case 15:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.b bVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.b) obj2;
                ((Context) obj).getClass();
                return bVar2;
            default:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d dVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d) obj;
                int i5 = z.n;
                dVar.getClass();
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i adShowListener = ((z) obj2).getAdShowListener();
                if (adShowListener != null) {
                    adShowListener.a(com.facebook.appevents.m.a(dVar));
                }
                return Unit.a;
        }
    }

    public /* synthetic */ b(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }
}
