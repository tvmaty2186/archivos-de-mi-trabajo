package defpackage;

import com.facebook.hermes.intl.IPlatformDateTimeFormatter$DateStyle;
import com.facebook.hermes.intl.IPlatformDateTimeFormatter$Day;
import com.facebook.hermes.intl.IPlatformDateTimeFormatter$Era;
import com.facebook.hermes.intl.IPlatformDateTimeFormatter$FormatMatcher;
import com.facebook.hermes.intl.IPlatformDateTimeFormatter$Hour;
import com.facebook.hermes.intl.IPlatformDateTimeFormatter$HourCycle;
import com.facebook.hermes.intl.IPlatformDateTimeFormatter$Minute;
import com.facebook.hermes.intl.IPlatformDateTimeFormatter$Month;
import com.facebook.hermes.intl.IPlatformDateTimeFormatter$Second;
import com.facebook.hermes.intl.IPlatformDateTimeFormatter$TimeStyle;
import com.facebook.hermes.intl.IPlatformDateTimeFormatter$TimeZoneName;
import com.facebook.hermes.intl.IPlatformDateTimeFormatter$WeekDay;
import com.facebook.hermes.intl.IPlatformDateTimeFormatter$Year;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class pp4 {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;
    public static final /* synthetic */ int[] d;
    public static final /* synthetic */ int[] e;
    public static final /* synthetic */ int[] f;
    public static final /* synthetic */ int[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int[] f3897h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int[] f3898i;
    public static final /* synthetic */ int[] j;
    public static final /* synthetic */ int[] k;
    public static final /* synthetic */ int[] l;
    public static final /* synthetic */ int[] m;

    static {
        int[] iArr = new int[IPlatformDateTimeFormatter$TimeStyle.values().length];
        m = iArr;
        try {
            iArr[IPlatformDateTimeFormatter$TimeStyle.FULL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            m[IPlatformDateTimeFormatter$TimeStyle.LONG.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            m[IPlatformDateTimeFormatter$TimeStyle.MEDIUM.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            m[IPlatformDateTimeFormatter$TimeStyle.SHORT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            m[IPlatformDateTimeFormatter$TimeStyle.UNDEFINED.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        int[] iArr2 = new int[IPlatformDateTimeFormatter$DateStyle.values().length];
        l = iArr2;
        try {
            iArr2[IPlatformDateTimeFormatter$DateStyle.FULL.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            l[IPlatformDateTimeFormatter$DateStyle.LONG.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            l[IPlatformDateTimeFormatter$DateStyle.MEDIUM.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            l[IPlatformDateTimeFormatter$DateStyle.SHORT.ordinal()] = 4;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            l[IPlatformDateTimeFormatter$DateStyle.UNDEFINED.ordinal()] = 5;
        } catch (NoSuchFieldError unused10) {
        }
        int[] iArr3 = new int[IPlatformDateTimeFormatter$TimeZoneName.values().length];
        k = iArr3;
        try {
            iArr3[IPlatformDateTimeFormatter$TimeZoneName.LONG.ordinal()] = 1;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            k[IPlatformDateTimeFormatter$TimeZoneName.LONGOFFSET.ordinal()] = 2;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            k[IPlatformDateTimeFormatter$TimeZoneName.LONGGENERIC.ordinal()] = 3;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            k[IPlatformDateTimeFormatter$TimeZoneName.SHORT.ordinal()] = 4;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            k[IPlatformDateTimeFormatter$TimeZoneName.SHORTOFFSET.ordinal()] = 5;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            k[IPlatformDateTimeFormatter$TimeZoneName.SHORTGENERIC.ordinal()] = 6;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            k[IPlatformDateTimeFormatter$TimeZoneName.UNDEFINED.ordinal()] = 7;
        } catch (NoSuchFieldError unused17) {
        }
        int[] iArr4 = new int[IPlatformDateTimeFormatter$Second.values().length];
        j = iArr4;
        try {
            iArr4[IPlatformDateTimeFormatter$Second.NUMERIC.ordinal()] = 1;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            j[IPlatformDateTimeFormatter$Second.DIGIT2.ordinal()] = 2;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            j[IPlatformDateTimeFormatter$Second.UNDEFINED.ordinal()] = 3;
        } catch (NoSuchFieldError unused20) {
        }
        int[] iArr5 = new int[IPlatformDateTimeFormatter$Minute.values().length];
        f3898i = iArr5;
        try {
            iArr5[IPlatformDateTimeFormatter$Minute.NUMERIC.ordinal()] = 1;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            f3898i[IPlatformDateTimeFormatter$Minute.DIGIT2.ordinal()] = 2;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            f3898i[IPlatformDateTimeFormatter$Minute.UNDEFINED.ordinal()] = 3;
        } catch (NoSuchFieldError unused23) {
        }
        int[] iArr6 = new int[IPlatformDateTimeFormatter$Hour.values().length];
        f3897h = iArr6;
        try {
            iArr6[IPlatformDateTimeFormatter$Hour.NUMERIC.ordinal()] = 1;
        } catch (NoSuchFieldError unused24) {
        }
        try {
            f3897h[IPlatformDateTimeFormatter$Hour.DIGIT2.ordinal()] = 2;
        } catch (NoSuchFieldError unused25) {
        }
        try {
            f3897h[IPlatformDateTimeFormatter$Hour.UNDEFINED.ordinal()] = 3;
        } catch (NoSuchFieldError unused26) {
        }
        int[] iArr7 = new int[IPlatformDateTimeFormatter$Day.values().length];
        g = iArr7;
        try {
            iArr7[IPlatformDateTimeFormatter$Day.NUMERIC.ordinal()] = 1;
        } catch (NoSuchFieldError unused27) {
        }
        try {
            g[IPlatformDateTimeFormatter$Day.DIGIT2.ordinal()] = 2;
        } catch (NoSuchFieldError unused28) {
        }
        try {
            g[IPlatformDateTimeFormatter$Day.UNDEFINED.ordinal()] = 3;
        } catch (NoSuchFieldError unused29) {
        }
        int[] iArr8 = new int[IPlatformDateTimeFormatter$Month.values().length];
        f = iArr8;
        try {
            iArr8[IPlatformDateTimeFormatter$Month.NUMERIC.ordinal()] = 1;
        } catch (NoSuchFieldError unused30) {
        }
        try {
            f[IPlatformDateTimeFormatter$Month.DIGIT2.ordinal()] = 2;
        } catch (NoSuchFieldError unused31) {
        }
        try {
            f[IPlatformDateTimeFormatter$Month.LONG.ordinal()] = 3;
        } catch (NoSuchFieldError unused32) {
        }
        try {
            f[IPlatformDateTimeFormatter$Month.SHORT.ordinal()] = 4;
        } catch (NoSuchFieldError unused33) {
        }
        try {
            f[IPlatformDateTimeFormatter$Month.NARROW.ordinal()] = 5;
        } catch (NoSuchFieldError unused34) {
        }
        try {
            f[IPlatformDateTimeFormatter$Month.UNDEFINED.ordinal()] = 6;
        } catch (NoSuchFieldError unused35) {
        }
        int[] iArr9 = new int[IPlatformDateTimeFormatter$Year.values().length];
        e = iArr9;
        try {
            iArr9[IPlatformDateTimeFormatter$Year.NUMERIC.ordinal()] = 1;
        } catch (NoSuchFieldError unused36) {
        }
        try {
            e[IPlatformDateTimeFormatter$Year.DIGIT2.ordinal()] = 2;
        } catch (NoSuchFieldError unused37) {
        }
        try {
            e[IPlatformDateTimeFormatter$Year.UNDEFINED.ordinal()] = 3;
        } catch (NoSuchFieldError unused38) {
        }
        int[] iArr10 = new int[IPlatformDateTimeFormatter$Era.values().length];
        d = iArr10;
        try {
            iArr10[IPlatformDateTimeFormatter$Era.LONG.ordinal()] = 1;
        } catch (NoSuchFieldError unused39) {
        }
        try {
            d[IPlatformDateTimeFormatter$Era.SHORT.ordinal()] = 2;
        } catch (NoSuchFieldError unused40) {
        }
        try {
            d[IPlatformDateTimeFormatter$Era.NARROW.ordinal()] = 3;
        } catch (NoSuchFieldError unused41) {
        }
        try {
            d[IPlatformDateTimeFormatter$Era.UNDEFINED.ordinal()] = 4;
        } catch (NoSuchFieldError unused42) {
        }
        int[] iArr11 = new int[IPlatformDateTimeFormatter$WeekDay.values().length];
        c = iArr11;
        try {
            iArr11[IPlatformDateTimeFormatter$WeekDay.LONG.ordinal()] = 1;
        } catch (NoSuchFieldError unused43) {
        }
        try {
            c[IPlatformDateTimeFormatter$WeekDay.SHORT.ordinal()] = 2;
        } catch (NoSuchFieldError unused44) {
        }
        try {
            c[IPlatformDateTimeFormatter$WeekDay.NARROW.ordinal()] = 3;
        } catch (NoSuchFieldError unused45) {
        }
        try {
            c[IPlatformDateTimeFormatter$WeekDay.UNDEFINED.ordinal()] = 4;
        } catch (NoSuchFieldError unused46) {
        }
        int[] iArr12 = new int[IPlatformDateTimeFormatter$HourCycle.values().length];
        b = iArr12;
        try {
            iArr12[IPlatformDateTimeFormatter$HourCycle.H11.ordinal()] = 1;
        } catch (NoSuchFieldError unused47) {
        }
        try {
            b[IPlatformDateTimeFormatter$HourCycle.H12.ordinal()] = 2;
        } catch (NoSuchFieldError unused48) {
        }
        try {
            b[IPlatformDateTimeFormatter$HourCycle.H23.ordinal()] = 3;
        } catch (NoSuchFieldError unused49) {
        }
        try {
            b[IPlatformDateTimeFormatter$HourCycle.H24.ordinal()] = 4;
        } catch (NoSuchFieldError unused50) {
        }
        try {
            b[IPlatformDateTimeFormatter$HourCycle.UNDEFINED.ordinal()] = 5;
        } catch (NoSuchFieldError unused51) {
        }
        int[] iArr13 = new int[IPlatformDateTimeFormatter$FormatMatcher.values().length];
        a = iArr13;
        try {
            iArr13[IPlatformDateTimeFormatter$FormatMatcher.BESTFIT.ordinal()] = 1;
        } catch (NoSuchFieldError unused52) {
        }
        try {
            a[IPlatformDateTimeFormatter$FormatMatcher.BASIC.ordinal()] = 2;
        } catch (NoSuchFieldError unused53) {
        }
    }
}
