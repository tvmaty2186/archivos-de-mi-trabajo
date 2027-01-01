package defpackage;

import com.mbridge.msdk.MBridgeConstans;
import java.io.IOException;
import org.joda.convert.ToString;
import org.joda.time.Duration;
import org.joda.time.Period;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class u0 implements pm8 {
    @Override // java.lang.Comparable
    public int compareTo(pm8 pm8Var) {
        long millis = getMillis();
        long millis2 = pm8Var.getMillis();
        if (millis < millis2) {
            return -1;
        }
        return millis > millis2 ? 1 : 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pm8) && getMillis() == ((pm8) obj).getMillis();
    }

    public int hashCode() {
        long millis = getMillis();
        return (int) (millis ^ (millis >>> 32));
    }

    public boolean isEqual(pm8 pm8Var) {
        if (pm8Var == null) {
            pm8Var = Duration.ZERO;
        }
        return compareTo(pm8Var) == 0;
    }

    public boolean isLongerThan(pm8 pm8Var) {
        if (pm8Var == null) {
            pm8Var = Duration.ZERO;
        }
        return compareTo(pm8Var) > 0;
    }

    public boolean isShorterThan(pm8 pm8Var) {
        if (pm8Var == null) {
            pm8Var = Duration.ZERO;
        }
        return compareTo(pm8Var) < 0;
    }

    public Duration toDuration() {
        return new Duration(getMillis());
    }

    public Period toPeriod() {
        return new Period(getMillis());
    }

    @ToString
    public String toString() {
        long millis = getMillis();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("PT");
        boolean z = millis < 0;
        int i2 = px3.b;
        int i3 = (int) millis;
        try {
            if (i3 == millis) {
                px3.b(stringBuffer, i3);
            } else {
                stringBuffer.append((CharSequence) Long.toString(millis));
            }
            while (true) {
                int i4 = 3;
                if (stringBuffer.length() >= (z ? 7 : 6)) {
                    break;
                }
                if (!z) {
                    i4 = 2;
                }
                stringBuffer.insert(i4, MBridgeConstans.ENDCARD_URL_TYPE_PL);
            }
        } catch (IOException unused) {
        }
        if ((millis / 1000) * 1000 == millis) {
            stringBuffer.setLength(stringBuffer.length() - 3);
        } else {
            stringBuffer.insert(stringBuffer.length() - 3, ".");
        }
        stringBuffer.append('S');
        return stringBuffer.toString();
    }
}
