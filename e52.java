package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class e52 {
    public final /* synthetic */ int a;
    public final boolean b;
    public final int c;
    public int d;
    public int e;
    public int f;
    public Object[] g;

    public e52(int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = true;
                this.c = 65536;
                this.f = 0;
                this.g = new oj[100];
                break;
            default:
                this.b = true;
                this.c = 65536;
                this.f = 0;
                this.g = new nj[100];
                break;
        }
    }

    public final synchronized void a(int i2) {
        int i3 = this.a;
        synchronized (this) {
            switch (i3) {
                case 0:
                    boolean z = i2 < this.d;
                    this.d = i2;
                    if (z) {
                        b();
                        break;
                    }
                    return;
                default:
                    boolean z2 = i2 < this.d;
                    this.d = i2;
                    if (z2) {
                        b();
                        break;
                    }
                    return;
            }
        }
    }

    public final synchronized void b() {
        int i2 = this.a;
        synchronized (this) {
            switch (i2) {
                case 0:
                    int iMax = Math.max(0, jya.f(this.d, this.c) - this.e);
                    int i3 = this.f;
                    if (iMax >= i3) {
                        return;
                    }
                    Arrays.fill((nj[]) this.g, iMax, i3, (Object) null);
                    this.f = iMax;
                    return;
                default:
                    int iMax2 = Math.max(0, iya.f(this.d, this.c) - this.e);
                    int i4 = this.f;
                    if (iMax2 >= i4) {
                        return;
                    }
                    Arrays.fill((oj[]) this.g, iMax2, i4, (Object) null);
                    this.f = iMax2;
                    return;
            }
        }
    }
}
