package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbvy implements zzhdo {
    private final String zza = "google.afma.activeView.handleUpdate";
    private final zu5 zzb;

    public zzbvy(zu5 zu5Var, String str, zzbvf zzbvfVar, zzbve zzbveVar) {
        this.zzb = zu5Var;
    }

    @Override // com.google.android.gms.internal.ads.zzhdo
    public final zu5 zza(Object obj) throws Exception {
        return zzb(obj);
    }

    public final zu5 zzb(final Object obj) {
        return zzheh.zzj(this.zzb, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzbvx
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj2) {
                return this.zza.zzc(obj, (zzbuz) obj2);
            }
        }, zzcgv.zzh);
    }

    public final /* synthetic */ zu5 zzc(Object obj, zzbuz zzbuzVar) throws JSONException {
        zzcha zzchaVar = new zzcha();
        com.google.android.gms.ads.internal.zzt.zzc();
        String string = UUID.randomUUID().toString();
        zzbqr.zzo.zzb(string, new zzbvw(this, zzchaVar));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", string);
        jSONObject.put("args", (JSONObject) obj);
        zzbuzVar.zzb(this.zza, jSONObject);
        return zzchaVar;
    }
}
