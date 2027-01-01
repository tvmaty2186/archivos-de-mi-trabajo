package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c;
import defpackage.al1;
import defpackage.bd;
import defpackage.bm6;
import defpackage.ck6;
import defpackage.nn;
import defpackage.t3b;
import defpackage.u44;
import defpackage.ve1;
import defpackage.w34;
import defpackage.zg9;
import defpackage.zk1;
import defpackage.zl6;
import defpackage.zr6;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b1 implements u44 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ androidx.compose.ui.graphics.painter.a b;
    public final /* synthetic */ androidx.compose.ui.graphics.painter.a c;
    public final /* synthetic */ zr6 d;
    public final /* synthetic */ Function2 e;
    public final /* synthetic */ Function1 f;
    public final /* synthetic */ boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f1832h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f1833i;
    public final /* synthetic */ long j;
    public final /* synthetic */ zg9 k;
    public final /* synthetic */ long l;

    public b1(boolean z, androidx.compose.ui.graphics.painter.a aVar, androidx.compose.ui.graphics.painter.a aVar2, zr6 zr6Var, Function2 function2, Function1 function1, boolean z2, long j, long j2, long j3, zg9 zg9Var, long j4) {
        this.a = z;
        this.b = aVar;
        this.c = aVar2;
        this.d = zr6Var;
        this.e = function2;
        this.f = function1;
        this.g = z2;
        this.f1832h = j;
        this.f1833i = j2;
        this.j = j3;
        this.k = zg9Var;
        this.l = j4;
    }

    @Override // defpackage.u44
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        al1 al1Var = (al1) obj2;
        ((Number) obj3).intValue();
        ((nn) obj).getClass();
        boolean z = this.a;
        androidx.compose.ui.graphics.painter.a aVar = z ? this.b : this.c;
        zr6 zr6Var = this.d;
        c cVar = (c) zr6Var.getValue();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.O(-133161099);
        boolean zE = dVar.e(zr6Var);
        Function2 function2 = this.e;
        boolean zE2 = zE | dVar.e(function2) | dVar.f(z);
        Object objF = dVar.F();
        ck6 ck6Var = zk1.a;
        if (zE2 || objF == ck6Var) {
            objF = new ve1(function2, z, zr6Var, 11);
            dVar.V(objF);
        }
        Function1 function1 = (Function1) objF;
        dVar.p(false);
        cVar.getClass();
        function1.getClass();
        bm6 bm6VarB = w34.B(zl6.a, new t3b(11, cVar, function1));
        dVar.O(-133154015);
        boolean zE3 = dVar.e("mute_button");
        Object objF2 = dVar.F();
        if (zE3 || objF2 == ck6Var) {
            objF2 = new com.moloco.sdk.acm.http.b(20);
            dVar.V(objF2);
        }
        dVar.p(false);
        bm6 bm6VarB2 = androidx.compose.ui.semantics.b.b(bm6VarB, false, (Function1) objF2);
        dVar.O(-133147685);
        Function1 function3 = this.f;
        boolean zE4 = dVar.e(function3) | dVar.f(z) | dVar.e(zr6Var) | dVar.e(function2) | dVar.e(null);
        Object objF3 = dVar.F();
        if (zE4 || objF3 == ck6Var) {
            bd bdVar = new bd(function3, function2, zr6Var, z, 3);
            dVar.V(bdVar);
            objF3 = bdVar;
        }
        dVar.p(false);
        c0.l(aVar, (Function0) objF3, bm6VarB2, this.g, "mute/unmute", this.f1832h, this.f1833i, this.j, this.k, this.l, dVar, 24576, 0);
        return Unit.a;
    }
}
