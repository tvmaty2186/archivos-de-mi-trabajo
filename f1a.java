package defpackage;

import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.b0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class f1a extends b0 implements cv9 {
    public f1a(int i2) {
        super(1, Integer.MAX_VALUE, BufferOverflow.DROP_OLDEST);
        e(Integer.valueOf(i2));
    }

    @Override // defpackage.cv9
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.f3514h;
            objArr.getClass();
            numValueOf = Integer.valueOf(((Number) objArr[((int) ((this.f3515i + ((long) ((int) ((o() + ((long) this.k)) - this.f3515i)))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return numValueOf;
    }

    public final void v(int i2) {
        synchronized (this) {
            Object[] objArr = this.f3514h;
            objArr.getClass();
            e(Integer.valueOf(((Number) objArr[((int) ((this.f3515i + ((long) ((int) ((o() + ((long) this.k)) - this.f3515i)))) - 1)) & (objArr.length - 1)]).intValue() + i2));
        }
    }
}
