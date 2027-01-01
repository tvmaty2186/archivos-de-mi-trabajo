package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class fp3 {
    public final /* synthetic */ int a;
    public long b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean[] f2782h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2783i;

    public fp3(int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.f2782h = new boolean[15];
                break;
            default:
                this.f2782h = new boolean[15];
                break;
        }
    }

    public final boolean a() {
        switch (this.a) {
            case 0:
                return this.e > 15 && this.f2783i == 0;
            default:
                return this.e > 15 && this.f2783i == 0;
        }
    }

    public final void b(long j) {
        int i2 = this.a;
        boolean[] zArr = this.f2782h;
        switch (i2) {
            case 0:
                long j2 = this.e;
                if (j2 == 0) {
                    this.b = j;
                } else if (j2 == 1) {
                    long j3 = j - this.b;
                    this.c = j3;
                    this.g = j3;
                    this.f = 1L;
                } else {
                    long j4 = j - this.d;
                    int i3 = (int) (j2 % 15);
                    if (Math.abs(j4 - this.c) <= 1000000) {
                        this.f++;
                        this.g += j4;
                        if (zArr[i3]) {
                            zArr[i3] = false;
                            this.f2783i--;
                        }
                    } else if (!zArr[i3]) {
                        zArr[i3] = true;
                        this.f2783i++;
                    }
                }
                this.e++;
                this.d = j;
                break;
            default:
                long j5 = this.e;
                if (j5 == 0) {
                    this.b = j;
                } else if (j5 == 1) {
                    long j6 = j - this.b;
                    this.c = j6;
                    this.g = j6;
                    this.f = 1L;
                } else {
                    long j7 = j - this.d;
                    int i4 = (int) (j5 % 15);
                    if (Math.abs(j7 - this.c) <= 1000000) {
                        this.f++;
                        this.g += j7;
                        if (zArr[i4]) {
                            zArr[i4] = false;
                            this.f2783i--;
                        }
                    } else if (!zArr[i4]) {
                        zArr[i4] = true;
                        this.f2783i++;
                    }
                }
                this.e++;
                this.d = j;
                break;
        }
    }

    public final void c() {
        int i2 = this.a;
        boolean[] zArr = this.f2782h;
        switch (i2) {
            case 0:
                this.e = 0L;
                this.f = 0L;
                this.g = 0L;
                this.f2783i = 0;
                Arrays.fill(zArr, false);
                break;
            default:
                this.e = 0L;
                this.f = 0L;
                this.g = 0L;
                this.f2783i = 0;
                Arrays.fill(zArr, false);
                break;
        }
    }
}
