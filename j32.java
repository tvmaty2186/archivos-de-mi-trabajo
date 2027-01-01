package defpackage;

import com.unity3d.services.core.fid.Constants;
import java.text.DateFormatSymbols;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.DateTimeZone;
import org.joda.time.DurationFieldType;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class j32 {
    public static final AtomicReference a = new AtomicReference();

    public static final DateFormatSymbols a(Locale locale) {
        try {
            return (DateFormatSymbols) DateFormatSymbols.class.getMethod(Constants.GET_INSTANCE, Locale.class).invoke(null, locale);
        } catch (Exception unused) {
            return new DateFormatSymbols(locale);
        }
    }

    public static final long b(pm8 pm8Var) {
        if (pm8Var == null) {
            return 0L;
        }
        return pm8Var.getMillis();
    }

    public static final r61 c(rm8 rm8Var) {
        if (rm8Var == null) {
            return ISOChronology.getInstance();
        }
        r61 chronology = rm8Var.getChronology();
        return chronology == null ? ISOChronology.getInstance() : chronology;
    }

    public static final long d(rm8 rm8Var) {
        return rm8Var == null ? System.currentTimeMillis() : rm8Var.getMillis();
    }

    public static final boolean e(xm8 xm8Var) {
        if (xm8Var == null) {
            zg0.p("Partial must not be null");
            return false;
        }
        DurationFieldType type = null;
        for (int i2 = 0; i2 < xm8Var.size(); i2++) {
            q22 field = xm8Var.getField(i2);
            if (i2 > 0 && (field.getRangeDurationField() == null || field.getRangeDurationField().getType() != type)) {
                return false;
            }
            type = field.getDurationField().getType();
        }
        return true;
    }

    public static void f(String str, String str2, LinkedHashMap linkedHashMap) {
        try {
            linkedHashMap.put(str, DateTimeZone.forID(str2));
        } catch (RuntimeException unused) {
        }
    }
}
