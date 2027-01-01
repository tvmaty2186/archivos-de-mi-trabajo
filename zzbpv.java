package com.google.android.gms.internal.ads;

import com.tapjoy.TJAdUnitConstants;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbpv implements zzbqs {
    @Override // com.google.android.gms.internal.ads.zzbqs
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcly zzclyVar = (zzcly) obj;
        try {
            String str = (String) map.get(TJAdUnitConstants.String.ENABLED);
            zzbqs zzbqsVar = zzbqr.zza;
            if (!zzgvh.zze("true", str) && !zzgvh.zze(TJAdUnitConstants.String.FALSE, str)) {
                return;
            }
            zzgez.zza(zzclyVar.getContext()).zzd(Boolean.parseBoolean(str));
        } catch (IOException e) {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "DefaultGmsgHandlers.SetPaidv2PersonalizationEnabled");
        }
    }
}
