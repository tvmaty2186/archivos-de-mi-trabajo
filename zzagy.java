package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.gx8;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzagy {
    @Nullable
    public static zzap zza(zzagp zzagpVar, boolean z, boolean z2) throws IOException {
        zzap zzapVarZza = new zzahj().zza(zzagpVar, !z ? zzakf.zza : null, 0);
        if (zzapVarZza == null || zzapVarZza.zza() == 0) {
            return null;
        }
        return zzapVarZza;
    }

    public static boolean zzb(zzagp zzagpVar, zzagx zzagxVar, boolean z) throws IOException {
        zzagpVar.zzl();
        zzet zzetVar = new zzet(new byte[4], 4);
        zzagpVar.zzi(zzetVar.zza, 0, 4);
        boolean zZzi = zzetVar.zzi();
        int iZzj = zzetVar.zzj(7);
        int iZzj2 = zzetVar.zzj(24) + 4;
        if (iZzj == 0) {
            byte[] bArr = new byte[38];
            zzagpVar.zzc(bArr, 0, 38);
            zzagxVar.zza = new zzahb(bArr, 4);
            return zZzi;
        }
        zzahb zzahbVar = zzagxVar.zza;
        if (zzahbVar == null) {
            gx8.c();
            return false;
        }
        if (iZzj == 3) {
            zzey zzeyVar = new zzey(iZzj2);
            zzagpVar.zzc(zzeyVar.zzi(), 0, iZzj2);
            zzagxVar.zza = zzahbVar.zze(zzc(zzeyVar));
            return zZzi;
        }
        if (iZzj == 4) {
            zzey zzeyVar2 = new zzey(iZzj2);
            zzagpVar.zzc(zzeyVar2.zzi(), 0, iZzj2);
            zzeyVar2.zzk(4);
            zzagxVar.zza = new zzahb(zzahbVar.zza, zzahbVar.zzb, zzahbVar.zzc, zzahbVar.zzd, zzahbVar.zze, zzahbVar.zzg, zzahbVar.zzh, zzahbVar.zzj, zzahbVar.zzk, zzahbVar.zzd(zzaic.zzb(Arrays.asList(zzhl.zzb(zzeyVar2, false, false).zza))));
            return zZzi;
        }
        if (iZzj != 6) {
            zzagpVar.zzf(iZzj2);
            return zZzi;
        }
        zzey zzeyVar3 = new zzey(iZzj2);
        zzagpVar.zzc(zzeyVar3.zzi(), 0, iZzj2);
        zzeyVar3.zzk(4);
        zzagxVar.zza = new zzahb(zzahbVar.zza, zzahbVar.zzb, zzahbVar.zzc, zzahbVar.zzd, zzahbVar.zze, zzahbVar.zzg, zzahbVar.zzh, zzahbVar.zzj, zzahbVar.zzk, zzahbVar.zzd(new zzap(zzgzb.zzj(zzaju.zzb(zzeyVar3)))));
        return zZzi;
    }

    public static zzaha zzc(zzey zzeyVar) {
        zzeyVar.zzk(1);
        int iZzx = zzeyVar.zzx();
        long jZzg = zzeyVar.zzg();
        long j = iZzx;
        int i2 = iZzx / 18;
        long[] jArrCopyOf = new long[i2];
        long[] jArrCopyOf2 = new long[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            long jZzD = zzeyVar.zzD();
            if (jZzD == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i3);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i3);
                break;
            }
            jArrCopyOf[i3] = jZzD;
            jArrCopyOf2[i3] = zzeyVar.zzD();
            zzeyVar.zzk(2);
        }
        zzeyVar.zzk((int) ((jZzg + j) - ((long) zzeyVar.zzg())));
        return new zzaha(jArrCopyOf, jArrCopyOf2);
    }
}
