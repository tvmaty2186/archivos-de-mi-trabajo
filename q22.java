package defpackage;

import java.util.Locale;
import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class q22 {
    public int a(long j, int i2) {
        return getMaximumValue(j);
    }

    public abstract long add(long j, int i2);

    public abstract long add(long j, long j2);

    public abstract int[] add(xm8 xm8Var, int i2, int[] iArr, int i3);

    public abstract long addWrapField(long j, int i2);

    public abstract int[] addWrapField(xm8 xm8Var, int i2, int[] iArr, int i3);

    public abstract int[] addWrapPartial(xm8 xm8Var, int i2, int[] iArr, int i3);

    public abstract int get(long j);

    public abstract String getAsShortText(int i2, Locale locale);

    public abstract String getAsShortText(long j);

    public abstract String getAsShortText(long j, Locale locale);

    public abstract String getAsShortText(xm8 xm8Var, int i2, Locale locale);

    public abstract String getAsShortText(xm8 xm8Var, Locale locale);

    public abstract String getAsText(int i2, Locale locale);

    public abstract String getAsText(long j);

    public abstract String getAsText(long j, Locale locale);

    public abstract String getAsText(xm8 xm8Var, int i2, Locale locale);

    public abstract String getAsText(xm8 xm8Var, Locale locale);

    public abstract int getDifference(long j, long j2);

    public abstract long getDifferenceAsLong(long j, long j2);

    public abstract f33 getDurationField();

    public abstract int getLeapAmount(long j);

    public abstract f33 getLeapDurationField();

    public abstract int getMaximumShortTextLength(Locale locale);

    public abstract int getMaximumTextLength(Locale locale);

    public abstract int getMaximumValue();

    public abstract int getMaximumValue(long j);

    public abstract int getMaximumValue(xm8 xm8Var);

    public abstract int getMaximumValue(xm8 xm8Var, int[] iArr);

    public abstract int getMinimumValue();

    public abstract int getMinimumValue(long j);

    public abstract int getMinimumValue(xm8 xm8Var);

    public abstract int getMinimumValue(xm8 xm8Var, int[] iArr);

    public abstract String getName();

    public abstract f33 getRangeDurationField();

    public abstract DateTimeFieldType getType();

    public abstract boolean isLeap(long j);

    public abstract boolean isLenient();

    public abstract boolean isSupported();

    public abstract long remainder(long j);

    public abstract long roundCeiling(long j);

    public abstract long roundFloor(long j);

    public abstract long roundHalfCeiling(long j);

    public abstract long roundHalfEven(long j);

    public abstract long roundHalfFloor(long j);

    public abstract long set(long j, int i2);

    public abstract long set(long j, String str);

    public abstract long set(long j, String str, Locale locale);

    public abstract int[] set(xm8 xm8Var, int i2, int[] iArr, int i3);

    public abstract int[] set(xm8 xm8Var, int i2, int[] iArr, String str, Locale locale);

    public long setExtended(long j, int i2) {
        return set(j, i2);
    }
}
