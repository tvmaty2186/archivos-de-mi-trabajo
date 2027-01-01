package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class oy0 implements Cloneable {
    public ArrayList a = new ArrayList();
    public long b = 0;
    public long[] c;
    public int d;
    public final lu0 e;

    public oy0(lu0 lu0Var) {
        this.e = lu0Var;
    }

    public final synchronized void a(Object obj) {
        try {
            if (obj == null) {
                throw new IllegalArgumentException("callback cannot be null");
            }
            int iLastIndexOf = this.a.lastIndexOf(obj);
            if (iLastIndexOf < 0 || b(iLastIndexOf)) {
                this.a.add(obj);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean b(int i2) {
        int i3;
        if (i2 < 64) {
            return (this.b & (1 << i2)) != 0;
        }
        long[] jArr = this.c;
        if (jArr != null && (i3 = (i2 / 64) - 1) < jArr.length) {
            return ((1 << (i2 % 64)) & jArr[i3]) != 0;
        }
        return false;
    }

    public synchronized void c(int i2, Object obj, Object obj2) {
        try {
            try {
                this.d++;
                int size = this.a.size();
                long[] jArr = this.c;
                int length = jArr == null ? -1 : jArr.length - 1;
                e(i2, obj, obj2, length);
                d(obj, i2, obj2, (length + 2) * 64, size, 0L);
                int i3 = this.d - 1;
                this.d = i3;
                if (i3 == 0) {
                    long[] jArr2 = this.c;
                    if (jArr2 != null) {
                        for (int length2 = jArr2.length - 1; length2 >= 0; length2--) {
                            long j = this.c[length2];
                            if (j != 0) {
                                g((length2 + 1) * 64, j);
                                this.c[length2] = 0;
                            }
                        }
                    }
                    long j2 = this.b;
                    if (j2 != 0) {
                        g(0, j2);
                        this.b = 0L;
                    }
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final Object clone() {
        oy0 oy0Var;
        CloneNotSupportedException e;
        synchronized (this) {
            try {
                oy0Var = (oy0) super.clone();
                try {
                    oy0Var.b = 0L;
                    oy0Var.c = null;
                    oy0Var.d = 0;
                    oy0Var.a = new ArrayList();
                    int size = this.a.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        if (!b(i2)) {
                            oy0Var.a.add(this.a.get(i2));
                        }
                    }
                } catch (CloneNotSupportedException e2) {
                    e = e2;
                    e.printStackTrace();
                }
            } catch (CloneNotSupportedException e3) {
                oy0Var = null;
                e = e3;
            }
        }
        return oy0Var;
    }

    public final void d(Object obj, int i2, Object obj2, int i3, int i4, long j) {
        long j2 = 1;
        while (i3 < i4) {
            if ((j & j2) == 0) {
                this.e.h0(this.a.get(i3), i2, obj, obj2);
            }
            j2 <<= 1;
            i3++;
        }
    }

    public final void e(int i2, Object obj, Object obj2, int i3) {
        if (i3 < 0) {
            d(obj, i2, obj2, 0, Math.min(64, this.a.size()), this.b);
            return;
        }
        long j = this.c[i3];
        int i4 = (i3 + 1) * 64;
        int iMin = Math.min(this.a.size(), i4 + 64);
        e(i2, obj, obj2, i3 - 1);
        d(obj, i2, obj2, i4, iMin, j);
    }

    public final synchronized void f(Object obj) {
        try {
            int i2 = this.d;
            ArrayList arrayList = this.a;
            if (i2 == 0) {
                arrayList.remove(obj);
            } else {
                int iLastIndexOf = arrayList.lastIndexOf(obj);
                if (iLastIndexOf >= 0) {
                    h(iLastIndexOf);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void g(int i2, long j) {
        long j2 = Long.MIN_VALUE;
        for (int i3 = i2 + 63; i3 >= i2; i3--) {
            if ((j & j2) != 0) {
                this.a.remove(i3);
            }
            j2 >>>= 1;
        }
    }

    public final void h(int i2) {
        if (i2 < 64) {
            this.b = (1 << i2) | this.b;
            return;
        }
        int i3 = (i2 / 64) - 1;
        long[] jArr = this.c;
        if (jArr == null) {
            this.c = new long[this.a.size() / 64];
        } else if (jArr.length <= i3) {
            long[] jArr2 = new long[this.a.size() / 64];
            long[] jArr3 = this.c;
            System.arraycopy(jArr3, 0, jArr2, 0, jArr3.length);
            this.c = jArr2;
        }
        long[] jArr4 = this.c;
        jArr4[i3] = (1 << (i2 % 64)) | jArr4[i3];
    }
}
