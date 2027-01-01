package defpackage;

import java.io.InputStream;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ix5 implements a88 {
    public final Executor a;
    public final ah6 b;

    public ix5(Executor executor, ah6 ah6Var) {
        this.a = executor;
        this.b = ah6Var;
    }

    @Override // defpackage.a88
    public final void b(jd0 jd0Var, og0 og0Var) {
        d88 d88Var = og0Var.c;
        ut4 ut4Var = og0Var.a;
        og0Var.j("local", "fetch");
        hx5 hx5Var = new hx5(this, jd0Var, d88Var, og0Var, e(), ut4Var, d88Var, og0Var);
        og0Var.a(new a42(hx5Var, 3));
        this.a.execute(hx5Var);
    }

    public final o83 c(int i2, InputStream inputStream) {
        u62 u62VarY;
        ah6 ah6Var = this.b;
        try {
            if (i2 <= 0) {
                ah6Var.getClass();
                inputStream.getClass();
                vg6 vg6Var = (vg6) ah6Var.b;
                bh6 bh6Var = new bh6(vg6Var, vg6Var.j[0]);
                try {
                    ((m10) ah6Var.c).n(inputStream, bh6Var);
                    zg6 zg6VarH = bh6Var.h();
                    bh6Var.close();
                    u62VarY = u62.Y(zg6VarH);
                } catch (Throwable th) {
                    bh6Var.close();
                    throw th;
                }
            } else {
                ah6Var.getClass();
                inputStream.getClass();
                bh6 bh6Var2 = new bh6((vg6) ah6Var.b, i2);
                try {
                    ((m10) ah6Var.c).n(inputStream, bh6Var2);
                    zg6 zg6VarH2 = bh6Var2.h();
                    bh6Var2.close();
                    u62VarY = u62.Y(zg6VarH2);
                } catch (Throwable th2) {
                    bh6Var2.close();
                    throw th2;
                }
            }
            u62 u62Var = u62VarY;
            o83 o83Var = new o83(u62Var);
            eb1.b(inputStream);
            u62Var.close();
            return o83Var;
        } catch (Throwable th3) {
            eb1.b(inputStream);
            u62.p(null);
            throw th3;
        }
    }

    public abstract o83 d(ut4 ut4Var);

    public abstract String e();
}
