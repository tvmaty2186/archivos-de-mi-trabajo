package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaqu implements zzaqp {
    private static final float[] zza = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    @Nullable
    private final zzash zzb;
    private zzaqt zzg;
    private long zzh;
    private String zzi;
    private zzaia zzj;
    private boolean zzk;
    private final boolean[] zzd = new boolean[4];
    private final zzaqs zze = new zzaqs(128);
    private long zzl = C.TIME_UNSET;

    @Nullable
    private final zzarg zzf = new zzarg(178, 128);

    @Nullable
    private final zzey zzc = new zzey();

    public zzaqu(@Nullable zzash zzashVar, String str) {
        this.zzb = zzashVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zza() {
        zzgv.zzj(this.zzd);
        this.zze.zza();
        zzaqt zzaqtVar = this.zzg;
        if (zzaqtVar != null) {
            zzaqtVar.zza();
        }
        this.zzf.zza();
        this.zzh = 0L;
        this.zzl = C.TIME_UNSET;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzb(zzagr zzagrVar, zzasd zzasdVar) {
        zzasdVar.zza();
        this.zzi = zzasdVar.zzc();
        zzaia zzaiaVarZzt = zzagrVar.zzt(zzasdVar.zzb(), 2);
        this.zzj = zzaiaVarZzt;
        this.zzg = new zzaqt(zzaiaVarZzt);
        this.zzb.zza(zzagrVar, zzasdVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzc(long j, int i2) {
        this.zzl = j;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x010f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0185  */
    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzd(zzey zzeyVar) {
        int i2;
        int i3;
        this.zzg.getClass();
        this.zzj.getClass();
        int iZzg = zzeyVar.zzg();
        int iZze = zzeyVar.zze();
        byte[] bArrZzi = zzeyVar.zzi();
        this.zzh += (long) zzeyVar.zzd();
        this.zzj.zzc(zzeyVar, zzeyVar.zzd());
        while (true) {
            int iZzi = zzgv.zzi(bArrZzi, iZzg, iZze, this.zzd);
            if (iZzi == iZze) {
                break;
            }
            int i4 = iZzi + 3;
            int i5 = zzeyVar.zzi()[i4] & 255;
            int i6 = iZzi - iZzg;
            if (!this.zzk) {
                if (i6 > 0) {
                    this.zze.zzc(bArrZzi, iZzg, iZzi);
                }
                int i7 = i6 < 0 ? -i6 : 0;
                zzaqs zzaqsVar = this.zze;
                if (zzaqsVar.zzb(i5, i7)) {
                    zzaia zzaiaVar = this.zzj;
                    int i8 = zzaqsVar.zzb;
                    String str = this.zzi;
                    str.getClass();
                    byte[] bArrCopyOf = Arrays.copyOf(zzaqsVar.zzc, zzaqsVar.zza);
                    zzet zzetVar = new zzet(bArrCopyOf, bArrCopyOf.length);
                    zzetVar.zzo(i8);
                    zzetVar.zzo(4);
                    zzetVar.zzg();
                    zzetVar.zzh(8);
                    if (zzetVar.zzi()) {
                        zzetVar.zzh(4);
                        zzetVar.zzh(3);
                    }
                    int iZzj = zzetVar.zzj(4);
                    float f = 1.0f;
                    if (iZzj == 15) {
                        int iZzj2 = zzetVar.zzj(8);
                        int iZzj3 = zzetVar.zzj(8);
                        if (iZzj3 == 0) {
                            zzeh.zzc("H263Reader", "Invalid aspect ratio");
                        } else {
                            f = iZzj2 / iZzj3;
                        }
                    } else if (iZzj < 7) {
                        f = zza[iZzj];
                    } else {
                        zzeh.zzc("H263Reader", "Invalid aspect ratio");
                    }
                    float f2 = f;
                    if (zzetVar.zzi()) {
                        zzetVar.zzh(2);
                        zzetVar.zzh(1);
                        if (zzetVar.zzi()) {
                            zzetVar.zzh(15);
                            zzetVar.zzg();
                            zzetVar.zzh(15);
                            zzetVar.zzg();
                            zzetVar.zzh(15);
                            zzetVar.zzg();
                            zzetVar.zzh(3);
                            zzetVar.zzh(11);
                            zzetVar.zzg();
                            zzetVar.zzh(15);
                            zzetVar.zzg();
                            i3 = 2;
                        } else {
                            i3 = 2;
                        }
                    } else {
                        i3 = 2;
                    }
                    if (zzetVar.zzj(i3) != 0) {
                        zzeh.zzc("H263Reader", "Unhandled video object layer shape");
                    }
                    zzetVar.zzg();
                    int iZzj4 = zzetVar.zzj(16);
                    zzetVar.zzg();
                    if (zzetVar.zzi()) {
                        if (iZzj4 == 0) {
                            zzeh.zzc("H263Reader", "Invalid vop_increment_time_resolution");
                        } else {
                            int i9 = iZzj4 - 1;
                            int i10 = 0;
                            while (i9 > 0) {
                                i9 >>= 1;
                                i10++;
                            }
                            zzetVar.zzh(i10);
                        }
                    }
                    zzetVar.zzg();
                    int iZzj5 = zzetVar.zzj(13);
                    zzetVar.zzg();
                    int iZzj6 = zzetVar.zzj(13);
                    zzetVar.zzg();
                    zzetVar.zzg();
                    zzt zztVar = new zzt();
                    zztVar.zza(str);
                    zztVar.zzn("video/mp2t");
                    zztVar.zzo(MimeTypes.VIDEO_MP4V);
                    zztVar.zzv(iZzj5);
                    zztVar.zzw(iZzj6);
                    zztVar.zzC(f2);
                    zztVar.zzr(Collections.singletonList(bArrCopyOf));
                    zzaiaVar.zzD(zztVar.zzQ());
                    this.zzk = true;
                }
            }
            this.zzg.zzc(bArrZzi, iZzg, iZzi);
            zzarg zzargVar = this.zzf;
            if (i6 > 0) {
                zzargVar.zzd(bArrZzi, iZzg, iZzi);
                i2 = 0;
            } else {
                i2 = -i6;
            }
            if (zzargVar.zze(i2)) {
                int iZza = zzgv.zza(zzargVar.zza, zzargVar.zzb);
                zzey zzeyVar2 = this.zzc;
                String str2 = zzfq.zza;
                zzeyVar2.zzb(zzargVar.zza, iZza);
                this.zzb.zzb(this.zzl, zzeyVar2);
            }
            if (i5 == 178) {
                if (zzeyVar.zzi()[iZzi + 2] == 1) {
                    zzargVar.zzc(178);
                }
                i5 = 178;
            }
            int i11 = iZze - iZzi;
            this.zzg.zzd(this.zzh - ((long) i11), i11, this.zzk);
            this.zzg.zzb(i5, this.zzl);
            iZzg = i4;
            iZze = iZze;
        }
        if (!this.zzk) {
            this.zze.zzc(bArrZzi, iZzg, iZze);
        }
        this.zzg.zzc(bArrZzi, iZzg, iZze);
        this.zzf.zzd(bArrZzi, iZzg, iZze);
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzm() {
        zzaqt zzaqtVar = this.zzg;
        zzaqtVar.getClass();
        zzaqtVar.zzd(this.zzh, 0, this.zzk);
        this.zzg.zza();
    }
}
