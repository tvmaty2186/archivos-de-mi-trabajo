package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class y49 {
    public final HashSet a = new HashSet();

    static {
        Map map = Collections.EMPTY_MAP;
        gf8.m(map, "numbersOfLatencySampledSpans");
        Map map2 = map;
        Map mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(map2));
        Map mapUnmodifiableMap2 = Collections.unmodifiableMap(new HashMap(map2));
        if (mapUnmodifiableMap == null) {
            j2b.o("Null numbersOfLatencySampledSpans");
        } else {
            if (mapUnmodifiableMap2 != null) {
                return;
            }
            j2b.o("Null numbersOfErrorSampledSpans");
        }
    }
}
