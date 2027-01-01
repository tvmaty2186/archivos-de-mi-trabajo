package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zznx implements zzny {
    private static final zzhx<Long> zza;

    static {
        zzif zzifVarZza = new zzif(zzhu.zza("com.google.android.gms.measurement")).zzb().zza();
        zzifVarZza.zza("measurement.client.consent_state_v1", true);
        zzifVarZza.zza("measurement.client.3p_consent_state_v1", true);
        zzifVarZza.zza("measurement.service.consent_state_v1_W36", true);
        zza = zzifVarZza.zza("measurement.service.storage_consent_support_version", 203600L);
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zza() {
        return zza.zza().longValue();
    }
}
