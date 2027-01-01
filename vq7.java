package defpackage;

import androidx.compose.ui.layout.d;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class vq7 {
    public int a;
    public int b;
    public long c = w34.a(0, 0);
    public long d = d.b;

    public final long d() {
        int i2 = this.a;
        long j = this.c;
        return r34.d((i2 - ((int) (j >> 32))) / 2, (this.b - ((int) (j & 4294967295L))) / 2);
    }

    public int g() {
        return (int) (this.c >> 32);
    }

    public abstract void j(long j, float f, Function1 function1);

    public final void l() {
        this.a = jg8.d((int) (this.c >> 32), po1.g(this.d), po1.e(this.d));
        this.b = jg8.d((int) (this.c & 4294967295L), po1.f(this.d), po1.d(this.d));
    }

    public final void q(long j) {
        if (this.d == j) {
            return;
        }
        this.d = j;
        l();
    }
}
