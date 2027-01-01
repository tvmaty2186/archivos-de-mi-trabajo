package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.ij6;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzap {
    private final zzao[] zza;

    public zzap(List list) {
        this.zza = (zzao[]) list.toArray(new zzao[0]);
    }

    @Nullable
    private static final zzao zzh(zzao zzaoVar, Class cls, zzgwa zzgwaVar) {
        if (!cls.isAssignableFrom(zzaoVar.getClass())) {
            return null;
        }
        zzao zzaoVar2 = (zzao) cls.cast(zzaoVar);
        if (zzgwaVar.zza(zzaoVar2)) {
            return zzaoVar2;
        }
        return null;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && zzap.class == obj.getClass() && Arrays.equals(this.zza, ((zzap) obj).zza);
    }

    public final int hashCode() {
        return Long.hashCode(C.TIME_UNSET) + (Arrays.hashCode(this.zza) * 31);
    }

    public final String toString() {
        String string = Arrays.toString(this.zza);
        return ij6.q(new StringBuilder(String.valueOf(string).length() + 8), "entries=", string, "");
    }

    public final int zza() {
        return this.zza.length;
    }

    public final zzao zzb(int i2) {
        return this.zza[i2];
    }

    @Nullable
    public final zzao zzc(Class cls, zzgwa zzgwaVar) {
        for (zzao zzaoVar : this.zza) {
            zzao zzaoVarZzh = zzh(zzaoVar, cls, zzgwaVar);
            if (zzaoVarZzh != null) {
                return zzaoVarZzh;
            }
        }
        return null;
    }

    public final zzgzb zzd(Class cls) {
        int i2 = zzgzb.zzd;
        zzgyy zzgyyVar = new zzgyy();
        for (zzao zzaoVar : this.zza) {
            if (cls.isAssignableFrom(zzaoVar.getClass())) {
                zzgyyVar.zzf((zzao) cls.cast(zzaoVar));
            }
        }
        return zzgyyVar.zzi();
    }

    public final zzgzb zze(Class cls, zzgwa zzgwaVar) {
        int i2 = zzgzb.zzd;
        zzgyy zzgyyVar = new zzgyy();
        for (zzao zzaoVar : this.zza) {
            zzao zzaoVarZzh = zzh(zzaoVar, cls, zzgwaVar);
            if (zzaoVarZzh != null) {
                zzgyyVar.zzf(zzaoVarZzh);
            }
        }
        return zzgyyVar.zzi();
    }

    public final zzap zzf(@Nullable zzap zzapVar) {
        return zzapVar == null ? this : zzg(zzapVar.zza);
    }

    public final zzap zzg(zzao... zzaoVarArr) {
        int length = zzaoVarArr.length;
        if (length == 0) {
            return this;
        }
        zzao[] zzaoVarArr2 = this.zza;
        String str = zzfq.zza;
        int length2 = zzaoVarArr2.length;
        Object[] objArrCopyOf = Arrays.copyOf(zzaoVarArr2, length2 + length);
        System.arraycopy(zzaoVarArr, 0, objArrCopyOf, length2, length);
        return new zzap(C.TIME_UNSET, (zzao[]) objArrCopyOf);
    }

    public zzap(long j, zzao... zzaoVarArr) {
        this.zza = zzaoVarArr;
    }
}
