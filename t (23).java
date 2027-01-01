package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import androidx.compose.ui.graphics.painter.a;
import defpackage.al1;
import defpackage.cba;
import defpackage.l2c;
import defpackage.ona;
import defpackage.u44;
import defpackage.xaa;
import defpackage.yk7;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class t implements u44 {
    public final /* synthetic */ Function0 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public t(Function0 function0, boolean z, long j, long j2, long j3) {
        this.a = function0;
        this.b = z;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003b  */
    /* JADX WARN: Code duplicated, block: B:17:0x004c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0057  */
    /* JADX WARN: Code duplicated, block: B:20:0x005b  */
    /* JADX WARN: Code duplicated, block: B:21:0x0086  */
    /* JADX WARN: Code duplicated, block: B:23:0x008b  */
    /* JADX WARN: Code duplicated, block: B:25:0x009d  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d1  */
    @Override // defpackage.u44
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        androidx.compose.runtime.d dVar;
        long j;
        x xVar = (x) obj;
        al1 al1Var = (al1) obj2;
        int iIntValue = ((Number) obj3).intValue();
        xVar.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((androidx.compose.runtime.d) al1Var).e(xVar) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18) {
            androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var;
            if (dVar2.x()) {
                dVar2.J();
            } else {
                dVar = (androidx.compose.runtime.d) al1Var;
                xaa xaaVar = ((ona) dVar.j(androidx.compose.material.k.a)).f;
                if (xVar instanceof u) {
                    dVar.O(1000266506);
                    dVar.p(false);
                } else if (xVar instanceof v) {
                    dVar.O(1000608622);
                    v vVar = (v) xVar;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0.l(vVar.a, this.a, null, this.b, vVar.b, this.c, this.d, vVar.c, vVar.d, vVar.e, dVar, 0, 4);
                    dVar.p(false);
                } else {
                    if (xVar instanceof w) {
                        dVar.O(-1491754012);
                        dVar.p(false);
                        l2c.g();
                        return null;
                    }
                    dVar.O(1001871283);
                    w wVar = (w) xVar;
                    j = wVar.j;
                    if (cba.a(j, cba.c)) {
                        j = this.e;
                    }
                    a aVar = wVar.b;
                    long j2 = wVar.f1781i;
                    long jB = yk7.b(120.0f, 20.0f);
                    com.moloco.sdk.internal.publisher.w.h(wVar.a, aVar, wVar.c, wVar.d, wVar.e, wVar.f, jB, j2, wVar.g, wVar.f1780h, j, this.a, dVar, 1572864);
                    dVar.p(false);
                }
            }
        } else {
            dVar = (androidx.compose.runtime.d) al1Var;
            xaa xaaVar2 = ((ona) dVar.j(androidx.compose.material.k.a)).f;
            if (xVar instanceof u) {
                dVar.O(1000266506);
                dVar.p(false);
            } else if (xVar instanceof v) {
                dVar.O(1000608622);
                v vVar2 = (v) xVar;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0.l(vVar2.a, this.a, null, this.b, vVar2.b, this.c, this.d, vVar2.c, vVar2.d, vVar2.e, dVar, 0, 4);
                dVar.p(false);
            } else {
                if (xVar instanceof w) {
                    dVar.O(-1491754012);
                    dVar.p(false);
                    l2c.g();
                    return null;
                }
                dVar.O(1001871283);
                w wVar2 = (w) xVar;
                j = wVar2.j;
                if (cba.a(j, cba.c)) {
                    j = this.e;
                }
                a aVar2 = wVar2.b;
                long j3 = wVar2.f1781i;
                long jB2 = yk7.b(120.0f, 20.0f);
                com.moloco.sdk.internal.publisher.w.h(wVar2.a, aVar2, wVar2.c, wVar2.d, wVar2.e, wVar2.f, jB2, j3, wVar2.g, wVar2.f1780h, j, this.a, dVar, 1572864);
                dVar.p(false);
            }
        }
        return Unit.a;
    }
}
