package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class zzbke {
    private final Map zza = new HashMap();
    private final zzbkg zzb;

    public zzbke(zzbkg zzbkgVar) {
        this.zzb = zzbkgVar;
    }

    public final void zza(String str, @Nullable zzbkd zzbkdVar) {
        this.zza.put(str, zzbkdVar);
    }

    public final void zzb(String str, String str2, long j) {
        Map map = this.zza;
        zzbkd zzbkdVar = (zzbkd) map.get(str2);
        String[] strArr = {str};
        if (zzbkdVar != null) {
            this.zzb.zzb(zzbkdVar, j, strArr);
        }
        map.put(str, new zzbkd(j, null, null));
    }

    public final zzbkg zzc() {
        return this.zzb;
    }
}
