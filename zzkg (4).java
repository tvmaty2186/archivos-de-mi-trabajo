package com.google.ads.interactivemedia.v3.internal;

import android.view.View;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzkg extends zzkj {
    private final View zzh;

    public zzkg(zziv zzivVar, String str, String str2, zzad zzadVar, int i2, int i3, View view) {
        super(zzivVar, "UGogIgDf9q+IGA3QKHqW/91b9ZzRTVJqtfmUoLBkD310fwrDg1hJZvDQk8/WK1MH", "sEqRe1gPhw/PwjhUj/qVAEUjKSVJDrXHsmrE44pcjTE=", zzadVar, i2, 57);
        this.zzh = view;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkj
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        View view = this.zzh;
        if (view != null) {
            Boolean bool = (Boolean) zzld.zzc().zzc(zzlv.zzB);
            Boolean bool2 = (Boolean) zzld.zzc().zzc(zzlv.zzE);
            zziz zzizVar = new zziz((String) this.zze.invoke(null, view, this.zza.zzb().getResources().getDisplayMetrics(), bool, bool2));
            zzay zzayVarZza = zzaz.zza();
            zzayVarZza.zzb(zzizVar.zza.longValue());
            zzayVarZza.zzc(zzizVar.zzb.longValue());
            zzayVarZza.zzd(zzizVar.zzc.longValue());
            if (bool2.booleanValue()) {
                zzayVarZza.zza(zzizVar.zze.longValue());
            }
            if (bool.booleanValue()) {
                zzayVarZza.zze(zzizVar.zzd.longValue());
            }
            this.zzd.zzL((zzaz) zzayVarZza.zzal());
        }
    }
}
