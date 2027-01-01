package kotlin.text;

import defpackage.dd1;
import defpackage.dv9;
import defpackage.gha;
import defpackage.jg8;
import defpackage.mz;
import defpackage.oz;
import defpackage.qh1;
import defpackage.te2;
import defpackage.ue2;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlin-stdlib"}, k = 5, mv = {2, 3, 0}, xi = 49, xs = "kotlin/text/StringsKt")
public class StringsKt__StringsKt extends d {
    public static final int A(CharSequence charSequence, CharSequence charSequence2, int i2, int i3, boolean z, boolean z2) {
        kotlin.ranges.a aVarH;
        int i4 = i2;
        int i5 = i3;
        if (z2) {
            int iR = StringsKt.R(charSequence);
            if (i4 > iR) {
                i4 = iR;
            }
            if (i5 < 0) {
                i5 = 0;
            }
            aVarH = jg8.h(i4, i5);
        } else {
            if (i4 < 0) {
                i4 = 0;
            }
            int length = charSequence.length();
            if (i5 > length) {
                i5 = length;
            }
            aVarH = new IntRange(i4, i5, 1);
        }
        int i6 = aVarH.c;
        int i7 = aVarH.b;
        int i8 = aVarH.a;
        if (!(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            if ((i6 <= 0 || i8 > i7) && (i6 >= 0 || i7 > i8)) {
                return -1;
            }
            int i9 = i8;
            while (!D(charSequence2, 0, charSequence, i9, charSequence2.length(), z)) {
                if (i9 == i7) {
                    return -1;
                }
                i9 += i6;
            }
            return i9;
        }
        if ((i6 <= 0 || i8 > i7) && (i6 >= 0 || i7 > i8)) {
            return -1;
        }
        int i10 = i8;
        while (true) {
            String str = (String) charSequence2;
            if (d.s(str, 0, (String) charSequence, i10, str.length(), z)) {
                return i10;
            }
            if (i10 == i7) {
                return -1;
            }
            i10 += i6;
        }
    }

    public static final int B(CharSequence charSequence, char[] cArr, int i2, boolean z) {
        charSequence.getClass();
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(oz.I(cArr), i2);
        }
        if (i2 < 0) {
            i2 = 0;
        }
        int iR = StringsKt.R(charSequence);
        if (i2 > iR) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i2);
            int length = cArr.length;
            int i3 = 0;
            while (true) {
                if (i3 < length) {
                    if (a.a(cArr[i3], cCharAt, z)) {
                        return i2;
                    }
                    i3++;
                }
            }
            if (i2 == iR) {
                return -1;
            }
            i2++;
        }
    }

    public static ue2 C(CharSequence charSequence, String[] strArr, final boolean z, int i2) {
        E(i2);
        final List listAsList = Arrays.asList(strArr);
        listAsList.getClass();
        return new ue2(charSequence, i2, new Function2() { // from class: kotlin.text.f
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Object next;
                Pair pair;
                String str;
                Pair pair2;
                boolean z2;
                Object next2;
                Object objE0;
                CharSequence charSequence2 = (CharSequence) obj;
                int iIntValue = ((Integer) obj2).intValue();
                charSequence2.getClass();
                List list = listAsList;
                boolean z3 = z;
                if (z3 || list.size() != 1) {
                    if (iIntValue < 0) {
                        iIntValue = 0;
                    }
                    IntRange intRange = new IntRange(iIntValue, charSequence2.length(), 1);
                    boolean z4 = charSequence2 instanceof String;
                    int i3 = intRange.c;
                    int i4 = intRange.b;
                    if (z4) {
                        if ((i3 > 0 && iIntValue <= i4) || (i3 < 0 && i4 <= iIntValue)) {
                            int i5 = iIntValue;
                            while (true) {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z2 = z3;
                                        next2 = null;
                                        break;
                                    }
                                    next2 = it.next();
                                    String str2 = (String) next2;
                                    z2 = z3;
                                    if (d.s(str2, 0, (String) charSequence2, i5, str2.length(), z2)) {
                                        break;
                                    }
                                    z3 = z2;
                                }
                                String str3 = (String) next2;
                                if (str3 != null) {
                                    pair = new Pair(Integer.valueOf(i5), str3);
                                    pair2 = pair;
                                } else if (i5 != i4) {
                                    i5 += i3;
                                    z3 = z2;
                                }
                            }
                        }
                    } else {
                        if ((i3 > 0 && iIntValue <= i4) || (i3 < 0 && i4 <= iIntValue)) {
                            int i6 = iIntValue;
                            while (true) {
                                Iterator it2 = list.iterator();
                                do {
                                    if (!it2.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it2.next();
                                    str = (String) next;
                                } while (!StringsKt__StringsKt.D(str, 0, charSequence2, i6, str.length(), z3));
                                String str4 = (String) next;
                                if (str4 != null) {
                                    pair = new Pair(Integer.valueOf(i6), str4);
                                    pair2 = pair;
                                } else if (i6 != i4) {
                                    i6 += i3;
                                }
                            }
                        }
                    }
                } else {
                    List list2 = list;
                    if (list2 instanceof List) {
                        objE0 = CollectionsKt.e0(list2);
                    } else {
                        Iterator it3 = list2.iterator();
                        if (!it3.hasNext()) {
                            qh1.d("Collection is empty.");
                            return null;
                        }
                        Object next3 = it3.next();
                        if (it3.hasNext()) {
                            zg0.p("Collection has more than one element.");
                            return null;
                        }
                        objE0 = next3;
                    }
                    String str5 = (String) objE0;
                    int iT = StringsKt.T(charSequence2, str5, iIntValue, false, 4);
                    pair2 = iT < 0 ? null : new Pair(Integer.valueOf(iT), str5);
                }
                if (pair2 != null) {
                    return new Pair(pair2.getFirst(), Integer.valueOf(((String) pair2.getSecond()).length()));
                }
                return null;
            }
        });
    }

    public static final boolean D(CharSequence charSequence, int i2, CharSequence charSequence2, int i3, int i4, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i3 < 0 || i2 < 0 || i2 > charSequence.length() - i4 || i3 > charSequence2.length() - i4) {
            return false;
        }
        for (int i5 = 0; i5 < i4; i5++) {
            if (!a.a(charSequence.charAt(i2 + i5), charSequence2.charAt(i3 + i5), z)) {
                return false;
            }
        }
        return true;
    }

    public static final void E(int i2) {
        if (i2 >= 0) {
            return;
        }
        gha.i(dv9.h("Limit must be non-negative, but was ", i2));
    }

    public static final List F(int i2, CharSequence charSequence, String str, boolean z) {
        E(i2);
        int length = 0;
        int iZ = z(0, charSequence, str, z);
        if (iZ == -1 || i2 == 1) {
            return kotlin.collections.a.b(charSequence.toString());
        }
        boolean z2 = i2 > 0;
        int i3 = 10;
        if (z2 && i2 <= 10) {
            i3 = i2;
        }
        ArrayList arrayList = new ArrayList(i3);
        do {
            arrayList.add(charSequence.subSequence(length, iZ).toString());
            length = str.length() + iZ;
            if (z2 && arrayList.size() == i2 - 1) {
                break;
            }
            iZ = z(length, charSequence, str, z);
        } while (iZ != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static final String G(CharSequence charSequence, IntRange intRange) {
        charSequence.getClass();
        intRange.getClass();
        return charSequence.subSequence(intRange.a, intRange.b + 1).toString();
    }

    public static List split$default(CharSequence charSequence, String[] strArr, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z = false;
        }
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        charSequence.getClass();
        strArr.getClass();
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return F(i2, charSequence, str, z);
            }
        }
        mz mzVar = new mz(C(charSequence, strArr, z, i2), 2);
        ArrayList arrayList = new ArrayList(dd1.o(mzVar, 10));
        Iterator it = mzVar.iterator();
        while (true) {
            te2 te2Var = (te2) it;
            if (!te2Var.hasNext()) {
                return arrayList;
            }
            arrayList.add(G(charSequence, (IntRange) te2Var.next()));
        }
    }

    public static final int z(int i2, CharSequence charSequence, String str, boolean z) {
        charSequence.getClass();
        str.getClass();
        return (z || !(charSequence instanceof String)) ? A(charSequence, str, i2, charSequence.length(), z, false) : ((String) charSequence).indexOf(str, i2);
    }
}
