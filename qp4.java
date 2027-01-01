package defpackage;

import com.facebook.hermes.intl.IPlatformNumberFormatter$CompactDisplay;
import com.facebook.hermes.intl.IPlatformNumberFormatter$CurrencyDisplay;
import com.facebook.hermes.intl.IPlatformNumberFormatter$CurrencySign;
import com.facebook.hermes.intl.IPlatformNumberFormatter$Notation;
import com.facebook.hermes.intl.IPlatformNumberFormatter$SignDisplay;
import com.facebook.hermes.intl.IPlatformNumberFormatter$Style;
import com.facebook.hermes.intl.IPlatformNumberFormatter$UnitDisplay;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class qp4 {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;
    public static final /* synthetic */ int[] d;
    public static final /* synthetic */ int[] e;
    public static final /* synthetic */ int[] f;
    public static final /* synthetic */ int[] g;

    static {
        int[] iArr = new int[IPlatformNumberFormatter$CurrencySign.values().length];
        g = iArr;
        try {
            iArr[IPlatformNumberFormatter$CurrencySign.ACCOUNTING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            g[IPlatformNumberFormatter$CurrencySign.STANDARD.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[IPlatformNumberFormatter$CurrencyDisplay.values().length];
        f = iArr2;
        try {
            iArr2[IPlatformNumberFormatter$CurrencyDisplay.SYMBOL.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f[IPlatformNumberFormatter$CurrencyDisplay.NARROWSYMBOL.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f[IPlatformNumberFormatter$CurrencyDisplay.CODE.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f[IPlatformNumberFormatter$CurrencyDisplay.NAME.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        int[] iArr3 = new int[IPlatformNumberFormatter$UnitDisplay.values().length];
        e = iArr3;
        try {
            iArr3[IPlatformNumberFormatter$UnitDisplay.SHORT.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            e[IPlatformNumberFormatter$UnitDisplay.NARROW.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            e[IPlatformNumberFormatter$UnitDisplay.LONG.ordinal()] = 3;
        } catch (NoSuchFieldError unused9) {
        }
        int[] iArr4 = new int[IPlatformNumberFormatter$SignDisplay.values().length];
        d = iArr4;
        try {
            iArr4[IPlatformNumberFormatter$SignDisplay.AUTO.ordinal()] = 1;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            d[IPlatformNumberFormatter$SignDisplay.ALWAYS.ordinal()] = 2;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            d[IPlatformNumberFormatter$SignDisplay.NEVER.ordinal()] = 3;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            d[IPlatformNumberFormatter$SignDisplay.EXCEPTZERO.ordinal()] = 4;
        } catch (NoSuchFieldError unused13) {
        }
        int[] iArr5 = new int[IPlatformNumberFormatter$CompactDisplay.values().length];
        c = iArr5;
        try {
            iArr5[IPlatformNumberFormatter$CompactDisplay.SHORT.ordinal()] = 1;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            c[IPlatformNumberFormatter$CompactDisplay.LONG.ordinal()] = 2;
        } catch (NoSuchFieldError unused15) {
        }
        int[] iArr6 = new int[IPlatformNumberFormatter$Notation.values().length];
        b = iArr6;
        try {
            iArr6[IPlatformNumberFormatter$Notation.STANDARD.ordinal()] = 1;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            b[IPlatformNumberFormatter$Notation.SCIENTIFIC.ordinal()] = 2;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            b[IPlatformNumberFormatter$Notation.ENGINEERING.ordinal()] = 3;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            b[IPlatformNumberFormatter$Notation.COMPACT.ordinal()] = 4;
        } catch (NoSuchFieldError unused19) {
        }
        int[] iArr7 = new int[IPlatformNumberFormatter$Style.values().length];
        a = iArr7;
        try {
            iArr7[IPlatformNumberFormatter$Style.DECIMAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            a[IPlatformNumberFormatter$Style.PERCENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            a[IPlatformNumberFormatter$Style.CURRENCY.ordinal()] = 3;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            a[IPlatformNumberFormatter$Style.UNIT.ordinal()] = 4;
        } catch (NoSuchFieldError unused23) {
        }
    }
}
