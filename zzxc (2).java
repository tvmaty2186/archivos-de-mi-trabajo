package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzxc implements zzzo {
    private final zzgzb zza;
    private long zzb;

    public zzxc(List list, List list2) {
        int i2 = zzgzb.zzd;
        zzgyy zzgyyVar = new zzgyy();
        zzgvz.zza(list.size() == list2.size());
        for (int i3 = 0; i3 < list.size(); i3++) {
            zzgyyVar.zzf(new zzxb((zzzo) list.get(i3), (List) list2.get(i3)));
        }
        this.zza = zzgyyVar.zzi();
        this.zzb = C.TIME_UNSET;
    }

    @Override // com.google.android.gms.internal.ads.zzzo
    public final long zzb() {
        int i2 = 0;
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        while (true) {
            zzgzb zzgzbVar = this.zza;
            if (i2 >= zzgzbVar.size()) {
                break;
            }
            zzxb zzxbVar = (zzxb) zzgzbVar.get(i2);
            long jZzb = zzxbVar.zzb();
            if ((zzxbVar.zza().contains(1) || zzxbVar.zza().contains(2) || zzxbVar.zza().contains(4)) && jZzb != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jZzb);
            }
            if (jZzb != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, jZzb);
            }
            i2++;
        }
        if (jMin != Long.MAX_VALUE) {
            this.zzb = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j = this.zzb;
        return j != C.TIME_UNSET ? j : jMin2;
    }

    @Override // com.google.android.gms.internal.ads.zzzo
    public final long zzc() {
        int i2 = 0;
        long jMin = Long.MAX_VALUE;
        while (true) {
            zzgzb zzgzbVar = this.zza;
            if (i2 >= zzgzbVar.size()) {
                break;
            }
            long jZzc = ((zzxb) zzgzbVar.get(i2)).zzc();
            if (jZzc != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jZzc);
            }
            i2++;
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // com.google.android.gms.internal.ads.zzzo
    public final boolean zzd(zzmi zzmiVar) {
        boolean zZzd;
        boolean z = false;
        do {
            long jZzc = zzc();
            if (jZzc == Long.MIN_VALUE) {
                break;
            }
            int i2 = 0;
            zZzd = false;
            while (true) {
                zzgzb zzgzbVar = this.zza;
                if (i2 >= zzgzbVar.size()) {
                    break;
                }
                long jZzc2 = ((zzxb) zzgzbVar.get(i2)).zzc();
                boolean z2 = jZzc2 != Long.MIN_VALUE && jZzc2 <= zzmiVar.zza;
                if (jZzc2 == jZzc || z2) {
                    zZzd |= ((zzxb) zzgzbVar.get(i2)).zzd(zzmiVar);
                }
                i2++;
            }
            z |= zZzd;
        } while (zZzd);
        return z;
    }

    @Override // com.google.android.gms.internal.ads.zzzo
    public final boolean zze() {
        int i2 = 0;
        while (true) {
            zzgzb zzgzbVar = this.zza;
            if (i2 >= zzgzbVar.size()) {
                return false;
            }
            if (((zzxb) zzgzbVar.get(i2)).zze()) {
                return true;
            }
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzzo
    public final void zzf(long j) {
        int i2 = 0;
        while (true) {
            zzgzb zzgzbVar = this.zza;
            if (i2 >= zzgzbVar.size()) {
                return;
            }
            ((zzxb) zzgzbVar.get(i2)).zzf(j);
            i2++;
        }
    }
}
