package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ix0 extends ky3 {
    public final /* synthetic */ kx0 a;
    public final /* synthetic */ jx0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ix0(kx0 kx0Var, jx0 jx0Var, im9 im9Var) {
        super(im9Var);
        this.a = kx0Var;
        this.b = jx0Var;
    }

    @Override // defpackage.ky3, defpackage.im9, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        kx0 kx0Var = this.a;
        jx0 jx0Var = this.b;
        synchronized (kx0Var) {
            if (jx0Var.d) {
                return;
            }
            jx0Var.d = true;
            super.close();
            this.b.a.commit();
        }
    }
}
