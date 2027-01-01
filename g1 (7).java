package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import defpackage.a54;
import defpackage.al1;
import defpackage.hw6;
import defpackage.i44;
import defpackage.y44;
import defpackage.z44;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g1 implements Function2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Function2 d;
    public final /* synthetic */ Function2 e;
    public final /* synthetic */ Function2 f;
    public final /* synthetic */ Function2 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function2 f1840h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i0 f1841i;
    public final /* synthetic */ Function2 j;
    public final /* synthetic */ Function2 k;
    public final /* synthetic */ Function2 l;
    public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.q m;
    public final /* synthetic */ boolean n;

    public /* synthetic */ g1(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t tVar, long j, Function2 function2, Function2 function3, Function2 function4, Function2 function5, Function2 function6, i0 i0Var, Function2 function7, Function2 function8, Function2 function9, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.q qVar, boolean z, int i2) {
        this.a = i2;
        this.b = tVar;
        this.c = j;
        this.d = function2;
        this.e = function3;
        this.f = function4;
        this.g = function5;
        this.f1840h = function6;
        this.f1841i = i0Var;
        this.j = function7;
        this.k = function8;
        this.l = function9;
        this.m = qVar;
        this.n = z;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:19:0x0082  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                al1 al1Var = (al1) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
                    if (dVar.x()) {
                        dVar.J();
                    } else {
                        h1.p(this.b, null, this.c, (a54) this.d.invoke(al1Var, 0), (i44) this.e.invoke(al1Var, 0), (i44) this.f.invoke(al1Var, 0), (i44) this.g.invoke(al1Var, 0), (a54) this.f1840h.invoke(al1Var, 0), this.f1841i, (y44) this.j.invoke(al1Var, 0), (z44) this.k.invoke(al1Var, 0), (a54) this.l.invoke(al1Var, 0), this.m, this.n, al1Var, 0, 2);
                    }
                } else {
                    h1.p(this.b, null, this.c, (a54) this.d.invoke(al1Var, 0), (i44) this.e.invoke(al1Var, 0), (i44) this.f.invoke(al1Var, 0), (i44) this.g.invoke(al1Var, 0), (a54) this.f1840h.invoke(al1Var, 0), this.f1841i, (y44) this.j.invoke(al1Var, 0), (z44) this.k.invoke(al1Var, 0), (a54) this.l.invoke(al1Var, 0), this.m, this.n, al1Var, 0, 2);
                }
                break;
            default:
                al1 al1Var2 = (al1) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var2;
                    if (dVar2.x()) {
                        dVar2.J();
                    } else {
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.theme.d.a(false, hw6.S(al1Var2, 2103457343, new g1(this.b, this.c, this.d, this.e, this.f, this.g, this.f1840h, this.f1841i, this.j, this.k, this.l, this.m, this.n, 0)), al1Var2, 48);
                    }
                } else {
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.theme.d.a(false, hw6.S(al1Var2, 2103457343, new g1(this.b, this.c, this.d, this.e, this.f, this.g, this.f1840h, this.f1841i, this.j, this.k, this.l, this.m, this.n, 0)), al1Var2, 48);
                }
                break;
        }
        return Unit.a;
    }
}
