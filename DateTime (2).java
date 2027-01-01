package com.google.api.client.util;

import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import defpackage.jl5;
import defpackage.p22;
import j$.util.DesugarTimeZone;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class DateTime implements Serializable {
    private static final long serialVersionUID = 1;
    private final boolean dateOnly;
    private final int tzShift;
    private final long value;
    private static final TimeZone GMT = DesugarTimeZone.getTimeZone("GMT");
    private static final String RFC3339_REGEX = "(\\d{4})-(\\d{2})-(\\d{2})([Tt](\\d{2}):(\\d{2}):(\\d{2})(\\.\\d{1,9})?)?([Zz]|([+-])(\\d{2}):(\\d{2}))?";
    private static final Pattern RFC3339_PATTERN = Pattern.compile(RFC3339_REGEX);

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Rfc3339ParseResult implements Serializable {
        private final int nanos;
        private final long seconds;
        private final boolean timeGiven;
        private final Integer tzShift;

        public Rfc3339ParseResult(long j, int i2, boolean z, Integer num, p22 p22Var) {
            this.seconds = j;
            this.nanos = i2;
            this.timeGiven = z;
            this.tzShift = num;
        }

        public static DateTime access$000(Rfc3339ParseResult rfc3339ParseResult) {
            return new DateTime(!rfc3339ParseResult.timeGiven, TimeUnit.SECONDS.toMillis(rfc3339ParseResult.seconds) + (((long) rfc3339ParseResult.nanos) / 1000000), rfc3339ParseResult.tzShift);
        }

        public static SecondsAndNanos access$100(Rfc3339ParseResult rfc3339ParseResult) {
            return new SecondsAndNanos(rfc3339ParseResult.seconds, rfc3339ParseResult.nanos);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class SecondsAndNanos implements Serializable {
        private final int nanos;
        private final long seconds;

        private SecondsAndNanos(long j, int i2) {
            this.seconds = j;
            this.nanos = i2;
        }

        public static SecondsAndNanos ofSecondsAndNanos(long j, int i2) {
            return new SecondsAndNanos(j, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && SecondsAndNanos.class == obj.getClass()) {
                SecondsAndNanos secondsAndNanos = (SecondsAndNanos) obj;
                if (this.seconds == secondsAndNanos.seconds && this.nanos == secondsAndNanos.nanos) {
                    return true;
                }
            }
            return false;
        }

        public int getNanos() {
            return this.nanos;
        }

        public long getSeconds() {
            return this.seconds;
        }

        public int hashCode() {
            return Objects.hash(Long.valueOf(this.seconds), Integer.valueOf(this.nanos));
        }

        public String toString() {
            return String.format("Seconds: %d, Nanos: %d", Long.valueOf(this.seconds), Integer.valueOf(this.nanos));
        }
    }

    public DateTime(boolean z, long j, Integer num) {
        this.dateOnly = z;
        this.value = j;
        this.tzShift = z ? 0 : num == null ? TimeZone.getDefault().getOffset(j) / 60000 : num.intValue();
    }

    private static void appendInt(StringBuilder sb, int i2, int i3) {
        if (i2 < 0) {
            sb.append('-');
            i2 = -i2;
        }
        int i4 = i2;
        while (i4 > 0) {
            i4 /= 10;
            i3--;
        }
        for (int i5 = 0; i5 < i3; i5++) {
            sb.append('0');
        }
        if (i2 != 0) {
            sb.append(i2);
        }
    }

    public static DateTime parseRfc3339(String str) {
        return Rfc3339ParseResult.access$000(parseRfc3339WithNanoSeconds(str));
    }

    public static SecondsAndNanos parseRfc3339ToSecondsAndNanos(String str) {
        return Rfc3339ParseResult.access$100(parseRfc3339WithNanoSeconds(str));
    }

    private static Rfc3339ParseResult parseRfc3339WithNanoSeconds(String str) throws NumberFormatException {
        int i2;
        int i3;
        int i4;
        int i5;
        Integer numValueOf;
        Matcher matcher = RFC3339_PATTERN.matcher(str);
        if (!matcher.matches()) {
            throw new NumberFormatException(jl5.h("Invalid date/time format: ", str));
        }
        int i6 = Integer.parseInt(matcher.group(1));
        int i7 = Integer.parseInt(matcher.group(2)) - 1;
        int i8 = Integer.parseInt(matcher.group(3));
        boolean z = matcher.group(4) != null;
        String strGroup = matcher.group(9);
        boolean z2 = strGroup != null;
        if (z2 && !z) {
            throw new NumberFormatException(jl5.h("Invalid date/time format, cannot specify time zone shift without specifying time: ", str));
        }
        if (z) {
            int i9 = Integer.parseInt(matcher.group(5));
            i3 = Integer.parseInt(matcher.group(6));
            i4 = Integer.parseInt(matcher.group(7));
            if (matcher.group(8) != null) {
                String strSubstring = matcher.group(8).substring(1);
                if (strSubstring.length() < 9) {
                    StringBuilder sb = new StringBuilder(9);
                    sb.append(strSubstring);
                    for (int length = strSubstring.length(); length < 9; length++) {
                        sb.append('0');
                    }
                    strSubstring = sb.toString();
                }
                i5 = Integer.parseInt(strSubstring);
            } else {
                i5 = 0;
            }
            i2 = i9;
        } else {
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(GMT);
        gregorianCalendar.clear();
        gregorianCalendar.set(i6, i7, i8, i2, i3, i4);
        long timeInMillis = gregorianCalendar.getTimeInMillis();
        if (!z || !z2) {
            numValueOf = null;
        } else if (Character.toUpperCase(strGroup.charAt(0)) != 'Z') {
            int i10 = Integer.parseInt(matcher.group(12)) + (Integer.parseInt(matcher.group(11)) * 60);
            if (matcher.group(10).charAt(0) == '-') {
                i10 = -i10;
            }
            timeInMillis -= ((long) i10) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
            numValueOf = Integer.valueOf(i10);
        } else {
            numValueOf = 0;
        }
        return new Rfc3339ParseResult(timeInMillis / 1000, i5, z, numValueOf, null);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DateTime)) {
            return false;
        }
        DateTime dateTime = (DateTime) obj;
        return this.dateOnly == dateTime.dateOnly && this.value == dateTime.value && this.tzShift == dateTime.tzShift;
    }

    public int getTimeZoneShift() {
        return this.tzShift;
    }

    public long getValue() {
        return this.value;
    }

    public int hashCode() {
        return Arrays.hashCode(new long[]{this.value, this.dateOnly ? 1L : 0L, this.tzShift});
    }

    public boolean isDateOnly() {
        return this.dateOnly;
    }

    public String toString() {
        return toStringRfc3339();
    }

    public String toStringRfc3339() {
        StringBuilder sb = new StringBuilder();
        GregorianCalendar gregorianCalendar = new GregorianCalendar(GMT);
        gregorianCalendar.setTimeInMillis((((long) this.tzShift) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) + this.value);
        appendInt(sb, gregorianCalendar.get(1), 4);
        sb.append('-');
        appendInt(sb, gregorianCalendar.get(2) + 1, 2);
        sb.append('-');
        appendInt(sb, gregorianCalendar.get(5), 2);
        if (!this.dateOnly) {
            sb.append('T');
            appendInt(sb, gregorianCalendar.get(11), 2);
            sb.append(':');
            appendInt(sb, gregorianCalendar.get(12), 2);
            sb.append(':');
            appendInt(sb, gregorianCalendar.get(13), 2);
            if (gregorianCalendar.isSet(14)) {
                sb.append('.');
                appendInt(sb, gregorianCalendar.get(14), 3);
            }
            int i2 = this.tzShift;
            if (i2 == 0) {
                sb.append('Z');
            } else {
                if (i2 > 0) {
                    sb.append('+');
                } else {
                    sb.append('-');
                    i2 = -i2;
                }
                appendInt(sb, i2 / 60, 2);
                sb.append(':');
                appendInt(sb, i2 % 60, 2);
            }
        }
        return sb.toString();
    }

    public DateTime(long j) {
        this(false, j, null);
    }

    public DateTime(Date date) {
        this(date.getTime());
    }

    public DateTime(long j, int i2) {
        this(false, j, Integer.valueOf(i2));
    }

    public DateTime(Date date, TimeZone timeZone) {
        this(false, date.getTime(), timeZone == null ? null : Integer.valueOf(timeZone.getOffset(date.getTime()) / 60000));
    }

    public DateTime(String str) {
        DateTime rfc3339 = parseRfc3339(str);
        this.dateOnly = rfc3339.dateOnly;
        this.value = rfc3339.value;
        this.tzShift = rfc3339.tzShift;
    }
}
