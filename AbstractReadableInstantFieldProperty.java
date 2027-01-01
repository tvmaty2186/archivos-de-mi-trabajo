package org.joda.time.field;

import defpackage.f33;
import defpackage.j32;
import defpackage.q22;
import defpackage.r61;
import defpackage.rm8;
import defpackage.xm8;
import defpackage.yk7;
import defpackage.zg0;
import java.io.Serializable;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.DateTimeFieldType;
import org.joda.time.Interval;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractReadableInstantFieldProperty implements Serializable {
    private static final long serialVersionUID = 1971226328211649661L;

    public int compareTo(rm8 rm8Var) {
        if (rm8Var == null) {
            zg0.p("The instant must not be null");
            return 0;
        }
        int i2 = get();
        int i3 = rm8Var.get(getFieldType());
        if (i2 < i3) {
            return -1;
        }
        return i2 > i3 ? 1 : 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractReadableInstantFieldProperty)) {
            return false;
        }
        AbstractReadableInstantFieldProperty abstractReadableInstantFieldProperty = (AbstractReadableInstantFieldProperty) obj;
        return get() == abstractReadableInstantFieldProperty.get() && getFieldType().equals(abstractReadableInstantFieldProperty.getFieldType()) && yk7.r(getChronology(), abstractReadableInstantFieldProperty.getChronology());
    }

    public int get() {
        return getField().get(getMillis());
    }

    public String getAsShortText(Locale locale) {
        return getField().getAsShortText(getMillis(), locale);
    }

    public String getAsString() {
        return Integer.toString(get());
    }

    public String getAsText(Locale locale) {
        return getField().getAsText(getMillis(), locale);
    }

    public r61 getChronology() {
        throw new UnsupportedOperationException("The method getChronology() was added in v1.4 and needs to be implemented by subclasses of AbstractReadableInstantFieldProperty");
    }

    public int getDifference(rm8 rm8Var) {
        if (rm8Var != null) {
            return getField().getDifference(getMillis(), rm8Var.getMillis());
        }
        q22 field = getField();
        long millis = getMillis();
        AtomicReference atomicReference = j32.a;
        return field.getDifference(millis, System.currentTimeMillis());
    }

    public long getDifferenceAsLong(rm8 rm8Var) {
        if (rm8Var != null) {
            return getField().getDifferenceAsLong(getMillis(), rm8Var.getMillis());
        }
        q22 field = getField();
        long millis = getMillis();
        AtomicReference atomicReference = j32.a;
        return field.getDifferenceAsLong(millis, System.currentTimeMillis());
    }

    public f33 getDurationField() {
        return getField().getDurationField();
    }

    public abstract q22 getField();

    public DateTimeFieldType getFieldType() {
        return getField().getType();
    }

    public int getLeapAmount() {
        return getField().getLeapAmount(getMillis());
    }

    public f33 getLeapDurationField() {
        return getField().getLeapDurationField();
    }

    public int getMaximumShortTextLength(Locale locale) {
        return getField().getMaximumShortTextLength(locale);
    }

    public int getMaximumTextLength(Locale locale) {
        return getField().getMaximumTextLength(locale);
    }

    public int getMaximumValue() {
        return getField().getMaximumValue(getMillis());
    }

    public int getMaximumValueOverall() {
        return getField().getMaximumValue();
    }

    public abstract long getMillis();

    public int getMinimumValue() {
        return getField().getMinimumValue(getMillis());
    }

    public int getMinimumValueOverall() {
        return getField().getMinimumValue();
    }

    public String getName() {
        return getField().getName();
    }

    public f33 getRangeDurationField() {
        return getField().getRangeDurationField();
    }

    public int hashCode() {
        return getChronology().hashCode() + getFieldType().hashCode() + (get() * 17);
    }

    public boolean isLeap() {
        return getField().isLeap(getMillis());
    }

    public long remainder() {
        return getField().remainder(getMillis());
    }

    public Interval toInterval() {
        q22 field = getField();
        long jRoundFloor = field.roundFloor(getMillis());
        return new Interval(jRoundFloor, field.add(jRoundFloor, 1), getChronology());
    }

    public String toString() {
        return "Property[" + getName() + "]";
    }

    public String getAsShortText() {
        return getAsShortText(null);
    }

    public String getAsText() {
        return getAsText(null);
    }

    public int compareTo(xm8 xm8Var) {
        if (xm8Var != null) {
            int i2 = get();
            int i3 = xm8Var.get(getFieldType());
            if (i2 < i3) {
                return -1;
            }
            return i2 > i3 ? 1 : 0;
        }
        zg0.p("The partial must not be null");
        return 0;
    }
}
