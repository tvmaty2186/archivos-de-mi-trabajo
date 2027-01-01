package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final /* synthetic */ class zzbqn implements zzbqs {
    static final /* synthetic */ zzbqn zza = new zzbqn();

    private /* synthetic */ zzbqn() {
    }

    @Override // com.google.android.gms.internal.ads.zzbqs
    public final /* synthetic */ void zza(Object obj, Map map) {
        zzcnl zzcnlVar = (zzcnl) obj;
        zzbqs zzbqsVar = zzbqr.zza;
        String str = (String) map.get("u");
        if (str == null) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("URL missing from httpTrack GMSG.");
            return;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzg)).booleanValue() && str.isEmpty()) {
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("URL is empty from httpTrack GMSG.");
        } else {
            zzclp zzclpVar = (zzclp) zzcnlVar;
            new com.google.android.gms.ads.internal.util.zzbt(zzcnlVar.getContext(), ((zzcnt) zzcnlVar).zzs().afmaVersion, str, null, zzclpVar.zzC() != null ? zzclpVar.zzC().zzax : null).zzb();
        }
    }
}
