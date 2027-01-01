package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaqf implements zzaqp {
    private final zzet zza;
    private final zzey zzb;

    @Nullable
    private final String zzc;
    private final int zzd;
    private final String zze;
    private String zzf;
    private zzaia zzg;
    private int zzh;
    private int zzi;
    private boolean zzj;
    private long zzk;
    private zzv zzl;
    private int zzm;
    private long zzn;

    public zzaqf(@Nullable String str, int i2, String str2) {
        zzet zzetVar = new zzet(new byte[128], 128);
        this.zza = zzetVar;
        this.zzb = new zzey(zzetVar.zza);
        this.zzh = 0;
        this.zzn = C.TIME_UNSET;
        this.zzc = str;
        this.zzd = i2;
        this.zze = str2;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zza() {
        this.zzh = 0;
        this.zzi = 0;
        this.zzj = false;
        this.zzn = C.TIME_UNSET;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzb(zzagr zzagrVar, zzasd zzasdVar) {
        zzasdVar.zza();
        this.zzf = zzasdVar.zzc();
        this.zzg = zzagrVar.zzt(zzasdVar.zzb(), 1);
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzc(long j, int i2) {
        this.zzn = j;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzd(zzey zzeyVar) {
        this.zzg.getClass();
        while (zzeyVar.zzd() > 0) {
            int i2 = this.zzh;
            if (i2 == 0) {
                while (zzeyVar.zzd() > 0) {
                    if (this.zzj) {
                        int iZzs = zzeyVar.zzs();
                        if (iZzs == 119) {
                            this.zzj = false;
                            this.zzh = 1;
                            zzey zzeyVar2 = this.zzb;
                            zzeyVar2.zzi()[0] = 11;
                            zzeyVar2.zzi()[1] = 119;
                            this.zzi = 2;
                            break;
                        }
                        this.zzj = iZzs == 11;
                    } else {
                        this.zzj = zzeyVar.zzs() == 11;
                    }
                }
            } else if (i2 != 1) {
                int iMin = Math.min(zzeyVar.zzd(), this.zzm - this.zzi);
                this.zzg.zzc(zzeyVar, iMin);
                int i3 = this.zzi + iMin;
                this.zzi = i3;
                if (i3 == this.zzm) {
                    zzgvz.zzh(this.zzn != C.TIME_UNSET);
                    this.zzg.zze(this.zzn, 1, this.zzm, 0, null);
                    this.zzn += this.zzk;
                    this.zzh = 0;
                }
            } else {
                zzey zzeyVar3 = this.zzb;
                byte[] bArrZzi = zzeyVar3.zzi();
                int iMin2 = Math.min(zzeyVar.zzd(), 128 - this.zzi);
                zzeyVar.zzm(bArrZzi, this.zzi, iMin2);
                int i4 = this.zzi + iMin2;
                this.zzi = i4;
                if (i4 == 128) {
                    zzet zzetVar = this.zza;
                    zzetVar.zzf(0);
                    zzafn zzafnVarZzc = zzafo.zzc(zzetVar);
                    zzv zzvVar = this.zzl;
                    if (zzvVar == null || zzafnVarZzc.zzc != zzvVar.zzI || zzafnVarZzc.zzb != zzvVar.zzK || !Objects.equals(zzafnVarZzc.zza, zzvVar.zzp)) {
                        zzt zztVar = new zzt();
                        zztVar.zza(this.zzf);
                        zztVar.zzn(this.zze);
                        String str = zzafnVarZzc.zza;
                        zztVar.zzo(str);
                        zztVar.zzH(zzafnVarZzc.zzc);
                        zztVar.zzJ(zzafnVarZzc.zzb);
                        zztVar.zze(this.zzc);
                        zztVar.zzg(this.zzd);
                        int i5 = zzafnVarZzc.zzf;
                        zztVar.zzj(i5);
                        if (MimeTypes.AUDIO_AC3.equals(str)) {
                            zztVar.zzi(i5);
                        }
                        zzv zzvVarZzQ = zztVar.zzQ();
                        this.zzl = zzvVarZzQ;
                        this.zzg.zzD(zzvVarZzQ);
                    }
                    this.zzm = zzafnVarZzc.zzd;
                    this.zzk = (((long) zzafnVarZzc.zze) * 1000000) / ((long) this.zzl.zzK);
                    zzeyVar3.zzh(0);
                    this.zzg.zzc(zzeyVar3, 128);
                    this.zzh = 2;
                }
            }
        }
    }
}
