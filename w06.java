package defpackage;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class w06 implements Cloneable {
    public /* synthetic */ boolean a;
    public /* synthetic */ long[] b;
    public /* synthetic */ Object[] c;
    public /* synthetic */ int d;

    public w06(int i2) {
        if (i2 == 0) {
            this.b = abc.d;
            this.c = abc.e;
            return;
        }
        int i3 = i2 * 8;
        for (int i4 = 4; i4 < 32; i4++) {
            int i5 = (1 << i4) - 12;
            if (i3 <= i5) {
                i3 = i5;
                break;
            }
        }
        int i6 = i3 / 8;
        this.b = new long[i6];
        this.c = new Object[i6];
    }

    public final void a() {
        int i2 = this.d;
        Object[] objArr = this.c;
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = null;
        }
        this.d = 0;
        this.a = false;
    }

    public final Object b(long j) {
        Object obj;
        int iK = abc.k(this.b, this.d, j);
        if (iK < 0 || (obj = this.c[iK]) == jx6.b) {
            return null;
        }
        return obj;
    }

    public final int c(long j) {
        if (this.a) {
            int i2 = this.d;
            long[] jArr = this.b;
            Object[] objArr = this.c;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != jx6.b) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.a = false;
            this.d = i3;
        }
        return abc.k(this.b, this.d, j);
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        w06 w06Var = (w06) objClone;
        w06Var.b = (long[]) this.b.clone();
        w06Var.c = (Object[]) this.c.clone();
        return w06Var;
    }

    public final long d(int i2) {
        int i3;
        if (i2 < 0 || i2 >= (i3 = this.d)) {
            zg0.p(dv9.h("Expected index to be within 0..size()-1, but was ", i2));
            return 0L;
        }
        if (this.a) {
            long[] jArr = this.b;
            Object[] objArr = this.c;
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                Object obj = objArr[i5];
                if (obj != jx6.b) {
                    if (i5 != i4) {
                        jArr[i4] = jArr[i5];
                        objArr[i4] = obj;
                        objArr[i5] = null;
                    }
                    i4++;
                }
            }
            this.a = false;
            this.d = i4;
        }
        return this.b[i2];
    }

    public final void e(long j, Object obj) {
        Object obj2 = jx6.b;
        int iK = abc.k(this.b, this.d, j);
        if (iK >= 0) {
            this.c[iK] = obj;
            return;
        }
        int i2 = ~iK;
        int i3 = this.d;
        if (i2 < i3) {
            Object[] objArr = this.c;
            if (objArr[i2] == obj2) {
                this.b[i2] = j;
                objArr[i2] = obj;
                return;
            }
        }
        if (this.a) {
            long[] jArr = this.b;
            if (i3 >= jArr.length) {
                Object[] objArr2 = this.c;
                int i4 = 0;
                for (int i5 = 0; i5 < i3; i5++) {
                    Object obj3 = objArr2[i5];
                    if (obj3 != obj2) {
                        if (i5 != i4) {
                            jArr[i4] = jArr[i5];
                            objArr2[i4] = obj3;
                            objArr2[i5] = null;
                        }
                        i4++;
                    }
                }
                this.a = false;
                this.d = i4;
                i2 = ~abc.k(this.b, i4, j);
            }
        }
        int i6 = this.d;
        if (i6 >= this.b.length) {
            int i7 = (i6 + 1) * 8;
            for (int i8 = 4; i8 < 32; i8++) {
                int i9 = (1 << i8) - 12;
                if (i7 <= i9) {
                    i7 = i9;
                    break;
                }
            }
            int i10 = i7 / 8;
            this.b = Arrays.copyOf(this.b, i10);
            this.c = Arrays.copyOf(this.c, i10);
        }
        int i11 = this.d - i2;
        if (i11 != 0) {
            long[] jArr2 = this.b;
            int i12 = i2 + 1;
            jArr2.getClass();
            System.arraycopy(jArr2, i2, jArr2, i12, i11);
            Object[] objArr3 = this.c;
            lz.g(objArr3, i12, objArr3, i2, this.d);
        }
        this.b[i2] = j;
        this.c[i2] = obj;
        this.d++;
    }

    public final void f(long j) {
        int iK = abc.k(this.b, this.d, j);
        if (iK >= 0) {
            Object[] objArr = this.c;
            Object obj = objArr[iK];
            Object obj2 = jx6.b;
            if (obj != obj2) {
                objArr[iK] = obj2;
                this.a = true;
            }
        }
    }

    public final int g() {
        if (this.a) {
            int i2 = this.d;
            long[] jArr = this.b;
            Object[] objArr = this.c;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != jx6.b) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.a = false;
            this.d = i3;
        }
        return this.d;
    }

    public final Object h(int i2) {
        int i3;
        if (i2 < 0 || i2 >= (i3 = this.d)) {
            zg0.p(dv9.h("Expected index to be within 0..size()-1, but was ", i2));
            return null;
        }
        if (this.a) {
            long[] jArr = this.b;
            Object[] objArr = this.c;
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                Object obj = objArr[i5];
                if (obj != jx6.b) {
                    if (i5 != i4) {
                        jArr[i4] = jArr[i5];
                        objArr[i4] = obj;
                        objArr[i5] = null;
                    }
                    i4++;
                }
            }
            this.a = false;
            this.d = i4;
        }
        return this.c[i2];
    }

    public final String toString() {
        if (g() <= 0) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder(this.d * 28);
        sb.append('{');
        int i2 = this.d;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(d(i3));
            sb.append('=');
            Object objH = h(i3);
            if (objH != sb) {
                sb.append(objH);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public w06() {
        this(10);
    }
}
