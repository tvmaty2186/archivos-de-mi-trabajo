package io.ktor.util.date;

import j$.util.DesugarTimeZone;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-utils"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DateJvmKt {
    public static final TimeZone a = DesugarTimeZone.getTimeZone("GMT");

    public static final GMTDate a(int i2, int i3, int i4, int i5, Month month, int i6) {
        month.getClass();
        Calendar calendar = Calendar.getInstance(a, Locale.ROOT);
        calendar.getClass();
        calendar.set(1, i6);
        calendar.set(2, month.ordinal());
        calendar.set(5, i5);
        calendar.set(11, i4);
        calendar.set(12, i3);
        calendar.set(13, i2);
        calendar.set(14, 0);
        return c(calendar, null);
    }

    public static final GMTDate b(Long l) {
        Calendar calendar = Calendar.getInstance(a, Locale.ROOT);
        calendar.getClass();
        return c(calendar, l);
    }

    public static final GMTDate c(Calendar calendar, Long l) {
        if (l != null) {
            calendar.setTimeInMillis(l.longValue());
        }
        int i2 = calendar.get(16) + calendar.get(15);
        int i3 = calendar.get(13);
        int i4 = calendar.get(12);
        int i5 = calendar.get(11);
        int i6 = (calendar.get(7) + 5) % 7;
        WeekDay.INSTANCE.getClass();
        WeekDay weekDay = (WeekDay) WeekDay.getEntries().get(i6);
        int i7 = calendar.get(5);
        int i8 = calendar.get(6);
        Month.Companion companion = Month.INSTANCE;
        int i9 = calendar.get(2);
        companion.getClass();
        return new GMTDate(i3, i4, i5, weekDay, i7, i8, (Month) Month.getEntries().get(i9), calendar.get(1), calendar.getTimeInMillis() + ((long) i2));
    }
}
