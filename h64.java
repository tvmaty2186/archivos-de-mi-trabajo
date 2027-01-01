package defpackage;

import java.text.DateFormatSymbols;
import java.util.Comparator;
import java.util.Locale;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class h64 {
    public static final ConcurrentHashMap p = new ConcurrentHashMap();
    public final String[] a;
    public final String[] b;
    public final String[] c;
    public final String[] d;
    public final String[] e;
    public final String[] f;
    public final TreeMap g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TreeMap f2911h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TreeMap f2912i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;

    public h64(Locale locale) {
        DateFormatSymbols dateFormatSymbolsA = j32.a(locale);
        this.a = dateFormatSymbolsA.getEras();
        String[] weekdays = dateFormatSymbolsA.getWeekdays();
        String[] strArr = new String[8];
        int i2 = 1;
        while (i2 < 8) {
            strArr[i2] = weekdays[i2 < 7 ? i2 + 1 : 1];
            i2++;
        }
        this.b = strArr;
        String[] shortWeekdays = dateFormatSymbolsA.getShortWeekdays();
        String[] strArr2 = new String[8];
        int i3 = 1;
        while (i3 < 8) {
            strArr2[i3] = shortWeekdays[i3 < 7 ? i3 + 1 : 1];
            i3++;
        }
        this.c = strArr2;
        String[] months = dateFormatSymbolsA.getMonths();
        String[] strArr3 = new String[13];
        for (int i4 = 1; i4 < 13; i4++) {
            strArr3[i4] = months[i4 - 1];
        }
        this.d = strArr3;
        String[] shortMonths = dateFormatSymbolsA.getShortMonths();
        String[] strArr4 = new String[13];
        for (int i5 = 1; i5 < 13; i5++) {
            strArr4[i5] = shortMonths[i5 - 1];
        }
        this.e = strArr4;
        this.f = dateFormatSymbolsA.getAmPmStrings();
        Integer[] numArr = new Integer[13];
        for (int i6 = 0; i6 < 13; i6++) {
            numArr[i6] = Integer.valueOf(i6);
        }
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        TreeMap treeMap = new TreeMap(comparator);
        this.g = treeMap;
        a(treeMap, this.a, numArr);
        if ("en".equals(locale.getLanguage())) {
            treeMap.put("BCE", numArr[0]);
            treeMap.put("CE", numArr[1]);
        }
        TreeMap treeMap2 = new TreeMap(comparator);
        this.f2911h = treeMap2;
        a(treeMap2, this.b, numArr);
        a(treeMap2, this.c, numArr);
        for (int i7 = 1; i7 <= 7; i7++) {
            treeMap2.put(String.valueOf(i7).intern(), numArr[i7]);
        }
        TreeMap treeMap3 = new TreeMap(comparator);
        this.f2912i = treeMap3;
        a(treeMap3, this.d, numArr);
        a(treeMap3, this.e, numArr);
        for (int i8 = 1; i8 <= 12; i8++) {
            treeMap3.put(String.valueOf(i8).intern(), numArr[i8]);
        }
        this.j = c(this.a);
        this.k = c(this.b);
        this.l = c(this.c);
        this.m = c(this.d);
        this.n = c(this.e);
        this.o = c(this.f);
    }

    public static void a(TreeMap treeMap, String[] strArr, Integer[] numArr) {
        int length = strArr.length;
        while (true) {
            length--;
            if (length < 0) {
                return;
            }
            String str = strArr[length];
            if (str != null) {
                treeMap.put(str, numArr[length]);
            }
        }
    }

    public static h64 b(Locale locale) {
        if (locale == null) {
            locale = Locale.getDefault();
        }
        ConcurrentHashMap concurrentHashMap = p;
        h64 h64Var = (h64) concurrentHashMap.get(locale);
        if (h64Var == null) {
            h64Var = new h64(locale);
            h64 h64Var2 = (h64) concurrentHashMap.putIfAbsent(locale, h64Var);
            if (h64Var2 != null) {
                return h64Var2;
            }
        }
        return h64Var;
    }

    public static int c(String[] strArr) {
        int length;
        int length2 = strArr.length;
        int i2 = 0;
        while (true) {
            length2--;
            if (length2 < 0) {
                return i2;
            }
            String str = strArr[length2];
            if (str != null && (length = str.length()) > i2) {
                i2 = length;
            }
        }
    }
}
