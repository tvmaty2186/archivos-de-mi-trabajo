package j$.time.format;

import java.text.DateFormatSymbols;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public class b0 {
    public static final ConcurrentMap a = new ConcurrentHashMap(16, 0.75f, 2);
    public static final z b = new z();
    public static final b0 c = new b0();

    public static Object a(j$.time.temporal.o oVar, Locale locale) {
        AbstractMap.SimpleImmutableEntry simpleImmutableEntry;
        Object a0Var;
        AbstractMap.SimpleImmutableEntry simpleImmutableEntry2 = new AbstractMap.SimpleImmutableEntry(oVar, locale);
        Object obj = ((ConcurrentHashMap) a).get(simpleImmutableEntry2);
        if (obj != null) {
            return obj;
        }
        HashMap map = new HashMap();
        int i2 = 0;
        if (oVar != j$.time.temporal.a.ERA) {
            if (oVar == j$.time.temporal.a.MONTH_OF_YEAR) {
                DateFormatSymbols dateFormatSymbols = DateFormatSymbols.getInstance(locale);
                int length = dateFormatSymbols.getMonths().length;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (long j = 1; j <= length; j++) {
                    String strB = j$.time.b.b(j, "LLLL", locale);
                    linkedHashMap.put(Long.valueOf(j), strB);
                    linkedHashMap2.put(Long.valueOf(j), strB.substring(0, Character.charCount(strB.codePointAt(0))));
                    linkedHashMap3.put(Long.valueOf(j), j$.time.b.b(j, "LLL", locale));
                }
                if (length > 0) {
                    map.put(g0.FULL_STANDALONE, linkedHashMap);
                    map.put(g0.NARROW_STANDALONE, linkedHashMap2);
                    map.put(g0.SHORT_STANDALONE, linkedHashMap3);
                }
                HashMap map2 = new HashMap();
                HashMap map3 = new HashMap();
                String[] months = dateFormatSymbols.getMonths();
                for (int i3 = 0; i3 < months.length; i3++) {
                    if (!months[i3].isEmpty()) {
                        long j2 = ((long) i3) + 1;
                        map2.put(Long.valueOf(j2), months[i3]);
                        map3.put(Long.valueOf(j2), b(months[i3]));
                    }
                }
                if (!map2.isEmpty()) {
                    map.put(g0.FULL, map2);
                    map.put(g0.NARROW, map3);
                }
                HashMap map4 = new HashMap();
                String[] shortMonths = dateFormatSymbols.getShortMonths();
                while (i2 < shortMonths.length) {
                    if (!shortMonths[i2].isEmpty()) {
                        map4.put(Long.valueOf(((long) i2) + 1), shortMonths[i2]);
                    }
                    i2++;
                }
                if (!map4.isEmpty()) {
                    map.put(g0.SHORT, map4);
                }
                a0Var = new a0(map);
            } else if (oVar == j$.time.temporal.a.DAY_OF_WEEK) {
                DateFormatSymbols dateFormatSymbols2 = DateFormatSymbols.getInstance(locale);
                int length2 = dateFormatSymbols2.getWeekdays().length;
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                boolean z = locale == Locale.SIMPLIFIED_CHINESE || locale == Locale.TRADITIONAL_CHINESE;
                simpleImmutableEntry = simpleImmutableEntry2;
                long j3 = 1;
                while (j3 <= length2) {
                    String strA = j$.time.b.a(j3, "cccc", locale);
                    linkedHashMap4.put(Long.valueOf(j3), strA);
                    linkedHashMap5.put(Long.valueOf(j3), z ? new StringBuilder().appendCodePoint(strA.codePointBefore(strA.length())).toString() : strA.substring(0, Character.charCount(strA.codePointAt(0))));
                    linkedHashMap6.put(Long.valueOf(j3), j$.time.b.a(j3, "ccc", locale));
                    j3++;
                    dateFormatSymbols2 = dateFormatSymbols2;
                    length2 = length2;
                }
                DateFormatSymbols dateFormatSymbols3 = dateFormatSymbols2;
                if (length2 > 0) {
                    map.put(g0.FULL_STANDALONE, linkedHashMap4);
                    map.put(g0.NARROW_STANDALONE, linkedHashMap5);
                    map.put(g0.SHORT_STANDALONE, linkedHashMap6);
                }
                HashMap map5 = new HashMap();
                String[] weekdays = dateFormatSymbols3.getWeekdays();
                map5.put(1L, weekdays[2]);
                map5.put(2L, weekdays[3]);
                map5.put(3L, weekdays[4]);
                map5.put(4L, weekdays[5]);
                map5.put(5L, weekdays[6]);
                map5.put(6L, weekdays[7]);
                map5.put(7L, weekdays[1]);
                map.put(g0.FULL, map5);
                HashMap map6 = new HashMap();
                map6.put(1L, b(weekdays[2]));
                map6.put(2L, b(weekdays[3]));
                map6.put(3L, b(weekdays[4]));
                map6.put(4L, b(weekdays[5]));
                map6.put(5L, b(weekdays[6]));
                map6.put(6L, b(weekdays[7]));
                map6.put(7L, b(weekdays[1]));
                map.put(g0.NARROW, map6);
                HashMap map7 = new HashMap();
                String[] shortWeekdays = dateFormatSymbols3.getShortWeekdays();
                map7.put(1L, shortWeekdays[2]);
                map7.put(2L, shortWeekdays[3]);
                map7.put(3L, shortWeekdays[4]);
                map7.put(4L, shortWeekdays[5]);
                map7.put(5L, shortWeekdays[6]);
                map7.put(6L, shortWeekdays[7]);
                map7.put(7L, shortWeekdays[1]);
                map.put(g0.SHORT, map7);
                a0Var = new a0(map);
            } else {
                simpleImmutableEntry = simpleImmutableEntry2;
                if (oVar == j$.time.temporal.a.AMPM_OF_DAY) {
                    DateFormatSymbols dateFormatSymbols4 = DateFormatSymbols.getInstance(locale);
                    HashMap map8 = new HashMap();
                    HashMap map9 = new HashMap();
                    String[] amPmStrings = dateFormatSymbols4.getAmPmStrings();
                    for (int i4 = 0; i4 < amPmStrings.length; i4++) {
                        if (!amPmStrings[i4].isEmpty()) {
                            long j4 = i4;
                            map8.put(Long.valueOf(j4), amPmStrings[i4]);
                            map9.put(Long.valueOf(j4), b(amPmStrings[i4]));
                        }
                    }
                    if (!map8.isEmpty()) {
                        map.put(g0.FULL, map8);
                        map.put(g0.SHORT, map8);
                        map.put(g0.NARROW, map9);
                    }
                    a0Var = new a0(map);
                } else {
                    a0Var = "";
                }
            }
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) a;
            AbstractMap.SimpleImmutableEntry simpleImmutableEntry3 = simpleImmutableEntry;
            concurrentHashMap.putIfAbsent(simpleImmutableEntry3, a0Var);
            return concurrentHashMap.get(simpleImmutableEntry3);
        }
        DateFormatSymbols dateFormatSymbols5 = DateFormatSymbols.getInstance(locale);
        HashMap map10 = new HashMap();
        HashMap map11 = new HashMap();
        String[] eras = dateFormatSymbols5.getEras();
        while (i2 < eras.length) {
            if (!eras[i2].isEmpty()) {
                long j5 = i2;
                map10.put(Long.valueOf(j5), eras[i2]);
                map11.put(Long.valueOf(j5), b(eras[i2]));
            }
            i2++;
        }
        if (!map10.isEmpty()) {
            map.put(g0.FULL, map10);
            map.put(g0.SHORT, map10);
            map.put(g0.NARROW, map11);
        }
        a0Var = new a0(map);
        simpleImmutableEntry = simpleImmutableEntry2;
        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) a;
        AbstractMap.SimpleImmutableEntry simpleImmutableEntry4 = simpleImmutableEntry;
        concurrentHashMap2.putIfAbsent(simpleImmutableEntry4, a0Var);
        return concurrentHashMap2.get(simpleImmutableEntry4);
    }

    public static String b(String str) {
        return str.substring(0, Character.charCount(str.codePointAt(0)));
    }

    public String c(j$.time.chrono.k kVar, j$.time.temporal.o oVar, long j, g0 g0Var, Locale locale) {
        if (kVar == j$.time.chrono.r.c || !(oVar instanceof j$.time.temporal.a)) {
            return d(oVar, j, g0Var, locale);
        }
        return null;
    }

    public String d(j$.time.temporal.o oVar, long j, g0 g0Var, Locale locale) {
        Object objA = a(oVar, locale);
        if (objA instanceof a0) {
            return ((a0) objA).a(j, g0Var);
        }
        return null;
    }

    public Iterator e(j$.time.chrono.k kVar, j$.time.temporal.o oVar, g0 g0Var, Locale locale) {
        if (kVar == j$.time.chrono.r.c || !(oVar instanceof j$.time.temporal.a)) {
            return f(oVar, g0Var, locale);
        }
        return null;
    }

    public Iterator f(j$.time.temporal.o oVar, g0 g0Var, Locale locale) {
        List list;
        Object objA = a(oVar, locale);
        if (!(objA instanceof a0) || (list = (List) ((HashMap) ((a0) objA).b).get(g0Var)) == null) {
            return null;
        }
        return list.iterator();
    }
}
