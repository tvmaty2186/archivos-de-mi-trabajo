package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzehz implements zzeib {
    private final Map zza;
    private final zzher zzb;
    private final zzdhg zzc;

    public zzehz(Map map, zzher zzherVar, zzdhg zzdhgVar) {
        this.zza = map;
        this.zzb = zzherVar;
        this.zzc = zzdhgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeib
    public final zu5 zza(final zzcch zzcchVar) {
        this.zzc.zzdQ(zzcchVar);
        zu5 zu5VarZzc = zzheh.zzc(new zzefo(3));
        for (String str : ((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjK)).split(",")) {
            final zzipu zzipuVar = (zzipu) this.zza.get(str.trim());
            if (zzipuVar != null) {
                zu5VarZzc = zzheh.zzh(zu5VarZzc, zzefo.class, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzehy
                    @Override // com.google.android.gms.internal.ads.zzhdo
                    public final /* synthetic */ zu5 zza(Object obj) {
                        return ((zzeib) zzipuVar.zzb()).zza(zzcchVar);
                    }
                }, this.zzb);
            }
        }
        zzheh.zzs(zu5VarZzc, new zzehx(this), zzcgv.zzh);
        return zu5VarZzc;
    }

    public final /* synthetic */ zzdhg zzb() {
        return this.zzc;
    }
}
