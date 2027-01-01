package com.fingerprintjs.android.fingerprint.tools.parsers;

import defpackage.cd1;
import defpackage.dd1;
import defpackage.jt5;
import defpackage.mt1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    public static final mt1 a(String str) {
        Iterable iterableB;
        Pair pair;
        String strSubstring;
        String strSubstring2;
        str.getClass();
        List listB = kotlin.collections.a.b("");
        jt5 jt5Var = new jt5(str);
        if (jt5Var.hasNext()) {
            Object next = jt5Var.next();
            if (jt5Var.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (jt5Var.hasNext()) {
                    arrayList.add(jt5Var.next());
                }
                iterableB = arrayList;
            } else {
                iterableB = kotlin.collections.a.b(next);
            }
        } else {
            iterableB = EmptyList.INSTANCE;
        }
        ArrayList arrayListB0 = CollectionsKt.b0(kotlin.collections.a.b(""), CollectionsKt.b0(iterableB, listB));
        ArrayList arrayList2 = new ArrayList(dd1.o(arrayListB0, 10));
        int size = arrayListB0.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListB0.get(i4);
            i4++;
            int i5 = i3 + 1;
            if (i3 < 0) {
                cd1.n();
                throw null;
            }
            arrayList2.add(new Pair((String) obj, Integer.valueOf(i3)));
            i3 = i5;
        }
        ArrayList arrayListM = CollectionsKt.M(CollectionsKt.u0(arrayList2, new Function1<List<? extends Pair<? extends String, ? extends Integer>>, Integer>() { // from class: com.fingerprintjs.android.fingerprint.tools.parsers.CpuInfoParserKt$parseCpuInfo$repeatedBlankLinesIndices$2
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Integer invoke(@NotNull List<Pair<String, Integer>> list) {
                list.getClass();
                String strComponent1 = list.get(0).component1();
                Pair<String, Integer> pair2 = list.get(1);
                String strComponent2 = pair2.component1();
                int iIntValue = pair2.component2().intValue();
                if (StringsKt.V(strComponent1) && StringsKt.V(strComponent2)) {
                    return Integer.valueOf(iIntValue);
                }
                return null;
            }
        }));
        final ArrayList arrayList3 = new ArrayList();
        int size2 = arrayListB0.size();
        int i6 = 0;
        int i7 = 0;
        while (i7 < size2) {
            Object obj2 = arrayListB0.get(i7);
            i7++;
            int i8 = i6 + 1;
            if (i6 < 0) {
                cd1.n();
                throw null;
            }
            if (!arrayListM.contains(Integer.valueOf(i6))) {
                arrayList3.add(obj2);
            }
            i6 = i8;
        }
        ArrayList arrayList4 = new ArrayList(dd1.o(arrayList3, 10));
        int size3 = arrayList3.size();
        int i9 = 0;
        int i10 = 0;
        while (i10 < size3) {
            Object obj3 = arrayList3.get(i10);
            i10++;
            int i11 = i9 + 1;
            if (i9 < 0) {
                cd1.n();
                throw null;
            }
            Integer numValueOf = Integer.valueOf(i9);
            if (!StringsKt.V((String) obj3)) {
                numValueOf = null;
            }
            arrayList4.add(numValueOf);
            i9 = i11;
        }
        ArrayList arrayListU0 = CollectionsKt.u0(CollectionsKt.M(arrayList4), new Function1<List<? extends Integer>, List<? extends String>>() { // from class: com.fingerprintjs.android.fingerprint.tools.parsers.CpuInfoParserKt$parseCpuInfo$sectionsOfLines$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final List<String> invoke(@NotNull List<Integer> list) {
                list.getClass();
                return CollectionsKt.g0(arrayList3, new IntRange(list.get(0).intValue() + 1, list.get(1).intValue() - 1, 1));
            }
        });
        ArrayList arrayList5 = new ArrayList(dd1.o(arrayListU0, 10));
        int size4 = arrayListU0.size();
        int i12 = 0;
        while (i12 < size4) {
            Object obj4 = arrayListU0.get(i12);
            i12++;
            ArrayList arrayList6 = new ArrayList();
            Iterator it = ((List) obj4).iterator();
            while (it.hasNext()) {
                List listSplit$default = StringsKt__StringsKt.split$default((String) it.next(), new String[]{":"}, false, 2, 2, null);
                if (listSplit$default.size() != 2) {
                    listSplit$default = null;
                }
                if (listSplit$default != null) {
                    List<String> list = listSplit$default;
                    ArrayList arrayList7 = new ArrayList(dd1.o(list, 10));
                    for (String str2 : list) {
                        int length = str2.length();
                        int i13 = 0;
                        while (true) {
                            if (i13 >= length) {
                                strSubstring = "";
                                break;
                            }
                            if (!CharsKt.b(str2.charAt(i13))) {
                                strSubstring = str2.substring(i13);
                                break;
                            }
                            i13++;
                        }
                        int length2 = strSubstring.length() - 1;
                        while (true) {
                            if (-1 >= length2) {
                                strSubstring2 = "";
                                break;
                            }
                            if (!CharsKt.b(strSubstring.charAt(length2))) {
                                strSubstring2 = strSubstring.substring(0, length2 + 1);
                                break;
                            }
                            length2--;
                        }
                        arrayList7.add(strSubstring2);
                    }
                    pair = new Pair(arrayList7.get(0), arrayList7.get(1));
                } else {
                    pair = null;
                }
                if (pair != null) {
                    arrayList6.add(pair);
                }
            }
            arrayList5.add(arrayList6);
        }
        ArrayList arrayList8 = new ArrayList();
        int size5 = arrayList5.size();
        int i14 = 0;
        while (i14 < size5) {
            Object obj5 = arrayList5.get(i14);
            i14++;
            if (!((List) obj5).isEmpty()) {
                arrayList8.add(obj5);
            }
        }
        ArrayList arrayList9 = new ArrayList(dd1.o(arrayList8, 10));
        int size6 = arrayList8.size();
        int i15 = 0;
        while (i15 < size6) {
            Object obj6 = arrayList8.get(i15);
            i15++;
            ArrayList arrayList10 = new ArrayList();
            boolean z = false;
            for (Object obj7 : (List) obj6) {
                if (z) {
                    arrayList10.add(obj7);
                } else if (b((Pair) obj7)) {
                    arrayList10.add(obj7);
                    z = true;
                }
            }
            arrayList9.add(arrayList10);
        }
        ArrayList arrayList11 = new ArrayList();
        int size7 = arrayList9.size();
        int i16 = 0;
        while (i16 < size7) {
            Object obj8 = arrayList9.get(i16);
            i16++;
            if (!((List) obj8).isEmpty()) {
                arrayList11.add(obj8);
            }
        }
        ArrayList arrayList12 = new ArrayList(dd1.o(arrayList11, 10));
        int size8 = arrayList11.size();
        int i17 = 0;
        while (i17 < size8) {
            Object obj9 = arrayList11.get(i17);
            i17++;
            ArrayList arrayList13 = new ArrayList();
            for (Object obj10 : (List) obj9) {
                if (!b((Pair) obj10)) {
                    arrayList13.add(obj10);
                }
            }
            arrayList12.add(arrayList13);
        }
        ArrayList arrayList14 = new ArrayList(dd1.o(arrayList8, 10));
        int size9 = arrayList8.size();
        int i18 = 0;
        while (i18 < size9) {
            Object obj11 = arrayList8.get(i18);
            i18++;
            ArrayList arrayList15 = new ArrayList();
            for (Object obj12 : (List) obj11) {
                if (b((Pair) obj12)) {
                    break;
                }
                arrayList15.add(obj12);
            }
            arrayList14.add(arrayList15);
        }
        ArrayList arrayList16 = new ArrayList();
        int size10 = arrayList14.size();
        while (i2 < size10) {
            Object obj13 = arrayList14.get(i2);
            i2++;
            if (!((List) obj13).isEmpty()) {
                arrayList16.add(obj13);
            }
        }
        return new mt1(dd1.p(arrayList16), arrayList12);
    }

    public static final boolean b(Pair pair) {
        if (Intrinsics.b(pair.getFirst(), "processor")) {
            CharSequence charSequence = (CharSequence) pair.getSecond();
            for (int i2 = 0; i2 < charSequence.length(); i2++) {
                if (Character.isDigit(charSequence.charAt(i2))) {
                }
            }
            return true;
        }
        return false;
    }
}
