package com.newleaf.app.android.victor.manager;

import android.os.Looper;
import defpackage.abc;
import defpackage.b46;
import defpackage.bt1;
import defpackage.jc7;
import defpackage.js1;
import defpackage.ki1;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.px8;
import defpackage.uq1;
import defpackage.xh3;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d extends xh3 {
    public final /* synthetic */ bt1 a;

    public d(bt1 bt1Var) {
        this.a = bt1Var;
    }

    @Override // defpackage.vv5
    public final void removeObserver(jc7 jc7Var) {
        Object objC;
        jc7Var.getClass();
        try {
            px8 px8Var = Result.Companion;
            boolean zB = Intrinsics.b(Looper.myLooper(), Looper.getMainLooper());
            bt1 bt1Var = this.a;
            if (zB) {
                super.removeObserver(jc7Var);
                bt1.a(bt1Var);
                objC = Unit.a;
            } else {
                uq1 uq1VarC = abc.c();
                pa2 pa2Var = ow2.a;
                objC = ki1.C(uq1VarC, b46.a, null, new CountDownCore$CountDownTask$LifecycleLiveData$removeObserver$1$2(this, jc7Var, bt1Var, null), 2);
            }
            Result.m806constructorimpl(objC);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }
}
