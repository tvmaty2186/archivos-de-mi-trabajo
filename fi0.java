package defpackage;

import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DurationFieldType;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.field.UnsupportedDurationField;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class fi0 extends nd0 {
    public final String b;

    public fi0(String str) {
        super(DateTimeFieldType.era());
        this.b = str;
    }

    @Override // defpackage.q22
    public final int get(long j) {
        return 1;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final String getAsText(int i2, Locale locale) {
        return this.b;
    }

    @Override // defpackage.q22
    public final f33 getDurationField() {
        return UnsupportedDurationField.getInstance(DurationFieldType.eras());
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getMaximumTextLength(Locale locale) {
        return this.b.length();
    }

    @Override // defpackage.q22
    public final int getMaximumValue() {
        return 1;
    }

    @Override // defpackage.q22
    public final int getMinimumValue() {
        return 1;
    }

    @Override // defpackage.q22
    public final f33 getRangeDurationField() {
        return null;
    }

    @Override // defpackage.q22
    public final boolean isLenient() {
        return false;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long roundCeiling(long j) {
        return Long.MAX_VALUE;
    }

    @Override // defpackage.q22
    public final long roundFloor(long j) {
        return Long.MIN_VALUE;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long roundHalfCeiling(long j) {
        return Long.MIN_VALUE;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long roundHalfEven(long j) {
        return Long.MIN_VALUE;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long roundHalfFloor(long j) {
        return Long.MIN_VALUE;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long set(long j, String str, Locale locale) {
        if (this.b.equals(str) || "1".equals(str)) {
            return j;
        }
        throw new IllegalFieldValueException(DateTimeFieldType.era(), str);
    }

    @Override // defpackage.q22
    public final long set(long j, int i2) {
        yk7.i0(this, i2, 1, 1);
        return j;
    }
}
