package com.moloco.sdk.internal;

import android.content.Intent;
import com.moloco.sdk.internal.ortb.model.g1;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.StaticAdActivity;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.StaticAdActivity$b$a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.StaticAdActivity$b$b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h1;
import defpackage.al1;
import defpackage.b03;
import defpackage.cba;
import defpackage.ck6;
import defpackage.h44;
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
public final class m implements Function2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ m(Object obj, int i2, Object obj2, Object obj3) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002d  */
    /* JADX WARN: Code duplicated, block: B:19:0x005e  */
    /* JADX WARN: Code duplicated, block: B:22:0x008a  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:29:0x00cd  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws XmlPullParserException, IOException {
        kd1 kd1Var;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.b bVar;
        androidx.compose.runtime.d dVar;
        boolean zE;
        Object objF;
        ck6 ck6Var;
        boolean zE2;
        Object objF2;
        Object objF3;
        int i2 = this.a;
        Object obj3 = this.d;
        Object obj4 = this.b;
        Object obj5 = this.c;
        switch (i2) {
            case 0:
                ((Number) obj2).intValue();
                androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) ((al1) obj);
                dVar2.O(-1625076729);
                com.moloco.sdk.internal.ortb.model.m mVar = (com.moloco.sdk.internal.ortb.model.m) obj4;
                float f = mVar.c;
                long jB = yk7.b(f, f);
                g1 g1Var = (g1) obj5;
                long j = (g1Var == null || (kd1Var = g1Var.d) == null) ? mVar.f : kd1Var.a;
                uj0 uj0VarA = r.a(mVar.d, mVar.e);
                float f2 = mVar.b;
                xi7 xi7Var = new xi7(f2, f2, f2, f2);
                long jA = ju1.A(mVar.c);
                ju1.n(jA);
                long jI = ju1.I(jA & 1095216660480L, cba.c(jA) / 2.0f);
                long jC = b03.c(jB, 0.4f);
                kd1 kd1Var2 = mVar.g;
                androidx.compose.runtime.internal.a aVarC = com.moloco.sdk.internal.publisher.w.c(uj0VarA, xi7Var, j, jB, jI, r.d(jC, kd1Var2 != null ? kd1Var2.a : r.b, j, (g1) obj5, dVar2), (com.moloco.sdk.internal.ortb.model.i0) obj3, dVar2, 64);
                dVar2.p(false);
                return aVarC;
            case 1:
                al1 al1Var = (al1) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    androidx.compose.runtime.d dVar3 = (androidx.compose.runtime.d) al1Var;
                    if (dVar3.x()) {
                        dVar3.J();
                    } else {
                        StaticAdActivity staticAdActivity = (StaticAdActivity) obj4;
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.a aVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.a) obj5;
                        Intent intent = staticAdActivity.getIntent();
                        intent.getClass();
                        int intExtra = intent.getIntExtra("CLOSE_DELAY_SECONDS", 0);
                        bVar = StaticAdActivity.x;
                        dVar = (androidx.compose.runtime.d) al1Var;
                        dVar.O(-1212645219);
                        zE = dVar.e(bVar);
                        objF = dVar.F();
                        ck6Var = zk1.a;
                        if (zE || objF == ck6Var) {
                            objF = new StaticAdActivity$b$a(bVar);
                            dVar.V(objF);
                        }
                        dVar.p(false);
                        Function1 function1 = (Function1) ((KFunction) objF);
                        dVar.O(-1212643532);
                        zE2 = dVar.e(bVar);
                        objF2 = dVar.F();
                        if (zE2 || objF2 == ck6Var) {
                            objF2 = new StaticAdActivity$b$b(bVar);
                            dVar.V(objF2);
                        }
                        dVar.p(false);
                        Function0 function0 = (Function0) ((KFunction) objF2);
                        h44 h44Var = (h44) obj3;
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v vVar = StaticAdActivity.E;
                        dVar.O(-1212638456);
                        objF3 = dVar.F();
                        if (objF3 == ck6Var) {
                            objF3 = new com.moloco.sdk.service_locator.i(10);
                            dVar.V(objF3);
                        }
                        dVar.p(false);
                        h1.m(staticAdActivity, aVar, intExtra, function1, function0, h44Var, vVar, (Function0) objF3, dVar, 12582912);
                    }
                } else {
                    StaticAdActivity staticAdActivity2 = (StaticAdActivity) obj4;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.a aVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.a) obj5;
                    Intent intent2 = staticAdActivity2.getIntent();
                    intent2.getClass();
                    int intExtra2 = intent2.getIntExtra("CLOSE_DELAY_SECONDS", 0);
                    bVar = StaticAdActivity.x;
                    dVar = (androidx.compose.runtime.d) al1Var;
                    dVar.O(-1212645219);
                    zE = dVar.e(bVar);
                    objF = dVar.F();
                    ck6Var = zk1.a;
                    if (zE) {
                        objF = new StaticAdActivity$b$a(bVar);
                        dVar.V(objF);
                    } else {
                        objF = new StaticAdActivity$b$a(bVar);
                        dVar.V(objF);
                    }
                    dVar.p(false);
                    Function1 function2 = (Function1) ((KFunction) objF);
                    dVar.O(-1212643532);
                    zE2 = dVar.e(bVar);
                    objF2 = dVar.F();
                    if (zE2) {
                        objF2 = new StaticAdActivity$b$b(bVar);
                        dVar.V(objF2);
                    } else {
                        objF2 = new StaticAdActivity$b$b(bVar);
                        dVar.V(objF2);
                    }
                    dVar.p(false);
                    Function0 function3 = (Function0) ((KFunction) objF2);
                    h44 h44Var2 = (h44) obj3;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v vVar2 = StaticAdActivity.E;
                    dVar.O(-1212638456);
                    objF3 = dVar.F();
                    if (objF3 == ck6Var) {
                        objF3 = new com.moloco.sdk.service_locator.i(10);
                        dVar.V(objF3);
                    }
                    dVar.p(false);
                    h1.m(staticAdActivity2, aVar2, intExtra2, function2, function3, h44Var2, vVar2, (Function0) objF3, dVar, 12582912);
                }
                return Unit.a;
            default:
                al1 al1Var2 = (al1) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    androidx.compose.runtime.d dVar4 = (androidx.compose.runtime.d) al1Var2;
                    if (dVar4.x()) {
                        dVar4.J();
                    } else {
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.p.f((VastActivity) obj4, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m) obj5, (Function2) obj3, VastActivity.G, al1Var2, 0);
                    }
                } else {
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.p.f((VastActivity) obj4, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m) obj5, (Function2) obj3, VastActivity.G, al1Var2, 0);
                }
                return Unit.a;
        }
    }
}
