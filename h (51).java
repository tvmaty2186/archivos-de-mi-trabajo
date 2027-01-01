package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview;

import android.webkit.WebView;
import androidx.compose.foundation.layout.m;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.p;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.q;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.s;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v;
import defpackage.al1;
import defpackage.as6;
import defpackage.h44;
import defpackage.l2c;
import defpackage.u44;
import defpackage.zk1;
import defpackage.zl6;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h implements u44 {
    public final /* synthetic */ h44 a;
    public final /* synthetic */ WebView b;
    public final /* synthetic */ int c;
    public final /* synthetic */ as6 d;
    public final /* synthetic */ Function1 e;
    public final /* synthetic */ Function0 f;
    public final /* synthetic */ Function0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ v f1889h;

    public h(h44 h44Var, WebView webView, int i2, as6 as6Var, Function1 function1, v vVar, Function0 function0, Function0 function2) {
        this.a = h44Var;
        this.b = webView;
        this.c = i2;
        this.d = as6Var;
        this.e = function1;
        this.f = function0;
        this.g = function2;
        this.f1889h = vVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:17:0x003d  */
    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    /* JADX WARN: Code duplicated, block: B:21:0x005b  */
    /* JADX WARN: Code duplicated, block: B:23:0x005f  */
    /* JADX WARN: Code duplicated, block: B:24:0x007f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0083  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:32:0x0101 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0103  */
    /* JADX WARN: Code duplicated, block: B:36:0x0111  */
    @Override // defpackage.u44
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        androidx.compose.runtime.d dVar;
        boolean zE;
        Object objF;
        s sVar = (s) obj;
        al1 al1Var = (al1) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((androidx.compose.runtime.d) al1Var).e(sVar) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18) {
            androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var;
            if (dVar2.x()) {
                dVar2.J();
            } else if (sVar instanceof o) {
                androidx.compose.runtime.d dVar3 = (androidx.compose.runtime.d) al1Var;
                dVar3.O(1828522999);
                dVar3.p(false);
            } else if (sVar instanceof q) {
                androidx.compose.runtime.d dVar4 = (androidx.compose.runtime.d) al1Var;
                dVar4.O(1828585495);
                dVar4.p(false);
            } else if (sVar instanceof p) {
                androidx.compose.runtime.d dVar5 = (androidx.compose.runtime.d) al1Var;
                dVar5.O(-1880673267);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.a aVar = ((p) sVar).a;
                androidx.compose.foundation.layout.f fVar = m.b;
                zl6.a.w(fVar);
                com.facebook.appevents.m.j(aVar, null, null, fVar, dVar5, 3504);
                dVar5.p(false);
            } else if (sVar instanceof r) {
                dVar = (androidx.compose.runtime.d) al1Var;
                dVar.O(-1880663763);
                dVar.O(-1880662328);
                zE = dVar.e(this.a) | dVar.e(this.b) | dVar.c(this.c) | dVar.e(this.d) | dVar.e(this.e) | dVar.e(this.f) | dVar.e(this.g) | dVar.e(this.f1889h);
                objF = dVar.F();
                if (zE || objF == zk1.a) {
                    c cVar = new c(this.a, this.b, this.c, this.d, this.e, this.f1889h, this.f, this.g);
                    dVar.V(cVar);
                    objF = cVar;
                }
                dVar.p(false);
                androidx.compose.ui.viewinterop.b.a((Function1) objF, null, null, dVar, 0, 6);
                dVar.p(false);
            } else {
                if (sVar == null) {
                    androidx.compose.runtime.d dVar6 = (androidx.compose.runtime.d) al1Var;
                    dVar6.O(-1880678788);
                    dVar6.p(false);
                    l2c.g();
                    return null;
                }
                androidx.compose.runtime.d dVar7 = (androidx.compose.runtime.d) al1Var;
                dVar7.O(1829836035);
                dVar7.p(false);
            }
        } else if (sVar instanceof o) {
            androidx.compose.runtime.d dVar8 = (androidx.compose.runtime.d) al1Var;
            dVar8.O(1828522999);
            dVar8.p(false);
        } else if (sVar instanceof q) {
            androidx.compose.runtime.d dVar9 = (androidx.compose.runtime.d) al1Var;
            dVar9.O(1828585495);
            dVar9.p(false);
        } else if (sVar instanceof p) {
            androidx.compose.runtime.d dVar10 = (androidx.compose.runtime.d) al1Var;
            dVar10.O(-1880673267);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.a aVar2 = ((p) sVar).a;
            androidx.compose.foundation.layout.f fVar2 = m.b;
            zl6.a.w(fVar2);
            com.facebook.appevents.m.j(aVar2, null, null, fVar2, dVar10, 3504);
            dVar10.p(false);
        } else if (sVar instanceof r) {
            dVar = (androidx.compose.runtime.d) al1Var;
            dVar.O(-1880663763);
            dVar.O(-1880662328);
            zE = dVar.e(this.a) | dVar.e(this.b) | dVar.c(this.c) | dVar.e(this.d) | dVar.e(this.e) | dVar.e(this.f) | dVar.e(this.g) | dVar.e(this.f1889h);
            objF = dVar.F();
            if (zE) {
                c cVar2 = new c(this.a, this.b, this.c, this.d, this.e, this.f1889h, this.f, this.g);
                dVar.V(cVar2);
                objF = cVar2;
            } else {
                c cVar3 = new c(this.a, this.b, this.c, this.d, this.e, this.f1889h, this.f, this.g);
                dVar.V(cVar3);
                objF = cVar3;
            }
            dVar.p(false);
            androidx.compose.ui.viewinterop.b.a((Function1) objF, null, null, dVar, 0, 6);
            dVar.p(false);
        } else {
            if (sVar == null) {
                androidx.compose.runtime.d dVar11 = (androidx.compose.runtime.d) al1Var;
                dVar11.O(-1880678788);
                dVar11.p(false);
                l2c.g();
                return null;
            }
            androidx.compose.runtime.d dVar12 = (androidx.compose.runtime.d) al1Var;
            dVar12.O(1829836035);
            dVar12.p(false);
        }
        return Unit.a;
    }
}
