package com.facebook.hermes.intl;

import android.icu.text.CompactDecimalFormat;
import android.icu.text.DecimalFormat;
import android.icu.text.DecimalFormatSymbols;
import android.icu.text.MeasureFormat;
import android.icu.text.NumberingSystem;
import android.icu.text.UFormat;
import android.icu.util.Currency;
import android.icu.util.Measure;
import android.icu.util.MeasureUnit;
import android.icu.util.ULocale;
import com.tiktok.util.TTConst;
import defpackage.bh7;
import defpackage.e94;
import defpackage.f94;
import defpackage.gs7;
import defpackage.iw6;
import defpackage.jl5;
import defpackage.kh5;
import defpackage.lh5;
import defpackage.ox2;
import defpackage.te6;
import defpackage.xx5;
import defpackage.yk7;
import java.text.AttributedCharacterIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@ox2
public class NumberFormat {
    public static final String[] v = {"acre", "bit", "byte", "celsius", "centimeter", "day", "degree", "fahrenheit", "fluid-ounce", "foot", "gallon", "gigabit", "gigabyte", "gram", "hectare", "hour", "inch", "kilobit", "kilobyte", "kilogram", "kilometer", "liter", "megabit", "megabyte", "meter", "mile", "mile-scandinavian", "milliliter", "millimeter", "millisecond", "minute", "month", "ounce", "percent", "petabyte", "pound", "second", "stone", "terabit", "terabyte", "week", "yard", "year"};
    public final IPlatformNumberFormatter$Style a;
    public final String b;
    public final IPlatformNumberFormatter$CurrencyDisplay c;
    public final IPlatformNumberFormatter$CurrencySign d;
    public final String e;
    public final IPlatformNumberFormatter$UnitDisplay f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f903h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f904i;
    public final int j;
    public final int k;
    public final int l;
    public final IPlatformNumberFormatter$RoundingType m;
    public final IPlatformNumberFormatter$SignDisplay n;
    public final gs7 o;
    public final boolean p;
    public final String q;
    public final IPlatformNumberFormatter$Notation r;
    public final IPlatformNumberFormatter$CompactDisplay s;
    public final xx5 t;
    public final xx5 u;

    /* JADX WARN: Code duplicated, block: B:109:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:117:0x041c  */
    /* JADX WARN: Code duplicated, block: B:121:0x0435  */
    /* JADX WARN: Code duplicated, block: B:124:0x0443  */
    /* JADX WARN: Code duplicated, block: B:127:0x0459  */
    /* JADX WARN: Code duplicated, block: B:130:0x0471  */
    /* JADX WARN: Code duplicated, block: B:137:0x048a  */
    /* JADX WARN: Code duplicated, block: B:139:0x048f  */
    /* JADX WARN: Code duplicated, block: B:141:0x0495  */
    /* JADX WARN: Code duplicated, block: B:143:0x049a  */
    /* JADX WARN: Code duplicated, block: B:148:0x04af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:151:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:154:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:157:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:160:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:162:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:168:0x053a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:173:0x03b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x0518 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x0518 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:? A[LOOP:0: B:158:0x04e0->B:180:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x018d  */
    /* JADX WARN: Code duplicated, block: B:43:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:45:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:48:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:53:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:55:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:56:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:85:0x031f  */
    /* JADX WARN: Code duplicated, block: B:88:0x035d  */
    /* JADX WARN: Code duplicated, block: B:91:0x039f  */
    /* JADX WARN: Code duplicated, block: B:92:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:97:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:98:0x03c8  */
    /* JADX WARN: Instruction removed from duplicated block: B:162:0x04f6, please report this as an issue */
    @ox2
    public NumberFormat(List<String> list, Map<String, Object> map) throws JSRangeErrorException {
        int i2;
        Object objG;
        IPlatformNumberFormatter$Style iPlatformNumberFormatter$Style;
        IPlatformNumberFormatter$Style iPlatformNumberFormatter$Style2;
        IPlatformNumberFormatter$Style iPlatformNumberFormatter$Style3;
        Double dValueOf;
        Double dValueOf2;
        Double dValueOf3;
        Double dValueOf4;
        Object objA;
        Object objA2;
        Object objG2;
        IPlatformNumberFormatter$Notation iPlatformNumberFormatter$Notation;
        IPlatformNumberFormatter$Notation iPlatformNumberFormatter$Notation2;
        xx5 xx5Var;
        String str;
        IPlatformNumberFormatter$Style iPlatformNumberFormatter$Style4;
        IPlatformNumberFormatter$CurrencySign iPlatformNumberFormatter$CurrencySign;
        IPlatformNumberFormatter$Notation iPlatformNumberFormatter$Notation3;
        gs7 gs7Var;
        android.icu.text.NumberFormat numberFormat;
        String name;
        IPlatformNumberFormatter$CurrencyDisplay iPlatformNumberFormatter$CurrencyDisplay;
        int i3;
        int i4;
        int i5;
        android.icu.text.NumberFormat numberFormat2;
        IPlatformNumberFormatter$RoundingType iPlatformNumberFormatter$RoundingType;
        int i6;
        int i7;
        String str2;
        IPlatformNumberFormatter$UnitDisplay iPlatformNumberFormatter$UnitDisplay;
        android.icu.text.NumberFormat numberFormat3;
        DecimalFormat decimalFormat;
        Currency currency;
        android.icu.text.NumberFormat numberFormat4;
        this.b = null;
        this.c = IPlatformNumberFormatter$CurrencyDisplay.SYMBOL;
        this.d = IPlatformNumberFormatter$CurrencySign.STANDARD;
        this.e = null;
        this.g = true;
        this.f903h = -1;
        this.f904i = -1;
        this.j = -1;
        this.k = -1;
        this.l = -1;
        this.n = IPlatformNumberFormatter$SignDisplay.AUTO;
        this.q = null;
        this.r = null;
        this.t = null;
        this.u = null;
        gs7 gs7Var2 = new gs7();
        this.o = gs7Var2;
        Double dValueOf5 = Double.valueOf(0.0d);
        HashMap map2 = new HashMap();
        OptionHelpers$OptionType optionHelpers$OptionType = OptionHelpers$OptionType.STRING;
        Map<String, Object> map3 = map;
        map2.put("localeMatcher", te6.G(map3, "localeMatcher", optionHelpers$OptionType, bh7.a, "best fit"));
        lh5 lh5Var = f94.e;
        Object objG3 = te6.G(map3, "numberingSystem", optionHelpers$OptionType, lh5Var, lh5Var);
        if (!(objG3 instanceof lh5)) {
            String str3 = (String) objG3;
            if (!e94.B(str3.length() - 1, str3)) {
                throw new JSRangeErrorException("Invalid numbering system !");
            }
        }
        map2.put("nu", objG3);
        HashMap mapS = yk7.S(list, map2, Collections.singletonList("nu"));
        xx5 xx5Var2 = (xx5) mapS.get("locale");
        this.t = xx5Var2;
        xx5Var2.a();
        this.u = new xx5(xx5Var2.a);
        Object objA3 = f94.a(mapS, "nu");
        if (objA3 instanceof kh5) {
            this.p = true;
            xx5 xx5Var3 = this.t;
            xx5Var3.a();
            this.q = NumberingSystem.getInstance(xx5Var3.a).getName();
        } else {
            this.p = false;
            this.q = (String) objA3;
        }
        this.a = (IPlatformNumberFormatter$Style) te6.A0(IPlatformNumberFormatter$Style.class, (String) te6.G(map3, "style", optionHelpers$OptionType, new String[]{"decimal", "percent", "currency", "unit"}, "decimal"));
        Object objG4 = te6.G(map3, "currency", optionHelpers$OptionType, lh5Var, lh5Var);
        if (objG4 instanceof lh5) {
            if (this.a == IPlatformNumberFormatter$Style.CURRENCY) {
                throw new JSRangeErrorException("Expected currency style !");
            }
        } else if (!a((String) objG4).matches("^[A-Z][A-Z][A-Z]$")) {
            throw new JSRangeErrorException("Malformed currency code !");
        }
        Object objG5 = te6.G(map3, "currencyDisplay", optionHelpers$OptionType, new String[]{"symbol", "narrowSymbol", "code", "name"}, "symbol");
        Object objG6 = te6.G(map3, "currencySign", optionHelpers$OptionType, new String[]{"accounting", "standard"}, "standard");
        Object objG7 = te6.G(map3, "unit", optionHelpers$OptionType, lh5Var, lh5Var);
        if (!(objG7 instanceof lh5)) {
            i2 = 5;
            String str4 = (String) objG7;
            String[] strArr = v;
            if (Arrays.binarySearch(strArr, str4) < 0) {
                int iIndexOf = str4.indexOf("-per-");
                if (iIndexOf < 0 || str4.indexOf("-per-", iIndexOf + 1) >= 0 || Arrays.binarySearch(strArr, str4.substring(0, iIndexOf)) < 0 || Arrays.binarySearch(strArr, str4.substring(iIndexOf + 5)) < 0) {
                    throw new JSRangeErrorException("Malformed unit identifier !");
                }
            }
            objG = te6.G(map3, "unitDisplay", optionHelpers$OptionType, new String[]{"long", "short", "narrow"}, "short");
            iPlatformNumberFormatter$Style = this.a;
            iPlatformNumberFormatter$Style2 = IPlatformNumberFormatter$Style.CURRENCY;
            if (iPlatformNumberFormatter$Style == iPlatformNumberFormatter$Style2) {
                this.b = a((String) objG4);
                this.c = (IPlatformNumberFormatter$CurrencyDisplay) te6.A0(IPlatformNumberFormatter$CurrencyDisplay.class, (String) objG5);
                this.d = (IPlatformNumberFormatter$CurrencySign) te6.A0(IPlatformNumberFormatter$CurrencySign.class, (String) objG6);
            } else if (iPlatformNumberFormatter$Style == IPlatformNumberFormatter$Style.UNIT) {
                this.e = (String) objG7;
                this.f = (IPlatformNumberFormatter$UnitDisplay) te6.A0(IPlatformNumberFormatter$UnitDisplay.class, (String) objG);
            }
            iPlatformNumberFormatter$Style3 = this.a;
            if (iPlatformNumberFormatter$Style3 == iPlatformNumberFormatter$Style2) {
                try {
                    double defaultFractionDigits = Currency.getInstance(this.b).getDefaultFractionDigits();
                    dValueOf2 = Double.valueOf(defaultFractionDigits);
                    dValueOf = Double.valueOf(defaultFractionDigits);
                } catch (IllegalArgumentException unused) {
                    throw new JSRangeErrorException("Invalid currency code !");
                }
            } else if (iPlatformNumberFormatter$Style3 == IPlatformNumberFormatter$Style.PERCENT) {
                dValueOf2 = dValueOf5;
                dValueOf = dValueOf2;
            } else {
                dValueOf = Double.valueOf(3.0d);
                dValueOf2 = dValueOf5;
            }
            Double d = dValueOf2;
            this.r = (IPlatformNumberFormatter$Notation) te6.A0(IPlatformNumberFormatter$Notation.class, (String) te6.G(map3, "notation", optionHelpers$OptionType, new String[]{"standard", "scientific", "engineering", "compact"}, "standard"));
            Double dValueOf6 = Double.valueOf(20.0d);
            dValueOf3 = Double.valueOf(1.0d);
            dValueOf4 = Double.valueOf(21.0d);
            Double d2 = dValueOf;
            Object objF = te6.F("minimumIntegerDigits", f94.a(map, "minimumIntegerDigits"), dValueOf3, dValueOf4, dValueOf3);
            Object objA4 = f94.a(map, "minimumFractionDigits");
            Object objA5 = f94.a(map, "maximumFractionDigits");
            objA = f94.a(map, "minimumSignificantDigits");
            objA2 = f94.a(map, "maximumSignificantDigits");
            this.f903h = (int) Math.floor(((Double) objF).doubleValue());
            if ((objA instanceof lh5) || !(objA2 instanceof lh5)) {
                this.m = IPlatformNumberFormatter$RoundingType.SIGNIFICANT_DIGITS;
                Object objF2 = te6.F("minimumSignificantDigits", objA, dValueOf3, dValueOf4, dValueOf3);
                Object objF3 = te6.F("maximumSignificantDigits", objA2, objF2, dValueOf4, dValueOf4);
                this.k = (int) Math.floor(((Double) objF2).doubleValue());
                this.l = (int) Math.floor(((Double) objF3).doubleValue());
            } else if ((objA4 instanceof lh5) && (objA5 instanceof lh5)) {
                IPlatformNumberFormatter$Notation iPlatformNumberFormatter$Notation4 = this.r;
                if (iPlatformNumberFormatter$Notation4 == IPlatformNumberFormatter$Notation.COMPACT) {
                    this.m = IPlatformNumberFormatter$RoundingType.COMPACT_ROUNDING;
                } else if (iPlatformNumberFormatter$Notation4 == IPlatformNumberFormatter$Notation.ENGINEERING) {
                    this.m = IPlatformNumberFormatter$RoundingType.FRACTION_DIGITS;
                    this.j = i2;
                } else {
                    this.m = IPlatformNumberFormatter$RoundingType.FRACTION_DIGITS;
                    this.f904i = (int) Math.floor(d.doubleValue());
                    this.j = (int) Math.floor(d2.doubleValue());
                }
            } else {
                this.m = IPlatformNumberFormatter$RoundingType.FRACTION_DIGITS;
                Object objF4 = te6.F("minimumFractionDigits", objA4, dValueOf5, dValueOf6, lh5Var);
                Object objF5 = te6.F("maximumFractionDigits", objA5, dValueOf5, dValueOf6, lh5Var);
                if (objF4 instanceof lh5) {
                    objF4 = Double.valueOf(Math.min(d.doubleValue(), ((Double) objF5).doubleValue()));
                } else if (objF5 instanceof lh5) {
                    objF5 = Double.valueOf(Math.max(d2.doubleValue(), ((Double) objF4).doubleValue()));
                } else if (((Double) objF4).doubleValue() > ((Double) objF5).doubleValue()) {
                    throw new JSRangeErrorException("minimumFractionDigits is greater than maximumFractionDigits");
                }
                this.f904i = (int) Math.floor(((Double) objF4).doubleValue());
                this.j = (int) Math.floor(((Double) objF5).doubleValue());
            }
            objG2 = te6.G(map3, "compactDisplay", optionHelpers$OptionType, new String[]{"short", "long"}, "short");
            iPlatformNumberFormatter$Notation = this.r;
            iPlatformNumberFormatter$Notation2 = IPlatformNumberFormatter$Notation.COMPACT;
            if (iPlatformNumberFormatter$Notation == iPlatformNumberFormatter$Notation2) {
                this.s = (IPlatformNumberFormatter$CompactDisplay) te6.A0(IPlatformNumberFormatter$CompactDisplay.class, (String) objG2);
            }
            this.g = ((Boolean) te6.G(map3, "useGrouping", OptionHelpers$OptionType.BOOLEAN, lh5Var, Boolean.TRUE)).booleanValue();
            this.n = (IPlatformNumberFormatter$SignDisplay) te6.A0(IPlatformNumberFormatter$SignDisplay.class, (String) te6.G(map3, "signDisplay", optionHelpers$OptionType, new String[]{TTConst.TRACK_TYPE_AUTO, "never", "always", "exceptZero"}, TTConst.TRACK_TYPE_AUTO));
            xx5Var = this.t;
            if (this.p) {
                str = "";
            } else {
                str = this.q;
            }
            iPlatformNumberFormatter$Style4 = this.a;
            iPlatformNumberFormatter$CurrencySign = this.d;
            iPlatformNumberFormatter$Notation3 = this.r;
            IPlatformNumberFormatter$CompactDisplay iPlatformNumberFormatter$CompactDisplay = this.s;
            if (!str.isEmpty()) {
                try {
                    if (NumberingSystem.getInstanceByName(str) != null) {
                        throw new JSRangeErrorException("Invalid numbering system: ".concat(str));
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(str);
                    xx5Var.c("nu", arrayList);
                } catch (RuntimeException unused2) {
                    throw new JSRangeErrorException("Invalid numbering system: ".concat(str));
                }
            }
            if (iPlatformNumberFormatter$Notation3 == iPlatformNumberFormatter$Notation2 || !(iPlatformNumberFormatter$Style4 == IPlatformNumberFormatter$Style.DECIMAL || iPlatformNumberFormatter$Style4 == IPlatformNumberFormatter$Style.UNIT)) {
                gs7Var = gs7Var2;
                int initialNumberFormatStyle = iPlatformNumberFormatter$Style4.getInitialNumberFormatStyle(iPlatformNumberFormatter$Notation3, iPlatformNumberFormatter$CurrencySign);
                xx5Var.a();
                numberFormat = android.icu.text.NumberFormat.getInstance(xx5Var.a, initialNumberFormatStyle);
                if (iPlatformNumberFormatter$Notation3 == IPlatformNumberFormatter$Notation.ENGINEERING) {
                    numberFormat.setMaximumIntegerDigits(3);
                }
                gs7Var.b = numberFormat;
                gs7Var.a = numberFormat;
                gs7Var.c = xx5Var;
                gs7Var.d = iPlatformNumberFormatter$Style4;
                numberFormat.setRoundingMode(4);
            } else {
                CompactDecimalFormat.CompactStyle compactStyle = iPlatformNumberFormatter$CompactDisplay == IPlatformNumberFormatter$CompactDisplay.SHORT ? CompactDecimalFormat.CompactStyle.SHORT : CompactDecimalFormat.CompactStyle.LONG;
                xx5Var.a();
                CompactDecimalFormat compactDecimalFormat = CompactDecimalFormat.getInstance(xx5Var.a, compactStyle);
                gs7Var = gs7Var2;
                gs7Var.b = compactDecimalFormat;
                gs7Var.a = compactDecimalFormat;
                gs7Var.c = xx5Var;
                gs7Var.d = iPlatformNumberFormatter$Style4;
                compactDecimalFormat.setRoundingMode(4);
            }
            name = this.b;
            iPlatformNumberFormatter$CurrencyDisplay = this.c;
            if (gs7Var.d == iPlatformNumberFormatter$Style2) {
                currency = Currency.getInstance(name);
                gs7Var.b.setCurrency(currency);
                if (iPlatformNumberFormatter$CurrencyDisplay != IPlatformNumberFormatter$CurrencyDisplay.CODE) {
                    xx5 xx5Var4 = gs7Var.c;
                    xx5Var4.a();
                    name = currency.getName(xx5Var4.a, iPlatformNumberFormatter$CurrencyDisplay.getNameStyle(), (boolean[]) null);
                }
                numberFormat4 = gs7Var.b;
                if (numberFormat4 instanceof DecimalFormat) {
                    DecimalFormat decimalFormat2 = (DecimalFormat) numberFormat4;
                    DecimalFormatSymbols decimalFormatSymbols = decimalFormat2.getDecimalFormatSymbols();
                    decimalFormatSymbols.setCurrencySymbol(name);
                    decimalFormat2.setDecimalFormatSymbols(decimalFormatSymbols);
                }
            }
            gs7Var.b.setGroupingUsed(this.g);
            i3 = this.f903h;
            if (i3 != -1) {
                gs7Var.b.setMinimumIntegerDigits(i3);
            }
            IPlatformNumberFormatter$RoundingType iPlatformNumberFormatter$RoundingType2 = this.m;
            i4 = this.k;
            i5 = this.l;
            numberFormat2 = gs7Var.b;
            if ((numberFormat2 instanceof DecimalFormat) && iPlatformNumberFormatter$RoundingType2 == IPlatformNumberFormatter$RoundingType.SIGNIFICANT_DIGITS) {
                decimalFormat = (DecimalFormat) numberFormat2;
                if (i4 >= 0) {
                    decimalFormat.setMinimumSignificantDigits(i4);
                }
                if (i5 >= 0) {
                    if (i5 >= decimalFormat.getMinimumSignificantDigits()) {
                        throw new JSRangeErrorException("maximumSignificantDigits should be at least equal to minimumSignificantDigits");
                    }
                    decimalFormat.setMaximumSignificantDigits(i5);
                }
                decimalFormat.setSignificantDigitsUsed(true);
            }
            iPlatformNumberFormatter$RoundingType = this.m;
            i6 = this.f904i;
            i7 = this.j;
            if (iPlatformNumberFormatter$RoundingType == IPlatformNumberFormatter$RoundingType.FRACTION_DIGITS) {
                if (i6 >= 0) {
                    gs7Var.b.setMinimumFractionDigits(i6);
                }
                if (i7 >= 0) {
                    gs7Var.b.setMaximumFractionDigits(i7);
                }
                numberFormat3 = gs7Var.b;
                if (numberFormat3 instanceof DecimalFormat) {
                    ((DecimalFormat) numberFormat3).setSignificantDigitsUsed(false);
                }
            }
            gs7Var.a(this.n);
            str2 = this.e;
            iPlatformNumberFormatter$UnitDisplay = this.f;
            if (gs7Var.d == IPlatformNumberFormatter$Style.UNIT) {
                for (MeasureUnit measureUnit : MeasureUnit.getAvailable()) {
                    if (!measureUnit.getSubtype().equals(str2)) {
                        if (measureUnit.getSubtype().equals(measureUnit.getType() + "-" + str2)) {
                        }
                    }
                    gs7Var.e = measureUnit;
                    xx5 xx5Var5 = gs7Var.c;
                    xx5Var5.a();
                    gs7Var.a = MeasureFormat.getInstance(xx5Var5.a, iPlatformNumberFormatter$UnitDisplay.getFormatWidth(), gs7Var.b);
                    return;
                }
                throw new JSRangeErrorException(jl5.h("Unknown unit: ", str2));
            }
        }
        i2 = 5;
        if (this.a == IPlatformNumberFormatter$Style.UNIT) {
            throw new JSRangeErrorException("Expected unit !");
        }
        objG = te6.G(map3, "unitDisplay", optionHelpers$OptionType, new String[]{"long", "short", "narrow"}, "short");
        iPlatformNumberFormatter$Style = this.a;
        iPlatformNumberFormatter$Style2 = IPlatformNumberFormatter$Style.CURRENCY;
        if (iPlatformNumberFormatter$Style == iPlatformNumberFormatter$Style2) {
            this.b = a((String) objG4);
            this.c = (IPlatformNumberFormatter$CurrencyDisplay) te6.A0(IPlatformNumberFormatter$CurrencyDisplay.class, (String) objG5);
            this.d = (IPlatformNumberFormatter$CurrencySign) te6.A0(IPlatformNumberFormatter$CurrencySign.class, (String) objG6);
        } else if (iPlatformNumberFormatter$Style == IPlatformNumberFormatter$Style.UNIT) {
            this.e = (String) objG7;
            this.f = (IPlatformNumberFormatter$UnitDisplay) te6.A0(IPlatformNumberFormatter$UnitDisplay.class, (String) objG);
        }
        iPlatformNumberFormatter$Style3 = this.a;
        if (iPlatformNumberFormatter$Style3 == iPlatformNumberFormatter$Style2) {
            double defaultFractionDigits2 = Currency.getInstance(this.b).getDefaultFractionDigits();
            dValueOf2 = Double.valueOf(defaultFractionDigits2);
            dValueOf = Double.valueOf(defaultFractionDigits2);
        } else if (iPlatformNumberFormatter$Style3 == IPlatformNumberFormatter$Style.PERCENT) {
            dValueOf2 = dValueOf5;
            dValueOf = dValueOf2;
        } else {
            dValueOf = Double.valueOf(3.0d);
            dValueOf2 = dValueOf5;
        }
        Double d3 = dValueOf2;
        this.r = (IPlatformNumberFormatter$Notation) te6.A0(IPlatformNumberFormatter$Notation.class, (String) te6.G(map3, "notation", optionHelpers$OptionType, new String[]{"standard", "scientific", "engineering", "compact"}, "standard"));
        Double dValueOf7 = Double.valueOf(20.0d);
        dValueOf3 = Double.valueOf(1.0d);
        dValueOf4 = Double.valueOf(21.0d);
        Double d4 = dValueOf;
        Object objF6 = te6.F("minimumIntegerDigits", f94.a(map, "minimumIntegerDigits"), dValueOf3, dValueOf4, dValueOf3);
        Object objA6 = f94.a(map, "minimumFractionDigits");
        Object objA7 = f94.a(map, "maximumFractionDigits");
        objA = f94.a(map, "minimumSignificantDigits");
        objA2 = f94.a(map, "maximumSignificantDigits");
        this.f903h = (int) Math.floor(((Double) objF6).doubleValue());
        if (objA instanceof lh5) {
            this.m = IPlatformNumberFormatter$RoundingType.SIGNIFICANT_DIGITS;
            Object objF7 = te6.F("minimumSignificantDigits", objA, dValueOf3, dValueOf4, dValueOf3);
            Object objF8 = te6.F("maximumSignificantDigits", objA2, objF7, dValueOf4, dValueOf4);
            this.k = (int) Math.floor(((Double) objF7).doubleValue());
            this.l = (int) Math.floor(((Double) objF8).doubleValue());
        } else {
            this.m = IPlatformNumberFormatter$RoundingType.SIGNIFICANT_DIGITS;
            Object objF9 = te6.F("minimumSignificantDigits", objA, dValueOf3, dValueOf4, dValueOf3);
            Object objF10 = te6.F("maximumSignificantDigits", objA2, objF9, dValueOf4, dValueOf4);
            this.k = (int) Math.floor(((Double) objF9).doubleValue());
            this.l = (int) Math.floor(((Double) objF10).doubleValue());
        }
        objG2 = te6.G(map3, "compactDisplay", optionHelpers$OptionType, new String[]{"short", "long"}, "short");
        iPlatformNumberFormatter$Notation = this.r;
        iPlatformNumberFormatter$Notation2 = IPlatformNumberFormatter$Notation.COMPACT;
        if (iPlatformNumberFormatter$Notation == iPlatformNumberFormatter$Notation2) {
            this.s = (IPlatformNumberFormatter$CompactDisplay) te6.A0(IPlatformNumberFormatter$CompactDisplay.class, (String) objG2);
        }
        this.g = ((Boolean) te6.G(map3, "useGrouping", OptionHelpers$OptionType.BOOLEAN, lh5Var, Boolean.TRUE)).booleanValue();
        this.n = (IPlatformNumberFormatter$SignDisplay) te6.A0(IPlatformNumberFormatter$SignDisplay.class, (String) te6.G(map3, "signDisplay", optionHelpers$OptionType, new String[]{TTConst.TRACK_TYPE_AUTO, "never", "always", "exceptZero"}, TTConst.TRACK_TYPE_AUTO));
        xx5Var = this.t;
        if (this.p) {
            str = "";
        } else {
            str = this.q;
        }
        iPlatformNumberFormatter$Style4 = this.a;
        iPlatformNumberFormatter$CurrencySign = this.d;
        iPlatformNumberFormatter$Notation3 = this.r;
        IPlatformNumberFormatter$CompactDisplay iPlatformNumberFormatter$CompactDisplay2 = this.s;
        if (!str.isEmpty()) {
            if (NumberingSystem.getInstanceByName(str) != null) {
                throw new JSRangeErrorException("Invalid numbering system: ".concat(str));
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(str);
            xx5Var.c("nu", arrayList2);
        }
        if (iPlatformNumberFormatter$Notation3 == iPlatformNumberFormatter$Notation2) {
            gs7Var = gs7Var2;
            int initialNumberFormatStyle2 = iPlatformNumberFormatter$Style4.getInitialNumberFormatStyle(iPlatformNumberFormatter$Notation3, iPlatformNumberFormatter$CurrencySign);
            xx5Var.a();
            numberFormat = android.icu.text.NumberFormat.getInstance(xx5Var.a, initialNumberFormatStyle2);
            if (iPlatformNumberFormatter$Notation3 == IPlatformNumberFormatter$Notation.ENGINEERING) {
                numberFormat.setMaximumIntegerDigits(3);
            }
            gs7Var.b = numberFormat;
            gs7Var.a = numberFormat;
            gs7Var.c = xx5Var;
            gs7Var.d = iPlatformNumberFormatter$Style4;
            numberFormat.setRoundingMode(4);
        } else {
            gs7Var = gs7Var2;
            int initialNumberFormatStyle3 = iPlatformNumberFormatter$Style4.getInitialNumberFormatStyle(iPlatformNumberFormatter$Notation3, iPlatformNumberFormatter$CurrencySign);
            xx5Var.a();
            numberFormat = android.icu.text.NumberFormat.getInstance(xx5Var.a, initialNumberFormatStyle3);
            if (iPlatformNumberFormatter$Notation3 == IPlatformNumberFormatter$Notation.ENGINEERING) {
                numberFormat.setMaximumIntegerDigits(3);
            }
            gs7Var.b = numberFormat;
            gs7Var.a = numberFormat;
            gs7Var.c = xx5Var;
            gs7Var.d = iPlatformNumberFormatter$Style4;
            numberFormat.setRoundingMode(4);
        }
        name = this.b;
        iPlatformNumberFormatter$CurrencyDisplay = this.c;
        if (gs7Var.d == iPlatformNumberFormatter$Style2) {
            currency = Currency.getInstance(name);
            gs7Var.b.setCurrency(currency);
            if (iPlatformNumberFormatter$CurrencyDisplay != IPlatformNumberFormatter$CurrencyDisplay.CODE) {
                xx5 xx5Var6 = gs7Var.c;
                xx5Var6.a();
                name = currency.getName(xx5Var6.a, iPlatformNumberFormatter$CurrencyDisplay.getNameStyle(), (boolean[]) null);
            }
            numberFormat4 = gs7Var.b;
            if (numberFormat4 instanceof DecimalFormat) {
                DecimalFormat decimalFormat3 = (DecimalFormat) numberFormat4;
                DecimalFormatSymbols decimalFormatSymbols2 = decimalFormat3.getDecimalFormatSymbols();
                decimalFormatSymbols2.setCurrencySymbol(name);
                decimalFormat3.setDecimalFormatSymbols(decimalFormatSymbols2);
            }
        }
        gs7Var.b.setGroupingUsed(this.g);
        i3 = this.f903h;
        if (i3 != -1) {
            gs7Var.b.setMinimumIntegerDigits(i3);
        }
        IPlatformNumberFormatter$RoundingType iPlatformNumberFormatter$RoundingType3 = this.m;
        i4 = this.k;
        i5 = this.l;
        numberFormat2 = gs7Var.b;
        if (numberFormat2 instanceof DecimalFormat) {
            decimalFormat = (DecimalFormat) numberFormat2;
            if (i4 >= 0) {
                decimalFormat.setMinimumSignificantDigits(i4);
            }
            if (i5 >= 0) {
                if (i5 >= decimalFormat.getMinimumSignificantDigits()) {
                    throw new JSRangeErrorException("maximumSignificantDigits should be at least equal to minimumSignificantDigits");
                }
                decimalFormat.setMaximumSignificantDigits(i5);
            }
            decimalFormat.setSignificantDigitsUsed(true);
        }
        iPlatformNumberFormatter$RoundingType = this.m;
        i6 = this.f904i;
        i7 = this.j;
        if (iPlatformNumberFormatter$RoundingType == IPlatformNumberFormatter$RoundingType.FRACTION_DIGITS) {
            if (i6 >= 0) {
                gs7Var.b.setMinimumFractionDigits(i6);
            }
            if (i7 >= 0) {
                gs7Var.b.setMaximumFractionDigits(i7);
            }
            numberFormat3 = gs7Var.b;
            if (numberFormat3 instanceof DecimalFormat) {
                ((DecimalFormat) numberFormat3).setSignificantDigitsUsed(false);
            }
        }
        gs7Var.a(this.n);
        str2 = this.e;
        iPlatformNumberFormatter$UnitDisplay = this.f;
        if (gs7Var.d == IPlatformNumberFormatter$Style.UNIT) {
            while (r2.hasNext()) {
                if (!measureUnit.getSubtype().equals(str2)) {
                    if (measureUnit.getSubtype().equals(measureUnit.getType() + "-" + str2)) {
                    }
                }
                gs7Var.e = measureUnit;
                xx5 xx5Var7 = gs7Var.c;
                xx5Var7.a();
                gs7Var.a = MeasureFormat.getInstance(xx5Var7.a, iPlatformNumberFormatter$UnitDisplay.getFormatWidth(), gs7Var.b);
                return;
            }
            throw new JSRangeErrorException(jl5.h("Unknown unit: ", str2));
        }
    }

    public static String a(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 'a' || cCharAt > 'z') {
                sb.append(cCharAt);
            } else {
                sb.append((char) (cCharAt - ' '));
            }
        }
        return sb.toString();
    }

    @ox2
    public static List<String> supportedLocalesOf(List<String> list, Map<String, Object> map) throws JSRangeErrorException {
        String str = (String) te6.G(map, "localeMatcher", OptionHelpers$OptionType.STRING, bh7.a, "best fit");
        String[] strArr = new String[list.size()];
        return str.equals("best fit") ? Arrays.asList(iw6.k((String[]) list.toArray(strArr))) : Arrays.asList(iw6.I((String[]) list.toArray(strArr)));
    }

    @ox2
    public String format(double d) throws JSRangeErrorException {
        gs7 gs7Var = this.o;
        gs7Var.getClass();
        try {
            try {
                UFormat uFormat = gs7Var.a;
                return (!(uFormat instanceof MeasureFormat) || gs7Var.e == null) ? uFormat.format(Double.valueOf(d)) : uFormat.format(new Measure(Double.valueOf(d), gs7Var.e));
            } catch (RuntimeException unused) {
                return android.icu.text.NumberFormat.getInstance(ULocale.forLanguageTag("en")).format(d);
            }
        } catch (NumberFormatException unused2) {
            return android.icu.text.NumberFormat.getInstance(ULocale.getDefault()).format(d);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    @ox2
    public List<Map<String, String>> formatToParts(double d) throws JSRangeErrorException {
        ArrayList arrayList = new ArrayList();
        gs7 gs7Var = this.o;
        gs7Var.getClass();
        AttributedCharacterIterator toCharacterIterator = "en";
        try {
            try {
                UFormat uFormat = gs7Var.a;
                toCharacterIterator = (!(uFormat instanceof MeasureFormat) || gs7Var.e == null) ? uFormat.formatToCharacterIterator(Double.valueOf(d)) : uFormat.formatToCharacterIterator(new Measure(Double.valueOf(d), gs7Var.e));
            } catch (RuntimeException unused) {
                toCharacterIterator = android.icu.text.NumberFormat.getInstance(ULocale.forLanguageTag("en")).formatToCharacterIterator(Double.valueOf(d));
            }
        } catch (NumberFormatException unused2) {
            toCharacterIterator = android.icu.text.NumberFormat.getInstance(ULocale.getDefault()).formatToCharacterIterator(Double.valueOf(d));
        } catch (Exception unused3) {
            toCharacterIterator = android.icu.text.NumberFormat.getInstance(ULocale.forLanguageTag(toCharacterIterator)).formatToCharacterIterator(Double.valueOf(d));
        }
        StringBuilder sb = new StringBuilder();
        for (char cFirst = toCharacterIterator.first(); cFirst != 65535; cFirst = toCharacterIterator.next()) {
            sb.append(cFirst);
            if (toCharacterIterator.getIndex() + 1 == toCharacterIterator.getRunLimit()) {
                Iterator<AttributedCharacterIterator.Attribute> it = toCharacterIterator.getAttributes().keySet().iterator();
                String str = "literal";
                if (it.hasNext()) {
                    AttributedCharacterIterator.Attribute next = it.next();
                    gs7Var.getClass();
                    if (next == android.icu.text.NumberFormat.Field.SIGN) {
                        str = Double.compare(d, 0.0d) >= 0 ? "plusSign" : "minusSign";
                    } else if (next == android.icu.text.NumberFormat.Field.INTEGER) {
                        str = Double.isNaN(d) ? "nan" : Double.isInfinite(d) ? "infinity" : "integer";
                    } else if (next == android.icu.text.NumberFormat.Field.FRACTION) {
                        str = "fraction";
                    } else if (next == android.icu.text.NumberFormat.Field.EXPONENT) {
                        str = "exponentInteger";
                    } else if (next == android.icu.text.NumberFormat.Field.EXPONENT_SIGN) {
                        str = "exponentMinusSign";
                    } else if (next == android.icu.text.NumberFormat.Field.EXPONENT_SYMBOL) {
                        str = "exponentSeparator";
                    } else if (next == android.icu.text.NumberFormat.Field.DECIMAL_SEPARATOR) {
                        str = "decimal";
                    } else if (next == android.icu.text.NumberFormat.Field.GROUPING_SEPARATOR) {
                        str = "group";
                    } else if (next == android.icu.text.NumberFormat.Field.PERCENT) {
                        str = "percentSign";
                    } else if (next == android.icu.text.NumberFormat.Field.PERMILLE) {
                        str = "permilleSign";
                    } else if (next == android.icu.text.NumberFormat.Field.CURRENCY) {
                        str = "currency";
                    } else if (next.toString().equals("android.icu.text.NumberFormat$Field(compact)")) {
                        str = "compact";
                    }
                }
                String string = sb.toString();
                sb.setLength(0);
                HashMap map = new HashMap();
                map.put("type", str);
                map.put("value", string);
                arrayList.add(map);
            }
        }
        return arrayList;
    }

    @ox2
    public Map<String, Object> resolvedOptions() throws JSRangeErrorException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        xx5 xx5Var = this.u;
        xx5Var.a();
        linkedHashMap.put("locale", xx5Var.a.toLanguageTag());
        linkedHashMap.put("numberingSystem", this.q);
        IPlatformNumberFormatter$Style iPlatformNumberFormatter$Style = this.a;
        linkedHashMap.put("style", iPlatformNumberFormatter$Style.toString());
        if (iPlatformNumberFormatter$Style == IPlatformNumberFormatter$Style.CURRENCY) {
            linkedHashMap.put("currency", this.b);
            linkedHashMap.put("currencyDisplay", this.c.toString());
            linkedHashMap.put("currencySign", this.d.toString());
        } else if (iPlatformNumberFormatter$Style == IPlatformNumberFormatter$Style.UNIT) {
            linkedHashMap.put("unit", this.e);
            linkedHashMap.put("unitDisplay", this.f.toString());
        }
        int i2 = this.f903h;
        if (i2 != -1) {
            linkedHashMap.put("minimumIntegerDigits", Integer.valueOf(i2));
        }
        IPlatformNumberFormatter$RoundingType iPlatformNumberFormatter$RoundingType = IPlatformNumberFormatter$RoundingType.SIGNIFICANT_DIGITS;
        IPlatformNumberFormatter$RoundingType iPlatformNumberFormatter$RoundingType2 = this.m;
        if (iPlatformNumberFormatter$RoundingType2 == iPlatformNumberFormatter$RoundingType) {
            int i3 = this.l;
            if (i3 != -1) {
                linkedHashMap.put("maximumSignificantDigits", Integer.valueOf(i3));
            }
            int i4 = this.k;
            if (i4 != -1) {
                linkedHashMap.put("minimumSignificantDigits", Integer.valueOf(i4));
            }
        } else if (iPlatformNumberFormatter$RoundingType2 == IPlatformNumberFormatter$RoundingType.FRACTION_DIGITS) {
            int i5 = this.f904i;
            if (i5 != -1) {
                linkedHashMap.put("minimumFractionDigits", Integer.valueOf(i5));
            }
            int i6 = this.j;
            if (i6 != -1) {
                linkedHashMap.put("maximumFractionDigits", Integer.valueOf(i6));
            }
        }
        linkedHashMap.put("useGrouping", Boolean.valueOf(this.g));
        IPlatformNumberFormatter$Notation iPlatformNumberFormatter$Notation = this.r;
        linkedHashMap.put("notation", iPlatformNumberFormatter$Notation.toString());
        if (iPlatformNumberFormatter$Notation == IPlatformNumberFormatter$Notation.COMPACT) {
            linkedHashMap.put("compactDisplay", this.s.toString());
        }
        linkedHashMap.put("signDisplay", this.n.toString());
        return linkedHashMap;
    }
}
