package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzpm implements zzpj {
    private static final zzhx<Boolean> zza;

    static {
        zzif zzifVarZza = new zzif(zzhu.zza("com.google.android.gms.measurement")).zzb().zza();
        zzifVarZza.zza("measurement.client.sessions.background_sessions_enabled", true);
        zza = zzifVarZza.zza("measurement.client.sessions.enable_fix_background_engagement", false);
        zzifVarZza.zza("measurement.client.sessions.immediate_start_enabled_foreground", true);
        zzifVarZza.zza("measurement.client.sessions.enable_pause_engagement_in_background", true);
        zzifVarZza.zza("measurement.client.sessions.remove_expired_session_properties_enabled", true);
        zzifVarZza.zza("measurement.client.sessions.session_id_enabled", true);
        zzifVarZza.zza("measurement.id.client.sessions.enable_fix_background_engagement", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.zzpj
    public final boolean zza() {
        return zza.zza().booleanValue();
    }
}
