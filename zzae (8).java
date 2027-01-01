package com.google.android.gms.internal.common;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
final class zzae extends zzz {
    private final zzah zza;

    public zzae(zzah zzahVar, int i2) {
        super(zzahVar.size(), i2);
        this.zza = zzahVar;
    }

    @Override // com.google.android.gms.internal.common.zzz
    public final Object zza(int i2) {
        return this.zza.get(i2);
    }
}
