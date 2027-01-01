package defpackage;

import com.facebook.hermes.intl.IPlatformDateTimeFormatter$DateStyle;
import com.facebook.hermes.intl.IPlatformDateTimeFormatter$TimeStyle;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class bs7 {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[IPlatformDateTimeFormatter$TimeStyle.values().length];
        b = iArr;
        try {
            iArr[IPlatformDateTimeFormatter$TimeStyle.FULL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            b[IPlatformDateTimeFormatter$TimeStyle.LONG.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            b[IPlatformDateTimeFormatter$TimeStyle.MEDIUM.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            b[IPlatformDateTimeFormatter$TimeStyle.SHORT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            b[IPlatformDateTimeFormatter$TimeStyle.UNDEFINED.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        int[] iArr2 = new int[IPlatformDateTimeFormatter$DateStyle.values().length];
        a = iArr2;
        try {
            iArr2[IPlatformDateTimeFormatter$DateStyle.FULL.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            a[IPlatformDateTimeFormatter$DateStyle.LONG.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            a[IPlatformDateTimeFormatter$DateStyle.MEDIUM.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            a[IPlatformDateTimeFormatter$DateStyle.SHORT.ordinal()] = 4;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            a[IPlatformDateTimeFormatter$DateStyle.UNDEFINED.ordinal()] = 5;
        } catch (NoSuchFieldError unused10) {
        }
    }
}
