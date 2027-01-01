package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.zu5;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbvq implements zzbvc {
    private final zzbve zza;
    private final zzbvf zzb;
    private final zzbuy zzc;
    private final String zzd;

    public zzbvq(zzbuy zzbuyVar, String str, zzbvf zzbvfVar, zzbve zzbveVar) {
        this.zzc = zzbuyVar;
        this.zzd = str;
        this.zzb = zzbvfVar;
        this.zza = zzbveVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhdo
    public final zu5 zza(@Nullable Object obj) throws Exception {
        return zzb(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzbvc
    public final zu5 zzb(Object obj) {
        zzcha zzchaVar = new zzcha();
        zzbus zzbusVarZzb = this.zzc.zzb(null);
        com.google.android.gms.ads.internal.util.zze.zza("callJs > getEngine: Promise created");
        zzbusVarZzb.zze(new zzbvn(this, zzbusVarZzb, obj, zzchaVar), new zzbvo(this, zzchaVar, zzbusVarZzb));
        return zzchaVar;
    }

    public final /* synthetic */ void zzc(zzbus zzbusVar, zzbuz zzbuzVar, Object obj, zzcha zzchaVar) {
        try {
            com.google.android.gms.ads.internal.zzt.zzc();
            String string = UUID.randomUUID().toString();
            zzbqr.zzo.zzb(string, new zzbvp(this, zzbusVar, zzchaVar));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", string);
            jSONObject.put("args", this.zzb.zzb(obj));
            zzbuzVar.zzb(this.zzd, jSONObject);
        } catch (Exception e) {
            try {
                zzchaVar.zzd(e);
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzg("Unable to invokeJavascript", e);
            } finally {
                zzbusVar.zza();
            }
        }
    }

    public final /* synthetic */ zzbve zzd() {
        return this.zza;
    }
}
