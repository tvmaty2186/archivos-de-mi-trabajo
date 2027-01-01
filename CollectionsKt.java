package kotlin.collections;

import defpackage.bg9;
import defpackage.cd1;
import defpackage.dd1;
import defpackage.e05;
import defpackage.e1;
import defpackage.gd1;
import defpackage.gha;
import defpackage.h1;
import defpackage.hd1;
import defpackage.i1;
import defpackage.ij6;
import defpackage.k83;
import defpackage.lz;
import defpackage.nz;
import defpackage.qh1;
import defpackage.r51;
import defpackage.rb9;
import defpackage.t76;
import defpackage.v10;
import defpackage.vd;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"kotlin/collections/a", "cd1", "dd1", "ed1", "fd1", "gd1", "hd1", "id1", "jd1", "kotlin/collections/CollectionsKt___CollectionsKt"}, d2 = {}, k = 4, mv = {2, 3, 0}, xi = 49)
public final class CollectionsKt extends CollectionsKt___CollectionsKt {
    private CollectionsKt() {
    }

    public static nz F(Iterable iterable) {
        iterable.getClass();
        return new nz(iterable, 1);
    }

    public static ArrayList G(Iterable iterable, int i2) {
        iterable.getClass();
        c.a(i2, i2);
        if (!(iterable instanceof RandomAccess) || !(iterable instanceof List)) {
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            it.getClass();
            Iterator itA = !it.hasNext() ? k83.a : rb9.a(new SlidingWindowKt$windowedIterator$1(i2, i2, it, false, true, null));
            while (itA.hasNext()) {
                arrayList.add((List) itA.next());
            }
            return arrayList;
        }
        List list = (List) iterable;
        int size = list.size();
        ArrayList arrayList2 = new ArrayList((size / i2) + (size % i2 == 0 ? 0 : 1));
        int i3 = 0;
        while (i3 >= 0 && i3 < size) {
            int i4 = size - i3;
            if (i2 <= i4) {
                i4 = i2;
            }
            ArrayList arrayList3 = new ArrayList(i4);
            for (int i5 = 0; i5 < i4; i5++) {
                arrayList3.add(list.get(i5 + i3));
            }
            arrayList2.add(arrayList3);
            i3 += i2;
        }
        return arrayList2;
    }

    public static boolean H(Iterable iterable, Object obj) {
        int iIndexOf;
        iterable.getClass();
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        if (!(iterable instanceof List)) {
            Iterator it = iterable.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    iIndexOf = -1;
                    break;
                }
                Object next = it.next();
                if (i2 < 0) {
                    cd1.n();
                    throw null;
                }
                if (Intrinsics.b(obj, next)) {
                    iIndexOf = i2;
                    break;
                }
                i2++;
            }
        } else {
            iIndexOf = ((List) iterable).indexOf(obj);
        }
        return iIndexOf >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int I(IntRange intRange) {
        intRange.getClass();
        if (intRange instanceof Collection) {
            return ((Collection) intRange).size();
        }
        e05 e05VarB = intRange.iterator();
        int i2 = 0;
        while (e05VarB.c) {
            e05VarB.next();
            i2++;
            if (i2 < 0) {
                cd1.m();
                throw null;
            }
        }
        return i2;
    }

    public static List J(Iterable iterable, int i2) {
        ArrayList arrayList;
        Object objV;
        iterable.getClass();
        if (i2 < 0) {
            gha.i(ij6.k(i2, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i2 == 0) {
            return q0(iterable);
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size() - i2;
            if (size <= 0) {
                return EmptyList.INSTANCE;
            }
            if (size == 1) {
                if (iterable instanceof List) {
                    objV = V((List) iterable);
                } else {
                    Iterator it = iterable.iterator();
                    if (!it.hasNext()) {
                        qh1.d("Collection is empty.");
                        return null;
                    }
                    Object next = it.next();
                    while (it.hasNext()) {
                        next = it.next();
                    }
                    objV = next;
                }
                return a.b(objV);
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    List list = (List) iterable;
                    int size2 = list.size();
                    while (i2 < size2) {
                        arrayList.add(list.get(i2));
                        i2++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i2);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i3 = 0;
        for (Object obj : iterable) {
            if (i3 >= i2) {
                arrayList.add(obj);
            } else {
                i3++;
            }
        }
        return cd1.l(arrayList);
    }

    public static List K(int i2, List list) {
        list.getClass();
        if (i2 < 0) {
            gha.i(ij6.k(i2, "Requested element count ", " is less than zero."));
            return null;
        }
        List list2 = list;
        int size = list.size() - i2;
        if (size < 0) {
            size = 0;
        }
        return l0(list2, size);
    }

    public static Object L(int i2, Collection collection) {
        collection.getClass();
        boolean z = collection instanceof List;
        if (z) {
            return ((List) collection).get(i2);
        }
        vd vdVar = new vd(i2, 1);
        if (z) {
            List list = (List) collection;
            if (i2 >= 0 && i2 < list.size()) {
                return list.get(i2);
            }
            vdVar.invoke(Integer.valueOf(i2));
            throw null;
        }
        if (i2 < 0) {
            vdVar.invoke(Integer.valueOf(i2));
            throw null;
        }
        int i3 = 0;
        for (Object obj : collection) {
            int i4 = i3 + 1;
            if (i2 == i3) {
                return obj;
            }
            i3 = i4;
        }
        vdVar.invoke(Integer.valueOf(i2));
        throw null;
    }

    public static ArrayList M(Iterable iterable) {
        iterable.getClass();
        ArrayList arrayList = new ArrayList();
        N(iterable, arrayList);
        return arrayList;
    }

    public static void N(Iterable iterable, Collection collection) {
        iterable.getClass();
        for (Object obj : iterable) {
            if (obj != null) {
                collection.add(obj);
            }
        }
    }

    public static Object O(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof List) {
            return P((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        qh1.d("Collection is empty.");
        return null;
    }

    public static Object P(List list) {
        list.getClass();
        if (!list.isEmpty()) {
            return list.get(0);
        }
        qh1.d("List is empty.");
        return null;
    }

    public static Object Q(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static Object R(int i2, List list) {
        list.getClass();
        if (i2 < 0 || i2 >= list.size()) {
            return null;
        }
        return list.get(i2);
    }

    public static LinkedHashSet S(Iterable iterable, Iterable iterable2) {
        iterable.getClass();
        iterable2.getClass();
        if (!(iterable2 instanceof Collection)) {
            iterable2 = q0(iterable2);
        }
        Collection collection = (Collection) iterable2;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : iterable) {
            if (collection.contains(obj)) {
                linkedHashSet.add(obj);
            }
        }
        return linkedHashSet;
    }

    public static /* synthetic */ void T(Iterable iterable, StringBuilder sb, String str, Function1 function1, int i2) {
        if ((i2 & 2) != 0) {
            str = ", ";
        }
        String str2 = str;
        if ((i2 & 64) != 0) {
            function1 = null;
        }
        CollectionsKt___CollectionsKt.C(iterable, sb, str2, "", "", "...", function1);
    }

    public static String U(Iterable iterable, String str, String str2, String str3, Function1 function1, int i2) {
        if ((i2 & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i2 & 2) != 0 ? "" : str2;
        String str6 = (i2 & 4) != 0 ? "" : str3;
        if ((i2 & 32) != 0) {
            function1 = null;
        }
        iterable.getClass();
        str4.getClass();
        StringBuilder sb = new StringBuilder();
        CollectionsKt___CollectionsKt.C(iterable, sb, str4, str5, str6, "...", function1);
        return sb.toString();
    }

    public static Object V(List list) {
        list.getClass();
        if (!list.isEmpty()) {
            return v10.c(1, list);
        }
        qh1.d("List is empty.");
        return null;
    }

    public static Object W(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return null;
        }
        return v10.c(1, list);
    }

    public static Comparable X(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static ArrayList Y(Iterable iterable, Object obj) {
        iterable.getClass();
        ArrayList arrayList = new ArrayList(dd1.o(iterable, 10));
        boolean z = false;
        for (Object obj2 : iterable) {
            boolean z2 = true;
            if (!z && Intrinsics.b(obj2, obj)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    public static List Z(ArrayList arrayList, Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            iterable = q0(iterable);
        }
        Collection collection = (Collection) iterable;
        if (collection.isEmpty()) {
            return q0(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (!collection.contains(obj)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ArrayList a0(r51 r51Var, r51 r51Var2) {
        if (r51Var instanceof Collection) {
            return b0(r51Var2, (Collection) r51Var);
        }
        ArrayList arrayList = new ArrayList();
        hd1.s(r51Var, arrayList);
        hd1.s(r51Var2, arrayList);
        return arrayList;
    }

    public static ArrayList b0(Iterable iterable, Collection collection) {
        collection.getClass();
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            hd1.s(iterable, arrayList);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection2.size() + collection.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static ArrayList c0(Collection collection, Object obj) {
        collection.getClass();
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static List d0(ArrayList arrayList) {
        arrayList.getClass();
        if (arrayList.size() <= 1) {
            return q0(arrayList);
        }
        List listE = CollectionsKt___CollectionsKt.E(arrayList);
        Collections.reverse(listE);
        return listE;
    }

    public static Object e0(List list) {
        list.getClass();
        int size = list.size();
        if (size == 0) {
            qh1.d("List is empty.");
            return null;
        }
        if (size == 1) {
            return list.get(0);
        }
        zg0.p("List has more than one element.");
        return null;
    }

    public static Object f0(List list) {
        list.getClass();
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    public static List g0(List list, IntRange intRange) {
        list.getClass();
        return intRange.isEmpty() ? EmptyList.INSTANCE : q0(list.subList(intRange.a, intRange.b + 1));
    }

    public static List h0(Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            List listE = CollectionsKt___CollectionsKt.E(iterable);
            gd1.q(listE);
            return listE;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return q0(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        comparableArr.getClass();
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        return lz.d(array);
    }

    public static List i0(Iterable iterable, Comparator comparator) {
        iterable.getClass();
        comparator.getClass();
        if (!(iterable instanceof Collection)) {
            List listE = CollectionsKt___CollectionsKt.E(iterable);
            gd1.r(listE, comparator);
            return listE;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return q0(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        array.getClass();
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        List listAsList = Arrays.asList(array);
        listAsList.getClass();
        return listAsList;
    }

    public static int j0(Iterable iterable) {
        iterable.getClass();
        Iterator it = iterable.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Number) it.next()).intValue();
        }
        return iIntValue;
    }

    public static long k0(Iterable iterable) {
        iterable.getClass();
        Iterator it = iterable.iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            jLongValue += ((Number) it.next()).longValue();
        }
        return jLongValue;
    }

    public static List l0(Iterable iterable, int i2) {
        iterable.getClass();
        if (i2 < 0) {
            gha.i(ij6.k(i2, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i2 == 0) {
            return EmptyList.INSTANCE;
        }
        if (iterable instanceof Collection) {
            if (i2 >= ((Collection) iterable).size()) {
                return q0(iterable);
            }
            if (i2 == 1) {
                return a.b(O(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i2);
        Iterator it = iterable.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i3++;
            if (i3 == i2) {
                break;
            }
        }
        return cd1.l(arrayList);
    }

    public static List m0(List list) {
        int size = list.size();
        if (2 >= size) {
            return q0(list);
        }
        ArrayList arrayList = new ArrayList(2);
        if (list instanceof RandomAccess) {
            for (int i2 = size - 2; i2 < size; i2++) {
                arrayList.add(list.get(i2));
            }
        } else {
            ListIterator listIterator = list.listIterator(size - 2);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    public static float[] n0(ArrayList arrayList) {
        arrayList.getClass();
        float[] fArr = new float[arrayList.size()];
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            fArr[i2] = ((Number) obj).floatValue();
            i2++;
        }
        return fArr;
    }

    public static HashSet o0(List list) {
        list.getClass();
        HashSet hashSet = new HashSet(t76.b(dd1.o(list, 12)));
        CollectionsKt___CollectionsKt.D(list, hashSet);
        return hashSet;
    }

    public static int[] p0(Collection collection) {
        collection.getClass();
        int[] iArr = new int[collection.size()];
        Iterator it = collection.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            iArr[i2] = ((Number) it.next()).intValue();
            i2++;
        }
        return iArr;
    }

    public static List q0(Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            return cd1.l(CollectionsKt___CollectionsKt.E(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return EmptyList.INSTANCE;
        }
        if (size != 1) {
            return new ArrayList(collection);
        }
        return a.b(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    public static ArrayList r0(Collection collection) {
        collection.getClass();
        return new ArrayList(collection);
    }

    public static LinkedHashSet s0(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return new LinkedHashSet((Collection) iterable);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        CollectionsKt___CollectionsKt.D(iterable, linkedHashSet);
        return linkedHashSet;
    }

    public static Set t0(Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            CollectionsKt___CollectionsKt.D(iterable, linkedHashSet);
            int size = linkedHashSet.size();
            if (size != 0) {
                return size != 1 ? linkedHashSet : bg9.a(linkedHashSet.iterator().next());
            }
            return EmptySet.INSTANCE;
        }
        Collection collection = (Collection) iterable;
        int size2 = collection.size();
        if (size2 == 0) {
            return EmptySet.INSTANCE;
        }
        if (size2 == 1) {
            return bg9.a(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet(t76.b(collection.size()));
        CollectionsKt___CollectionsKt.D(iterable, linkedHashSet2);
        return linkedHashSet2;
    }

    public static ArrayList u0(ArrayList arrayList, Function1 function1) {
        function1.getClass();
        c.a(2, 1);
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList((size % 1 == 0 ? 0 : 1) + size);
        h1 h1Var = new h1(arrayList);
        for (int i2 = 0; i2 >= 0 && i2 < size; i2++) {
            int i3 = size - i2;
            if (2 <= i3) {
                i3 = 2;
            }
            if (i3 < 2) {
                break;
            }
            int i4 = i3 + i2;
            e1 e1Var = i1.Companion;
            int size2 = ((ArrayList) h1Var.d).size();
            e1Var.getClass();
            e1.d(i2, i4, size2);
            h1Var.b = i2;
            h1Var.c = i4 - i2;
            arrayList2.add(function1.invoke(h1Var));
        }
        return arrayList2;
    }

    public static ArrayList v0(ArrayList arrayList, ArrayList arrayList2) {
        Iterator it = arrayList.iterator();
        Iterator it2 = arrayList2.iterator();
        ArrayList arrayList3 = new ArrayList(Math.min(dd1.o(arrayList, 10), dd1.o(arrayList2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList3.add(new Pair(it.next(), it2.next()));
        }
        return arrayList3;
    }
}
