package com.moloco.sdk.internal;

import com.moloco.sdk.internal.ortb.model.g1;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h1;
import com.newleaf.app.android.victor.R;
import defpackage.al1;
import defpackage.b03;
import defpackage.cba;
import defpackage.dpa;
import defpackage.in7;
import defpackage.ju1;
import defpackage.kd1;
import defpackage.uj0;
import defpackage.xi7;
import defpackage.yk7;
import java.io.IOException;
import kotlin.jvm.functions.Function2;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class p implements Function2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ com.moloco.sdk.internal.ortb.model.d b;

    public /* synthetic */ p(com.moloco.sdk.internal.ortb.model.d dVar, int i2) {
        this.a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws XmlPullParserException, IOException {
        long jB;
        boolean z;
        kd1 kd1Var;
        androidx.compose.runtime.internal.a aVarC;
        int i2 = this.a;
        androidx.compose.runtime.internal.a aVarC2 = null;
        com.moloco.sdk.internal.ortb.model.d dVar = this.b;
        switch (i2) {
            case 0:
                ((Number) obj2).intValue();
                androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) ((al1) obj);
                dVar2.O(1941247592);
                com.moloco.sdk.internal.ortb.model.b bVar = dVar.d;
                dpa dpaVar = bVar.f;
                if (dpaVar != null) {
                    float f = dpaVar.a;
                    jB = yk7.b(f, f);
                } else {
                    jB = r.d;
                }
                long j = jB;
                uj0 uj0VarA = r.a(bVar.c, bVar.d);
                float f2 = bVar.b;
                xi7 xi7Var = new xi7(f2, f2, f2, f2);
                long jC = b03.c(j, 0.6f);
                long j2 = bVar.e;
                kd1 kd1Var2 = bVar.g;
                androidx.compose.runtime.internal.a aVarD = h1.d(j, jC, kd1Var2 != null ? kd1Var2.a : r.b, uj0VarA, xi7Var, j2, in7.B0(dVar2, R.drawable.moloco_volume_off), in7.B0(dVar2, R.drawable.moloco_volume_on), dVar2, 516);
                dVar2.p(false);
                return aVarD;
            case 1:
                ((Number) obj2).intValue();
                androidx.compose.runtime.d dVar3 = (androidx.compose.runtime.d) ((al1) obj);
                dVar3.O(1588309742);
                com.moloco.sdk.internal.ortb.model.m mVar = dVar.a;
                if (mVar == null) {
                    z = false;
                } else {
                    int i3 = mVar.c;
                    float f3 = i3;
                    long jB2 = yk7.b(f3, f3);
                    g1 g1Var = dVar.m;
                    long j3 = (g1Var == null || (kd1Var = g1Var.d) == null) ? mVar.f : kd1Var.a;
                    uj0 uj0VarA2 = r.a(mVar.d, mVar.e);
                    float f4 = mVar.b;
                    xi7 xi7Var2 = new xi7(f4, f4, f4, f4);
                    long jA = ju1.A(i3);
                    ju1.n(jA);
                    long jI = ju1.I(1095216660480L & jA, cba.c(jA) / 2.0f);
                    long jC2 = b03.c(jB2, 0.4f);
                    kd1 kd1Var3 = mVar.g;
                    aVarC2 = com.moloco.sdk.internal.publisher.w.c(uj0VarA2, xi7Var2, j3, jB2, jI, r.d(jC2, kd1Var3 != null ? kd1Var3.a : r.b, j3, dVar.m, dVar3), dVar.j, dVar3, 64);
                    dVar3 = dVar3;
                    z = false;
                }
                dVar3.p(z);
                return aVarC2;
            case 2:
                ((Number) obj2).intValue();
                androidx.compose.runtime.d dVar4 = (androidx.compose.runtime.d) ((al1) obj);
                dVar4.O(884446767);
                com.moloco.sdk.internal.ortb.model.m mVar2 = dVar.a;
                if (mVar2 != null) {
                    int i4 = mVar2.c;
                    float f5 = i4;
                    long jB3 = yk7.b(f5, f5);
                    uj0 uj0VarA3 = r.a(mVar2.d, mVar2.e);
                    float f6 = mVar2.b;
                    xi7 xi7Var3 = new xi7(f6, f6, f6, f6);
                    long j4 = mVar2.f;
                    long jA2 = ju1.A(i4);
                    ju1.n(jA2);
                    long jI2 = ju1.I(jA2 & 1095216660480L, cba.c(jA2) / 2.0f);
                    androidx.compose.ui.graphics.painter.a aVarB0 = in7.B0(dVar4, 2131232235);
                    long jC3 = b03.c(jB3, 0.4f);
                    kd1 kd1Var4 = mVar2.g;
                    aVarC2 = com.moloco.sdk.internal.publisher.w.c(uj0VarA3, xi7Var3, j4, jB3, jI2, com.moloco.sdk.internal.publisher.w.e(aVarB0, jC3, kd1Var4 != null ? kd1Var4.a : r.b, dVar4, 4), dVar.j, dVar4, 64);
                    dVar4 = dVar4;
                }
                dVar4.p(false);
                return aVarC2;
            case 3:
                ((Number) obj2).intValue();
                androidx.compose.runtime.d dVar5 = (androidx.compose.runtime.d) ((al1) obj);
                dVar5.O(1485642988);
                com.moloco.sdk.internal.ortb.model.f fVar = dVar.c;
                if (fVar != null) {
                    uj0 uj0VarA4 = r.a(fVar.b, fVar.c);
                    float f7 = fVar.a;
                    aVarC2 = h1.e(uj0VarA4, new xi7(f7, f7, f7, f7), fVar.d, dVar5, 0);
                }
                dVar5.p(false);
                return aVarC2;
            default:
                ((Number) obj2).intValue();
                androidx.compose.runtime.d dVar6 = (androidx.compose.runtime.d) ((al1) obj);
                dVar6.O(1045477038);
                com.moloco.sdk.internal.ortb.model.o oVar = dVar.f1634h;
                dVar6.O(-1135677423);
                if (oVar == null) {
                    aVarC = null;
                } else {
                    uj0 uj0VarA5 = r.a(oVar.b, oVar.c);
                    float f8 = oVar.a;
                    aVarC = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0.c(uj0VarA5, new xi7(f8, f8, f8, f8), dVar6, 0);
                }
                dVar6.p(false);
                if (aVarC == null) {
                    aVarC = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0.c(null, null, dVar6, 3);
                }
                dVar6.p(false);
                return aVarC;
        }
    }
}
