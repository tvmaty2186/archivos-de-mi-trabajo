package com.tapjoy.internal;

import java.util.Observable;
import java.util.Observer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class w1 implements Observer {
    public final /* synthetic */ t1 a;

    public w1(t1 t1Var) {
        this.a = t1Var;
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        t1 t1Var;
        y1 y1Var;
        p.b.deleteObserver(this);
        Boolean bool = Boolean.TRUE;
        Boolean boolValueOf = Boolean.valueOf(bool.equals(obj));
        if (!(obj instanceof String)) {
            bool = boolValueOf;
        }
        if (bool.booleanValue() || (y1Var = (t1Var = this.a).f2475h) == null || y1Var.a == null) {
            return;
        }
        t1Var.f = new b2(t1Var);
        t1 t1Var2 = this.a;
        t1Var2.c.execute(t1Var2.f);
    }
}
