package androidx.compose.runtime.snapshots;

import defpackage.bl5;
import defpackage.dd1;
import defpackage.jr0;
import defpackage.lz;
import defpackage.rb9;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements Iterable, bl5 {
    public static final b e = new b(0, 0, 0, null);
    public final long a;
    public final long b;
    public final int c;
    public final int[] d;

    public b(long j, long j2, int i2, int[] iArr) {
        this.a = j;
        this.b = j2;
        this.c = i2;
        this.d = iArr;
    }

    public final b b(b bVar) {
        int[] iArr;
        b bVar2 = e;
        if (bVar == bVar2) {
            return this;
        }
        if (this == bVar2) {
            return bVar2;
        }
        int i2 = bVar.c;
        int i3 = bVar.c;
        int[] iArr2 = bVar.d;
        long j = bVar.b;
        long j2 = bVar.a;
        int i4 = this.c;
        if (i2 == i4 && iArr2 == (iArr = this.d)) {
            return new b(this.a & (~j2), this.b & (~j), i4, iArr);
        }
        if (iArr2 != null) {
            for (int i5 : iArr2) {
                this = this.c(i5);
            }
        }
        if (j != 0) {
            for (int i6 = 0; i6 < 64; i6++) {
                if (((1 << i6) & j) != 0) {
                    this = this.c(i6 + i3);
                }
            }
        }
        if (j2 != 0) {
            for (int i7 = 0; i7 < 64; i7++) {
                if (((1 << i7) & j2) != 0) {
                    this = this.c(i7 + 64 + i3);
                }
            }
        }
        return this;
    }

    public final b c(int i2) {
        int[] iArr;
        int iC;
        int i3 = this.c;
        int i4 = i2 - i3;
        if (i4 >= 0 && i4 < 64) {
            long j = 1 << i4;
            long j2 = this.b;
            if ((j2 & j) != 0) {
                return new b(this.a, j2 & (~j), i3, this.d);
            }
        } else if (i4 >= 64 && i4 < 128) {
            long j3 = 1 << (i4 - 64);
            long j4 = this.a;
            if ((j4 & j3) != 0) {
                return new b((~j3) & j4, this.b, i3, this.d);
            }
        } else if (i4 < 0 && (iArr = this.d) != null && (iC = jr0.c(i2, iArr)) >= 0) {
            int length = iArr.length;
            int i5 = length - 1;
            if (i5 == 0) {
                return new b(this.a, this.b, this.c, null);
            }
            int[] iArr2 = new int[i5];
            if (iC > 0) {
                lz.f(0, 0, iC, iArr, iArr2);
            }
            if (iC < i5) {
                lz.f(iC, iC + 1, length, iArr, iArr2);
            }
            return new b(this.a, this.b, this.c, iArr2);
        }
        return this;
    }

    public final boolean e(int i2) {
        int[] iArr;
        int i3 = i2 - this.c;
        if (i3 >= 0 && i3 < 64) {
            return (this.b & (1 << i3)) != 0;
        }
        if (i3 < 64 || i3 >= 128) {
            return i3 <= 0 && (iArr = this.d) != null && jr0.c(i2, iArr) >= 0;
        }
        return (this.a & (1 << (i3 - 64))) != 0;
    }

    public final b f(b bVar) {
        int[] iArr;
        b bVarI = this;
        b bVarI2 = bVar;
        b bVar2 = e;
        if (bVarI2 == bVar2) {
            return bVarI;
        }
        if (bVarI == bVar2) {
            return bVarI2;
        }
        int i2 = bVarI2.c;
        int i3 = bVarI2.c;
        int[] iArr2 = bVarI2.d;
        long j = bVarI2.b;
        long j2 = bVarI2.a;
        long j3 = bVarI.b;
        long j4 = bVarI.a;
        int i4 = bVarI.c;
        if (i2 == i4 && iArr2 == (iArr = bVarI.d)) {
            return new b(j4 | j2, j3 | j, i4, iArr);
        }
        int i5 = 0;
        int[] iArr3 = bVarI.d;
        if (iArr3 != null) {
            if (iArr2 != null) {
                for (int i6 : iArr2) {
                    bVarI = bVarI.i(i6);
                }
            }
            if (j != 0) {
                for (int i7 = 0; i7 < 64; i7++) {
                    if (((1 << i7) & j) != 0) {
                        bVarI = bVarI.i(i7 + i3);
                    }
                }
            }
            if (j2 != 0) {
                while (i5 < 64) {
                    if (((1 << i5) & j2) != 0) {
                        bVarI = bVarI.i(i5 + 64 + i3);
                    }
                    i5++;
                }
            }
            return bVarI;
        }
        if (iArr3 != null) {
            for (int i8 : iArr3) {
                bVarI2 = bVarI2.i(i8);
            }
        }
        int i9 = bVarI.c;
        if (j3 != 0) {
            for (int i10 = 0; i10 < 64; i10++) {
                if (((1 << i10) & j3) != 0) {
                    bVarI2 = bVarI2.i(i10 + i9);
                }
            }
        }
        if (j4 != 0) {
            while (i5 < 64) {
                if (((1 << i5) & j4) != 0) {
                    bVarI2 = bVarI2.i(i5 + 64 + i9);
                }
                i5++;
            }
        }
        return bVarI2;
    }

    public final b i(int i2) {
        int i3;
        long j;
        int i4 = this.c;
        int i5 = i2 - i4;
        long j2 = this.a;
        long j3 = this.b;
        int[] iArr = this.d;
        if (i5 >= 0 && i5 < 64) {
            long j4 = 1 << i5;
            if ((j3 & j4) == 0) {
                return new b(j2, j3 | j4, i4, iArr);
            }
        } else if (i5 >= 64 && i5 < 128) {
            long j5 = 1 << (i5 - 64);
            if ((j2 & j5) == 0) {
                return new b(j5 | j2, j3, i4, iArr);
            }
        } else if (i5 < 128) {
            if (iArr == null) {
                return new b(j2, j3, i4, new int[]{i2});
            }
            int iC = jr0.c(i2, iArr);
            if (iC < 0) {
                int i6 = -(iC + 1);
                int length = iArr.length;
                int[] iArr2 = new int[length + 1];
                lz.f(0, 0, i6, iArr, iArr2);
                lz.f(i6 + 1, i6, length, iArr, iArr2);
                iArr2[i6] = i2;
                return new b(this.a, this.b, this.c, iArr2);
            }
        } else if (!e(i2)) {
            int i7 = ((i2 + 1) / 64) * 64;
            int i8 = this.c;
            ArrayList arrayList = null;
            long j6 = j2;
            while (true) {
                if (i8 >= i7) {
                    i3 = i8;
                    j = j3;
                    break;
                }
                if (j3 != 0) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        if (iArr != null) {
                            for (int i9 : iArr) {
                                arrayList.add(Integer.valueOf(i9));
                            }
                        }
                    }
                    for (int i10 = 0; i10 < 64; i10++) {
                        if ((j3 & (1 << i10)) != 0) {
                            arrayList.add(Integer.valueOf(i10 + i8));
                        }
                    }
                }
                if (j6 == 0) {
                    i3 = i7;
                    j = 0;
                    break;
                }
                i8 += 64;
                j3 = j6;
                j6 = 0;
            }
            return new b(j6, j, i3, arrayList != null ? CollectionsKt.p0(arrayList) : iArr).i(i2);
        }
        return this;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return rb9.a(new SnapshotIdSet$iterator$1(this, null));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(dd1.o(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = arrayList.get(i3);
            i2++;
            if (i2 > 1) {
                sb2.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb2.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb2.append(((Character) obj).charValue());
            } else {
                sb2.append((CharSequence) String.valueOf(obj));
            }
        }
        sb2.append((CharSequence) "");
        sb.append(sb2.toString());
        sb.append(']');
        return sb.toString();
    }
}
