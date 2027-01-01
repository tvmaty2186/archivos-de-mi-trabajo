package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzciq {
    public final boolean zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final boolean zzi;
    public final boolean zzj;
    public final boolean zzk;
    public final boolean zzl;
    public final long zzm;
    public final long zzn;

    public zzciq(String str) {
        JSONObject jSONObject = null;
        if (str != null) {
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException unused) {
            }
        }
        this.zza = zza(jSONObject, "aggressive_media_codec_release", zzbjr.zzaC);
        this.zzb = zzb(jSONObject, "byte_buffer_precache_limit", zzbjr.zzn);
        this.zzc = zzb(jSONObject, "exo_cache_buffer_size", zzbjr.zzA);
        this.zzd = zzb(jSONObject, "exo_connect_timeout_millis", zzbjr.zzj);
        zzbji zzbjiVar = zzbjr.zzi;
        if (jSONObject != null) {
            try {
                jSONObject.getString("exo_player_version");
            } catch (JSONException unused2) {
            }
        }
        this.zze = zzb(jSONObject, "exo_read_timeout_millis", zzbjr.zzk);
        this.zzf = zzb(jSONObject, "load_check_interval_bytes", zzbjr.zzl);
        this.zzg = zzb(jSONObject, "player_precache_limit", zzbjr.zzm);
        this.zzh = zzb(jSONObject, "socket_receive_buffer_size", zzbjr.zzo);
        this.zzi = zza(jSONObject, "use_cache_data_source", zzbjr.zzfy);
        zzb(jSONObject, "min_retry_count", zzbjr.zzp);
        this.zzj = zza(jSONObject, "treat_load_exception_as_non_fatal", zzbjr.zzr);
        this.zzk = zza(jSONObject, "enable_multiple_video_playback", zzbjr.zzcK);
        this.zzl = zza(jSONObject, "use_range_http_data_source", zzbjr.zzcM);
        this.zzm = zzc(jSONObject, "range_http_data_source_high_water_mark", zzbjr.zzcN);
        this.zzn = zzc(jSONObject, "range_http_data_source_low_water_mark", zzbjr.zzcO);
    }

    private static final boolean zza(JSONObject jSONObject, String str, zzbji zzbjiVar) {
        boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue();
        if (jSONObject != null) {
            try {
                return jSONObject.getBoolean(str);
            } catch (JSONException unused) {
            }
        }
        return zBooleanValue;
    }

    private static final int zzb(JSONObject jSONObject, String str, zzbji zzbjiVar) {
        if (jSONObject != null) {
            try {
                return jSONObject.getInt(str);
            } catch (JSONException unused) {
            }
        }
        return ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).intValue();
    }

    private static final long zzc(JSONObject jSONObject, String str, zzbji zzbjiVar) {
        if (jSONObject != null) {
            try {
                return jSONObject.getLong(str);
            } catch (JSONException unused) {
            }
        }
        return ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).longValue();
    }
}
