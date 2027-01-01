package com.bumptech.glide.load.engine;

import defpackage.b12;
import defpackage.h12;
import defpackage.i12;
import defpackage.ll5;
import defpackage.m93;
import defpackage.mq9;
import defpackage.pl6;
import defpackage.pv2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements h12 {
    public final /* synthetic */ pl6 a;
    public final /* synthetic */ mq9 b;

    public e(mq9 mq9Var, pl6 pl6Var) {
        this.b = mq9Var;
        this.a = pl6Var;
    }

    @Override // defpackage.h12
    public final void e(Object obj) {
        mq9 mq9Var = this.b;
        pl6 pl6Var = this.a;
        pl6 pl6Var2 = mq9Var.f;
        if (pl6Var2 == null || pl6Var2 != pl6Var) {
            return;
        }
        mq9 mq9Var2 = this.b;
        pl6 pl6Var3 = this.a;
        pv2 pv2Var = mq9Var2.a.p;
        if (obj == null || !pv2Var.a(pl6Var3.c.d())) {
            b bVar = mq9Var2.b;
            ll5 ll5Var = pl6Var3.a;
            i12 i12Var = pl6Var3.c;
            bVar.d(ll5Var, obj, i12Var, i12Var.d(), mq9Var2.g);
            return;
        }
        mq9Var2.e = obj;
        b bVar2 = mq9Var2.b;
        bVar2.s = DecodeJob$RunReason.SWITCH_TO_SOURCE_SERVICE;
        m93 m93Var = bVar2.p;
        (m93Var.m ? m93Var.f3626i : m93Var.f3625h).execute(bVar2);
    }

    @Override // defpackage.h12
    public final void f(Exception exc) {
        mq9 mq9Var = this.b;
        pl6 pl6Var = this.a;
        pl6 pl6Var2 = mq9Var.f;
        if (pl6Var2 == null || pl6Var2 != pl6Var) {
            return;
        }
        mq9 mq9Var2 = this.b;
        pl6 pl6Var3 = this.a;
        b bVar = mq9Var2.b;
        b12 b12Var = mq9Var2.g;
        i12 i12Var = pl6Var3.c;
        bVar.e(b12Var, exc, i12Var, i12Var.d());
    }
}
