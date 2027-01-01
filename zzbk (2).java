package com.google.android.gms.ads.internal.util;

import com.google.android.gms.internal.ads.zzatw;
import com.google.android.gms.internal.ads.zzaua;
import com.google.android.gms.internal.ads.zzaug;
import com.google.android.gms.internal.ads.zzaux;
import com.google.android.gms.internal.ads.zzcha;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzbk extends zzaua {
    private final zzcha zza;
    private final com.google.android.gms.ads.internal.util.client.zzl zzb;

    public zzbk(String str, Map map, zzcha zzchaVar) {
        super(0, str, new zzbj(zzchaVar));
        this.zza = zzchaVar;
        com.google.android.gms.ads.internal.util.client.zzl zzlVar = new com.google.android.gms.ads.internal.util.client.zzl(null);
        this.zzb = zzlVar;
        zzlVar.zzb(str, "GET", null, null);
    }

    @Override // com.google.android.gms.internal.ads.zzaua
    public final zzaug zzr(zzatw zzatwVar) {
        return zzaug.zza(zzatwVar, zzaux.zza(zzatwVar));
    }

    @Override // com.google.android.gms.internal.ads.zzaua
    public final /* bridge */ /* synthetic */ void zzs(Object obj) {
        zzatw zzatwVar = (zzatw) obj;
        Map map = zzatwVar.zzc;
        int i2 = zzatwVar.zza;
        com.google.android.gms.ads.internal.util.client.zzl zzlVar = this.zzb;
        zzlVar.zzd(map, i2);
        byte[] bArr = zzatwVar.zzb;
        if (com.google.android.gms.ads.internal.util.client.zzl.zzj() && bArr != null) {
            zzlVar.zzf(bArr);
        }
        this.zza.zzc(zzatwVar);
    }
}
