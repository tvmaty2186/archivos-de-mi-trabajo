package androidx.datastore.preferences.protobuf;

import defpackage.aa4;
import defpackage.cp;
import defpackage.gha;
import defpackage.kd4;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class x {
    public static final x f = new x(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d = -1;
    public boolean e;

    public x(int i2, int[] iArr, Object[] objArr, boolean z) {
        this.a = i2;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static x c() {
        return new x(0, new int[8], new Object[8], true);
    }

    public final void a(int i2) {
        int[] iArr = this.b;
        if (i2 > iArr.length) {
            int i3 = this.a;
            int i4 = (i3 / 2) + i3;
            if (i4 >= i2) {
                i2 = i4;
            }
            if (i2 < 8) {
                i2 = 8;
            }
            this.b = Arrays.copyOf(iArr, i2);
            this.c = Arrays.copyOf(this.c, i2);
        }
    }

    public final int b() {
        int iG;
        int i2;
        int iG2;
        int i3 = this.d;
        if (i3 != -1) {
            return i3;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < this.a; i5++) {
            int i6 = this.b[i5];
            int i7 = i6 >>> 3;
            int i8 = i6 & 7;
            if (i8 != 0) {
                if (i8 == 1) {
                    ((Long) this.c[i5]).getClass();
                    iG2 = l.g(i7) + 8;
                } else if (i8 == 2) {
                    iG2 = l.c(i7, (ByteString) this.c[i5]);
                } else if (i8 == 3) {
                    iG = l.g(i7) * 2;
                    i2 = ((x) this.c[i5]).b();
                } else {
                    if (i8 != 5) {
                        gha.q(InvalidProtocolBufferException.invalidWireType());
                        return 0;
                    }
                    ((Integer) this.c[i5]).getClass();
                    iG2 = l.g(i7) + 4;
                }
                i4 = iG2 + i4;
            } else {
                long jLongValue = ((Long) this.c[i5]).longValue();
                iG = l.g(i7);
                i2 = l.i(jLongValue);
            }
            i4 = i2 + iG + i4;
        }
        this.d = i4;
        return i4;
    }

    public final void d(int i2, Object obj) {
        if (!this.e) {
            cp.g();
            return;
        }
        a(this.a + 1);
        int[] iArr = this.b;
        int i3 = this.a;
        iArr[i3] = i2;
        this.c[i3] = obj;
        this.a = i3 + 1;
    }

    public final void e(aa4 aa4Var) {
        if (this.a == 0) {
            return;
        }
        aa4Var.getClass();
        l lVar = (l) aa4Var.b;
        Writer$FieldOrder writer$FieldOrder = Writer$FieldOrder.ASCENDING;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2];
            Object obj = this.c[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 == 0) {
                lVar.C(i4, ((Long) obj).longValue());
            } else if (i5 == 1) {
                lVar.r(i4, ((Long) obj).longValue());
            } else if (i5 == 2) {
                aa4Var.r(i4, (ByteString) obj);
            } else if (i5 == 3) {
                Writer$FieldOrder writer$FieldOrder2 = Writer$FieldOrder.ASCENDING;
                lVar.z(i4, 3);
                ((x) obj).e(aa4Var);
                lVar.z(i4, 4);
            } else {
                if (i5 != 5) {
                    kd4.k(InvalidProtocolBufferException.invalidWireType());
                    return;
                }
                lVar.p(i4, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        int i2 = this.a;
        if (i2 == xVar.a) {
            int[] iArr = this.b;
            int[] iArr2 = xVar.b;
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    Object[] objArr = this.c;
                    Object[] objArr2 = xVar.c;
                    int i4 = this.a;
                    for (int i5 = 0; i5 < i4; i5++) {
                        if (!objArr[i5].equals(objArr2[i5])) {
                            break;
                        }
                    }
                    return true;
                }
                if (iArr[i3] != iArr2[i3]) {
                    break;
                }
                i3++;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = this.a;
        int i3 = (527 + i2) * 31;
        int[] iArr = this.b;
        int iHashCode = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i2; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = (i3 + i4) * 31;
        Object[] objArr = this.c;
        int i7 = this.a;
        for (int i8 = 0; i8 < i7; i8++) {
            iHashCode = (iHashCode * 31) + objArr[i8].hashCode();
        }
        return i6 + iHashCode;
    }
}
