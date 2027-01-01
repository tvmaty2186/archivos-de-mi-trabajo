package kotlin.time;

import defpackage.d33;
import defpackage.ff2;
import defpackage.n0;
import defpackage.oi1;
import defpackage.zca;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lkotlin/time/AbstractDoubleTimeSource;", "Lzca;", "n0", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
@ff2
public abstract class AbstractDoubleTimeSource implements zca {
    @Override // defpackage.zca
    public final oi1 a() {
        double dB = b();
        d33.b.getClass();
        return new n0(dB, this, 0L, null);
    }

    public abstract double b();
}
