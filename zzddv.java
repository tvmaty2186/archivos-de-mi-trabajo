package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.List;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzddv extends com.google.android.gms.ads.internal.client.zzdw {
    private final String zza;

    @Nullable
    private final String zzb;
    private final String zzc;

    @Nullable
    private final String zzd;
    private final List zze;
    private final long zzf;
    private final String zzg;

    @Nullable
    private final zzeni zzh;
    private final Bundle zzi;
    private final double zzj;
    private final int zzk;

    public zzddv(@Nullable zzflq zzflqVar, String str, zzeni zzeniVar, @Nullable zzflt zzfltVar, String str2) {
        String string = null;
        this.zzb = zzflqVar == null ? null : zzflqVar.zzab;
        this.zzc = str2;
        this.zzd = zzfltVar == null ? null : zzfltVar.zzb;
        if (("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str) || "com.google.ads.mediation.customevent.CustomEventAdapter".equals(str)) && zzflqVar != null) {
            try {
                string = zzflqVar.zzv.getString(TTEDPEventConstants.EDP_EVENT_PROPERTY_CLASS_NAME);
            } catch (JSONException unused) {
            }
        }
        this.zza = string != null ? string : str;
        this.zze = zzeniVar.zzh();
        this.zzh = zzeniVar;
        this.zzj = zzflqVar == null ? 0.0d : zzflqVar.zzaz;
        this.zzk = zzflqVar == null ? 2 : zzflqVar.zzaL;
        this.zzf = com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis() / 1000;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzw)).booleanValue()) {
            Bundle bundle = new Bundle();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhX)).booleanValue() && zzfltVar != null) {
                bundle.putAll(zzfltVar.zzk);
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhY)).booleanValue() && zzflqVar != null) {
                bundle.putAll(zzflqVar.zzaH);
            }
            this.zzi = bundle;
        } else {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhX)).booleanValue() || zzfltVar == null) {
                this.zzi = new Bundle();
            } else {
                this.zzi = zzfltVar.zzk;
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhY)).booleanValue() && zzflqVar != null) {
                Bundle bundle2 = zzflqVar.zzaH;
                Bundle bundle3 = this.zzi;
                if (bundle3 != null) {
                    bundle3.putAll(bundle2);
                }
            }
        }
        this.zzg = (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkT)).booleanValue() || zzfltVar == null || TextUtils.isEmpty(zzfltVar.zzi)) ? "" : zzfltVar.zzi;
    }

    public final long zzb() {
        return this.zzf;
    }

    public final String zzc() {
        return this.zzg;
    }

    @Nullable
    public final String zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdx
    public final String zze() {
        return this.zza;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdx
    @Nullable
    public final String zzf() {
        return this.zzb;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdx
    public final List zzg() {
        return this.zze;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdx
    @Nullable
    public final com.google.android.gms.ads.internal.client.zzv zzh() {
        zzeni zzeniVar = this.zzh;
        if (zzeniVar != null) {
            return zzeniVar.zzg();
        }
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdx
    public final Bundle zzi() {
        return this.zzi;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdx
    public final String zzj() {
        return this.zzc;
    }

    public final double zzk() {
        return this.zzj;
    }

    public final int zzl() {
        return this.zzk;
    }
}
