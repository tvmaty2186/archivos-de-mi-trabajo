package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.text.d;
import okhttp3.internal.Util;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class zh4 implements Iterable, bl5 {
    public final String[] a;

    public zh4(String[] strArr) {
        this.a = strArr;
    }

    public final long b() {
        String[] strArr = this.a;
        long length = strArr.length * 2;
        for (String str : strArr) {
            length += (long) str.length();
        }
        return length;
    }

    public final String c(String str) {
        str.getClass();
        String[] strArr = this.a;
        int length = strArr.length - 2;
        int iT = ki1.t(length, 0, -2);
        if (iT > length) {
            return null;
        }
        while (!d.q(str, strArr[length], true)) {
            if (length == iT) {
                return null;
            }
            length -= 2;
        }
        return strArr[length + 1];
    }

    public final String e(int i2) {
        return this.a[i2 * 2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zh4) {
            return Arrays.equals(this.a, ((zh4) obj).a);
        }
        return false;
    }

    public final Set f() {
        d.r(py9.a);
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            treeSet.add(e(i2));
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(treeSet);
        setUnmodifiableSet.getClass();
        return setUnmodifiableSet;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final yh4 i() {
        yh4 yh4Var = new yh4();
        hd1.t(yh4Var.a, this.a);
        return yh4Var;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int size = size();
        Pair[] pairArr = new Pair[size];
        for (int i2 = 0; i2 < size; i2++) {
            pairArr[i2] = new Pair(e(i2), l(i2));
        }
        return mq5.M(pairArr);
    }

    public final Map j() {
        d.r(py9.a);
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            String strE = e(i2);
            Locale locale = Locale.US;
            String strJ = yz0.j(locale, strE, locale);
            List arrayList = (List) treeMap.get(strJ);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(strJ, arrayList);
            }
            arrayList.add(l(i2));
        }
        return treeMap;
    }

    public final String l(int i2) {
        return this.a[(i2 * 2) + 1];
    }

    public final List m(String str) {
        str.getClass();
        int size = size();
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < size; i2++) {
            if (d.q(str, e(i2), true)) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(l(i2));
            }
        }
        if (arrayList == null) {
            return EmptyList.INSTANCE;
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    public final int size() {
        return this.a.length / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            String strE = e(i2);
            String strL = l(i2);
            sb.append(strE);
            sb.append(": ");
            if (Util.isSensitiveHeader(strE)) {
                strL = "██";
            }
            sb.append(strL);
            sb.append("\n");
        }
        return sb.toString();
    }
}
