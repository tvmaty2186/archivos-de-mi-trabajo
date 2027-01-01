package com.bytedance.adsdk.ugeno.sya;

import android.icu.number.FormattedNumber;
import android.icu.number.LocalizedNumberFormatter;
import android.icu.number.Notation;
import android.icu.number.NumberFormatter;
import android.icu.number.Precision;
import android.icu.text.NumberFormat;
import android.icu.util.Currency;
import android.os.Build;
import defpackage.l2c;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.AttributedCharacterIterator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class dj {
    private static FormattedNumber sya(BigDecimal bigDecimal, String str, Locale locale, int i2, int i3, int i4) {
        LocalizedNumberFormatter localizedNumberFormatterE;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 30) {
            return null;
        }
        Currency currency = Currency.getInstance(str);
        Notation notationSimple = Notation.simple();
        if (i3 == 1) {
            notationSimple = Notation.simple();
        } else if (i3 == 2) {
            notationSimple = i5 == 30 ? Notation.simple() : Notation.compactShort();
        }
        LocalizedNumberFormatter localizedNumberFormatterE2 = l2c.e(l2c.e(l2c.e(l2c.e(NumberFormatter.withLocale(locale).unit(currency)).notation(notationSimple)).precision(Precision.maxFraction(i4))).roundingMode(RoundingMode.HALF_UP));
        if (i2 == 1) {
            localizedNumberFormatterE = l2c.e(localizedNumberFormatterE2.unitWidth(NumberFormatter.UnitWidth.ISO_CODE));
        } else if (i2 != 3) {
            localizedNumberFormatterE = i2 != 4 ? l2c.e(localizedNumberFormatterE2.unitWidth(NumberFormatter.UnitWidth.SHORT)) : l2c.e(localizedNumberFormatterE2.unitWidth(NumberFormatter.UnitWidth.FULL_NAME));
        } else {
            localizedNumberFormatterE = l2c.e(localizedNumberFormatterE2.unitWidth(NumberFormatter.UnitWidth.NARROW));
        }
        return localizedNumberFormatterE.format(bigDecimal);
    }

    private static List<sya> ycx(List<sya> list) {
        if (list == null || list.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        sya syaVar = list.get(0);
        sya syaVar2 = new sya(syaVar.ycx(), syaVar.zb(), syaVar.sya(), syaVar.dj());
        for (int i3 = 1; i3 < list.size(); i3++) {
            sya syaVar3 = list.get(i3);
            boolean z = syaVar2.dj() == syaVar3.sya();
            boolean zEquals = syaVar2.ycx().equals(syaVar3.ycx());
            boolean z2 = (syaVar2.ycx().equals("currency") && syaVar3.ycx().equals("literal")) || (syaVar2.ycx().equals("literal") && syaVar3.ycx().equals("currency"));
            boolean z3 = (syaVar2.ycx().equals("compact") && syaVar3.ycx().equals("literal")) || (syaVar2.ycx().equals("literal") && syaVar3.ycx().equals("compact"));
            if (z && (zEquals || z2 || z3)) {
                syaVar2.ycx(z2 ? "currency" : z3 ? "compact" : syaVar2.ycx());
                syaVar2.zb(syaVar2.zb() + syaVar3.zb());
                syaVar2.ycx(syaVar3.dj());
            } else {
                arrayList.add(syaVar2);
                syaVar2 = new sya(syaVar3.ycx(), syaVar3.zb(), syaVar3.sya(), syaVar3.dj());
            }
        }
        arrayList.add(syaVar2);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            sya syaVar4 = (sya) obj;
            if (!"literal".equals(syaVar4.ycx())) {
                arrayList2.add(syaVar4);
            }
        }
        return arrayList2;
    }

    public static List<sya> zb(BigDecimal bigDecimal, String str, Locale locale, int i2, int i3, int i4) {
        try {
            FormattedNumber formattedNumberSya = sya(bigDecimal, str, locale, i2, i3, i4);
            if (formattedNumberSya != null) {
                return ycx(formattedNumberSya);
            }
        } catch (Throwable unused) {
        }
        return Collections.EMPTY_LIST;
    }

    private static List<sya> ycx(FormattedNumber formattedNumber) {
        NumberFormat.Field field;
        if (Build.VERSION.SDK_INT < 30) {
            return Collections.EMPTY_LIST;
        }
        if (formattedNumber == null) {
            return Collections.EMPTY_LIST;
        }
        String string = formattedNumber.toString();
        if (string.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        AttributedCharacterIterator characterIterator = formattedNumber.toCharacterIterator();
        ArrayList arrayList = new ArrayList();
        int beginIndex = characterIterator.getBeginIndex();
        while (beginIndex < characterIterator.getEndIndex()) {
            characterIterator.setIndex(beginIndex);
            int runStart = characterIterator.getRunStart();
            int runLimit = characterIterator.getRunLimit();
            Iterator<AttributedCharacterIterator.Attribute> it = characterIterator.getAttributes().keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    field = null;
                    break;
                }
                AttributedCharacterIterator.Attribute next = it.next();
                if (next instanceof NumberFormat.Field) {
                    field = (NumberFormat.Field) next;
                    break;
                }
            }
            arrayList.add(new sya(ycx(field), string.substring(runStart, runLimit), runStart, runLimit));
            beginIndex = runLimit;
        }
        return ycx(arrayList);
    }

    private static String ycx(NumberFormat.Field field) {
        if (field == null) {
            return "literal";
        }
        if (field.toString().toLowerCase().contains("compact")) {
            return "compact";
        }
        if (field.equals(NumberFormat.Field.CURRENCY)) {
            return "currency";
        }
        if (!field.equals(NumberFormat.Field.INTEGER) && !field.equals(NumberFormat.Field.GROUPING_SEPARATOR) && !field.equals(NumberFormat.Field.SIGN)) {
            if (!field.equals(NumberFormat.Field.FRACTION) && !field.equals(NumberFormat.Field.DECIMAL_SEPARATOR)) {
                return "literal";
            }
            return "fraction";
        }
        return "integer";
    }

    public static String ycx(BigDecimal bigDecimal, String str, Locale locale, int i2, int i3, int i4) {
        try {
            FormattedNumber formattedNumberSya = sya(bigDecimal, str, locale, i2, i3, i4);
            if (formattedNumberSya != null) {
                return formattedNumberSya.toString();
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }
}
