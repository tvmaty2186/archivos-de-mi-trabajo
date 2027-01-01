package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbqf implements zzbqs {
    @Override // com.google.android.gms.internal.ads.zzbqs
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcly zzclyVar = (zzcly) obj;
        if (map.containsKey("start")) {
            zzclyVar.zzP().zzr();
        } else if (map.containsKey("stop")) {
            zzclyVar.zzP().zzs();
        } else if (map.containsKey("cancel")) {
            zzclyVar.zzP().zzt();
        }
    }
}
