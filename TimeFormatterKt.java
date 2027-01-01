package io.adjoe.utils;

import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0011\u0010\u0003\u001a\u00020\u0002*\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0006¨\u0006\u0007"}, d2 = {"", "timestampMillis", "", "formatToIso8601WithFractionalSeconds", "(J)Ljava/lang/String;", "Lio/adjoe/utils/Time;", "(Lio/adjoe/utils/Time;)Ljava/lang/String;", "utils_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class TimeFormatterKt {
    public static final Lazy a = a.b(new Function0<TimeZone>() { // from class: io.adjoe.utils.TimeFormatterKt$UTCTimeZone$2
        @Override // kotlin.jvm.functions.Function0
        public final TimeZone invoke() {
            return DesugarTimeZone.getTimeZone("UTC");
        }
    });

    public static final String formatToIso8601WithFractionalSeconds(long j) {
        Date date = new Date(j);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        Object value = a.getValue();
        value.getClass();
        simpleDateFormat.setTimeZone((TimeZone) value);
        String str = simpleDateFormat.format(date);
        str.getClass();
        return str;
    }

    public static final String formatToIso8601WithFractionalSeconds(Time time) {
        time.getClass();
        return formatToIso8601WithFractionalSeconds(time.toMillis());
    }
}
