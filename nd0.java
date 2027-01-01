package defpackage;

import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.IllegalFieldValueException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class nd0 extends q22 {
    public final DateTimeFieldType a;

    public nd0(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType != null) {
            this.a = dateTimeFieldType;
        } else {
            zg0.p("The type must not be null");
            throw null;
        }
    }

    @Override // defpackage.q22
    public int[] add(xm8 xm8Var, int i2, int[] iArr, int i3) {
        if (i3 == 0) {
            return iArr;
        }
        q22 field = null;
        while (i3 > 0) {
            int maximumValue = getMaximumValue(xm8Var, iArr);
            long j = iArr[i2] + i3;
            if (j <= maximumValue) {
                iArr[i2] = (int) j;
                break;
            }
            if (field == null) {
                if (i2 == 0) {
                    zg0.p("Maximum value exceeded for add");
                    return null;
                }
                field = xm8Var.getField(i2 - 1);
                if (getRangeDurationField().getType() != field.getDurationField().getType()) {
                    zg0.p("Fields invalid for add");
                    return null;
                }
            }
            i3 -= (maximumValue + 1) - iArr[i2];
            iArr = field.add(xm8Var, i2 - 1, iArr, 1);
            iArr[i2] = getMinimumValue(xm8Var, iArr);
        }
        while (i3 < 0) {
            int minimumValue = getMinimumValue(xm8Var, iArr);
            long j2 = iArr[i2] + i3;
            if (j2 >= minimumValue) {
                iArr[i2] = (int) j2;
                break;
            }
            if (field == null) {
                if (i2 == 0) {
                    zg0.p("Maximum value exceeded for add");
                    return null;
                }
                field = xm8Var.getField(i2 - 1);
                if (getRangeDurationField().getType() != field.getDurationField().getType()) {
                    zg0.p("Fields invalid for add");
                    return null;
                }
            }
            i3 -= (minimumValue - 1) - iArr[i2];
            iArr = field.add(xm8Var, i2 - 1, iArr, -1);
            iArr[i2] = getMaximumValue(xm8Var, iArr);
        }
        set(xm8Var, i2, iArr, iArr[i2]);
        return iArr;
    }

    @Override // defpackage.q22
    public long addWrapField(long j, int i2) {
        return set(j, yk7.y(get(j), i2, getMinimumValue(j), getMaximumValue(j)));
    }

    @Override // defpackage.q22
    public final int[] addWrapPartial(xm8 xm8Var, int i2, int[] iArr, int i3) {
        if (i3 == 0) {
            return iArr;
        }
        q22 field = null;
        while (i3 > 0) {
            int maximumValue = getMaximumValue(xm8Var, iArr);
            int i4 = iArr[i2];
            long j = i4 + i3;
            if (j <= maximumValue) {
                iArr[i2] = (int) j;
                break;
            }
            if (field == null) {
                if (i2 == 0) {
                    i3 -= (maximumValue + 1) - i4;
                    iArr[i2] = getMinimumValue(xm8Var, iArr);
                } else {
                    field = xm8Var.getField(i2 - 1);
                    if (getRangeDurationField().getType() != field.getDurationField().getType()) {
                        zg0.p("Fields invalid for add");
                        return null;
                    }
                }
            }
            i3 -= (maximumValue + 1) - iArr[i2];
            iArr = field.addWrapPartial(xm8Var, i2 - 1, iArr, 1);
            iArr[i2] = getMinimumValue(xm8Var, iArr);
        }
        while (i3 < 0) {
            int minimumValue = getMinimumValue(xm8Var, iArr);
            int i5 = iArr[i2];
            long j2 = i5 + i3;
            if (j2 >= minimumValue) {
                iArr[i2] = (int) j2;
                break;
            }
            if (field == null) {
                if (i2 == 0) {
                    i3 -= (minimumValue - 1) - i5;
                    iArr[i2] = getMaximumValue(xm8Var, iArr);
                } else {
                    field = xm8Var.getField(i2 - 1);
                    if (getRangeDurationField().getType() != field.getDurationField().getType()) {
                        zg0.p("Fields invalid for add");
                        return null;
                    }
                }
            }
            i3 -= (minimumValue - 1) - iArr[i2];
            iArr = field.addWrapPartial(xm8Var, i2 - 1, iArr, -1);
            iArr[i2] = getMaximumValue(xm8Var, iArr);
        }
        set(xm8Var, i2, iArr, iArr[i2]);
        return iArr;
    }

    public int b(String str, Locale locale) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            throw new IllegalFieldValueException(this.a, str);
        }
    }

    @Override // defpackage.q22
    public final String getAsShortText(xm8 xm8Var, Locale locale) {
        return getAsShortText(xm8Var.get(this.a), locale);
    }

    @Override // defpackage.q22
    public final String getAsText(xm8 xm8Var, Locale locale) {
        return getAsText(xm8Var.get(this.a), locale);
    }

    @Override // defpackage.q22
    public int getDifference(long j, long j2) {
        return getDurationField().getDifference(j, j2);
    }

    @Override // defpackage.q22
    public long getDifferenceAsLong(long j, long j2) {
        return getDurationField().getDifferenceAsLong(j, j2);
    }

    @Override // defpackage.q22
    public int getLeapAmount(long j) {
        return 0;
    }

    @Override // defpackage.q22
    public f33 getLeapDurationField() {
        return null;
    }

    @Override // defpackage.q22
    public int getMaximumShortTextLength(Locale locale) {
        return getMaximumTextLength(locale);
    }

    @Override // defpackage.q22
    public int getMaximumTextLength(Locale locale) {
        int maximumValue = getMaximumValue();
        if (maximumValue >= 0) {
            if (maximumValue < 10) {
                return 1;
            }
            if (maximumValue < 100) {
                return 2;
            }
            if (maximumValue < 1000) {
                return 3;
            }
        }
        return Integer.toString(maximumValue).length();
    }

    @Override // defpackage.q22
    public int getMaximumValue(long j) {
        return getMaximumValue();
    }

    @Override // defpackage.q22
    public int getMinimumValue(long j) {
        return getMinimumValue();
    }

    @Override // defpackage.q22
    public final String getName() {
        return this.a.getName();
    }

    @Override // defpackage.q22
    public final DateTimeFieldType getType() {
        return this.a;
    }

    @Override // defpackage.q22
    public boolean isLeap(long j) {
        return false;
    }

    @Override // defpackage.q22
    public final boolean isSupported() {
        return true;
    }

    @Override // defpackage.q22
    public long remainder(long j) {
        return j - roundFloor(j);
    }

    @Override // defpackage.q22
    public long roundCeiling(long j) {
        long jRoundFloor = roundFloor(j);
        return jRoundFloor != j ? add(jRoundFloor, 1) : j;
    }

    @Override // defpackage.q22
    public long roundHalfCeiling(long j) {
        long jRoundFloor = roundFloor(j);
        long jRoundCeiling = roundCeiling(j);
        return jRoundCeiling - j <= j - jRoundFloor ? jRoundCeiling : jRoundFloor;
    }

    @Override // defpackage.q22
    public long roundHalfEven(long j) {
        long jRoundFloor = roundFloor(j);
        long jRoundCeiling = roundCeiling(j);
        long j2 = j - jRoundFloor;
        long j3 = jRoundCeiling - j;
        return (j2 >= j3 && (j3 < j2 || (get(jRoundCeiling) & 1) == 0)) ? jRoundCeiling : jRoundFloor;
    }

    @Override // defpackage.q22
    public long roundHalfFloor(long j) {
        long jRoundFloor = roundFloor(j);
        long jRoundCeiling = roundCeiling(j);
        return j - jRoundFloor <= jRoundCeiling - j ? jRoundFloor : jRoundCeiling;
    }

    @Override // defpackage.q22
    public final int[] set(xm8 xm8Var, int i2, int[] iArr, int i3) {
        yk7.i0(this, i3, getMinimumValue(xm8Var, iArr), getMaximumValue(xm8Var, iArr));
        iArr[i2] = i3;
        while (true) {
            i2++;
            if (i2 >= xm8Var.size()) {
                return iArr;
            }
            q22 field = xm8Var.getField(i2);
            if (iArr[i2] > field.getMaximumValue(xm8Var, iArr)) {
                iArr[i2] = field.getMaximumValue(xm8Var, iArr);
            }
            if (iArr[i2] < field.getMinimumValue(xm8Var, iArr)) {
                iArr[i2] = field.getMinimumValue(xm8Var, iArr);
            }
        }
    }

    public final String toString() {
        return "DateTimeField[" + this.a.getName() + ']';
    }

    @Override // defpackage.q22
    public int getMaximumValue(xm8 xm8Var) {
        return getMaximumValue();
    }

    @Override // defpackage.q22
    public int getMinimumValue(xm8 xm8Var) {
        return getMinimumValue();
    }

    @Override // defpackage.q22
    public int getMaximumValue(xm8 xm8Var, int[] iArr) {
        return getMaximumValue(xm8Var);
    }

    @Override // defpackage.q22
    public int getMinimumValue(xm8 xm8Var, int[] iArr) {
        return getMinimumValue(xm8Var);
    }

    @Override // defpackage.q22
    public String getAsShortText(long j, Locale locale) {
        return getAsShortText(get(j), locale);
    }

    @Override // defpackage.q22
    public String getAsText(long j, Locale locale) {
        return getAsText(get(j), locale);
    }

    @Override // defpackage.q22
    public final String getAsShortText(long j) {
        return getAsShortText(j, (Locale) null);
    }

    @Override // defpackage.q22
    public final String getAsText(long j) {
        return getAsText(j, (Locale) null);
    }

    @Override // defpackage.q22
    public final String getAsShortText(xm8 xm8Var, int i2, Locale locale) {
        return getAsShortText(i2, locale);
    }

    @Override // defpackage.q22
    public final String getAsText(xm8 xm8Var, int i2, Locale locale) {
        return getAsText(i2, locale);
    }

    @Override // defpackage.q22
    public String getAsShortText(int i2, Locale locale) {
        return getAsText(i2, locale);
    }

    @Override // defpackage.q22
    public String getAsText(int i2, Locale locale) {
        return Integer.toString(i2);
    }

    @Override // defpackage.q22
    public int[] addWrapField(xm8 xm8Var, int i2, int[] iArr, int i3) {
        set(xm8Var, i2, iArr, yk7.y(iArr[i2], i3, getMinimumValue(xm8Var), getMaximumValue(xm8Var)));
        return iArr;
    }

    @Override // defpackage.q22
    public long set(long j, String str, Locale locale) {
        return set(j, b(str, locale));
    }

    @Override // defpackage.q22
    public final long set(long j, String str) {
        return set(j, str, null);
    }

    @Override // defpackage.q22
    public final int[] set(xm8 xm8Var, int i2, int[] iArr, String str, Locale locale) {
        set(xm8Var, i2, iArr, b(str, locale));
        return iArr;
    }

    @Override // defpackage.q22
    public long add(long j, long j2) {
        return getDurationField().add(j, j2);
    }

    @Override // defpackage.q22
    public long add(long j, int i2) {
        return getDurationField().add(j, i2);
    }
}
