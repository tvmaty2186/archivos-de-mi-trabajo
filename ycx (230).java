package com.bytedance.adsdk.ugeno.sya;

import defpackage.yz0;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.AttributedCharacterIterator;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Currency;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx {
    private static List<sya> ycx(List<sya> list) {
        sya syaVar;
        sya next;
        ArrayList arrayList = new ArrayList();
        Iterator<sya> it = list.iterator();
        loop0: while (true) {
            syaVar = null;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                next = it.next();
                if ("literal".equals(next.ycx())) {
                    syaVar = next;
                } else {
                    if (syaVar != null) {
                        break;
                    }
                    arrayList.add(next);
                }
            }
            if ("currency".equals(next.ycx())) {
                arrayList.add(new sya("currency", syaVar.zb() + next.zb(), syaVar.sya(), next.dj()));
            } else {
                if (arrayList.isEmpty() || !"currency".equals(((sya) yz0.e(1, arrayList)).ycx())) {
                    arrayList.add(new sya("integer", syaVar.zb(), syaVar.sya(), syaVar.dj()));
                } else {
                    sya syaVar2 = (sya) arrayList.remove(arrayList.size() - 1);
                    arrayList.add(new sya("currency", syaVar2.zb() + syaVar.zb(), syaVar2.sya(), syaVar.dj()));
                }
                arrayList.add(next);
            }
        }
        if (syaVar != null && !arrayList.isEmpty()) {
            sya syaVar3 = (sya) arrayList.remove(arrayList.size() - 1);
            if ("currency".equals(syaVar3.ycx())) {
                arrayList.add(new sya("currency", syaVar3.zb() + syaVar.zb(), syaVar3.sya(), syaVar.dj()));
                return arrayList;
            }
            arrayList.add(syaVar3);
            arrayList.add(new sya("integer", syaVar.zb(), syaVar.sya(), syaVar.dj()));
        }
        return arrayList;
    }

    public static List<sya> zb(BigDecimal bigDecimal, String str, Locale locale, int i2, int i3, int i4) {
        try {
            DecimalFormat decimalFormatYcx = ycx(Currency.getInstance(str), locale, i2, i3, i4);
            return ycx(decimalFormatYcx.format(bigDecimal), decimalFormatYcx.formatToCharacterIterator(bigDecimal));
        } catch (Throwable unused) {
            return Collections.EMPTY_LIST;
        }
    }

    private static DecimalFormat ycx(Currency currency, Locale locale, int i2, int i3, int i4) {
        DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getCurrencyInstance(locale);
        decimalFormat.setCurrency(currency);
        if (i2 == 1) {
            DecimalFormatSymbols decimalFormatSymbols = decimalFormat.getDecimalFormatSymbols();
            decimalFormatSymbols.setCurrencySymbol(currency.getCurrencyCode());
            decimalFormat.setDecimalFormatSymbols(decimalFormatSymbols);
            String pattern = decimalFormat.toPattern();
            if (pattern.contains("¤#") || pattern.contains("¤0")) {
                pattern = pattern.replace("¤#", "¤ #").replace("¤0", "¤ 0");
            }
            if (pattern.contains("#¤") || pattern.contains("0¤")) {
                pattern = pattern.replace("#¤", "# ¤").replace("0¤", "0 ¤");
            }
            if (pattern.contains("¤-#") || pattern.contains("¤-0")) {
                pattern = pattern.replace("¤-#", "¤ -#").replace("¤-0", "¤ -0");
            }
            if (pattern.contains("-¤#") || pattern.contains("-¤0")) {
                pattern = pattern.replace("-¤#", "- ¤#").replace("-¤0", "- ¤0");
            }
            decimalFormat.applyPattern(pattern);
        } else if (i2 == 4) {
            String displayName = currency.getDisplayName(locale);
            try {
                decimalFormat.applyPattern(((android.icu.text.DecimalFormat) android.icu.text.NumberFormat.getInstance(locale, 6)).toPattern().replace("¤¤¤", "¤").replace("¤¤", "¤"));
            } catch (Throwable unused) {
            }
            DecimalFormatSymbols decimalFormatSymbols2 = decimalFormat.getDecimalFormatSymbols();
            decimalFormatSymbols2.setCurrencySymbol(displayName);
            decimalFormat.setDecimalFormatSymbols(decimalFormatSymbols2);
        }
        decimalFormat.setMaximumFractionDigits(i4);
        decimalFormat.setMinimumFractionDigits(0);
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        return decimalFormat;
    }

    private static List<sya> ycx(String str, AttributedCharacterIterator attributedCharacterIterator) {
        String strYcx;
        ArrayList arrayList = new ArrayList();
        String str2 = null;
        int i2 = -1;
        for (int beginIndex = attributedCharacterIterator.getBeginIndex(); beginIndex < attributedCharacterIterator.getEndIndex(); beginIndex++) {
            attributedCharacterIterator.setIndex(beginIndex);
            Set<AttributedCharacterIterator.Attribute> setKeySet = attributedCharacterIterator.getAttributes().keySet();
            if (!setKeySet.isEmpty()) {
                strYcx = ycx((NumberFormat.Field) setKeySet.iterator().next());
            } else {
                strYcx = "literal";
            }
            if (!strYcx.equals(str2)) {
                if (str2 != null) {
                    arrayList.add(new sya(str2, str.substring(i2, beginIndex), i2, beginIndex));
                }
                i2 = beginIndex;
                str2 = strYcx;
            }
        }
        if (str2 != null) {
            arrayList.add(new sya(str2, str.substring(i2, attributedCharacterIterator.getEndIndex()), i2, attributedCharacterIterator.getEndIndex()));
        }
        return ycx(arrayList);
    }

    private static String ycx(NumberFormat.Field field) {
        if (field.equals(NumberFormat.Field.CURRENCY)) {
            return "currency";
        }
        if (field.equals(NumberFormat.Field.INTEGER) || field.equals(NumberFormat.Field.GROUPING_SEPARATOR) || field.equals(NumberFormat.Field.SIGN)) {
            return "integer";
        }
        return (field.equals(NumberFormat.Field.FRACTION) || field.equals(NumberFormat.Field.DECIMAL_SEPARATOR)) ? "fraction" : "integer";
    }

    public static String ycx(BigDecimal bigDecimal, String str, Locale locale, int i2, int i3, int i4) {
        try {
            return ycx(Currency.getInstance(str), locale, i2, i3, i4).format(bigDecimal);
        } catch (Throwable unused) {
            return "";
        }
    }
}
