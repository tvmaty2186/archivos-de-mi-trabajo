package com.bytedance.adsdk.ugeno.sya;

import android.os.Build;
import android.text.TextUtils;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb {
    /* JADX WARN: Code duplicated, block: B:21:0x0043  */
    private static String ycx(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        for (char c : str.toCharArray()) {
            if (Character.isDigit(c)) {
                int numericValue = Character.getNumericValue(c);
                if (numericValue < 0 || numericValue > 9) {
                    sb.append(c);
                } else {
                    sb.append((char) (numericValue + 48));
                }
            } else if (c == 1644) {
                sb.append(',');
            } else if (c == 1643) {
                sb.append('.');
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public static List<sya> zb(BigDecimal bigDecimal, String str, Locale locale, int i2, int i3, int i4) {
        Locale locale2;
        List<sya> listZb;
        if (bigDecimal == null || TextUtils.isEmpty(str) || locale == null) {
            return Collections.EMPTY_LIST;
        }
        String upperCase = str.trim().toUpperCase(Locale.ROOT);
        if (Build.VERSION.SDK_INT >= 30) {
            locale2 = locale;
            listZb = dj.zb(bigDecimal, upperCase, locale2, i2, i3, i4);
        } else {
            locale2 = locale;
            listZb = ycx.zb(bigDecimal, upperCase, locale2, i2, i3, i4);
        }
        if (ycx(locale2)) {
            for (int i5 = 0; i5 < listZb.size(); i5++) {
                sya syaVar = listZb.get(i5);
                String strYcx = ycx(syaVar.zb());
                if (!strYcx.equals(syaVar.zb())) {
                    listZb.set(i5, new sya(syaVar.ycx(), strYcx, syaVar.sya(), syaVar.dj()));
                }
            }
        }
        return listZb;
    }

    private static boolean ycx(Locale locale) {
        if (locale == null) {
            return false;
        }
        return "ar".equalsIgnoreCase(locale.getLanguage());
    }

    public static String ycx(BigDecimal bigDecimal, String str, Locale locale, int i2, int i3, int i4) {
        Locale locale2;
        String strYcx;
        if (bigDecimal != null && !TextUtils.isEmpty(str) && locale != null) {
            String upperCase = str.trim().toUpperCase(Locale.ROOT);
            if (Build.VERSION.SDK_INT >= 30) {
                locale2 = locale;
                strYcx = dj.ycx(bigDecimal, upperCase, locale2, i2, i3, i4);
            } else {
                locale2 = locale;
                strYcx = ycx.ycx(bigDecimal, upperCase, locale2, i2, i3, i4);
            }
            return ycx(locale2) ? ycx(strYcx) : strYcx;
        }
        return "";
    }
}
