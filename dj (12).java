package com.bytedance.sdk.openadsdk.oty;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.utils.dy;
import com.bytedance.sdk.openadsdk.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj {
    private static volatile Pattern dj;
    private static volatile Pattern lt;
    private static volatile Pattern lud;
    private static volatile Pattern sya;
    private static volatile String[] ycx;
    private static volatile Pattern zb;
    private static final String[] ul = {"com.bytedance.sdk.component", "com.bytedance.sdk.mediation", BuildConfig.LIBRARY_PACKAGE_NAME, "com.bytedance.overseas.sdk", "com.bykv.vk", "com.pgl.ssdk", "com.iab.omid.library.bytedance2", "com.bytedance.adsdk"};
    private static final String[] fby = {"java.", "javax.", "android.", "androidx.", "com.android.", "dalvik.", "kotlin.", "kotlinx.", "sun.", "libcore.", "org."};

    private static Pattern dj() {
        try {
            Pattern pattern = dj;
            if (pattern != null) {
                return pattern;
            }
            Pattern patternCompile = Pattern.compile("\\b(?=[A-Za-z0-9_-]{8,}\\b)(?=[A-Za-z0-9_-]*\\d)(?=[A-Za-z0-9_-]*[A-Za-z])[A-Za-z0-9_-]+\\b");
            dj = patternCompile;
            return patternCompile;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Pattern lt() {
        try {
            Pattern pattern = lt;
            if (pattern != null) {
                return pattern;
            }
            Pattern patternCompile = Pattern.compile("@[0-9a-fA-F]+");
            lt = patternCompile;
            return patternCompile;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String lud(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            int iIndexOf = str.indexOf(40);
            if (iIndexOf > 0) {
                str = str.substring(0, iIndexOf);
            }
            int iLastIndexOf = str.lastIndexOf(46);
            return iLastIndexOf <= 0 ? "" : str.substring(0, iLastIndexOf);
        } catch (Throwable unused) {
            return "";
        }
    }

    private static String sya(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            String strTrim = str.trim();
            if (!strTrim.startsWith("at ")) {
                return "";
            }
            String strSubstring = strTrim.substring(3);
            int iIndexOf = strSubstring.indexOf(40);
            int iLastIndexOf = strSubstring.lastIndexOf(41);
            if (iIndexOf > 0 && iLastIndexOf > iIndexOf) {
                String strSubstring2 = strSubstring.substring(0, iIndexOf);
                String strSubstring3 = strSubstring.substring(iIndexOf + 1, iLastIndexOf);
                int iIndexOf2 = strSubstring3.indexOf(58);
                if (iIndexOf2 >= 0) {
                    strSubstring3 = strSubstring3.substring(0, iIndexOf2);
                }
                return strSubstring2 + "(" + strSubstring3 + ")";
            }
            return strSubstring;
        } catch (Throwable unused) {
            return "";
        }
    }

    private static int ycx(List<Integer> list, boolean[] zArr, int i2) {
        int i3;
        if (list != null) {
            try {
                if (!list.isEmpty() && zArr != null && i2 > 0) {
                    boolean[] zArr2 = new boolean[zArr.length];
                    ArrayList arrayList = new ArrayList();
                    for (Integer num : list) {
                        int iIntValue = num.intValue();
                        if (iIntValue >= 0 && iIntValue < zArr.length && !zArr2[iIntValue]) {
                            zArr2[iIntValue] = true;
                            arrayList.add(num);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return 0;
                    }
                    if (zArr[0]) {
                        i3 = 0;
                    } else {
                        zArr[0] = true;
                        i3 = 1;
                    }
                    if (arrayList.size() > i2) {
                        for (int iMax = Math.max(1, arrayList.size() - (i2 - 1)); iMax < arrayList.size(); iMax++) {
                            int iIntValue2 = ((Integer) arrayList.get(iMax)).intValue();
                            if (!zArr[iIntValue2]) {
                                zArr[iIntValue2] = true;
                                i3++;
                            }
                        }
                        return i3;
                    }
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        int iIntValue3 = ((Integer) obj).intValue();
                        if (!zArr[iIntValue3]) {
                            zArr[iIntValue3] = true;
                            i3++;
                        }
                    }
                    return i3;
                }
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    private static String zb(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            String strTrim = str.trim();
            Pattern patternZb = zb();
            if (patternZb != null) {
                strTrim = patternZb.matcher(strTrim).replaceAll("{id}");
            }
            Pattern patternSya = sya();
            if (patternSya != null) {
                strTrim = patternSya.matcher(strTrim).replaceAll("{id}");
            }
            Pattern patternDj = dj();
            if (patternDj != null) {
                strTrim = patternDj.matcher(strTrim).replaceAll("{id}");
            }
            Pattern patternLt = lt();
            if (patternLt != null) {
                strTrim = patternLt.matcher(strTrim).replaceAll("@{id}");
            }
            Pattern patternLud = lud();
            return patternLud != null ? patternLud.matcher(strTrim).replaceAll("{num}") : strTrim;
        } catch (Throwable unused) {
            return "";
        }
    }

    private static String dj(String str) {
        return lud(sya(str));
    }

    private static boolean lt(String str) {
        return zb(str, fby);
    }

    private static Pattern lud() {
        try {
            Pattern pattern = lud;
            if (pattern != null) {
                return pattern;
            }
            Pattern patternCompile = Pattern.compile("\\b\\d+\\b");
            lud = patternCompile;
            return patternCompile;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static void zb(boolean[] zArr, int i2, int i3) {
        if (zArr != null) {
            try {
                if (zArr.length != 0 && i2 < i3) {
                    while (i2 < i3) {
                        int iYcx = ycx(zArr);
                        if (iYcx < 0) {
                            return;
                        }
                        zArr[iYcx] = true;
                        i2++;
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    private static Pattern sya() {
        try {
            Pattern pattern = sya;
            if (pattern != null) {
                return pattern;
            }
            Pattern patternCompile = Pattern.compile("\\b[0-9a-fA-F]{8,}\\b");
            sya = patternCompile;
            return patternCompile;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String zb(String[] strArr, int i2) {
        try {
            StringBuilder sb = new StringBuilder();
            int iMin = Math.min(i2, strArr.length);
            for (int i3 = 0; i3 < iMin; i3++) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(strArr[i3]);
            }
            return sb.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String zb(String str, int i2) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "full stack empty";
            }
            return ycx(str, i2);
        } catch (Throwable unused) {
            return "getStackTrace error";
        }
    }

    private static boolean zb(String str, String[] strArr) {
        if (!TextUtils.isEmpty(str) && strArr != null && strArr.length != 0) {
            try {
                for (String str2 : strArr) {
                    if (!TextUtils.isEmpty(str2) && str.startsWith(str2)) {
                        return true;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    private static Pattern zb() {
        try {
            Pattern pattern = zb;
            if (pattern != null) {
                return pattern;
            }
            Pattern patternCompile = Pattern.compile("\\b[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}\\b");
            zb = patternCompile;
            return patternCompile;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String ycx(Throwable th) {
        if (th == null) {
            return "";
        }
        try {
            String stackTraceString = Log.getStackTraceString(th);
            return !TextUtils.isEmpty(stackTraceString) ? stackTraceString : th.toString();
        } catch (Throwable unused) {
            return "get full stack error";
        }
    }

    public static String ycx(Throwable th, String str) {
        if (th != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    String strYcx = dy.ycx(th.getClass().getSimpleName() + '\n' + zb(th.getMessage()) + '\n' + ycx(str.split("\\r?\\n")));
                    return strYcx == null ? "" : strYcx;
                }
            } catch (Throwable unused) {
            }
        }
        return "";
    }

    private static String ycx(String[] strArr, int i2) {
        if (strArr != null) {
            try {
                if (strArr.length != 0 && i2 > 0) {
                    String[] strArrYcx = ycx();
                    boolean[] zArr = new boolean[strArr.length];
                    ArrayList arrayList = new ArrayList();
                    boolean z = false;
                    arrayList.add(0);
                    for (int i3 = 1; i3 < strArr.length; i3++) {
                        String str = strArr[i3];
                        if (ycx(str)) {
                            arrayList.add(Integer.valueOf(i3));
                            int i4 = i3 + 1;
                            ycx(zArr, i4, i4);
                        }
                        if (ycx(str, strArrYcx)) {
                            arrayList.add(Integer.valueOf(i3));
                            ycx(zArr, i3 - 1, i3 + 2);
                            z = true;
                        }
                    }
                    if (!z) {
                        return "";
                    }
                    boolean[] zArr2 = new boolean[strArr.length];
                    int iYcx = ycx(arrayList, zArr2, i2);
                    if (iYcx >= i2) {
                        return ycx(strArr, zArr2);
                    }
                    for (int i5 = 1; i5 < strArr.length && iYcx < i2; i5++) {
                        if (zArr[i5] && !zArr2[i5]) {
                            zArr2[i5] = true;
                            iYcx++;
                        }
                    }
                    zb(zArr2, iYcx, i2);
                    return ycx(strArr, zArr2);
                }
            } catch (Throwable unused) {
                return null;
            }
        }
        return "";
    }

    public static String ycx(String str, int i2) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "fullStack is empty";
            }
            String[] strArrSplit = str.split("\\r?\\n");
            if (i2 <= 0) {
                i2 = 20;
            }
            if (strArrSplit.length <= i2) {
                return str.trim();
            }
            String strYcx = ycx(strArrSplit, i2);
            return !TextUtils.isEmpty(strYcx) ? strYcx : zb(strArrSplit, i2);
        } catch (Throwable unused) {
            return "extractStackTrace error";
        }
    }

    private static void ycx(boolean[] zArr, int i2, int i3) {
        if (zArr != null) {
            try {
                if (zArr.length == 0) {
                    return;
                }
                int iMin = Math.min(zArr.length - 1, i3);
                for (int iMax = Math.max(1, i2); iMax <= iMin; iMax++) {
                    zArr[iMax] = true;
                }
            } catch (Throwable unused) {
            }
        }
    }

    private static int ycx(boolean[] zArr) {
        int iYcx;
        int i2 = Integer.MAX_VALUE;
        int i3 = -1;
        for (int i4 = 0; i4 < zArr.length; i4++) {
            try {
                if (!zArr[i4] && ((iYcx = ycx(zArr, i4)) < i2 || (iYcx == i2 && i4 > i3))) {
                    i3 = i4;
                    i2 = iYcx;
                }
            } catch (Throwable unused) {
                return -1;
            }
        }
        return i3;
    }

    private static int ycx(boolean[] zArr, int i2) {
        int iMin = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < zArr.length; i3++) {
            try {
                if (zArr[i3]) {
                    iMin = Math.min(iMin, Math.abs(i3 - i2));
                }
            } catch (Throwable unused) {
                return Integer.MAX_VALUE;
            }
        }
        return iMin;
    }

    private static boolean ycx(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("Caused by:");
    }

    private static boolean ycx(String str, String[] strArr) {
        try {
            if (!TextUtils.isEmpty(str) && strArr != null && strArr.length != 0) {
                return zb(dj(str), strArr);
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static String[] ycx() {
        try {
            String[] strArr = ycx;
            if (strArr != null) {
                return strArr;
            }
            JSONObject jSONObjectYcx = sya.ycx();
            if (jSONObjectYcx == null) {
                return ul;
            }
            JSONArray jSONArrayOptJSONArray = jSONObjectYcx.optJSONArray("pkg_prefix_list");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i2, "");
                    if (!TextUtils.isEmpty(strOptString)) {
                        arrayList.add(strOptString);
                    }
                }
                if (!arrayList.isEmpty()) {
                    String[] strArr2 = (String[]) arrayList.toArray(new String[0]);
                    ycx = strArr2;
                    return strArr2;
                }
            }
            return ul;
        } catch (Throwable unused) {
        }
    }

    private static String ycx(String[] strArr, boolean[] zArr) {
        try {
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (zArr[i2]) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(strArr[i2]);
                }
            }
            return sb.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003c A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:4:0x0004, B:7:0x0009, B:8:0x0014, B:10:0x0017, B:12:0x0023, B:15:0x002f, B:18:0x0036, B:20:0x003c, B:22:0x0042, B:23:0x0047, B:24:0x004a, B:25:0x004d), top: B:29:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0042 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:4:0x0004, B:7:0x0009, B:8:0x0014, B:10:0x0017, B:12:0x0023, B:15:0x002f, B:18:0x0036, B:20:0x003c, B:22:0x0042, B:23:0x0047, B:24:0x004a, B:25:0x004d), top: B:29:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x004d A[EDGE_INSN: B:32:0x004d->B:25:0x004d BREAK  A[LOOP:0: B:8:0x0014->B:24:0x004a], SYNTHETIC] */
    private static String ycx(String[] strArr) {
        if (strArr != null) {
            try {
                if (strArr.length > 1) {
                    StringBuilder sb = new StringBuilder();
                    String[] strArrYcx = ycx();
                    boolean z = false;
                    for (int i2 = 1; i2 < strArr.length; i2++) {
                        String strSya = sya(strArr[i2]);
                        if (!TextUtils.isEmpty(strSya)) {
                            String strLud = lud(strSya);
                            if (TextUtils.isEmpty(strLud)) {
                                continue;
                            } else if (!z) {
                                if (zb(strLud, strArrYcx)) {
                                    z = true;
                                    if (!lt(strLud)) {
                                        break;
                                        break;
                                    }
                                    if (sb.length() > 0) {
                                        sb.append('\n');
                                    }
                                    sb.append(strSya);
                                } else {
                                    continue;
                                }
                            } else {
                                if (!lt(strLud)) {
                                    break;
                                }
                                if (sb.length() > 0) {
                                    sb.append('\n');
                                }
                                sb.append(strSya);
                            }
                        }
                    }
                    return sb.toString();
                }
            } catch (Throwable unused) {
            }
        }
        return "";
    }
}
