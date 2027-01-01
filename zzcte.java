package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcte implements zzcsy {
    private final zzeec zza;

    public zzcte(zzeec zzeecVar) {
        this.zza = zzeecVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcsy
    public final void zza(Map map) {
        String str = (String) map.get("gesture");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 97520651) {
            if (iHashCode == 109399814 && str.equals("shake")) {
                this.zza.zze(zzedy.SHAKE);
                return;
            }
        } else if (str.equals("flick")) {
            this.zza.zze(zzedy.FLICK);
            return;
        }
        this.zza.zze(zzedy.NONE);
    }
}
