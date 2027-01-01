package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbpz implements zzbqs {
    @Override // com.google.android.gms.internal.ads.zzbqs
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcly zzclyVar = (zzcly) obj;
        if (zzclyVar.zzaz() != null) {
            zzclyVar.zzaz().zzK();
        }
        com.google.android.gms.ads.internal.overlay.zzm zzmVarZzL = zzclyVar.zzL();
        if (zzmVarZzL != null) {
            zzmVarZzL.zza();
            return;
        }
        com.google.android.gms.ads.internal.overlay.zzm zzmVarZzM = zzclyVar.zzM();
        if (zzmVarZzM != null) {
            zzmVarZzM.zza();
        } else {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("A GMSG tried to close something that wasn't an overlay.");
        }
    }
}
