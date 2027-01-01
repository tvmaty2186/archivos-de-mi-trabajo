package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.v10;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzckf implements zzbqs {
    @Nullable
    private static final Integer zzb(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt((String) map.get(str)));
        } catch (NumberFormatException unused) {
            String str2 = (String) map.get(str);
            String strJ = v10.j(new StringBuilder(str.length() + 39 + String.valueOf(str2).length()), "Precache invalid numeric parameter '", str, "': ", str2);
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi(strJ);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbqs
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcke zzckhVar;
        int i2;
        zzcir zzcirVar = (zzcir) obj;
        if (com.google.android.gms.ads.internal.util.client.zzo.zzm(3)) {
            JSONObject jSONObject = new JSONObject(map);
            jSONObject.remove("google.afma.Notify_dt");
            com.google.android.gms.ads.internal.util.client.zzo.zzd("Precache GMSG: ".concat(jSONObject.toString()));
        }
        zzcjx<zzcjw> zzcjxVarZzB = com.google.android.gms.ads.internal.zzt.zzB();
        if (map.containsKey("abort")) {
            if (zzcjxVarZzB.zza(zzcirVar)) {
                return;
            }
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Precache abort but no precache task running.");
            return;
        }
        String str = (String) map.get("src");
        Integer numZzb = zzb(map, "periodicReportIntervalMs");
        Integer numZzb2 = zzb(map, "exoPlayerRenderingIntervalMs");
        Integer numZzb3 = zzb(map, "exoPlayerIdleIntervalMs");
        zzciq zzciqVar = new zzciq((String) map.get("flags"));
        boolean z = zzciqVar.zzk;
        if (str != null) {
            String[] strArr = {str};
            String str2 = (String) map.get("demuxed");
            zzcjw zzcjwVarZzb = null;
            if (str2 != null) {
                try {
                    JSONArray jSONArray = new JSONArray(str2);
                    String[] strArr2 = new String[jSONArray.length()];
                    i2 = 0;
                    for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                        try {
                            strArr2[i3] = jSONArray.getString(i3);
                        } catch (JSONException unused) {
                            com.google.android.gms.ads.internal.util.client.zzo.zzi("Malformed demuxed URL list for precache: ".concat(str2));
                            strArr = null;
                        }
                    }
                    strArr = strArr2;
                } catch (JSONException unused2) {
                    i2 = 0;
                }
            } else {
                i2 = 0;
            }
            if (strArr == null) {
                strArr = new String[1];
                strArr[i2] = str;
            }
            if (z) {
                for (zzcjw zzcjwVar : zzcjxVarZzB) {
                    if (zzcjwVar.zza == zzcirVar && str.equals(zzcjwVar.zzd())) {
                        zzcjwVarZzb = zzcjwVar;
                        break;
                    }
                }
            } else {
                zzcjwVarZzb = zzcjxVarZzB.zzb(zzcirVar);
            }
            if (zzcjwVarZzb != null) {
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Precache task is already running.");
                return;
            }
            if (zzcirVar.zzk() == null) {
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Precache requires a dependency provider.");
                return;
            }
            Integer numZzb4 = zzb(map, "player");
            if (numZzb4 == null) {
                numZzb4 = Integer.valueOf(i2);
            }
            if (numZzb != null) {
                zzcirVar.zzo(numZzb.intValue());
            }
            if (numZzb2 != null) {
                zzcirVar.zzA(numZzb2.intValue());
            }
            if (numZzb3 != null) {
                zzcirVar.zzB(numZzb3.intValue());
            }
            int iIntValue = numZzb4.intValue();
            zzcjo zzcjoVar = zzcirVar.zzk().zzb;
            if (iIntValue > 0) {
                int i4 = zzciqVar.zzg;
                int iZzQ = zzcii.zzQ();
                if (iZzQ < i4) {
                    zzckhVar = new zzckn(zzcirVar, zzciqVar);
                } else {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzs)).booleanValue()) {
                        iZzQ = zzckk.zzr();
                    }
                    zzckhVar = iZzQ < zzciqVar.zzb ? new zzckk(zzcirVar, zzciqVar) : new zzcki(zzcirVar);
                }
            } else {
                zzckhVar = new zzckh(zzcirVar);
            }
            new zzcjw(zzcirVar, zzckhVar, str, strArr).zzb();
        } else {
            zzcjw zzcjwVarZzb2 = zzcjxVarZzB.zzb(zzcirVar);
            if (zzcjwVarZzb2 == null) {
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Precache must specify a source.");
                return;
            }
            zzckhVar = zzcjwVarZzb2.zzb;
        }
        Integer numZzb5 = zzb(map, "minBufferMs");
        if (numZzb5 != null) {
            zzckhVar.zzi(numZzb5.intValue());
        }
        Integer numZzb6 = zzb(map, "maxBufferMs");
        if (numZzb6 != null) {
            zzckhVar.zzh(numZzb6.intValue());
        }
        Integer numZzb7 = zzb(map, "bufferForPlaybackMs");
        if (numZzb7 != null) {
            zzckhVar.zzj(numZzb7.intValue());
        }
        Integer numZzb8 = zzb(map, "bufferForPlaybackAfterRebufferMs");
        if (numZzb8 != null) {
            zzckhVar.zzk(numZzb8.intValue());
        }
    }
}
