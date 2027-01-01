package io.ktor.util;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-utils"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class StringValuesKt {
    public static final void a(StringValuesBuilder stringValuesBuilder, StringValuesBuilder stringValuesBuilder2) {
        stringValuesBuilder.getClass();
        stringValuesBuilder2.getClass();
        for (Map.Entry entry : stringValuesBuilder2.entries()) {
            stringValuesBuilder.c((List) entry.getValue(), (String) entry.getKey());
        }
    }
}
