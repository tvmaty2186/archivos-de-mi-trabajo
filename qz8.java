package defpackage;

import androidx.sqlite.driver.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class qz8 extends c09 {
    public final /* synthetic */ rz8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qz8(rz8 rz8Var, int i2) {
        super(i2);
        this.b = rz8Var;
    }

    @Override // defpackage.c09
    public final void e(l34 l34Var) {
        this.b.c(new a(l34Var));
    }

    @Override // defpackage.c09
    public final void f(l34 l34Var, int i2, int i3) {
        i(l34Var, i2, i3);
    }

    @Override // defpackage.c09
    public final void g(l34 l34Var) throws Throwable {
        a aVar = new a(l34Var);
        rz8 rz8Var = this.b;
        rz8Var.e(aVar);
        rz8Var.f4084h = l34Var;
    }

    @Override // defpackage.c09
    public final void i(l34 l34Var, int i2, int i3) {
        this.b.d(new a(l34Var), i2, i3);
    }
}
