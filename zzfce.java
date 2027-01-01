package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.util.Base64;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfce implements zzfdt {
    private final Map zza;

    public zzfce(Map map) {
        this.zza = map;
    }

    @Override // com.google.android.gms.internal.ads.zzfdt
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        Bundle bundle = (Bundle) obj;
        Map map = this.zza;
        if (map.isEmpty()) {
            return;
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzja)).booleanValue()) {
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry entry : map.entrySet()) {
                ArrayDeque arrayDeque = (ArrayDeque) entry.getValue();
                if (!arrayDeque.isEmpty()) {
                    zzecc zzeccVar = (zzecc) entry.getKey();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("id", zzeccVar.zza());
                        jSONObject.put("event_type", zzeccVar.zzb());
                        JSONArray jSONArray2 = new JSONArray();
                        Iterator it = arrayDeque.iterator();
                        while (it.hasNext()) {
                            jSONArray2.put((Long) it.next());
                        }
                        jSONObject.put("timestamps", jSONArray2);
                        jSONArray.put(jSONObject);
                    } catch (JSONException e) {
                        com.google.android.gms.ads.internal.util.zze.zzb("Failed putting the on-device storage record.", e);
                    }
                }
            }
            if (jSONArray.length() > 0) {
                bundle.putString("on_device_storage_records", jSONArray.toString());
                return;
            }
            return;
        }
        Map map2 = this.zza;
        zzhfs zzhfsVarZzb = zzhfv.zzb();
        for (Map.Entry entry2 : map2.entrySet()) {
            ArrayDeque arrayDeque2 = (ArrayDeque) entry2.getValue();
            if (!arrayDeque2.isEmpty()) {
                zzecc zzeccVar2 = (zzecc) entry2.getKey();
                int iZza = zzhfp.zza(zzeccVar2.zzb());
                if (iZza != 0) {
                    zzhfq zzhfqVarZza = zzhfr.zza();
                    zzhfqVarZza.zza(zzeccVar2.zza());
                    zzhfqVarZza.zzb(iZza);
                    zzhfr zzhfrVar = (zzhfr) zzhfqVarZza.zzbu();
                    zzhft zzhftVarZza = zzhfu.zza();
                    zzhftVarZza.zza(zzhfrVar);
                    zzhftVarZza.zzb(arrayDeque2);
                    zzhfsVarZzb.zza(zzhftVarZza);
                }
            }
        }
        zzhfv zzhfvVar = (zzhfv) zzhfsVarZzb.zzbu();
        if (zzhfvVar.zza() > 0) {
            bundle.putString("ods", Base64.encodeToString(zzhfvVar.zzaN(), 11));
        }
    }
}
