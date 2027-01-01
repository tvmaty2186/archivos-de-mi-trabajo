package defpackage;

import android.net.Uri;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ll7 implements nw5 {
    public final long a = ew5.c.getAndIncrement();
    public final e22 b;
    public final int c;
    public final fw9 d;
    public final kl7 e;
    public volatile Object f;

    public ll7(b22 b22Var, e22 e22Var, int i2, kl7 kl7Var) {
        this.d = new fw9(b22Var);
        this.b = e22Var;
        this.c = i2;
        this.e = kl7Var;
    }

    @Override // defpackage.nw5
    public final void load() {
        this.d.b = 0L;
        d22 d22Var = new d22(this.d, this.b);
        try {
            d22Var.a.j(d22Var.b);
            d22Var.d = true;
            Uri uri = this.d.a.getUri();
            uri.getClass();
            this.f = this.e.e(uri, d22Var);
        } finally {
            int i2 = jya.a;
            try {
                d22Var.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // defpackage.nw5
    public final void cancelLoad() {
    }
}
