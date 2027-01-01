package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class dy3 extends ey3 implements Map.Entry {
    public boolean equals(Object obj) {
        return i().equals(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return i().getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return i().getValue();
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return i().hashCode();
    }

    public abstract Map.Entry i();

    public Object setValue(Object obj) {
        return i().setValue(obj);
    }
}
