package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.x7c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdyn {
    private final zzfnf zza;
    private final zzdyk zzb;

    public zzdyn(zzfnf zzfnfVar, zzdyk zzdykVar) {
        this.zza = zzfnfVar;
        this.zzb = zzdykVar;
    }

    public final zzfnh zza(String str, JSONObject jSONObject) throws zzfmq {
        zzbwj zzbwjVarZza;
        try {
            if ("com.google.ads.mediation.admob.AdMobAdapter".equals(str)) {
                zzbwjVarZza = new zzbxh(new AdMobAdapter());
            } else if ("com.google.ads.mediation.admob.AdMobCustomTabsAdapter".equals(str)) {
                zzbwjVarZza = new zzbxh(new zzbyy());
            } else {
                zzbwg zzbwgVarZzd = zzd();
                if ("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str) || "com.google.ads.mediation.customevent.CustomEventAdapter".equals(str)) {
                    try {
                        String string = jSONObject.getString(TTEDPEventConstants.EDP_EVENT_PROPERTY_CLASS_NAME);
                        if (zzbwgVarZzd.zzb(string)) {
                            zzbwjVarZza = zzbwgVarZzd.zza("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter");
                        } else {
                            zzbwjVarZza = zzbwgVarZzd.zzc(string) ? zzbwgVarZzd.zza(string) : zzbwgVarZzd.zza("com.google.ads.mediation.customevent.CustomEventAdapter");
                        }
                    } catch (JSONException e) {
                        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzg("Invalid custom event.", e);
                        zzbwjVarZza = zzbwgVarZzd.zza(str);
                    }
                } else {
                    zzbwjVarZza = zzbwgVarZzd.zza(str);
                }
            }
            zzfnh zzfnhVar = new zzfnh(zzbwjVarZza);
            this.zzb.zza(str, zzfnhVar);
            return zzfnhVar;
        } catch (Throwable th) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkZ)).booleanValue()) {
                this.zzb.zza(str, null);
            }
            x7c.p(th);
            return null;
        }
    }

    public final zzbyf zzb(String str) throws RemoteException {
        zzbyf zzbyfVarZzd = zzd().zzd(str);
        this.zzb.zzb(str, zzbyfVarZzd);
        return zzbyfVarZzd;
    }

    public final boolean zzc() {
        return this.zza.zzd() != null;
    }

    public final zzbwg zzd() throws RemoteException {
        zzbwg zzbwgVarZzd = this.zza.zzd();
        if (zzbwgVarZzd != null) {
            return zzbwgVarZzd;
        }
        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("Unexpected call to adapter creator.");
        x7c.u();
        return null;
    }
}
