package defpackage;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class u92 implements ru6 {
    public HashMap a;
    public HashMap b;

    public static HashMap a() {
        return new HashMap(7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.HashMap] */
    public final synchronized String[] b(Locale locale, String str, String str2) {
        String[] strArr;
        String[] strArr2 = null;
        if (locale == null || str == 0) {
            return null;
        }
        try {
            Map map = (Map) this.a.get(locale);
            if (map == null) {
                HashMap map2 = this.a;
                HashMap mapA = a();
                map2.put(locale, mapA);
                map = mapA;
            }
            ?? A = (Map) map.get(str);
            if (A == 0) {
                A = a();
                map.put(str, A);
                String[][] zoneStrings = j32.a(Locale.ENGLISH).getZoneStrings();
                int length = zoneStrings.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        strArr = null;
                        break;
                    }
                    strArr = zoneStrings[i2];
                    if (strArr != null && strArr.length >= 5 && str.equals(strArr[0])) {
                        break;
                    }
                    i2++;
                }
                for (String[] strArr3 : j32.a(locale).getZoneStrings()) {
                    if (strArr3 != null && strArr3.length >= 5 && str.equals(strArr3[0])) {
                        strArr2 = strArr3;
                        break;
                    }
                }
                if (strArr != null && strArr2 != null) {
                    A.put(strArr[2], new String[]{strArr2[2], strArr2[1]});
                    if (strArr[2].equals(strArr[4])) {
                        A.put(strArr[4] + "-Summer", new String[]{strArr2[4], strArr2[3]});
                    } else {
                        A.put(strArr[4], new String[]{strArr2[4], strArr2[3]});
                    }
                }
            }
            return (String[]) A.get(str2);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.HashMap] */
    public final synchronized String[] c(Locale locale, String str, String str2, boolean z) {
        String[] strArr;
        String[] strArr2 = null;
        if (locale == null || str == null) {
            return null;
        }
        try {
            if (str.startsWith("Etc/")) {
                str = str.substring(4);
            }
            Map map = (Map) this.b.get(locale);
            if (map == null) {
                HashMap map2 = this.b;
                HashMap mapA = a();
                map2.put(locale, mapA);
                map = mapA;
            }
            ?? A = (Map) map.get(str);
            if (A == 0) {
                A = a();
                map.put(str, A);
                String[][] zoneStrings = j32.a(Locale.ENGLISH).getZoneStrings();
                int length = zoneStrings.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        strArr = null;
                        break;
                    }
                    strArr = zoneStrings[i2];
                    if (strArr != null && strArr.length >= 5 && str.equals(strArr[0])) {
                        break;
                    }
                    i2++;
                }
                for (String[] strArr3 : j32.a(locale).getZoneStrings()) {
                    if (strArr3 != null && strArr3.length >= 5 && str.equals(strArr3[0])) {
                        strArr2 = strArr3;
                        break;
                    }
                }
                if (strArr != null && strArr2 != null) {
                    A.put(Boolean.TRUE, new String[]{strArr2[2], strArr2[1]});
                    A.put(Boolean.FALSE, new String[]{strArr2[4], strArr2[3]});
                }
            }
            return (String[]) A.get(Boolean.valueOf(z));
        } catch (Throwable th) {
            throw th;
        }
    }
}
