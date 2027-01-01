package defpackage;

import java.util.Locale;
import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class i2 {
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
        if (!(obj instanceof i2)) {
            return false;
        }
        i2 i2Var = (i2) obj;
        return get() == i2Var.get() && getFieldType() == i2Var.getFieldType() && yk7.r(getReadablePartial().getChronology(), i2Var.getReadablePartial().getChronology());
    }

    public abstract int get();

    public String getAsShortText(Locale locale) {
        return getField().getAsShortText(getReadablePartial(), get(), locale);
    }

    public String getAsString() {
        return Integer.toString(get());
    }

    public String getAsText(Locale locale) {
        return getField().getAsText(getReadablePartial(), get(), locale);
    }

    public f33 getDurationField() {
        return getField().getDurationField();
    }

    public abstract q22 getField();

    public DateTimeFieldType getFieldType() {
        return getField().getType();
    }

    public int getMaximumShortTextLength(Locale locale) {
        return getField().getMaximumShortTextLength(locale);
    }

    public int getMaximumTextLength(Locale locale) {
        return getField().getMaximumTextLength(locale);
    }

    public int getMaximumValue() {
        return getField().getMaximumValue(getReadablePartial());
    }

    public int getMaximumValueOverall() {
        return getField().getMaximumValue();
    }

    public int getMinimumValue() {
        return getField().getMinimumValue(getReadablePartial());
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

    public abstract xm8 getReadablePartial();

    public int hashCode() {
        return getReadablePartial().getChronology().hashCode() + ((getFieldType().hashCode() + ((get() + 247) * 13)) * 13);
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
        zg0.p("The instant must not be null");
        return 0;
    }
}
