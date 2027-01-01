package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class zzgzo<K, V> extends zzgzj<K, V> implements zzhaj<K, V> {
    private final transient zzgzl<V> emptySet;
    private transient zzgzl zza;

    public zzgzo(zzgze zzgzeVar, int i2, Comparator comparator) {
        super(zzgzeVar, i2);
        this.emptySet = zzhbc.zza;
    }

    public final zzgzl zza() {
        zzgzl zzgzlVar = this.zza;
        if (zzgzlVar != null) {
            return zzgzlVar;
        }
        zzgzn zzgznVar = new zzgzn(this);
        this.zza = zzgznVar;
        return zzgznVar;
    }
}
