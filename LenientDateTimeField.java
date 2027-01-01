package org.joda.time.field;

import defpackage.q22;
import defpackage.r61;
import defpackage.yk7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class LenientDateTimeField extends DelegatedDateTimeField {
    private static final long serialVersionUID = 8714085824173290599L;
    private final r61 iBase;

    public LenientDateTimeField(q22 q22Var, r61 r61Var) {
        super(q22Var);
        this.iBase = r61Var;
    }

    public static q22 getInstance(q22 q22Var, r61 r61Var) {
        if (q22Var == null) {
            return null;
        }
        if (q22Var instanceof StrictDateTimeField) {
            q22Var = ((StrictDateTimeField) q22Var).getWrappedField();
        }
        return q22Var.isLenient() ? q22Var : new LenientDateTimeField(q22Var, r61Var);
    }

    @Override // org.joda.time.field.DelegatedDateTimeField, defpackage.q22
    public final boolean isLenient() {
        return true;
    }

    @Override // org.joda.time.field.DelegatedDateTimeField, defpackage.q22
    public long set(long j, int i2) {
        return this.iBase.getZone().convertLocalToUTC(getType().getField(this.iBase.withUTC()).add(this.iBase.getZone().convertUTCToLocal(j), yk7.Z(i2, get(j))), false, j);
    }
}
