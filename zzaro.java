package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaro implements zzago {
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private long zzh;

    @Nullable
    private zzark zzi;
    private zzagr zzj;
    private boolean zzk;
    private final zzfn zza = new zzfn(0);
    private final zzey zzc = new zzey(4096);
    private final SparseArray zzb = new SparseArray();
    private final zzarl zzd = new zzarl();

    private final void zzh() {
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.zzb;
            if (i2 >= sparseArray.size()) {
                return;
            }
            ((zzarm) sparseArray.valueAt(i2)).zzc();
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        byte[] bArr = new byte[14];
        zzagpVar.zzi(bArr, 0, 14);
        if ((((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) != 442 || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        zzagpVar.zzk(bArr[13] & 7);
        zzagpVar.zzi(bArr, 0, 3);
        return ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255)) == 1;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        this.zzj = zzagrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final int zzd(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        zzaqp zzaqrVar;
        zzagr zzagrVar = this.zzj;
        zzagrVar.getClass();
        long jZzo = zzagpVar.zzo();
        if (jZzo != -1) {
            zzarl zzarlVar = this.zzd;
            if (!zzarlVar.zza()) {
                return zzarlVar.zzc(zzagpVar, zzahoVar);
            }
        }
        if (!this.zzk) {
            this.zzk = true;
            zzarl zzarlVar2 = this.zzd;
            if (zzarlVar2.zzd() != C.TIME_UNSET) {
                zzark zzarkVar = new zzark(zzarlVar2.zzb(), zzarlVar2.zzd(), jZzo);
                this.zzi = zzarkVar;
                this.zzj.zzx(zzarkVar.zza());
            } else {
                zzagrVar.zzx(new zzahq(zzarlVar2.zzd(), 0L));
            }
        }
        zzark zzarkVar2 = this.zzi;
        if (zzarkVar2 != null && zzarkVar2.zzc()) {
            return zzarkVar2.zzd(zzagpVar, zzahoVar);
        }
        zzagpVar.zzl();
        long jZzm = jZzo != -1 ? jZzo - zzagpVar.zzm() : -1L;
        if (jZzm != -1 && jZzm < 4) {
            zzh();
            return -1;
        }
        zzey zzeyVar = this.zzc;
        if (!zzagpVar.zzh(zzeyVar.zzi(), 0, 4, true)) {
            zzh();
            return -1;
        }
        zzeyVar.zzh(0);
        int iZzB = zzeyVar.zzB();
        if (iZzB == 441) {
            zzh();
            return -1;
        }
        if (iZzB == 442) {
            zzagpVar.zzi(zzeyVar.zzi(), 0, 10);
            zzeyVar.zzh(9);
            zzagpVar.zzf((zzeyVar.zzs() & 7) + 14);
            return 0;
        }
        if (iZzB == 443) {
            zzagpVar.zzi(zzeyVar.zzi(), 0, 2);
            zzeyVar.zzh(0);
            zzagpVar.zzf(zzeyVar.zzt() + 6);
            return 0;
        }
        if ((iZzB >> 8) != 1) {
            zzagpVar.zzf(1);
            return 0;
        }
        int i2 = iZzB & 255;
        SparseArray sparseArray = this.zzb;
        zzarm zzarmVar = (zzarm) sparseArray.get(i2);
        if (!this.zze) {
            if (zzarmVar == null) {
                if (i2 == 189) {
                    zzaqrVar = new zzaqf(null, 0, "video/mp2p");
                    this.zzf = true;
                    this.zzh = zzagpVar.zzn();
                } else if ((iZzB & 224) == 192) {
                    zzaqrVar = new zzarb(null, 0, "video/mp2p");
                    this.zzf = true;
                    this.zzh = zzagpVar.zzn();
                } else if ((iZzB & PsExtractor.VIDEO_STREAM_MASK) == 224) {
                    zzaqrVar = new zzaqr(null, "video/mp2p");
                    this.zzg = true;
                    this.zzh = zzagpVar.zzn();
                } else {
                    zzaqrVar = null;
                }
                if (zzaqrVar != null) {
                    zzaqrVar.zzb(this.zzj, new zzasd(Integer.MIN_VALUE, i2, 256));
                    zzarm zzarmVar2 = new zzarm(zzaqrVar, this.zza, i2 == 189, null);
                    sparseArray.put(i2, zzarmVar2);
                    zzarmVar = zzarmVar2;
                }
            }
            boolean z = this.zzf;
            long j = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            if (z && this.zzg) {
                j = PlaybackStateCompat.ACTION_PLAY_FROM_URI + this.zzh;
            }
            if (zzagpVar.zzn() > j) {
                this.zze = true;
                this.zzj.zzw();
            }
        }
        zzagpVar.zzi(zzeyVar.zzi(), 0, 2);
        zzeyVar.zzh(0);
        int iZzt = zzeyVar.zzt() + 6;
        if (zzarmVar == null) {
            zzagpVar.zzf(iZzt);
        } else {
            zzeyVar.zza(iZzt);
            zzagpVar.zzc(zzeyVar.zzi(), 0, iZzt);
            zzeyVar.zzh(6);
            zzarmVar.zzb(zzeyVar);
            zzeyVar.zzf(zzeyVar.zzj());
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        zzfn zzfnVar = this.zza;
        if (zzfnVar.zzc() != C.TIME_UNSET) {
            long jZza = zzfnVar.zza();
            if (jZza != C.TIME_UNSET && jZza != 0 && jZza != j2) {
                zzfnVar.zzd(j2);
            }
        } else {
            zzfnVar.zzd(j2);
        }
        zzark zzarkVar = this.zzi;
        int i2 = 0;
        if (zzarkVar != null) {
            zzarkVar.zzb(j2);
        }
        while (true) {
            SparseArray sparseArray = this.zzb;
            if (i2 >= sparseArray.size()) {
                return;
            }
            ((zzarm) sparseArray.valueAt(i2)).zza();
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }
}
