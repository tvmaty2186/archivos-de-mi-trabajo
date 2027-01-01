package com.moloco.sdk.internal;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.e$a$a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.e$a$b;
import com.newleaf.app.android.victor.R;
import defpackage.al1;
import defpackage.b03;
import defpackage.cba;
import defpackage.ck6;
import defpackage.cv9;
import defpackage.i44;
import defpackage.in7;
import defpackage.ju1;
import defpackage.kd1;
import defpackage.uj0;
import defpackage.xi7;
import defpackage.yk7;
import defpackage.zk1;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KFunction;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class n implements Function2 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public n(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t tVar, i44 i44Var, boolean z) {
        this.c = tVar;
        this.d = i44Var;
        this.b = z;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0048  */
    /* JADX WARN: Code duplicated, block: B:17:0x006a  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws XmlPullParserException, IOException {
        androidx.compose.runtime.internal.a aVarD;
        androidx.compose.runtime.d dVar;
        boolean zE;
        Object objF;
        boolean zE2;
        Object objF2;
        int i2 = this.a;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (i2) {
            case 0:
                ((Number) obj2).intValue();
                com.moloco.sdk.internal.ortb.model.m mVar = (com.moloco.sdk.internal.ortb.model.m) obj4;
                androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) ((al1) obj);
                dVar2.O(1846302992);
                if (this.b) {
                    aVarD = null;
                } else {
                    float f = mVar.c;
                    long jB = yk7.b(f, f);
                    uj0 uj0VarA = r.a(mVar.d, mVar.e);
                    float f2 = mVar.b;
                    xi7 xi7Var = new xi7(f2, f2, f2, f2);
                    long j = mVar.f;
                    long jA = ju1.A(mVar.c);
                    ju1.n(jA);
                    long jI = ju1.I(1095216660480L & jA, cba.c(jA) / 2.0f);
                    androidx.compose.ui.graphics.painter.a aVarB0 = in7.B0(dVar2, R.drawable.moloco_close);
                    long jC = b03.c(jB, 0.45f);
                    kd1 kd1Var = mVar.g;
                    dVar2 = dVar2;
                    aVarD = com.facebook.appevents.i.d(uj0VarA, xi7Var, j, jB, jI, com.facebook.appevents.i.e(aVarB0, jC, kd1Var != null ? kd1Var.a : r.b, dVar2, 4), (com.moloco.sdk.internal.ortb.model.i0) obj3, dVar2, 64);
                }
                dVar2.p(false);
                return aVarD;
            default:
                al1 al1Var = (al1) obj;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t tVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t) obj4;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    androidx.compose.runtime.d dVar3 = (androidx.compose.runtime.d) al1Var;
                    if (dVar3.x()) {
                        dVar3.J();
                    } else {
                        cv9 cv9VarL = tVar.l();
                        dVar = (androidx.compose.runtime.d) al1Var;
                        dVar.O(328190741);
                        zE = dVar.e(tVar);
                        objF = dVar.F();
                        ck6 ck6Var = zk1.a;
                        if (zE || objF == ck6Var) {
                            objF = new e$a$a(tVar);
                            dVar.V(objF);
                        }
                        dVar.p(false);
                        Function0 function0 = (Function0) ((KFunction) objF);
                        dVar.O(328192462);
                        zE2 = dVar.e(tVar);
                        objF2 = dVar.F();
                        if (zE2 || objF2 == ck6Var) {
                            objF2 = new e$a$b(tVar);
                            dVar.V(objF2);
                        }
                        dVar.p(false);
                        com.facebook.appevents.m.g(cv9VarL, function0, (Function1) ((KFunction) objF2), (i44) obj3, this.b, dVar, 0);
                    }
                } else {
                    cv9 cv9VarL2 = tVar.l();
                    dVar = (androidx.compose.runtime.d) al1Var;
                    dVar.O(328190741);
                    zE = dVar.e(tVar);
                    objF = dVar.F();
                    ck6 ck6Var2 = zk1.a;
                    if (zE) {
                        objF = new e$a$a(tVar);
                        dVar.V(objF);
                    } else {
                        objF = new e$a$a(tVar);
                        dVar.V(objF);
                    }
                    dVar.p(false);
                    Function0 function1 = (Function0) ((KFunction) objF);
                    dVar.O(328192462);
                    zE2 = dVar.e(tVar);
                    objF2 = dVar.F();
                    if (zE2) {
                        objF2 = new e$a$b(tVar);
                        dVar.V(objF2);
                    } else {
                        objF2 = new e$a$b(tVar);
                        dVar.V(objF2);
                    }
                    dVar.p(false);
                    com.facebook.appevents.m.g(cv9VarL2, function1, (Function1) ((KFunction) objF2), (i44) obj3, this.b, dVar, 0);
                }
                return Unit.a;
        }
    }

    public n(boolean z, com.moloco.sdk.internal.ortb.model.m mVar, com.moloco.sdk.internal.ortb.model.i0 i0Var) {
        this.b = z;
        this.c = mVar;
        this.d = i0Var;
    }
}
