package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class oz extends lz {
    public static Integer A(int i2, int[] iArr) {
        if (i2 < 0 || i2 >= iArr.length) {
            return null;
        }
        return Integer.valueOf(iArr[i2]);
    }

    public static Object B(int i2, Object[] objArr) {
        objArr.getClass();
        if (i2 < 0 || i2 >= objArr.length) {
            return null;
        }
        return objArr[i2];
    }

    public static int C(Object[] objArr, Object obj) {
        objArr.getClass();
        int i2 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i2 < length) {
                if (objArr[i2] == null) {
                    return i2;
                }
                i2++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i2 < length2) {
            if (obj.equals(objArr[i2])) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static final void D(Object[] objArr, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, Function1 function1) {
        objArr.getClass();
        sb.append(charSequence2);
        int i2 = 0;
        for (Object obj : objArr) {
            i2++;
            if (i2 > 1) {
                sb.append(charSequence);
            }
            yy9.a(sb, obj, function1);
        }
        sb.append(charSequence3);
    }

    public static String E(byte[] bArr, String str, Function1 function1, int i2) {
        String str2 = (i2 & 2) != 0 ? "" : "[";
        String str3 = (i2 & 4) == 0 ? "]" : "";
        if ((i2 & 32) != 0) {
            function1 = null;
        }
        bArr.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str2);
        int i3 = 0;
        for (byte b : bArr) {
            i3++;
            if (i3 > 1) {
                sb.append((CharSequence) str);
            }
            if (function1 != null) {
                sb.append((CharSequence) function1.invoke(Byte.valueOf(b)));
            } else {
                sb.append((CharSequence) String.valueOf((int) b));
            }
        }
        sb.append((CharSequence) str3);
        return sb.toString();
    }

    public static String F(Object[] objArr, String str, cb cbVar, int i2) {
        if ((i2 & 1) != 0) {
            str = ", ";
        }
        String str2 = str;
        if ((i2 & 32) != 0) {
            cbVar = null;
        }
        objArr.getClass();
        StringBuilder sb = new StringBuilder();
        D(objArr, sb, str2, "", "", "...", cbVar);
        return sb.toString();
    }

    public static int G(int[] iArr) {
        iArr.getClass();
        if (iArr.length != 0) {
            return iArr[iArr.length - 1];
        }
        qh1.d("Array is empty.");
        return 0;
    }

    public static Integer H(int[] iArr) {
        if (iArr.length == 0) {
            return null;
        }
        return Integer.valueOf(iArr[iArr.length - 1]);
    }

    public static char I(char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            qh1.d("Array is empty.");
            return (char) 0;
        }
        if (length == 1) {
            return cArr[0];
        }
        zg0.p("Array has more than one element.");
        return (char) 0;
    }

    public static List J(byte[] bArr, IntRange intRange) {
        if (intRange.isEmpty()) {
            return EmptyList.INSTANCE;
        }
        byte[] bArrJ = lz.j(intRange.a, intRange.b + 1, bArr);
        bArrJ.getClass();
        return new kz(bArrJ);
    }

    public static List K(int i2, Object[] objArr) {
        objArr.getClass();
        if (i2 < 0) {
            gha.i(ij6.k(i2, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i2 == 0) {
            return EmptyList.INSTANCE;
        }
        if (i2 >= objArr.length) {
            return N(objArr);
        }
        if (i2 == 1) {
            return a.b(objArr[0]);
        }
        ArrayList arrayList = new ArrayList(i2);
        int i3 = 0;
        for (Object obj : objArr) {
            arrayList.add(obj);
            i3++;
            if (i3 == i2) {
                break;
            }
        }
        return arrayList;
    }

    public static List L(int i2, Object[] objArr) {
        if (i2 < 0) {
            gha.i(ij6.k(i2, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i2 == 0) {
            return EmptyList.INSTANCE;
        }
        int length = objArr.length;
        if (i2 >= length) {
            return N(objArr);
        }
        if (i2 == 1) {
            return a.b(objArr[length - 1]);
        }
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = length - i2; i3 < length; i3++) {
            arrayList.add(objArr[i3]);
        }
        return arrayList;
    }

    public static final void M(Object[] objArr, HashSet hashSet) {
        objArr.getClass();
        for (Object obj : objArr) {
            hashSet.add(obj);
        }
    }

    public static List N(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? O(objArr) : a.b(objArr[0]);
        }
        return EmptyList.INSTANCE;
    }

    public static ArrayList O(Object[] objArr) {
        objArr.getClass();
        return new ArrayList(new cy(objArr, false));
    }

    public static LinkedHashSet P(int[] iArr) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(t76.b(iArr.length));
        for (int i2 : iArr) {
            linkedHashSet.add(Integer.valueOf(i2));
        }
        return linkedHashSet;
    }

    public static Set Q(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        if (length == 0) {
            return EmptySet.INSTANCE;
        }
        if (length == 1) {
            return bg9.a(objArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(t76.b(objArr.length));
        M(objArr, linkedHashSet);
        return linkedHashSet;
    }

    public static Sequence r(Object[] objArr) {
        objArr.getClass();
        return objArr.length == 0 ? m83.a : new nz(objArr, 0);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0010 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0012 A[RETURN] */
    public static boolean s(char[] cArr, char c) {
        int length = cArr.length;
        int i2 = 0;
        while (i2 < length) {
            if (c == cArr[i2]) {
                if (i2 >= 0) {
                    return true;
                }
                return false;
            }
            i2++;
        }
        i2 = -1;
        if (i2 >= 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0010 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0012 A[RETURN] */
    public static boolean t(int[] iArr, int i2) {
        int length = iArr.length;
        int i3 = 0;
        while (i3 < length) {
            if (i2 == iArr[i3]) {
                if (i3 >= 0) {
                    return true;
                }
                return false;
            }
            i3++;
        }
        i3 = -1;
        if (i3 >= 0) {
            return true;
        }
        return false;
    }

    public static boolean u(Object[] objArr, Object obj) {
        objArr.getClass();
        return C(objArr, obj) >= 0;
    }

    public static ArrayList v(Object[] objArr) {
        objArr.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static int w(int[] iArr) {
        if (iArr.length != 0) {
            return iArr[0];
        }
        qh1.d("Array is empty.");
        return 0;
    }

    public static Object x(Object[] objArr) {
        objArr.getClass();
        if (objArr.length != 0) {
            return objArr[0];
        }
        qh1.d("Array is empty.");
        return null;
    }

    public static Integer y(int[] iArr) {
        if (iArr.length == 0) {
            return null;
        }
        return Integer.valueOf(iArr[0]);
    }

    public static int z(long[] jArr) {
        jArr.getClass();
        return jArr.length - 1;
    }
}
