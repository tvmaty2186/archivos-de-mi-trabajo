package com.google.android.gms.internal.ads;

import defpackage.k5c;
import java.util.ArrayDeque;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaxe {
    public final zzavz zza;
    public final zzaxa zzb;
    public final zzawx zzc;
    public final zzaws zzd;

    public zzaxe(zzavz zzavzVar, zzaxa zzaxaVar, zzaws zzawsVar) {
        int[] iArr = {343945053, 300943123, 276960570, 1098387973, 1376531620, 1545514151, 271059426, 857490000, 454333378};
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        int i6 = iArr[4];
        int i7 = iArr[5];
        int i8 = iArr[6];
        int i9 = iArr[7];
        this.zza = zzavzVar;
        this.zzb = zzaxaVar;
        this.zzd = zzawsVar;
        this.zzc = new zzawx(k5c.B((i3 & (~i2)) | i4, (i2 & i5) | i6, i7, i8) ^ (i9 % 454333378));
    }

    public final Optional zza() {
        zzavt zzavtVar;
        try {
            try {
                ArrayDeque arrayDeque = this.zzc.zza;
                if (arrayDeque.isEmpty()) {
                    throw new zzaww();
                }
                zzawu zzawuVar = (zzawu) arrayDeque.pop();
                long j = zzawuVar.zza;
                long j2 = zzawuVar.zzb;
                long j3 = zzawuVar.zzc;
                zzaxa zzaxaVar = this.zzb;
                if (zzaxaVar.zzb < j2) {
                    return Optional.of(zzavt.zzG);
                }
                this.zzd.zza(j);
                if (j3 == 0) {
                    while (zzaxaVar.zzb > j2) {
                        zzaxaVar.zzc();
                    }
                }
                return Optional.empty();
            } catch (zzawq | zzawr e) {
                throw new AssertionError(zzawl.zza("CEiv6BFfPnitUE+D"), e);
            }
        } catch (zzaww unused) {
            zzavtVar = zzavt.zzw;
            return Optional.of(zzavtVar);
        } catch (zzawy unused2) {
            zzavtVar = zzavt.zzG;
            return Optional.of(zzavtVar);
        }
    }
}
