package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfuy {
    private final zzeaw zza;

    public zzfuy(zzeaw zzeawVar, Context context) {
        this.zza = zzeawVar;
    }

    private final void zzv(String str, long j, @Nullable String str2, @Nullable String str3, AdFormat adFormat, int i2, int i3, int i4, String str4) {
        zzeav zzeavVarZza = this.zza.zza();
        zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, str);
        zzeavVarZza.zzc("pat", Long.toString(j));
        zzeavVarZza.zzc("ad_format", adFormat.name().toLowerCase(Locale.ENGLISH));
        zzeavVarZza.zzc("max_ads", Integer.toString(i2));
        zzeavVarZza.zzc("cache_size", Integer.toString(i3));
        zzeavVarZza.zzc("pas", Integer.toString(i4));
        zzeavVarZza.zzc("pv", "2");
        zzeavVarZza.zzc("ad_unit_id", str3);
        zzeavVarZza.zzc("pid", str2);
        zzeavVarZza.zzd();
    }

    private final void zzw(@Nullable String str, String str2, long j, int i2, int i3, @Nullable String str3, @Nullable zzfvf zzfvfVar, String str4) {
        zzeav zzeavVarZza = this.zza.zza();
        zzeavVarZza.zzc(str2, Long.toString(j));
        if (zzfvfVar != null) {
            zzeavVarZza.zzc("ad_unit_id", zzfvfVar.zza());
            zzeavVarZza.zzc("ad_format", zzfvfVar.zzb());
            zzeavVarZza.zzc("pid", zzfvfVar.zzc());
        }
        zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, str);
        if (str3 != null) {
            zzeavVarZza.zzc("gqi", str3);
        }
        if (i2 >= 0) {
            zzeavVarZza.zzc("max_ads", Integer.toString(i2));
        }
        if (i3 >= 0) {
            zzeavVarZza.zzc("cache_size", Integer.toString(i3));
        }
        zzeavVarZza.zzc("pv", str4);
        zzeavVarZza.zzd();
    }

    private final void zzx(String str, long j, String str2, String str3, @Nullable AdFormat adFormat, int i2, int i3, int i4, int i5, int i6) {
        zzeav zzeavVarZza = this.zza.zza();
        zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, str);
        zzeavVarZza.zzc("pat", Long.toString(j));
        zzeavVarZza.zzc("pid", str2);
        zzeavVarZza.zzc("ad_unit_id", str3);
        zzeavVarZza.zzc("max_ads", Integer.toString(i2));
        zzeavVarZza.zzc("cache_size", Integer.toString(i3));
        zzeavVarZza.zzc("tpcnt", Integer.toString(i5));
        zzeavVarZza.zzc("mpl", Integer.toString(i6));
        if (adFormat != null) {
            zzeavVarZza.zzc("ad_format", adFormat.name().toLowerCase(Locale.ENGLISH));
        }
        if (i4 > 0) {
            zzeavVarZza.zzc("nptr", Integer.toString(i4));
        }
        zzeavVarZza.zzd();
    }

    public final void zza(int i2, long j, zzfvf zzfvfVar, String str) {
        zzeav zzeavVarZza = this.zza.zza();
        zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, "start_preload");
        zzeavVarZza.zzc("sp_ts", Long.toString(j));
        zzeavVarZza.zzc("ad_format", zzfvfVar.zzb());
        zzeavVarZza.zzc("ad_unit_id", zzfvfVar.zza());
        zzeavVarZza.zzc("pid", zzfvfVar.zzc());
        zzeavVarZza.zzc("max_ads", Integer.toString(i2));
        zzeavVarZza.zzc("pv", str);
        zzeavVarZza.zzd();
    }

    public final void zzb(Map map, long j, String str) {
        zzeav zzeavVarZza = this.zza.zza();
        zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, "start_preload");
        zzeavVarZza.zzc("sp_ts", Long.toString(j));
        zzeavVarZza.zzc("pv", "1");
        for (AdFormat adFormat : map.keySet()) {
            String strValueOf = String.valueOf(adFormat.name().toLowerCase(Locale.ENGLISH));
            zzeavVarZza.zzc(strValueOf.concat("_count"), Integer.toString(((Integer) map.get(adFormat)).intValue()));
        }
        zzeavVarZza.zzd();
    }

    public final void zzc(int i2, int i3, long j, zzfvf zzfvfVar) {
        zzeav zzeavVarZza = this.zza.zza();
        zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, "cache_resize");
        zzeavVarZza.zzc("cs_ts", Long.toString(j));
        zzeavVarZza.zzc("orig_ma", Integer.toString(i2));
        zzeavVarZza.zzc("max_ads", Integer.toString(i3));
        zzeavVarZza.zzc("ad_format", zzfvfVar.zzb());
        zzeavVarZza.zzc("ad_unit_id", zzfvfVar.zza());
        zzeavVarZza.zzc("pid", zzfvfVar.zzc());
        zzeavVarZza.zzc("pv", "1");
        zzeavVarZza.zzd();
    }

    public final void zzd(int i2, int i3, long j, @Nullable Long l, @Nullable String str, @Nullable zzfvf zzfvfVar, String str2) {
        zzeav zzeavVarZza = this.zza.zza();
        zzeavVarZza.zzc("plaac_ts", Long.toString(j));
        zzeavVarZza.zzc("max_ads", Integer.toString(i2));
        zzeavVarZza.zzc("cache_size", Integer.toString(i3));
        zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, "is_ad_available");
        if (zzfvfVar != null) {
            zzeavVarZza.zzc("ad_unit_id", zzfvfVar.zza());
            zzeavVarZza.zzc("pid", zzfvfVar.zzc());
            zzeavVarZza.zzc("ad_format", zzfvfVar.zzb());
        }
        if (l != null) {
            zzeavVarZza.zzc("plaay_ts", Long.toString(l.longValue()));
        }
        if (str != null) {
            zzeavVarZza.zzc("gqi", str);
        }
        zzeavVarZza.zzc("pv", str2);
        zzeavVarZza.zzd();
    }

    public final void zze(long j, String str) {
        zzw("poll_ad", "ppacwe_ts", j, -1, -1, null, null, "2");
    }

    public final void zzf(long j, zzfvf zzfvfVar, int i2, int i3, String str) {
        zzw("poll_ad", "ppac_ts", j, i2, i3, null, zzfvfVar, str);
    }

    public final void zzg(long j, int i2, int i3, String str, zzfvf zzfvfVar, String str2) {
        zzw("poll_ad", "psvroc_ts", j, i2, i3, str, zzfvfVar, str2);
    }

    public final void zzh(long j, int i2, int i3, @Nullable String str, zzfvf zzfvfVar, String str2) {
        zzeav zzeavVarZza = this.zza.zza();
        zzeavVarZza.zzc("ppla_ts", Long.toString(j));
        zzeavVarZza.zzc("ad_format", zzfvfVar.zzb());
        zzeavVarZza.zzc("ad_unit_id", zzfvfVar.zza());
        zzeavVarZza.zzc("pid", zzfvfVar.zzc());
        zzeavVarZza.zzc("max_ads", Integer.toString(i2));
        zzeavVarZza.zzc("cache_size", Integer.toString(i3));
        zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, "poll_ad");
        if (str != null) {
            zzeavVarZza.zzc("gqi", str);
        }
        zzeavVarZza.zzc("pv", str2);
        zzeavVarZza.zzd();
    }

    public final void zzi(long j, @Nullable String str, zzfvf zzfvfVar, int i2, int i3, String str2) {
        zzw("paa", "pano_ts", j, i2, i3, str, zzfvfVar, str2);
    }

    public final void zzj(long j, zzfvf zzfvfVar, int i2, String str) {
        zzw("pae", "paeo_ts", j, i2, 0, null, zzfvfVar, str);
    }

    public final void zzk(long j, zzfvf zzfvfVar, com.google.android.gms.ads.internal.client.zze zzeVar, int i2, int i3, String str) {
        zzeav zzeavVarZza = this.zza.zza();
        zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, "pftla");
        zzeavVarZza.zzc("pftlat_ts", Long.toString(j));
        zzeavVarZza.zzc("pftlaec", Integer.toString(zzeVar.zza));
        zzeavVarZza.zzc("ad_format", zzfvfVar.zzb());
        zzeavVarZza.zzc("max_ads", Integer.toString(i2));
        zzeavVarZza.zzc("cache_size", Integer.toString(i3));
        zzeavVarZza.zzc("ad_unit_id", zzfvfVar.zza());
        zzeavVarZza.zzc("pid", zzfvfVar.zzc());
        zzeavVarZza.zzc("pv", str);
        zzeavVarZza.zzd();
    }

    public final void zzl(long j, AdFormat adFormat, int i2) {
        zzv("pda", j, null, null, adFormat, -1, -1, i2, "2");
    }

    public final void zzm(long j, String str, String str2, AdFormat adFormat, int i2, int i3) {
        zzv("pd", j, str, str2, adFormat, i2, i3, 1, "2");
    }

    public final void zzn(AdFormat adFormat, long j, int i2) {
        zzv("pgcs", j, null, null, adFormat, -1, -1, i2, "2");
    }

    public final void zzo(long j, String str, @Nullable String str2, AdFormat adFormat, int i2, int i3) {
        zzv("pgc", j, str, str2, adFormat, i2, i3, 1, "2");
    }

    public final void zzp(int i2, long j, String str, @Nullable String str2, AdFormat adFormat, int i3) {
        zzv("pnav", j, str, str2, adFormat, i3, i2, 1, "2");
    }

    public final void zzq(long j, String str, String str2, @Nullable AdFormat adFormat, int i2, int i3, int i4, int i5) {
        zzx("acmpa", j, str, str2, adFormat, i2, i3, 0, i4, i5);
    }

    public final void zzr(long j, String str, String str2, @Nullable AdFormat adFormat, int i2, int i3, int i4, int i5, int i6) {
        zzx("acmpr", j, str, str2, adFormat, i2, i3, i4, i5, i6);
    }

    public final void zzs(long j, int i2, int i3) {
        zzeav zzeavVarZza = this.zza.zza();
        zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, "acmlr");
        zzeavVarZza.zzc("pat", Long.toString(j));
        zzeavVarZza.zzc("mpl", Integer.toString(i2));
        zzeavVarZza.zzc("pas", Integer.toString(i3));
        zzeavVarZza.zzd();
    }

    public final void zzt(long j, long j2, long j3, long j4, long j5) {
        zzeav zzeavVarZza = this.zza.zza();
        zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, "iic");
        zzeavVarZza.zzc("pat", Long.toString(j));
        zzeavVarZza.zzc("bot", Long.toString(j2));
        zzeavVarZza.zzc("cim", Long.toString(j3));
        zzeavVarZza.zzc("mbot", Long.toString(j4));
        zzeavVarZza.zzc("mim", Long.toString(j5));
        zzeavVarZza.zzd();
    }

    public final void zzu(long j, @Nullable AdFormat adFormat, String str, String str2, boolean z) {
        zzeav zzeavVarZza = this.zza.zza();
        zzeavVarZza.zzc("poaca_ts", Long.toString(j));
        zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, true != z ? "poac" : "poact");
        zzeavVarZza.zzc("ad_unit_id", str2);
        zzeavVarZza.zzc("pid", str);
        if (adFormat != null) {
            zzeavVarZza.zzc("ad_format", adFormat.name().toLowerCase(Locale.ENGLISH));
        }
        zzeavVarZza.zzd();
    }
}
