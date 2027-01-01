package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeza implements zzipf {
    public static zzeza zza() {
        return zzeyz.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* synthetic */ Object zzb() {
        List arrayList = new ArrayList();
        zzbji zzbjiVar = zzbjr.zznE;
        if (!((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).isEmpty()) {
            arrayList = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).split(","));
        }
        zzipn.zzb(arrayList);
        return arrayList;
    }
}
