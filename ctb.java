package defpackage;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ctb {
    public final ktb a;
    public wy4[] b;

    public ctb() {
        this(new ktb());
    }

    public final void a() {
        wy4[] wy4VarArr = this.b;
        if (wy4VarArr != null) {
            wy4 wy4VarF = wy4VarArr[0];
            wy4 wy4VarF2 = wy4VarArr[1];
            ktb ktbVar = this.a;
            if (wy4VarF2 == null) {
                wy4VarF2 = ktbVar.a.f(2);
            }
            if (wy4VarF == null) {
                wy4VarF = ktbVar.a.f(1);
            }
            g(wy4.a(wy4VarF, wy4VarF2));
            wy4 wy4Var = this.b[ki1.w(16)];
            if (wy4Var != null) {
                f(wy4Var);
            }
            wy4 wy4Var2 = this.b[ki1.w(32)];
            if (wy4Var2 != null) {
                d(wy4Var2);
            }
            wy4 wy4Var3 = this.b[ki1.w(64)];
            if (wy4Var3 != null) {
                h(wy4Var3);
            }
        }
    }

    @NonNull
    public abstract ktb b();

    public void c(int i2, @NonNull wy4 wy4Var) {
        if (this.b == null) {
            this.b = new wy4[9];
        }
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                this.b[ki1.w(i3)] = wy4Var;
            }
        }
    }

    public abstract void e(@NonNull wy4 wy4Var);

    public abstract void g(@NonNull wy4 wy4Var);

    public ctb(@NonNull ktb ktbVar) {
        this.a = ktbVar;
    }

    public void d(@NonNull wy4 wy4Var) {
    }

    public void f(@NonNull wy4 wy4Var) {
    }

    public void h(@NonNull wy4 wy4Var) {
    }
}
