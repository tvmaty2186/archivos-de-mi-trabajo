package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final /* synthetic */ class zzbqo implements zzbqs {
    static final /* synthetic */ zzbqo zza = new zzbqo();

    private /* synthetic */ zzbqo() {
    }

    @Override // com.google.android.gms.internal.ads.zzbqs
    public final /* synthetic */ void zza(Object obj, Map map) {
        zzcns zzcnsVar = (zzcns) obj;
        zzbqs zzbqsVar = zzbqr.zza;
        String str = (String) map.get("tx");
        String str2 = (String) map.get("ty");
        String str3 = (String) map.get("td");
        try {
            int i2 = Integer.parseInt(str);
            int i3 = Integer.parseInt(str2);
            int i4 = Integer.parseInt(str3);
            zzbbo zzbboVarZzS = zzcnsVar.zzS();
            if (zzbboVarZzS != null) {
                zzbboVarZzS.zzb().zze(i2, i3, i4);
            }
        } catch (NumberFormatException unused) {
            int i5 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Could not parse touch parameters from gmsg.");
        }
    }
}
