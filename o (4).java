package j$.time.temporal;

import j$.time.format.d0;
import j$.time.format.e0;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public interface o {
    s D(TemporalAccessor temporalAccessor);

    default TemporalAccessor I(Map map, d0 d0Var, e0 e0Var) {
        return null;
    }

    s K();

    long S(TemporalAccessor temporalAccessor);

    Temporal Z(Temporal temporal, long j);

    boolean isDateBased();

    boolean t(TemporalAccessor temporalAccessor);
}
