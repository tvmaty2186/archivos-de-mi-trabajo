package io.adjoe.utils;

import io.adjoe.joshi.Joshi;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"toJson", "", "Lio/adjoe/joshi/Joshi;", "type", "Ljava/lang/Class;", "value", "", "utils_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class JoshiKt {
    public static final String toJson(Joshi joshi, Class<?> cls, Object obj) {
        joshi.getClass();
        cls.getClass();
        obj.getClass();
        return joshi.adapter((Class) cls).toJson(obj);
    }
}
