package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzajy extends zzakg implements zzajn {
    public final String zza;
    public final int zzb;
    public final int zzc;
    public final long zzd;
    public final long zze;
    private final zzakg[] zzg;

    public zzajy(String str, int i2, int i3, long j, long j2, zzakg[] zzakgVarArr) {
        String str2;
        super("CHAP");
        zzgvz.zza(i2 <= i3);
        this.zza = str;
        this.zzb = i2;
        this.zzc = i3;
        int length = zzakgVarArr.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                str2 = null;
                break;
            }
            zzakg zzakgVar = zzakgVarArr[i4];
            if (zzakgVar instanceof zzakl) {
                zzakl zzaklVar = (zzakl) zzakgVar;
                if (zzaklVar.zzf.equals("TIT2") && !zzaklVar.zzb.isEmpty()) {
                    str2 = (String) zzaklVar.zzb.get(0);
                    break;
                }
            }
            i4++;
        }
        if (str2 != null) {
            new zzx(null, str2);
        }
        this.zzd = j;
        this.zze = j2;
        this.zzg = zzakgVarArr;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzajy.class == obj.getClass()) {
            zzajy zzajyVar = (zzajy) obj;
            if (this.zzb == zzajyVar.zzb && this.zzc == zzajyVar.zzc && this.zzd == zzajyVar.zzd && this.zze == zzajyVar.zze && Objects.equals(this.zza, zzajyVar.zza) && Arrays.equals(this.zzg, zzajyVar.zzg)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = this.zzb + 527;
        String str = this.zza;
        long j = this.zze;
        return str.hashCode() + (((((((i2 * 31) + this.zzc) * 31) + ((int) this.zzd)) * 31) + ((int) j)) * 31);
    }
}
