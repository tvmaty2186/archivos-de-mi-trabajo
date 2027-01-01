package defpackage;

import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.chrono.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class i64 extends c {
    @Override // defpackage.nd0
    public final int b(String str, Locale locale) {
        Integer num = (Integer) h64.b(locale).f2912i.get(str);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalFieldValueException(DateTimeFieldType.monthOfYear(), str);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final String getAsShortText(int i2, Locale locale) {
        return h64.b(locale).e[i2];
    }

    @Override // defpackage.nd0, defpackage.q22
    public final String getAsText(int i2, Locale locale) {
        return h64.b(locale).d[i2];
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getMaximumShortTextLength(Locale locale) {
        return h64.b(locale).n;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getMaximumTextLength(Locale locale) {
        return h64.b(locale).m;
    }
}
