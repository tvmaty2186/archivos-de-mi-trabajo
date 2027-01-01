package io.ktor.http;

import defpackage.ti1;
import defpackage.u06;
import java.util.Comparator;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class RangesKt$mergeRangesKeepOrder$$inlined$sortedBy$1<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ti1.b(Long.valueOf(((u06) obj).a), Long.valueOf(((u06) obj2).a));
    }
}
