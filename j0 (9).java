package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import androidx.compose.ui.graphics.painter.a;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.al1;
import defpackage.bm6;
import defpackage.d94;
import defpackage.hw6;
import defpackage.j7b;
import defpackage.js1;
import defpackage.kr6;
import defpackage.ks7;
import defpackage.kz8;
import defpackage.la6;
import defpackage.lr6;
import defpackage.mz8;
import defpackage.v10;
import defpackage.w34;
import defpackage.xe2;
import defpackage.xk1;
import defpackage.yz0;
import defpackage.zk1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class j0 implements Function2 {
    public final /* synthetic */ float a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ String f;
    public final /* synthetic */ long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f1771h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f1772i;
    public final /* synthetic */ a j;

    public j0(float f, String str, Function0 function0, boolean z, boolean z2, String str2, long j, long j2, long j3, a aVar) {
        this.a = f;
        this.b = str;
        this.c = function0;
        this.d = z;
        this.e = z2;
        this.f = str2;
        this.g = j;
        this.f1771h = j2;
        this.f1772i = j3;
        this.j = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x005b  */
    /* JADX WARN: Code duplicated, block: B:13:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:14:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:17:0x010f  */
    /* JADX WARN: Code duplicated, block: B:19:0x011a  */
    /* JADX WARN: Code duplicated, block: B:21:0x0128  */
    /* JADX WARN: Code duplicated, block: B:23:0x0136  */
    /* JADX WARN: Code duplicated, block: B:8:0x0027  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        androidx.compose.runtime.d dVar;
        Object objF;
        Function0 function0;
        androidx.compose.runtime.internal.a aVarS;
        androidx.compose.runtime.internal.a aVarS2;
        boolean z;
        boolean z2;
        al1 al1Var = (al1) obj;
        if ((((Number) obj2).intValue() & 3) == 2) {
            androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var;
            if (dVar2.x()) {
                dVar2.J();
            } else {
                androidx.compose.foundation.layout.f fVar = androidx.compose.foundation.layout.m.a;
                Function1 function1 = androidx.compose.ui.platform.i.a;
                bm6 bm6VarW = new androidx.compose.foundation.layout.n(0.0f, this.a, 0.0f, Float.NaN, function1, 5).w(new androidx.compose.foundation.layout.i(10.0f, 6.0f, 10.0f, 6.0f, function1));
                ks7 ks7VarA = kz8.a(al1Var, 6, 6);
                dVar = (androidx.compose.runtime.d) al1Var;
                dVar.O(1151230561);
                objF = dVar.F();
                if (objF == zk1.a) {
                    objF = new lr6();
                    dVar.V(objF);
                }
                dVar.p(false);
                mz8 mz8Var = new mz8(0);
                String str = this.b;
                bm6 bm6VarE = androidx.compose.foundation.a.e(bm6VarW, (kr6) objF, ks7VarA, false, str, mz8Var, this.c, 4);
                dVar.O(693286680);
                la6 la6VarA = androidx.compose.foundation.layout.l.a(androidx.compose.foundation.layout.a.c, dVar);
                dVar.O(-1323940314);
                xe2 xe2Var = (xe2) dVar.j(androidx.compose.ui.platform.h.e);
                LayoutDirection layoutDirection = (LayoutDirection) dVar.j(androidx.compose.ui.platform.h.k);
                j7b j7bVar = (j7b) dVar.j(androidx.compose.ui.platform.h.o);
                xk1.Y8.getClass();
                function0 = androidx.compose.ui.node.a.b;
                androidx.compose.runtime.internal.a aVarA = androidx.compose.ui.layout.c.a(bm6VarE);
                dVar.Q();
                if (dVar.O) {
                    dVar.k(function0);
                } else {
                    dVar.Y();
                }
                dVar.x = false;
                d94.O(dVar, la6VarA, androidx.compose.ui.node.a.e);
                d94.O(dVar, xe2Var, androidx.compose.ui.node.a.d);
                d94.O(dVar, layoutDirection, androidx.compose.ui.node.a.f);
                v10.q(0, aVarA, js1.e(dVar, j7bVar, androidx.compose.ui.node.a.g, dVar), dVar, 2058660585);
                dVar.O(-678309503);
                String str2 = this.f;
                long j = this.g;
                aVarS = hw6.S(dVar, -618324232, new i0(str2, j, this.f1771h));
                aVarS2 = hw6.S(dVar, 367056260, new h0(this.f1772i, this.j, str, j));
                z = this.d;
                z2 = this.e;
                if (z) {
                    dVar.O(774006835);
                    aVarS.invoke(dVar, 6);
                    if (z2) {
                        w34.c(dVar, androidx.compose.foundation.layout.m.e());
                        aVarS2.invoke(dVar, 6);
                    }
                    dVar.p(false);
                } else {
                    dVar.O(774193331);
                    dVar.O(717711159);
                    if (z2) {
                        aVarS2.invoke(dVar, 6);
                        w34.c(dVar, androidx.compose.foundation.layout.m.e());
                    }
                    dVar.p(false);
                    aVarS.invoke(dVar, 6);
                    dVar.p(false);
                }
                yz0.m(dVar, false, false, true, false);
                dVar.p(false);
            }
        } else {
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.m.a;
            Function1 function2 = androidx.compose.ui.platform.i.a;
            bm6 bm6VarW2 = new androidx.compose.foundation.layout.n(0.0f, this.a, 0.0f, Float.NaN, function2, 5).w(new androidx.compose.foundation.layout.i(10.0f, 6.0f, 10.0f, 6.0f, function2));
            ks7 ks7VarA2 = kz8.a(al1Var, 6, 6);
            dVar = (androidx.compose.runtime.d) al1Var;
            dVar.O(1151230561);
            objF = dVar.F();
            if (objF == zk1.a) {
                objF = new lr6();
                dVar.V(objF);
            }
            dVar.p(false);
            mz8 mz8Var2 = new mz8(0);
            String str3 = this.b;
            bm6 bm6VarE2 = androidx.compose.foundation.a.e(bm6VarW2, (kr6) objF, ks7VarA2, false, str3, mz8Var2, this.c, 4);
            dVar.O(693286680);
            la6 la6VarA2 = androidx.compose.foundation.layout.l.a(androidx.compose.foundation.layout.a.c, dVar);
            dVar.O(-1323940314);
            xe2 xe2Var2 = (xe2) dVar.j(androidx.compose.ui.platform.h.e);
            LayoutDirection layoutDirection2 = (LayoutDirection) dVar.j(androidx.compose.ui.platform.h.k);
            j7b j7bVar2 = (j7b) dVar.j(androidx.compose.ui.platform.h.o);
            xk1.Y8.getClass();
            function0 = androidx.compose.ui.node.a.b;
            androidx.compose.runtime.internal.a aVarA2 = androidx.compose.ui.layout.c.a(bm6VarE2);
            dVar.Q();
            if (dVar.O) {
                dVar.k(function0);
            } else {
                dVar.Y();
            }
            dVar.x = false;
            d94.O(dVar, la6VarA2, androidx.compose.ui.node.a.e);
            d94.O(dVar, xe2Var2, androidx.compose.ui.node.a.d);
            d94.O(dVar, layoutDirection2, androidx.compose.ui.node.a.f);
            v10.q(0, aVarA2, js1.e(dVar, j7bVar2, androidx.compose.ui.node.a.g, dVar), dVar, 2058660585);
            dVar.O(-678309503);
            String str4 = this.f;
            long j2 = this.g;
            aVarS = hw6.S(dVar, -618324232, new i0(str4, j2, this.f1771h));
            aVarS2 = hw6.S(dVar, 367056260, new h0(this.f1772i, this.j, str3, j2));
            z = this.d;
            z2 = this.e;
            if (z) {
                dVar.O(774006835);
                aVarS.invoke(dVar, 6);
                if (z2) {
                    w34.c(dVar, androidx.compose.foundation.layout.m.e());
                    aVarS2.invoke(dVar, 6);
                }
                dVar.p(false);
            } else {
                dVar.O(774193331);
                dVar.O(717711159);
                if (z2) {
                    aVarS2.invoke(dVar, 6);
                    w34.c(dVar, androidx.compose.foundation.layout.m.e());
                }
                dVar.p(false);
                aVarS.invoke(dVar, 6);
                dVar.p(false);
            }
            yz0.m(dVar, false, false, true, false);
            dVar.p(false);
        }
        return Unit.a;
    }
}
