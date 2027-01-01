package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class zzgzj<K, V> extends zzgxv<K, V> implements Serializable {
    final transient zzgze<K, ? extends zzgyx<V>> map;
    final transient int size;

    public zzgzj(zzgze zzgzeVar, int i2) {
        this.map = zzgzeVar;
        this.size = i2;
    }

    @Override // com.google.android.gms.internal.ads.zzhaj
    public final int zzd() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgxu, com.google.android.gms.internal.ads.zzhaj
    @Deprecated
    public final boolean zze(Object obj, Object obj2) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzhaj
    @Deprecated
    public final void zzf() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgxu
    public final Set zzh() {
        throw new AssertionError("unreachable");
    }

    @Override // com.google.android.gms.internal.ads.zzgxu
    public final /* synthetic */ Collection zzj() {
        return new zzgzi(this);
    }

    @Override // com.google.android.gms.internal.ads.zzgxu
    public final Map zzl() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.android.gms.internal.ads.zzgxu
    public final boolean zzr(Object obj) {
        return obj != null && super.zzr(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzgxu, com.google.android.gms.internal.ads.zzhaj
    public final /* bridge */ /* synthetic */ Collection zzt() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgxu, com.google.android.gms.internal.ads.zzhaj
    public /* synthetic */ Map zzu() {
        return this.map;
    }
}
