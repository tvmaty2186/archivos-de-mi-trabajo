package org.joda.time.chrono;

import defpackage.f33;
import defpackage.h64;
import defpackage.nd0;
import defpackage.yk7;
import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DurationFieldType;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.field.UnsupportedDurationField;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class f extends nd0 {
    public final BasicChronology b;

    public f(BasicChronology basicChronology) {
        super(DateTimeFieldType.era());
        this.b = basicChronology;
    }

    @Override // defpackage.q22
    public final int get(long j) {
        return this.b.getYear(j) <= 0 ? 0 : 1;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final String getAsText(int i2, Locale locale) {
        return h64.b(locale).a[i2];
    }

    @Override // defpackage.q22
    public final f33 getDurationField() {
        return UnsupportedDurationField.getInstance(DurationFieldType.eras());
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getMaximumTextLength(Locale locale) {
        return h64.b(locale).j;
    }

    @Override // defpackage.q22
    public final int getMaximumValue() {
        return 1;
    }

    @Override // defpackage.q22
    public final int getMinimumValue() {
        return 0;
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
        if (get(j) == 0) {
            return this.b.setYear(0L, 1);
        }
        return Long.MAX_VALUE;
    }

    @Override // defpackage.q22
    public final long roundFloor(long j) {
        if (get(j) == 1) {
            return this.b.setYear(0L, 1);
        }
        return Long.MIN_VALUE;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long roundHalfCeiling(long j) {
        return roundFloor(j);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long roundHalfEven(long j) {
        return roundFloor(j);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long roundHalfFloor(long j) {
        return roundFloor(j);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long set(long j, String str, Locale locale) {
        Integer num = (Integer) h64.b(locale).g.get(str);
        if (num != null) {
            return set(j, num.intValue());
        }
        throw new IllegalFieldValueException(DateTimeFieldType.era(), str);
    }

    @Override // defpackage.q22
    public final long set(long j, int i2) {
        yk7.i0(this, i2, 0, 1);
        if (get(j) == i2) {
            return j;
        }
        BasicChronology basicChronology = this.b;
        return basicChronology.setYear(j, -basicChronology.getYear(j));
    }
}
