package org.joda.time;

import defpackage.dv9;
import defpackage.j32;
import defpackage.px3;
import defpackage.rm8;
import defpackage.ru6;
import defpackage.sb8;
import defpackage.u92;
import defpackage.xpa;
import defpackage.xwb;
import defpackage.yk7;
import defpackage.yz0;
import defpackage.zg0;
import j$.util.DesugarTimeZone;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.convert.FromString;
import org.joda.convert.ToString;
import org.joda.time.tz.FixedDateTimeZone;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class DateTimeZone implements Serializable {
    public static final String DEFAULT_TZ_DATA_PATH = "org/joda/time/tz/data";
    private static final int MAX_MILLIS = 86399999;
    private static final long serialVersionUID = 5546345482340108586L;
    private final String iID;
    public static final DateTimeZone UTC = UTCDateTimeZone.INSTANCE;
    private static final AtomicReference<sb8> cProvider = new AtomicReference<>();
    private static final AtomicReference<ru6> cNameProvider = new AtomicReference<>();
    private static final AtomicReference<DateTimeZone> cDefault = new AtomicReference<>();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Stub implements Serializable {
        private static final long serialVersionUID = -6471952376487863581L;
        public transient String a;

        public Stub(String str) {
            this.a = str;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            this.a = objectInputStream.readUTF();
        }

        private Object readResolve() throws ObjectStreamException {
            return DateTimeZone.forID(this.a);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeUTF(this.a);
        }
    }

    public DateTimeZone(String str) {
        if (str != null) {
            this.iID = str;
        } else {
            zg0.p("Id must not be null");
            throw null;
        }
    }

    private static String convertToAsciiNumber(String str) {
        StringBuilder sb = new StringBuilder(str);
        for (int i2 = 0; i2 < sb.length(); i2++) {
            int iDigit = Character.digit(sb.charAt(i2), 10);
            if (iDigit >= 0) {
                sb.setCharAt(i2, (char) (iDigit + 48));
            }
        }
        return sb.toString();
    }

    private static DateTimeZone fixedOffsetZone(String str, int i2) {
        return i2 == 0 ? UTC : new FixedDateTimeZone(str, null, i2, i2);
    }

    @FromString
    public static DateTimeZone forID(String str) {
        if (str == null) {
            return getDefault();
        }
        if (str.equals("UTC")) {
            return UTC;
        }
        DateTimeZone dateTimeZoneA = getProvider().a(str);
        if (dateTimeZoneA != null) {
            return dateTimeZoneA;
        }
        if (str.startsWith(Marker.ANY_NON_NULL_MARKER) || str.startsWith("-")) {
            int offset = parseOffset(str);
            return ((long) offset) == 0 ? UTC : fixedOffsetZone(printOffset(offset), offset);
        }
        zg0.p(yz0.h("The datetime zone id '", str, "' is not recognised"));
        return null;
    }

    public static DateTimeZone forOffsetHours(int i2) throws IllegalArgumentException {
        return forOffsetHoursMinutes(i2, 0);
    }

    public static DateTimeZone forOffsetHoursMinutes(int i2, int i3) throws IllegalArgumentException {
        if (i2 == 0 && i3 == 0) {
            return UTC;
        }
        if (i2 < -23 || i2 > 23) {
            zg0.p(dv9.h("Hours out of range: ", i2));
            return null;
        }
        if (i3 < -59 || i3 > 59) {
            zg0.p(dv9.h("Minutes out of range: ", i3));
            return null;
        }
        if (i2 > 0 && i3 < 0) {
            zg0.p(dv9.h("Positive hours must not have negative minutes: ", i3));
            return null;
        }
        int i4 = i2 * 60;
        try {
            return forOffsetMillis(yk7.V(i4 < 0 ? i4 - Math.abs(i3) : i4 + i3, 60000));
        } catch (ArithmeticException unused) {
            zg0.p("Offset is too large");
            return null;
        }
    }

    public static DateTimeZone forOffsetMillis(int i2) {
        if (i2 >= -86399999 && i2 <= MAX_MILLIS) {
            return fixedOffsetZone(printOffset(i2), i2);
        }
        zg0.p(dv9.h("Millis out of range: ", i2));
        return null;
    }

    public static DateTimeZone forTimeZone(TimeZone timeZone) {
        char cCharAt;
        if (timeZone == null) {
            return getDefault();
        }
        String id = timeZone.getID();
        if (id == null) {
            zg0.p("The TimeZone id must not be null");
            return null;
        }
        if (id.equals("UTC")) {
            return UTC;
        }
        String convertedId = getConvertedId(id);
        sb8 provider = getProvider();
        DateTimeZone dateTimeZoneA = convertedId != null ? provider.a(convertedId) : null;
        if (dateTimeZoneA == null) {
            dateTimeZoneA = provider.a(id);
        }
        if (dateTimeZoneA != null) {
            return dateTimeZoneA;
        }
        if (convertedId != null || (!id.startsWith("GMT+") && !id.startsWith("GMT-"))) {
            zg0.p(yz0.h("The datetime zone id '", id, "' is not recognised"));
            return null;
        }
        String strSubstring = id.substring(3);
        if (strSubstring.length() > 2 && (cCharAt = strSubstring.charAt(1)) > '9' && Character.isDigit(cCharAt)) {
            strSubstring = convertToAsciiNumber(strSubstring);
        }
        int offset = parseOffset(strSubstring);
        return ((long) offset) == 0 ? UTC : fixedOffsetZone(printOffset(offset), offset);
    }

    public static Set<String> getAvailableIDs() {
        return getProvider().b();
    }

    private static String getConvertedId(String str) {
        return (String) a.a.get(str);
    }

    public static DateTimeZone getDefault() {
        DateTimeZone dateTimeZoneForTimeZone = cDefault.get();
        if (dateTimeZoneForTimeZone != null) {
            return dateTimeZoneForTimeZone;
        }
        try {
            String property = System.getProperty("org.joda.time.DateTimeZone.Timezone");
            if (property != null) {
                dateTimeZoneForTimeZone = forID(property);
            }
        } catch (RuntimeException unused) {
        }
        if (dateTimeZoneForTimeZone == null) {
            try {
                dateTimeZoneForTimeZone = forTimeZone(TimeZone.getDefault());
            } catch (IllegalArgumentException unused2) {
            }
        }
        if (dateTimeZoneForTimeZone == null) {
            dateTimeZoneForTimeZone = UTC;
        }
        DateTimeZone dateTimeZone = dateTimeZoneForTimeZone;
        AtomicReference<DateTimeZone> atomicReference = cDefault;
        while (!atomicReference.compareAndSet(null, dateTimeZone)) {
            if (atomicReference.get() != null) {
                return cDefault.get();
            }
        }
        return dateTimeZone;
    }

    private static ru6 getDefaultNameProvider() {
        ru6 ru6Var = null;
        try {
            String property = System.getProperty("org.joda.time.DateTimeZone.NameProvider");
            if (property != null) {
                try {
                    Class<?> cls = Class.forName(property, false, DateTimeZone.class.getClassLoader());
                    if (!ru6.class.isAssignableFrom(cls)) {
                        throw new IllegalArgumentException("System property referred to class that does not implement " + ru6.class);
                    }
                    ru6Var = (ru6) cls.asSubclass(ru6.class).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        } catch (SecurityException unused) {
        }
        if (ru6Var != null) {
            return ru6Var;
        }
        u92 u92Var = new u92();
        u92Var.a = u92.a();
        u92Var.b = u92.a();
        return u92Var;
    }

    private static sb8 getDefaultProvider() {
        try {
            String property = System.getProperty("org.joda.time.DateTimeZone.Provider");
            if (property != null) {
                try {
                    Class<?> cls = Class.forName(property, false, DateTimeZone.class.getClassLoader());
                    if (sb8.class.isAssignableFrom(cls)) {
                        return validateProvider((sb8) cls.asSubclass(sb8.class).getConstructor(null).newInstance(null));
                    }
                    throw new IllegalArgumentException("System property referred to class that does not implement " + sb8.class);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        } catch (SecurityException unused) {
        }
        try {
            String property2 = System.getProperty("org.joda.time.DateTimeZone.Folder");
            if (property2 != null) {
                try {
                    return validateProvider(new xwb(new File(property2)));
                } catch (Exception e2) {
                    throw new RuntimeException(e2);
                }
            }
        } catch (SecurityException unused2) {
        }
        try {
            return validateProvider(new xwb());
        } catch (Exception e3) {
            e3.printStackTrace();
            return new xpa();
        }
    }

    public static ru6 getNameProvider() {
        AtomicReference<ru6> atomicReference = cNameProvider;
        ru6 ru6Var = atomicReference.get();
        if (ru6Var != null) {
            return ru6Var;
        }
        ru6 defaultNameProvider = getDefaultNameProvider();
        while (!atomicReference.compareAndSet(null, defaultNameProvider)) {
            if (atomicReference.get() != null) {
                return cNameProvider.get();
            }
        }
        return defaultNameProvider;
    }

    public static sb8 getProvider() {
        AtomicReference<sb8> atomicReference = cProvider;
        sb8 sb8Var = atomicReference.get();
        if (sb8Var != null) {
            return sb8Var;
        }
        sb8 defaultProvider = getDefaultProvider();
        while (!atomicReference.compareAndSet(null, defaultProvider)) {
            if (atomicReference.get() != null) {
                return cProvider.get();
            }
        }
        return defaultProvider;
    }

    private static int parseOffset(String str) {
        return -((int) a.b.c(str));
    }

    private static String printOffset(int i2) {
        StringBuffer stringBuffer = new StringBuffer();
        if (i2 >= 0) {
            stringBuffer.append('+');
        } else {
            stringBuffer.append('-');
            i2 = -i2;
        }
        int i3 = i2 / 3600000;
        try {
            px3.a(stringBuffer, i3, 2);
        } catch (IOException unused) {
        }
        int i4 = i2 - (i3 * 3600000);
        int i5 = i4 / 60000;
        stringBuffer.append(':');
        try {
            px3.a(stringBuffer, i5, 2);
        } catch (IOException unused2) {
        }
        int i6 = i4 - (i5 * 60000);
        if (i6 == 0) {
            return stringBuffer.toString();
        }
        int i7 = i6 / 1000;
        stringBuffer.append(':');
        try {
            px3.a(stringBuffer, i7, 2);
        } catch (IOException unused3) {
        }
        int i8 = i6 - (i7 * 1000);
        if (i8 == 0) {
            return stringBuffer.toString();
        }
        stringBuffer.append('.');
        try {
            px3.a(stringBuffer, i8, 3);
        } catch (IOException unused4) {
        }
        return stringBuffer.toString();
    }

    public static void setDefault(DateTimeZone dateTimeZone) throws SecurityException {
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            securityManager.checkPermission(new JodaTimePermission("DateTimeZone.setDefault"));
        }
        if (dateTimeZone != null) {
            cDefault.set(dateTimeZone);
        } else {
            zg0.p("The datetime zone must not be null");
        }
    }

    public static void setNameProvider(ru6 ru6Var) throws SecurityException {
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            securityManager.checkPermission(new JodaTimePermission("DateTimeZone.setNameProvider"));
        }
        if (ru6Var == null) {
            ru6Var = getDefaultNameProvider();
        }
        cNameProvider.set(ru6Var);
    }

    public static void setProvider(sb8 sb8Var) throws SecurityException {
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            securityManager.checkPermission(new JodaTimePermission("DateTimeZone.setProvider"));
        }
        if (sb8Var == null) {
            sb8Var = getDefaultProvider();
        } else {
            validateProvider(sb8Var);
        }
        cProvider.set(sb8Var);
    }

    private static sb8 validateProvider(sb8 sb8Var) {
        Set setB = sb8Var.b();
        if (setB == null || setB.size() == 0) {
            zg0.p("The provider doesn't have any available ids");
            return null;
        }
        if (!setB.contains("UTC")) {
            zg0.p("The provider doesn't support UTC");
            return null;
        }
        if (UTC.equals(sb8Var.a("UTC"))) {
            return sb8Var;
        }
        zg0.p("Invalid UTC zone provided");
        return null;
    }

    public long adjustOffset(long j, boolean z) {
        long j2 = j - 10800000;
        long offset = getOffset(j2);
        long offset2 = getOffset(10800000 + j);
        if (offset <= offset2) {
            return j;
        }
        long j3 = offset - offset2;
        long jNextTransition = nextTransition(j2);
        long j4 = jNextTransition - j3;
        long j5 = jNextTransition + j3;
        if (j < j4 || j >= j5) {
            return j;
        }
        if (j - j4 >= j3) {
            return z ? j : j - j3;
        }
        return z ? j + j3 : j;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003d  */
    public long convertLocalToUTC(long j, boolean z) {
        int offset = getOffset(j);
        long j2 = j - ((long) offset);
        int offset2 = getOffset(j2);
        if (offset == offset2 || (!z && offset >= 0)) {
            offset = offset2;
        } else {
            long jNextTransition = nextTransition(j2);
            if (jNextTransition == j2) {
                jNextTransition = Long.MAX_VALUE;
            }
            long j3 = j - ((long) offset2);
            long jNextTransition2 = nextTransition(j3);
            if (jNextTransition == (jNextTransition2 != j3 ? jNextTransition2 : Long.MAX_VALUE)) {
                offset = offset2;
            } else if (z) {
                throw new IllegalInstantException(j, getID());
            }
        }
        long j4 = offset;
        long j5 = j - j4;
        if ((j ^ j5) >= 0 || (j ^ j4) >= 0) {
            return j5;
        }
        throw new ArithmeticException("Subtracting time zone offset caused overflow");
    }

    public long convertUTCToLocal(long j) {
        long offset = getOffset(j);
        long j2 = j + offset;
        if ((j ^ j2) >= 0 || (j ^ offset) < 0) {
            return j2;
        }
        throw new ArithmeticException("Adding time zone offset caused overflow");
    }

    public abstract boolean equals(Object obj);

    @ToString
    public final String getID() {
        return this.iID;
    }

    public long getMillisKeepLocal(DateTimeZone dateTimeZone, long j) {
        if (dateTimeZone == null) {
            dateTimeZone = getDefault();
        }
        DateTimeZone dateTimeZone2 = dateTimeZone;
        return dateTimeZone2 == this ? j : dateTimeZone2.convertLocalToUTC(convertUTCToLocal(j), false, j);
    }

    public String getName(long j, Locale locale) {
        if (locale == null) {
            locale = Locale.getDefault();
        }
        String nameKey = getNameKey(j);
        if (nameKey == null) {
            return this.iID;
        }
        ru6 nameProvider = getNameProvider();
        boolean z = nameProvider instanceof u92;
        String str = this.iID;
        String str2 = null;
        if (z) {
            String[] strArrC = ((u92) nameProvider).c(locale, str, nameKey, isStandardOffset(j));
            if (strArrC != null) {
                str2 = strArrC[1];
            }
        } else {
            String[] strArrB = ((u92) nameProvider).b(locale, str, nameKey);
            if (strArrB != null) {
                str2 = strArrB[1];
            }
        }
        return str2 != null ? str2 : printOffset(getOffset(j));
    }

    public abstract String getNameKey(long j);

    public abstract int getOffset(long j);

    public final int getOffset(rm8 rm8Var) {
        if (rm8Var != null) {
            return getOffset(rm8Var.getMillis());
        }
        AtomicReference atomicReference = j32.a;
        return getOffset(System.currentTimeMillis());
    }

    public int getOffsetFromLocal(long j) {
        int offset = getOffset(j);
        long j2 = j - ((long) offset);
        int offset2 = getOffset(j2);
        if (offset != offset2) {
            if (offset - offset2 < 0) {
                long jNextTransition = nextTransition(j2);
                if (jNextTransition == j2) {
                    jNextTransition = Long.MAX_VALUE;
                }
                long j3 = j - ((long) offset2);
                long jNextTransition2 = nextTransition(j3);
                if (jNextTransition != (jNextTransition2 != j3 ? jNextTransition2 : Long.MAX_VALUE)) {
                    return offset;
                }
            }
        } else if (offset >= 0) {
            long jPreviousTransition = previousTransition(j2);
            if (jPreviousTransition < j2) {
                int offset3 = getOffset(jPreviousTransition);
                if (j2 - jPreviousTransition <= offset3 - offset) {
                    return offset3;
                }
            }
        }
        return offset2;
    }

    public String getShortName(long j, Locale locale) {
        if (locale == null) {
            locale = Locale.getDefault();
        }
        String nameKey = getNameKey(j);
        if (nameKey == null) {
            return this.iID;
        }
        ru6 nameProvider = getNameProvider();
        boolean z = nameProvider instanceof u92;
        String str = this.iID;
        String str2 = null;
        if (z) {
            String[] strArrC = ((u92) nameProvider).c(locale, str, nameKey, isStandardOffset(j));
            if (strArrC != null) {
                str2 = strArrC[0];
            }
        } else {
            String[] strArrB = ((u92) nameProvider).b(locale, str, nameKey);
            if (strArrB != null) {
                str2 = strArrB[0];
            }
        }
        return str2 != null ? str2 : printOffset(getOffset(j));
    }

    public abstract int getStandardOffset(long j);

    public int hashCode() {
        return getID().hashCode() + 57;
    }

    public abstract boolean isFixed();

    public boolean isLocalDateTimeGap(LocalDateTime localDateTime) {
        if (isFixed()) {
            return false;
        }
        try {
            localDateTime.toDateTime(this);
            return false;
        } catch (IllegalInstantException unused) {
            return true;
        }
    }

    public boolean isStandardOffset(long j) {
        return getOffset(j) == getStandardOffset(j);
    }

    public abstract long nextTransition(long j);

    public abstract long previousTransition(long j);

    public String toString() {
        return getID();
    }

    public TimeZone toTimeZone() {
        return DesugarTimeZone.getTimeZone(this.iID);
    }

    public Object writeReplace() throws ObjectStreamException {
        return new Stub(this.iID);
    }

    public final String getName(long j) {
        return getName(j, null);
    }

    public final String getShortName(long j) {
        return getShortName(j, null);
    }

    public long convertLocalToUTC(long j, boolean z, long j2) {
        int offset = getOffset(j2);
        long j3 = j - ((long) offset);
        return getOffset(j3) == offset ? j3 : convertLocalToUTC(j, z);
    }
}
