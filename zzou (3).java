package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzou implements zzor {
    private static final zzhx<Boolean> zza;

    static {
        zzif zzifVarZza = new zzif(zzhu.zza("com.google.android.gms.measurement")).zzb().zza();
        zzifVarZza.zza("measurement.sdk.collection.enable_extend_user_property_size", true);
        zzifVarZza.zza("measurement.sdk.collection.last_deep_link_referrer2", true);
        zza = zzifVarZza.zza("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        zzifVarZza.zza("measurement.id.sdk.collection.last_deep_link_referrer2", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.zzor
    public final boolean zza() {
        return zza.zza().booleanValue();
    }
}
