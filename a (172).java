package androidx.work.impl.constraints.controllers;

import defpackage.evb;
import defpackage.ho1;
import defpackage.oo1;
import defpackage.wn1;
import kotlinx.coroutines.flow.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements wn1 {
    public final ho1 a;

    public a(ho1 ho1Var) {
        ho1Var.getClass();
        this.a = ho1Var;
    }

    @Override // defpackage.wn1
    public final boolean a(evb evbVar) {
        return b(evbVar) && e(this.a.a());
    }

    @Override // defpackage.wn1
    public final b c(oo1 oo1Var) {
        oo1Var.getClass();
        return new b(new BaseConstraintController$track$1(this, null));
    }

    public abstract int d();

    public abstract boolean e(Object obj);
}
