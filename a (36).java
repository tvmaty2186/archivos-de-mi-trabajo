package org.joda.time.chrono;

import defpackage.g48;
import defpackage.h64;
import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.IllegalFieldValueException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a extends g48 {
    @Override // defpackage.nd0, defpackage.q22
    public final String getAsText(int i2, Locale locale) {
        return h64.b(locale).f[i2];
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getMaximumTextLength(Locale locale) {
        return h64.b(locale).o;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long set(long j, String str, Locale locale) {
        String[] strArr = h64.b(locale).f;
        int length = strArr.length;
        do {
            length--;
            if (length < 0) {
                throw new IllegalFieldValueException(DateTimeFieldType.halfdayOfDay(), str);
            }
        } while (!strArr[length].equalsIgnoreCase(str));
        return set(j, length);
    }
}
