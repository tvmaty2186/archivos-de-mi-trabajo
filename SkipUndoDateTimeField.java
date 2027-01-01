package org.joda.time.field;

import defpackage.q22;
import defpackage.r61;
import defpackage.yk7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class SkipUndoDateTimeField extends DelegatedDateTimeField {
    private static final long serialVersionUID = -5875876968979L;
    private final r61 iChronology;
    private transient int iMinValue;
    private final int iSkip;

    public SkipUndoDateTimeField(r61 r61Var, q22 q22Var, int i2) {
        super(q22Var);
        this.iChronology = r61Var;
        int minimumValue = super.getMinimumValue();
        if (minimumValue < i2) {
            this.iMinValue = minimumValue + 1;
        } else if (minimumValue == i2 + 1) {
            this.iMinValue = i2;
        } else {
            this.iMinValue = minimumValue;
        }
        this.iSkip = i2;
    }

    private Object readResolve() {
        return getType().getField(this.iChronology);
    }

    @Override // org.joda.time.field.DelegatedDateTimeField, defpackage.q22
    public int get(long j) {
        int i2 = super.get(j);
        return i2 < this.iSkip ? i2 + 1 : i2;
    }

    @Override // org.joda.time.field.DelegatedDateTimeField, defpackage.q22
    public int getMinimumValue() {
        return this.iMinValue;
    }

    @Override // org.joda.time.field.DelegatedDateTimeField, defpackage.q22
    public long set(long j, int i2) {
        yk7.i0(this, i2, this.iMinValue, getMaximumValue());
        if (i2 <= this.iSkip) {
            i2--;
        }
        return super.set(j, i2);
    }

    public SkipUndoDateTimeField(r61 r61Var, q22 q22Var) {
        this(r61Var, q22Var, 0);
    }
}
