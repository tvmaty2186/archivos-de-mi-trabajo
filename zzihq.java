package com.google.android.gms.internal.ads;

import defpackage.zg0;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzihq implements Map.Entry {
    private final Map.Entry zza;

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.zza.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        zzihs zzihsVar = (zzihs) this.zza.getValue();
        if (zzihsVar == null) {
            return null;
        }
        return zzihsVar.zza();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (!(obj instanceof zziii)) {
            zg0.p("Lazy field only supports MessageLite values.");
            return null;
        }
        Map.Entry entry = this.zza;
        zziii zziiiVar = ((zzihs) entry.getValue()).zza;
        entry.setValue(new zzihs((zziii) obj));
        return zziiiVar;
    }

    public final zzihs zza() {
        return (zzihs) this.zza.getValue();
    }
}
