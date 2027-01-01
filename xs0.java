package defpackage;

import java.io.Closeable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class xs0 implements Closeable {
    public bt0 a;
    public boolean b;
    public ba9 c;
    public byte[] e;
    public long d = -1;
    public int f = -1;
    public int g = -1;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.a == null) {
            j2b.h("not attached to a buffer");
            return;
        }
        this.a = null;
        this.c = null;
        this.d = -1L;
        this.e = null;
        this.f = -1;
        this.g = -1;
    }

    public final void h(long j) {
        bt0 bt0Var = this.a;
        if (bt0Var == null) {
            j2b.h("not attached to a buffer");
            return;
        }
        if (!this.b) {
            j2b.h("resizeBuffer() only permitted for read/write buffers");
            return;
        }
        long j2 = bt0Var.b;
        if (j <= j2) {
            if (j < 0) {
                gha.i(y02.i(j, "newSize < 0: "));
                return;
            }
            long j3 = j2 - j;
            while (j3 > 0) {
                ba9 ba9Var = bt0Var.a;
                ba9Var.getClass();
                ba9 ba9Var2 = ba9Var.g;
                ba9Var2.getClass();
                int i2 = ba9Var2.c;
                long j4 = i2 - ba9Var2.b;
                if (j4 > j3) {
                    ba9Var2.c = i2 - ((int) j3);
                    break;
                } else {
                    bt0Var.a = ba9Var2.a();
                    ja9.a(ba9Var2);
                    j3 -= j4;
                }
            }
            this.c = null;
            this.d = j;
            this.e = null;
            this.f = -1;
            this.g = -1;
        } else if (j > j2) {
            long j5 = j - j2;
            int i3 = 1;
            boolean z = true;
            for (long j6 = 0; j5 > j6; j6 = 0) {
                ba9 ba9VarG0 = bt0Var.g0(i3);
                int iMin = (int) Math.min(j5, 8192 - ba9VarG0.c);
                int i4 = ba9VarG0.c + iMin;
                ba9VarG0.c = i4;
                j5 -= (long) iMin;
                if (z) {
                    this.c = ba9VarG0;
                    this.d = j2;
                    this.e = ba9VarG0.a;
                    this.f = i4 - iMin;
                    this.g = i4;
                    z = false;
                }
                i3 = 1;
            }
        }
        bt0Var.b = j;
    }

    public final int i(long j) {
        bt0 bt0Var = this.a;
        if (bt0Var == null) {
            j2b.h("not attached to a buffer");
            return 0;
        }
        if (j >= -1) {
            long j2 = bt0Var.b;
            if (j <= j2) {
                if (j == -1 || j == j2) {
                    this.c = null;
                    this.d = j;
                    this.e = null;
                    this.f = -1;
                    this.g = -1;
                    return -1;
                }
                ba9 ba9Var = bt0Var.a;
                ba9 ba9Var2 = this.c;
                long j3 = 0;
                if (ba9Var2 != null) {
                    long j4 = this.d - ((long) (this.f - ba9Var2.b));
                    if (j4 > j) {
                        ba9Var2 = ba9Var;
                        ba9Var = ba9Var2;
                        j2 = j4;
                    } else {
                        j3 = j4;
                    }
                } else {
                    ba9Var2 = ba9Var;
                }
                if (j2 - j > j - j3) {
                    while (true) {
                        ba9Var2.getClass();
                        long j5 = ((long) (ba9Var2.c - ba9Var2.b)) + j3;
                        if (j < j5) {
                            break;
                        }
                        ba9Var2 = ba9Var2.f;
                        j3 = j5;
                    }
                } else {
                    while (j2 > j) {
                        ba9Var.getClass();
                        ba9Var = ba9Var.g;
                        ba9Var.getClass();
                        j2 -= (long) (ba9Var.c - ba9Var.b);
                    }
                    ba9Var2 = ba9Var;
                    j3 = j2;
                }
                if (this.b) {
                    ba9Var2.getClass();
                    if (ba9Var2.d) {
                        byte[] bArr = ba9Var2.a;
                        ba9 ba9Var3 = new ba9(Arrays.copyOf(bArr, bArr.length), ba9Var2.b, ba9Var2.c, false, true);
                        if (bt0Var.a == ba9Var2) {
                            bt0Var.a = ba9Var3;
                        }
                        ba9Var2.b(ba9Var3);
                        ba9 ba9Var4 = ba9Var3.g;
                        ba9Var4.getClass();
                        ba9Var4.a();
                        ba9Var2 = ba9Var3;
                    }
                }
                this.c = ba9Var2;
                this.d = j;
                ba9Var2.getClass();
                this.e = ba9Var2.a;
                int i2 = ba9Var2.b + ((int) (j - j3));
                this.f = i2;
                int i3 = ba9Var2.c;
                this.g = i3;
                return i3 - i2;
            }
        }
        StringBuilder sbR = ij6.r(j, "offset=", " > size=");
        sbR.append(bt0Var.b);
        throw new ArrayIndexOutOfBoundsException(sbR.toString());
    }
}
