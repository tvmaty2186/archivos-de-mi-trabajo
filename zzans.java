package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzans extends zzanv {
    private static final byte[] zza = {79, 112, 117, 115, 72, 101, 97, 100};
    private static final byte[] zzb = {79, 112, 117, 115, 84, 97, 103, 115};
    private boolean zzc;

    public static boolean zzd(zzey zzeyVar) {
        return zzk(zzeyVar, zza);
    }

    private static boolean zzk(zzey zzeyVar, byte[] bArr) {
        if (zzeyVar.zzd() < 8) {
            return false;
        }
        int iZzg = zzeyVar.zzg();
        byte[] bArr2 = new byte[8];
        zzeyVar.zzm(bArr2, 0, 8);
        zzeyVar.zzh(iZzg);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // com.google.android.gms.internal.ads.zzanv
    public final void zza(boolean z) {
        super.zza(z);
        if (z) {
            this.zzc = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzanv
    public final long zzb(zzey zzeyVar) {
        return zzi(zzhc.zzd(zzeyVar.zzi()));
    }

    @Override // com.google.android.gms.internal.ads.zzanv
    public final boolean zzc(zzey zzeyVar, long j, zzant zzantVar) throws zzat {
        if (zzk(zzeyVar, zza)) {
            byte[] bArrCopyOf = Arrays.copyOf(zzeyVar.zzi(), zzeyVar.zze());
            int i2 = bArrCopyOf[9] & 255;
            List listZza = zzhc.zza(bArrCopyOf);
            if (zzantVar.zza != null) {
                return true;
            }
            zzt zztVar = new zzt();
            zztVar.zzn("audio/ogg");
            zztVar.zzo(MimeTypes.AUDIO_OPUS);
            zztVar.zzH(i2);
            zztVar.zzJ(48000);
            zztVar.zzr(listZza);
            zzantVar.zza = zztVar.zzQ();
            return true;
        }
        if (!zzk(zzeyVar, zzb)) {
            zzantVar.zza.getClass();
            return false;
        }
        zzantVar.zza.getClass();
        if (this.zzc) {
            return true;
        }
        this.zzc = true;
        zzeyVar.zzk(8);
        zzap zzapVarZzb = zzaic.zzb(zzgzb.zzq(zzhl.zzb(zzeyVar, false, false).zza));
        if (zzapVarZzb == null) {
            return true;
        }
        zzt zztVarZza = zzantVar.zza.zza();
        zztVarZza.zzl(zzapVarZzb.zzf(zzantVar.zza.zzl));
        zzantVar.zza = zztVarZza.zzQ();
        return true;
    }
}
