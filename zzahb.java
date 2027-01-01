package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteOrder;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzahb {
    public final int zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final int zzi;
    public final long zzj;

    @Nullable
    public final zzaha zzk;

    @Nullable
    private final zzap zzl;

    public zzahb(byte[] bArr, int i2) {
        zzet zzetVar = new zzet(bArr, bArr.length);
        zzetVar.zzf(i2 * 8);
        this.zza = zzetVar.zzj(16);
        this.zzb = zzetVar.zzj(16);
        this.zzc = zzetVar.zzj(24);
        this.zzd = zzetVar.zzj(24);
        int iZzj = zzetVar.zzj(20);
        this.zze = iZzj;
        this.zzf = zzf(iZzj);
        this.zzg = zzetVar.zzj(3) + 1;
        int iZzj2 = zzetVar.zzj(5) + 1;
        this.zzh = iZzj2;
        this.zzi = zzg(iZzj2);
        this.zzj = zzetVar.zzk(36);
        this.zzk = null;
        this.zzl = null;
    }

    private static int zzf(int i2) {
        switch (i2) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    private static int zzg(int i2) {
        if (i2 == 8) {
            return 1;
        }
        if (i2 == 12) {
            return 2;
        }
        if (i2 == 16) {
            return 4;
        }
        if (i2 == 20) {
            return 5;
        }
        if (i2 != 24) {
            return i2 != 32 ? -1 : 7;
        }
        return 6;
    }

    public final long zza() {
        long j = this.zzj;
        return j == 0 ? C.TIME_UNSET : (j * 1000000) / ((long) this.zze);
    }

    public final long zzb(long j) {
        String str = zzfq.zza;
        return Math.max(0L, Math.min((j * ((long) this.zze)) / 1000000, this.zzj - 1));
    }

    public final zzv zzc(byte[] bArr, @Nullable zzap zzapVar) {
        bArr[4] = -128;
        zzap zzapVarZzd = zzd(zzapVar);
        zzt zztVar = new zzt();
        zztVar.zzo(MimeTypes.AUDIO_FLAC);
        int i2 = this.zzd;
        if (i2 <= 0) {
            i2 = -1;
        }
        zztVar.zzp(i2);
        zztVar.zzH(this.zzg);
        zztVar.zzJ(this.zze);
        zztVar.zzK(zzfq.zzC(this.zzh, ByteOrder.LITTLE_ENDIAN));
        zztVar.zzr(Collections.singletonList(bArr));
        zztVar.zzl(zzapVarZzd);
        return zztVar.zzQ();
    }

    @Nullable
    public final zzap zzd(@Nullable zzap zzapVar) {
        zzap zzapVar2 = this.zzl;
        return zzapVar2 == null ? zzapVar : zzapVar2.zzf(zzapVar);
    }

    public final zzahb zze(@Nullable zzaha zzahaVar) {
        return new zzahb(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzg, this.zzh, this.zzj, zzahaVar, this.zzl);
    }

    public zzahb(int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j, @Nullable zzaha zzahaVar, @Nullable zzap zzapVar) {
        this.zza = i2;
        this.zzb = i3;
        this.zzc = i4;
        this.zzd = i5;
        this.zze = i6;
        this.zzf = zzf(i6);
        this.zzg = i7;
        this.zzh = i8;
        this.zzi = zzg(i8);
        this.zzj = j;
        this.zzk = zzahaVar;
        this.zzl = zzapVar;
    }
}
