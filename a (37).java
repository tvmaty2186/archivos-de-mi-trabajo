package org.joda.time.field;

import defpackage.f33;
import defpackage.nd0;
import defpackage.yk7;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DurationFieldType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class a extends nd0 {
    public final long b;
    public final f33 c;

    public a(DateTimeFieldType dateTimeFieldType, long j) {
        super(dateTimeFieldType);
        this.b = j;
        final DurationFieldType durationType = dateTimeFieldType.getDurationType();
        this.c = new BaseDurationField(durationType) { // from class: org.joda.time.field.ImpreciseDateTimeField$LinkedDurationField
            private static final long serialVersionUID = -203813474600094134L;

            @Override // defpackage.f33
            public long add(long j2, int i2) {
                return this.this$0.add(j2, i2);
            }

            @Override // org.joda.time.field.BaseDurationField, defpackage.f33
            public int getDifference(long j2, long j3) {
                return this.this$0.getDifference(j2, j3);
            }

            @Override // defpackage.f33
            public long getDifferenceAsLong(long j2, long j3) {
                return this.this$0.getDifferenceAsLong(j2, j3);
            }

            @Override // defpackage.f33
            public long getMillis(int i2, long j2) {
                return this.this$0.add(j2, i2) - j2;
            }

            @Override // defpackage.f33
            public long getUnitMillis() {
                return this.this$0.b;
            }

            @Override // org.joda.time.field.BaseDurationField, defpackage.f33
            public int getValue(long j2, long j3) {
                return this.this$0.getDifference(j2 + j3, j3);
            }

            @Override // defpackage.f33
            public long getValueAsLong(long j2, long j3) {
                return this.this$0.getDifferenceAsLong(j2 + j3, j3);
            }

            @Override // defpackage.f33
            public boolean isPrecise() {
                return false;
            }

            @Override // defpackage.f33
            public long add(long j2, long j3) {
                return this.this$0.add(j2, j3);
            }

            @Override // defpackage.f33
            public long getMillis(long j2, long j3) {
                return this.this$0.add(j3, j2) - j3;
            }
        };
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getDifference(long j, long j2) {
        return yk7.a0(getDifferenceAsLong(j, j2));
    }

    @Override // defpackage.q22
    public final f33 getDurationField() {
        return this.c;
    }
}
