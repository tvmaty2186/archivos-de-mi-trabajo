package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaqi implements zzaqp {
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
    private boolean zzk;
    private long zzl;
    private zzv zzm;
    private int zzn;
    private long zzo;

    public zzaqi(@Nullable String str, int i2, String str2) {
        zzet zzetVar = new zzet(new byte[16], 16);
        this.zza = zzetVar;
        this.zzb = new zzey(zzetVar.zza);
        this.zzh = 0;
        this.zzi = 0;
        this.zzj = false;
        this.zzk = false;
        this.zzo = C.TIME_UNSET;
        this.zzc = str;
        this.zzd = i2;
        this.zze = str2;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zza() {
        this.zzh = 0;
        this.zzi = 0;
        this.zzj = false;
        this.zzk = false;
        this.zzo = C.TIME_UNSET;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzb(zzagr zzagrVar, zzasd zzasdVar) {
        zzasdVar.zza();
        this.zzf = zzasdVar.zzc();
        this.zzg = zzagrVar.zzt(zzasdVar.zzb(), 1);
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzc(long j, int i2) {
        this.zzo = j;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x012c  */
    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzd(zzey zzeyVar) {
        boolean z;
        this.zzg.getClass();
        while (zzeyVar.zzd() > 0) {
            int i2 = this.zzh;
            if (i2 == 0) {
                while (true) {
                    if (zzeyVar.zzd() > 0) {
                        if (this.zzj) {
                            int iZzs = zzeyVar.zzs();
                            this.zzj = iZzs == 172;
                            if (iZzs == 64) {
                                if (iZzs != 65) {
                                    z = false;
                                }
                                this.zzk = z;
                                this.zzh = 1;
                                zzey zzeyVar2 = this.zzb;
                                zzeyVar2.zzi()[0] = -84;
                                zzeyVar2.zzi()[1] = true == this.zzk ? (byte) 65 : (byte) 64;
                                this.zzi = 2;
                            } else if (iZzs == 65) {
                            }
                            z = true;
                            this.zzk = z;
                            this.zzh = 1;
                            zzey zzeyVar3 = this.zzb;
                            zzeyVar3.zzi()[0] = -84;
                            zzeyVar3.zzi()[1] = true == this.zzk ? (byte) 65 : (byte) 64;
                            this.zzi = 2;
                        } else {
                            this.zzj = zzeyVar.zzs() == 172;
                        }
                    }
                }
            } else if (i2 != 1) {
                int iMin = Math.min(zzeyVar.zzd(), this.zzn - this.zzi);
                this.zzg.zzc(zzeyVar, iMin);
                int i3 = this.zzi + iMin;
                this.zzi = i3;
                if (i3 == this.zzn) {
                    zzgvz.zzh(this.zzo != C.TIME_UNSET);
                    this.zzg.zze(this.zzo, 1, this.zzn, 0, null);
                    this.zzo += this.zzl;
                    this.zzh = 0;
                }
            } else {
                zzey zzeyVar4 = this.zzb;
                byte[] bArrZzi = zzeyVar4.zzi();
                int iMin2 = Math.min(zzeyVar.zzd(), 16 - this.zzi);
                zzeyVar.zzm(bArrZzi, this.zzi, iMin2);
                int i4 = this.zzi + iMin2;
                this.zzi = i4;
                if (i4 == 16) {
                    zzet zzetVar = this.zza;
                    zzetVar.zzf(0);
                    zzafq zzafqVarZzb = zzafr.zzb(zzetVar);
                    zzv zzvVar = this.zzm;
                    if (zzvVar == null || zzvVar.zzI != 2 || zzafqVarZzb.zza != zzvVar.zzK || !"audio/ac4".equals(zzvVar.zzp)) {
                        zzt zztVar = new zzt();
                        zztVar.zza(this.zzf);
                        zztVar.zzn(this.zze);
                        zztVar.zzo("audio/ac4");
                        zztVar.zzH(2);
                        zztVar.zzJ(zzafqVarZzb.zza);
                        zztVar.zze(this.zzc);
                        zztVar.zzg(this.zzd);
                        zzv zzvVarZzQ = zztVar.zzQ();
                        this.zzm = zzvVarZzQ;
                        this.zzg.zzD(zzvVarZzQ);
                    }
                    this.zzn = zzafqVarZzb.zzb;
                    this.zzl = (((long) zzafqVarZzb.zzc) * 1000000) / ((long) this.zzm.zzK);
                    zzeyVar4.zzh(0);
                    this.zzg.zzc(zzeyVar4, 16);
                    this.zzh = 2;
                }
            }
        }
    }
}
