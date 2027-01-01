package com.crazymaple.apm.runtime.capability;

import defpackage.db;
import defpackage.hn1;
import defpackage.i30;
import defpackage.in1;
import defpackage.iq;
import defpackage.js1;
import defpackage.kr;
import defpackage.o46;
import defpackage.ot1;
import defpackage.px8;
import defpackage.q46;
import defpackage.u81;
import defpackage.v46;
import defpackage.vq;
import defpackage.wr;
import defpackage.y02;
import defpackage.yg6;
import defpackage.zp;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements zp {
    public final ot1 a;
    public final in1 b;
    public vq c;
    public final db d = new db(this, 22);
    public final Function1 e;

    public a(ot1 ot1Var, in1 in1Var) {
        this.a = ot1Var;
        this.b = in1Var;
        this.e = new AnrCapability$memoryChanged$1(ot1Var);
    }

    @Override // defpackage.zp
    public final boolean a(iq iqVar) {
        iqVar.getClass();
        return iqVar.c;
    }

    @Override // defpackage.zp
    public final void b(vq vqVar) {
        Object objH;
        Unit unit;
        this.c = vqVar;
        if (!vqVar.c.e.b()) {
            yg6 yg6Var = vqVar.f4404h;
            Function1 function1 = this.e;
            function1.getClass();
            yg6Var.f4630i.addIfAbsent(function1);
            wr wrVar = wr.a;
            wr.c.addIfAbsent(this.d);
        }
        vqVar.f4405i.getClass();
        q46 q46VarA = v46.a();
        boolean z = vqVar.l.g.a;
        q46VarA.getClass();
        q46VarA.i(new hn1(q46VarA, z, 2));
        vqVar.f4405i.getClass();
        q46 q46VarA2 = v46.a();
        q46VarA2.getClass();
        q46VarA2.i(new o46(q46VarA2, 1));
        Unit unit2 = null;
        try {
            px8 px8Var = Result.Companion;
            in1 in1Var = this.b;
            if (in1Var != null) {
                in1Var.e();
                unit = Unit.a;
            } else {
                unit = null;
            }
            objH = Result.m806constructorimpl(unit);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m809exceptionOrNullimpl(objH) != null) {
            try {
                in1 in1Var2 = this.b;
                if (in1Var2 != null) {
                    in1Var2.d();
                    unit2 = Unit.a;
                }
                Result.m806constructorimpl(unit2);
            } catch (Throwable th2) {
                px8 px8Var3 = Result.Companion;
                js1.u(th2);
            }
        }
        kr.b().execute(new i30(this.a, false, 3));
    }

    @Override // defpackage.zp
    public final void c() {
        kr.b().execute(new u81(this.a, 12));
    }

    @Override // defpackage.zp
    public final void close() {
        this.a.c(false);
        vq vqVar = this.c;
        if (vqVar == null) {
            Intrinsics.h("context");
            throw null;
        }
        if (!vqVar.c.e.b()) {
            vq vqVar2 = this.c;
            if (vqVar2 == null) {
                Intrinsics.h("context");
                throw null;
            }
            yg6 yg6Var = vqVar2.f4404h;
            Function1 function1 = this.e;
            function1.getClass();
            yg6Var.f4630i.remove(function1);
            wr wrVar = wr.a;
            wr.c.remove(this.d);
        }
        try {
            in1 in1Var = this.b;
            if (in1Var != null) {
                in1Var.d();
            }
            vq vqVar3 = this.c;
            if (vqVar3 == null) {
                Intrinsics.h("context");
                throw null;
            }
            vqVar3.f4405i.getClass();
            v46.a().close();
        } catch (Throwable th) {
            vq vqVar4 = this.c;
            if (vqVar4 == null) {
                Intrinsics.h("context");
                throw null;
            }
            vqVar4.f4405i.getClass();
            v46.a().close();
            throw th;
        }
    }

    @Override // defpackage.zp
    public final void d(boolean z) {
        vq vqVar = this.c;
        if (vqVar == null) {
            Intrinsics.h("context");
            throw null;
        }
        vqVar.f4405i.getClass();
        q46 q46VarA = v46.a();
        q46VarA.getClass();
        q46VarA.i(new hn1(q46VarA, z, 2));
        this.a.d();
    }
}
