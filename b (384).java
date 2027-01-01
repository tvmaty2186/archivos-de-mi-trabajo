package com.crazymaple.apm.runtime.capability;

import defpackage.i30;
import defpackage.iq;
import defpackage.kr;
import defpackage.ot1;
import defpackage.qd0;
import defpackage.u81;
import defpackage.vq;
import defpackage.wr;
import defpackage.yg6;
import defpackage.zp;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements zp {
    public final ot1 a;
    public vq b;
    public final qd0 c = new qd0(this, 28);
    public final Function1 d;

    public b(ot1 ot1Var) {
        this.a = ot1Var;
        this.d = new CrashCapability$memoryChanged$1(ot1Var);
    }

    @Override // defpackage.zp
    public final boolean a(iq iqVar) {
        iqVar.getClass();
        return iqVar.b();
    }

    @Override // defpackage.zp
    public final void b(vq vqVar) {
        this.b = vqVar;
        kr.b().execute(new i30(this.a, true, 3));
        yg6 yg6Var = vqVar.f4404h;
        Function1 function1 = this.d;
        function1.getClass();
        yg6Var.f4630i.addIfAbsent(function1);
        wr wrVar = wr.a;
        wr.c.addIfAbsent(this.c);
    }

    @Override // defpackage.zp
    public final void c() {
        kr.b().execute(new u81(this.a, 12));
    }

    @Override // defpackage.zp
    public final void close() {
        vq vqVar = this.b;
        if (vqVar == null) {
            Intrinsics.h("context");
            throw null;
        }
        yg6 yg6Var = vqVar.f4404h;
        Function1 function1 = this.d;
        function1.getClass();
        yg6Var.f4630i.remove(function1);
        wr wrVar = wr.a;
        wr.c.remove(this.c);
        this.a.c(true);
    }

    @Override // defpackage.zp
    public final void d(boolean z) {
        this.a.d();
    }
}
