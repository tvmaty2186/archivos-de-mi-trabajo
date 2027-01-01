package org.joda.time.field;

import defpackage.q22;
import defpackage.yk7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class StrictDateTimeField extends DelegatedDateTimeField {
    private static final long serialVersionUID = 3154803964207950910L;

    public StrictDateTimeField(q22 q22Var) {
        super(q22Var);
    }

    public static q22 getInstance(q22 q22Var) {
        if (q22Var == null) {
            return null;
        }
        if (q22Var instanceof LenientDateTimeField) {
            q22Var = ((LenientDateTimeField) q22Var).getWrappedField();
        }
        return !q22Var.isLenient() ? q22Var : new StrictDateTimeField(q22Var);
    }

    @Override // org.joda.time.field.DelegatedDateTimeField, defpackage.q22
    public final boolean isLenient() {
        return false;
    }

    @Override // org.joda.time.field.DelegatedDateTimeField, defpackage.q22
    public long set(long j, int i2) {
        yk7.i0(this, i2, getMinimumValue(j), getMaximumValue(j));
        return super.set(j, i2);
    }
}
