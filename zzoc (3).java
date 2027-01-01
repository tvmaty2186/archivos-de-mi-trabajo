package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzoc implements zznz {
    private static final zzhx<Boolean> zza;

    static {
        zzif zzifVarZza = new zzif(zzhu.zza("com.google.android.gms.measurement")).zzb().zza();
        zzifVarZza.zza("measurement.set_default_event_parameters_with_backfill.client.dev", false);
        zzifVarZza.zza("measurement.defensively_copy_bundles_validate_default_params", true);
        zzifVarZza.zza("measurement.set_default_event_parameters_with_backfill.service", true);
        zza = zzifVarZza.zza("measurement.set_default_event_parameters.fix_deferred_analytics_collection", false);
        zzifVarZza.zza("measurement.id.set_default_event_parameters.fix_deferred_analytics_collection", 0L);
        zzifVarZza.zza("measurement.set_default_event_parameters.fix_subsequent_launches", true);
    }

    @Override // com.google.android.gms.internal.measurement.zznz
    public final boolean zza() {
        return zza.zza().booleanValue();
    }
}
