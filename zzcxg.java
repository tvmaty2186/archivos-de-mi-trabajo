package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcxg implements zzipf {
    private final zzcwx zza;
    private final zzipo zzb;
    private final zzipo zzc;
    private final zzipo zzd;
    private final zzipo zze;

    private zzcxg(zzcwx zzcwxVar, zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4) {
        this.zza = zzcwxVar;
        this.zzb = zzipoVar;
        this.zzc = zzipoVar2;
        this.zzd = zzipoVar3;
        this.zze = zzipoVar4;
    }

    public static zzcxg zza(zzcwx zzcwxVar, zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4) {
        return new zzcxg(zzcwxVar, zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4);
    }

    public static zzdmb zzc(zzcwx zzcwxVar, final Context context, final VersionInfoParcel versionInfoParcel, final zzflq zzflqVar, final zzfmj zzfmjVar) {
        return new zzdmb(new zzdfq() { // from class: com.google.android.gms.internal.ads.zzcww
            @Override // com.google.android.gms.internal.ads.zzdfq
            public final /* synthetic */ void zzg() {
                zzfmj zzfmjVar2 = zzfmjVar;
                JSONObject jSONObject = zzflqVar.zzC;
                com.google.android.gms.ads.internal.zzt.zzo().zzg(context, versionInfoParcel.afmaVersion, jSONObject.toString(), zzfmjVar2.zzg);
            }
        }, zzcgv.zzh);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zzc(this.zza, (Context) this.zzb.zzb(), ((zzcpn) this.zzc).zza(), ((zzczp) this.zzd).zza(), ((zzddt) this.zze).zza());
    }
}
