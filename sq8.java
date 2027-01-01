package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class sq8 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ti1.b(Long.valueOf(ho3.d(obj2).getTimestamp()), Long.valueOf(ho3.d(obj).getTimestamp()));
    }
}
