package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzanm extends zzanv {

    @Nullable
    private zzahb zza;

    @Nullable
    private zzanl zzb;

    private static boolean zzd(byte[] bArr) {
        return bArr[0] == -1;
    }

    @Override // com.google.android.gms.internal.ads.zzanv
    public final void zza(boolean z) {
        super.zza(z);
        if (z) {
            this.zza = null;
            this.zzb = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzanv
    public final long zzb(zzey zzeyVar) {
        if (!zzd(zzeyVar.zzi())) {
            return -1L;
        }
        int i2 = (zzeyVar.zzi()[2] & 255) >> 4;
        if (i2 == 6) {
            zzeyVar.zzk(4);
            zzeyVar.zzO();
        } else if (i2 == 7) {
            i2 = 7;
            zzeyVar.zzk(4);
            zzeyVar.zzO();
        }
        int iZzc = zzagw.zzc(zzeyVar, i2);
        zzeyVar.zzh(0);
        return iZzc;
    }

    @Override // com.google.android.gms.internal.ads.zzanv
    public final boolean zzc(zzey zzeyVar, long j, zzant zzantVar) {
        byte[] bArrZzi = zzeyVar.zzi();
        zzahb zzahbVar = this.zza;
        if (zzahbVar == null) {
            zzahb zzahbVar2 = new zzahb(bArrZzi, 17);
            this.zza = zzahbVar2;
            zzt zztVarZza = zzahbVar2.zzc(Arrays.copyOfRange(bArrZzi, 9, zzeyVar.zze()), null).zza();
            zztVarZza.zzn("audio/ogg");
            zzantVar.zza = zztVarZza.zzQ();
            return true;
        }
        if ((bArrZzi[0] & 127) == 3) {
            zzaha zzahaVarZzc = zzagy.zzc(zzeyVar);
            zzahb zzahbVarZze = zzahbVar.zze(zzahaVarZzc);
            this.zza = zzahbVarZze;
            this.zzb = new zzanl(zzahbVarZze, zzahaVarZzc);
            return true;
        }
        if (!zzd(bArrZzi)) {
            return true;
        }
        zzanl zzanlVar = this.zzb;
        if (zzanlVar != null) {
            zzanlVar.zzd(j);
            zzantVar.zzb = this.zzb;
        }
        zzantVar.zza.getClass();
        return false;
    }
}
