package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zznq implements zznn {
    private static final zzhx<Boolean> zza;

    static {
        zzif zzifVarZza = new zzif(zzhu.zza("com.google.android.gms.measurement")).zzb().zza();
        zza = zzifVarZza.zza("measurement.service.ad_impression.convert_value_to_double", true);
        zzifVarZza.zza("measurement.client.ad_impression", true);
        zzifVarZza.zza("measurement.service.separate_public_internal_event_blacklisting", true);
        zzifVarZza.zza("measurement.service.ad_impression", true);
    }

    @Override // com.google.android.gms.internal.measurement.zznn
    public final boolean zza() {
        return zza.zza().booleanValue();
    }
}
