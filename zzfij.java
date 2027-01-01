package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.zu5;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfij implements zzfjh {
    private zzddk zza;
    private final Executor zzb = zzhey.zza();

    public final zzddk zza() {
        return this.zza;
    }

    public final zu5 zzb(zzfji zzfjiVar, zzfjg zzfjgVar, @Nullable zzddk zzddkVar) {
        zzddj zzddjVarZza = zzfjgVar.zza(zzfjiVar.zzb);
        zzddjVarZza.zzj(new zzfjl(true));
        zzddk zzddkVar2 = (zzddk) zzddjVarZza.zzh();
        this.zza = zzddkVar2;
        final zzdac zzdacVarZza = zzddkVar2.zza();
        final zzfoh zzfohVar = new zzfoh();
        zzhdy zzhdyVarZzw = zzhdy.zzw(zzdacVarZza.zzb());
        zzhdo zzhdoVar = new zzhdo(this) { // from class: com.google.android.gms.internal.ads.zzfii
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                zzfmb zzfmbVar = (zzfmb) obj;
                zzfohVar.zzb = zzfmbVar;
                Iterator it = zzfmbVar.zzb.zza.iterator();
                boolean z = false;
                while (it.hasNext()) {
                    Iterator it2 = ((zzflq) it.next()).zza.iterator();
                    while (it2.hasNext()) {
                        if (!((String) it2.next()).contains("FirstPartyRenderer")) {
                            return zzheh.zza(null);
                        }
                        z = true;
                    }
                }
                if (z) {
                    return zzdacVarZza.zzc(zzheh.zza(zzfmbVar));
                }
                return zzheh.zza(null);
            }
        };
        Executor executor = this.zzb;
        return (zzhdy) zzheh.zzk((zzhdy) zzheh.zzj(zzhdyVarZzw, zzhdoVar, executor), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzfih
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                zzfoh zzfohVar2 = zzfohVar;
                zzfohVar2.zzc = (zzcyy) obj;
                return zzfohVar2;
            }
        }, executor);
    }

    @Override // com.google.android.gms.internal.ads.zzfjh
    public final /* bridge */ /* synthetic */ zu5 zzc(zzfji zzfjiVar, zzfjg zzfjgVar, @Nullable Object obj) {
        return zzb(zzfjiVar, zzfjgVar, null);
    }

    @Override // com.google.android.gms.internal.ads.zzfjh
    public final /* synthetic */ Object zzd() {
        return this.zza;
    }
}
