package defpackage;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class hl9 {
    public int[] a;
    public Object[] b;
    public int c;

    public hl9(int i2) {
        this.a = i2 == 0 ? abc.c : new int[i2];
        this.b = i2 == 0 ? abc.e : new Object[i2 << 1];
    }

    public final int a(Object obj) {
        int i2 = this.c * 2;
        Object[] objArr = this.b;
        if (obj == null) {
            for (int i3 = 1; i3 < i2; i3 += 2) {
                if (objArr[i3] == null) {
                    return i3 >> 1;
                }
            }
            return -1;
        }
        for (int i4 = 1; i4 < i2; i4 += 2) {
            if (obj.equals(objArr[i4])) {
                return i4 >> 1;
            }
        }
        return -1;
    }

    public final void b(int i2) {
        int i3 = this.c;
        int[] iArr = this.a;
        if (iArr.length < i2) {
            this.a = Arrays.copyOf(iArr, i2);
            this.b = Arrays.copyOf(this.b, i2 * 2);
        }
        if (this.c == i3) {
            return;
        }
        cp.m();
    }

    public final int c(int i2, Object obj) {
        int i3 = this.c;
        if (i3 == 0) {
            return -1;
        }
        int iJ = abc.j(i3, i2, this.a);
        if (iJ < 0 || Intrinsics.b(obj, this.b[iJ << 1])) {
            return iJ;
        }
        int i4 = iJ + 1;
        while (i4 < i3 && this.a[i4] == i2) {
            if (Intrinsics.b(obj, this.b[i4 << 1])) {
                return i4;
            }
            i4++;
        }
        for (int i5 = iJ - 1; i5 >= 0 && this.a[i5] == i2; i5--) {
            if (Intrinsics.b(obj, this.b[i5 << 1])) {
                return i5;
            }
        }
        return ~i4;
    }

    public void clear() {
        if (this.c > 0) {
            this.a = abc.c;
            this.b = abc.e;
            this.c = 0;
        }
        if (this.c <= 0) {
            return;
        }
        cp.m();
    }

    public boolean containsKey(Object obj) {
        return d(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public final int d(Object obj) {
        return obj == null ? e() : c(obj.hashCode(), obj);
    }

    public final int e() {
        int i2 = this.c;
        if (i2 == 0) {
            return -1;
        }
        int iJ = abc.j(i2, 0, this.a);
        if (iJ < 0 || this.b[iJ << 1] == null) {
            return iJ;
        }
        int i3 = iJ + 1;
        while (i3 < i2 && this.a[i3] == 0) {
            if (this.b[i3 << 1] == null) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iJ - 1; i4 >= 0 && this.a[i4] == 0; i4--) {
            if (this.b[i4 << 1] == null) {
                return i4;
            }
        }
        return ~i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof hl9) {
                int i2 = this.c;
                if (i2 != ((hl9) obj).c) {
                    return false;
                }
                hl9 hl9Var = (hl9) obj;
                for (int i3 = 0; i3 < i2; i3++) {
                    Object objF = f(i3);
                    Object objK = k(i3);
                    Object obj2 = hl9Var.get(objF);
                    if (objK == null) {
                        if (obj2 != null || !hl9Var.containsKey(objF)) {
                            return false;
                        }
                    } else if (!objK.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.c != ((Map) obj).size()) {
                return false;
            }
            int i4 = this.c;
            for (int i5 = 0; i5 < i4; i5++) {
                Object objF2 = f(i5);
                Object objK2 = k(i5);
                Object obj3 = ((Map) obj).get(objF2);
                if (objK2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objF2)) {
                        return false;
                    }
                } else if (!objK2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object f(int i2) {
        if (i2 >= 0 && i2 < this.c) {
            return this.b[i2 << 1];
        }
        jx6.H("Expected index to be within 0..size()-1, but was " + i2);
        throw null;
    }

    public Object get(Object obj) {
        int iD = d(obj);
        if (iD >= 0) {
            return this.b[(iD << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int iD = d(obj);
        return iD >= 0 ? this.b[(iD << 1) + 1] : obj2;
    }

    public void h(hl9 hl9Var) {
        hl9Var.getClass();
        int i2 = hl9Var.c;
        b(this.c + i2);
        if (this.c != 0) {
            for (int i3 = 0; i3 < i2; i3++) {
                put(hl9Var.f(i3), hl9Var.k(i3));
            }
        } else if (i2 > 0) {
            lz.f(0, 0, i2, hl9Var.a, this.a);
            lz.g(hl9Var.b, 0, this.b, 0, i2 << 1);
            this.c = i2;
        }
    }

    public int hashCode() {
        int[] iArr = this.a;
        Object[] objArr = this.b;
        int i2 = this.c;
        int i3 = 1;
        int i4 = 0;
        int iHashCode = 0;
        while (i4 < i2) {
            Object obj = objArr[i3];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i4];
            i4++;
            i3 += 2;
        }
        return iHashCode;
    }

    public Object i(int i2) {
        int i3;
        if (i2 < 0 || i2 >= (i3 = this.c)) {
            jx6.H("Expected index to be within 0..size()-1, but was " + i2);
            throw null;
        }
        Object[] objArr = this.b;
        int i4 = i2 << 1;
        Object obj = objArr[i4 + 1];
        if (i3 <= 1) {
            clear();
            return obj;
        }
        int i5 = i3 - 1;
        int[] iArr = this.a;
        if (iArr.length <= 8 || i3 >= iArr.length / 3) {
            if (i2 < i5) {
                int i6 = i2 + 1;
                lz.f(i2, i6, i3, iArr, iArr);
                Object[] objArr2 = this.b;
                lz.g(objArr2, i4, objArr2, i6 << 1, i3 << 1);
            }
            Object[] objArr3 = this.b;
            int i7 = i5 << 1;
            objArr3[i7] = null;
            objArr3[i7 + 1] = null;
        } else {
            int i8 = i3 > 8 ? i3 + (i3 >> 1) : 8;
            this.a = Arrays.copyOf(iArr, i8);
            this.b = Arrays.copyOf(this.b, i8 << 1);
            if (i3 != this.c) {
                cp.m();
                return null;
            }
            if (i2 > 0) {
                lz.f(0, 0, i2, iArr, this.a);
                lz.g(objArr, 0, this.b, 0, i4);
            }
            if (i2 < i5) {
                int i9 = i2 + 1;
                lz.f(i2, i9, i3, iArr, this.a);
                lz.g(objArr, i4, this.b, i9 << 1, i3 << 1);
            }
        }
        if (i3 == this.c) {
            this.c = i5;
            return obj;
        }
        cp.m();
        return null;
    }

    public final boolean isEmpty() {
        return this.c <= 0;
    }

    public Object j(int i2, Object obj) {
        if (i2 < 0 || i2 >= this.c) {
            jx6.H("Expected index to be within 0..size()-1, but was " + i2);
            throw null;
        }
        int i3 = (i2 << 1) + 1;
        Object[] objArr = this.b;
        Object obj2 = objArr[i3];
        objArr[i3] = obj;
        return obj2;
    }

    public final Object k(int i2) {
        if (i2 >= 0 && i2 < this.c) {
            return this.b[(i2 << 1) + 1];
        }
        jx6.H("Expected index to be within 0..size()-1, but was " + i2);
        throw null;
    }

    public Object put(Object obj, Object obj2) {
        int i2 = this.c;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iC = obj != null ? c(iHashCode, obj) : e();
        if (iC >= 0) {
            int i3 = (iC << 1) + 1;
            Object[] objArr = this.b;
            Object obj3 = objArr[i3];
            objArr[i3] = obj2;
            return obj3;
        }
        int i4 = ~iC;
        int[] iArr = this.a;
        if (i2 >= iArr.length) {
            int i5 = 8;
            if (i2 >= 8) {
                i5 = (i2 >> 1) + i2;
            } else if (i2 < 4) {
                i5 = 4;
            }
            this.a = Arrays.copyOf(iArr, i5);
            this.b = Arrays.copyOf(this.b, i5 << 1);
            if (i2 != this.c) {
                cp.m();
                return null;
            }
        }
        if (i4 < i2) {
            int[] iArr2 = this.a;
            int i6 = i4 + 1;
            lz.f(i6, i4, i2, iArr2, iArr2);
            Object[] objArr2 = this.b;
            lz.g(objArr2, i6 << 1, objArr2, i4 << 1, this.c << 1);
        }
        int i7 = this.c;
        if (i2 == i7) {
            int[] iArr3 = this.a;
            if (i4 < iArr3.length) {
                iArr3[i4] = iHashCode;
                Object[] objArr3 = this.b;
                int i8 = i4 << 1;
                objArr3[i8] = obj;
                objArr3[i8 + 1] = obj2;
                this.c = i7 + 1;
                return null;
            }
        }
        cp.m();
        return null;
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public final boolean remove(Object obj, Object obj2) {
        int iD = d(obj);
        if (iD < 0 || !Intrinsics.b(obj2, k(iD))) {
            return false;
        }
        i(iD);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iD = d(obj);
        if (iD < 0 || !Intrinsics.b(obj2, k(iD))) {
            return false;
        }
        j(iD, obj3);
        return true;
    }

    public final int size() {
        return this.c;
    }

    public final String toString() {
        if (isEmpty()) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder(this.c * 28);
        sb.append('{');
        int i2 = this.c;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object objF = f(i3);
            if (objF != sb) {
                sb.append(objF);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objK = k(i3);
            if (objK != sb) {
                sb.append(objK);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public Object remove(Object obj) {
        int iD = d(obj);
        if (iD >= 0) {
            return i(iD);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int iD = d(obj);
        if (iD >= 0) {
            return j(iD, obj2);
        }
        return null;
    }

    public hl9(hl9 hl9Var) {
        this(0);
        if (hl9Var != null) {
            h(hl9Var);
        }
    }
}
