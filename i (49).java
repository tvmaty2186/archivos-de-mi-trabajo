package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import defpackage.al1;
import defpackage.bm6;
import defpackage.u44;
import defpackage.zk1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i implements u44 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ x b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Function0 f;
    public final /* synthetic */ long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f1764h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f1765i;
    public final /* synthetic */ com.moloco.sdk.internal.ortb.model.i0 j;
    public final /* synthetic */ Function0 k;

    public i(boolean z, x xVar, boolean z2, int i2, int i3, Function0 function0, long j, long j2, long j3, com.moloco.sdk.internal.ortb.model.i0 i0Var, Function0 function1) {
        this.a = z;
        this.b = xVar;
        this.c = z2;
        this.d = i2;
        this.e = i3;
        this.f = function0;
        this.g = j;
        this.f1764h = j2;
        this.f1765i = j3;
        this.j = i0Var;
        this.k = function1;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0037  */
    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0069  */
    @Override // defpackage.u44
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        x uVar;
        androidx.compose.runtime.d dVar;
        Function0 function0;
        boolean zE;
        Object objF;
        bm6 bm6Var = (bm6) obj;
        al1 al1Var = (al1) obj2;
        int iIntValue = ((Number) obj3).intValue();
        bm6Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((androidx.compose.runtime.d) al1Var).e(bm6Var) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18) {
            androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var;
            if (dVar2.x()) {
                dVar2.J();
            } else {
                if (this.a) {
                    uVar = this.b;
                } else {
                    uVar = new u(this.c, this.d, this.e);
                }
                dVar = (androidx.compose.runtime.d) al1Var;
                dVar.O(1166287030);
                function0 = this.f;
                zE = dVar.e(function0) | dVar.e(null);
                objF = dVar.F();
                if (zE || objF == zk1.a) {
                    objF = new h(0, function0);
                    dVar.V(objF);
                }
                dVar.p(false);
                com.moloco.sdk.internal.publisher.w.g(uVar, bm6Var, (Function0) objF, this.a, this.g, this.f1764h, this.f1765i, this.j, this.k, dVar, (iIntValue << 3) & 112);
            }
        } else {
            if (this.a) {
                uVar = this.b;
            } else {
                uVar = new u(this.c, this.d, this.e);
            }
            dVar = (androidx.compose.runtime.d) al1Var;
            dVar.O(1166287030);
            function0 = this.f;
            zE = dVar.e(function0) | dVar.e(null);
            objF = dVar.F();
            if (zE) {
                objF = new h(0, function0);
                dVar.V(objF);
            } else {
                objF = new h(0, function0);
                dVar.V(objF);
            }
            dVar.p(false);
            com.moloco.sdk.internal.publisher.w.g(uVar, bm6Var, (Function0) objF, this.a, this.g, this.f1764h, this.f1765i, this.j, this.k, dVar, (iIntValue << 3) & 112);
        }
        return Unit.a;
    }
}
