package com.google.android.gms.internal.measurement;

import defpackage.zg0;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzkt<K> implements Map.Entry<K, Object> {
    private Map.Entry<K, zzkq> zza;

    private zzkt(Map.Entry<K, zzkq> entry) {
        this.zza = entry;
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.zza.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.zza.getValue() == null) {
            return null;
        }
        throw new NoSuchMethodError();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj instanceof zzlm) {
            return this.zza.getValue().zza((zzlm) obj);
        }
        zg0.p("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        return null;
    }

    public final zzkq zza() {
        return this.zza.getValue();
    }
}
