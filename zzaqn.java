package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaqn implements zzaqp {
    private final zzey zza;

    @Nullable
    private final String zzc;
    private final int zzd;
    private String zzf;
    private zzaia zzg;
    private int zzi;
    private int zzj;
    private int zzk;
    private long zzl;
    private zzv zzm;
    private int zzn;
    private int zzo;
    private int zzp;
    private boolean zzs;
    private boolean zzv;
    private boolean zzw;
    private int zzh = 0;
    private long zzt = C.TIME_UNSET;
    private long zzu = C.TIME_UNSET;
    private final AtomicInteger zzb = new AtomicInteger();
    private int zzq = -1;
    private int zzr = -1;
    private final String zze = "video/mp2t";

    public zzaqn(@Nullable String str, int i2, int i3, String str2) {
        this.zza = new zzey(new byte[i3]);
        this.zzc = str;
        this.zzd = i2;
    }

    private final boolean zzg(zzey zzeyVar, byte[] bArr, int i2) {
        int iMin = Math.min(zzeyVar.zzd(), i2 - this.zzi);
        zzeyVar.zzm(bArr, this.zzi, iMin);
        int i3 = this.zzi + iMin;
        this.zzi = i3;
        return i3 == i2;
    }

    private final void zzh(int i2) {
        byte[] bArrZzi = this.zza.zzi();
        bArrZzi[0] = (byte) ((i2 >> 24) & 255);
        bArrZzi[1] = (byte) ((i2 >> 16) & 255);
        bArrZzi[2] = (byte) ((i2 >> 8) & 255);
        bArrZzi[3] = (byte) (i2 & 255);
        this.zzi = 4;
    }

    private final void zzi(zzagm zzagmVar) {
        int i2;
        int i3 = zzagmVar.zzb;
        if (i3 == -2147483647 || (i2 = zzagmVar.zzc) == -1) {
            return;
        }
        String str = zzagmVar.zza;
        if (str == null) {
            zzv zzvVar = this.zzm;
            str = zzvVar != null ? zzvVar.zzp : null;
        }
        zzv zzvVar2 = this.zzm;
        if (zzvVar2 != null && !this.zzs && i2 == zzvVar2.zzI && i3 == zzvVar2.zzK && Objects.equals(str, zzvVar2.zzp)) {
            return;
        }
        zzv zzvVar3 = this.zzm;
        zzt zztVar = zzvVar3 == null ? new zzt() : zzvVar3.zza();
        zztVar.zza(this.zzf);
        zztVar.zzn(this.zze);
        zztVar.zzo(str);
        zztVar.zzH(i2);
        zztVar.zzJ(i3);
        zztVar.zze(this.zzc);
        zztVar.zzg(this.zzd);
        zzv zzvVarZzQ = zztVar.zzQ();
        this.zzm = zzvVarZzQ;
        this.zzg.zzD(zzvVarZzQ);
        this.zzs = false;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zza() {
        this.zzh = 0;
        this.zzi = 0;
        this.zzk = 0;
        this.zzj = 0;
        this.zzo = 0;
        this.zzt = C.TIME_UNSET;
        this.zzu = C.TIME_UNSET;
        this.zzb.set(0);
        this.zzs = false;
        this.zzw = this.zzv;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzb(zzagr zzagrVar, zzasd zzasdVar) {
        zzasdVar.zza();
        this.zzf = zzasdVar.zzc();
        this.zzg = zzagrVar.zzt(zzasdVar.zzb(), 1);
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzc(long j, int i2) {
        if (j != C.TIME_UNSET) {
            if (this.zzh != 0) {
                this.zzu = j;
            } else {
                this.zzt = j;
                this.zzu = C.TIME_UNSET;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzd(zzey zzeyVar) throws zzat {
        int i2;
        int i3;
        int i4;
        byte b;
        int i5;
        this.zzg.getClass();
        while (zzeyVar.zzd() > 0) {
            int i6 = 2;
            switch (this.zzh) {
                case 0:
                    while (zzeyVar.zzd() > 0) {
                        int i7 = this.zzk << 8;
                        this.zzk = i7;
                        int iZzs = i7 | zzeyVar.zzs();
                        this.zzk = iZzs;
                        int iZzb = zzagn.zzb(iZzs);
                        this.zzp = iZzb;
                        if (iZzb != 0) {
                            zzh(this.zzk);
                            this.zzk = 0;
                            if (!this.zzw || this.zzp != 2) {
                                int i8 = this.zzp;
                                if (i8 == 1) {
                                    this.zzw = false;
                                    i8 = 1;
                                }
                                int i9 = i8;
                                if (i8 != 3 && i8 != 4) {
                                    if (i9 == 1) {
                                        this.zzh = 1;
                                        break;
                                    } else {
                                        this.zzh = 2;
                                        break;
                                    }
                                }
                                this.zzh = 4;
                                break;
                            }
                            this.zzi = 0;
                            break;
                        }
                    }
                    break;
                case 1:
                    zzey zzeyVar2 = this.zza;
                    if (zzg(zzeyVar, zzeyVar2.zzi(), 18)) {
                        this.zzv = true;
                        byte[] bArrZzi = zzeyVar2.zzi();
                        if (this.zzm == null) {
                            this.zzm = zzagn.zzc(bArrZzi, this.zzf, this.zzc, this.zzd, this.zze, null);
                            this.zzs = true;
                        }
                        this.zzn = zzagn.zzd(bArrZzi);
                        byte b2 = bArrZzi[0];
                        if (b2 != -2) {
                            if (b2 != -1) {
                                if (b2 != 31) {
                                    i4 = (bArrZzi[4] & 1) << 6;
                                    i2 = (bArrZzi[5] & 252) >> 2;
                                } else {
                                    i2 = (bArrZzi[5] & 7) << 4;
                                    b = bArrZzi[6];
                                }
                                this.zzl = zzhcr.zza(zzfq.zzu(((i2 | i4) + 1) * 32, this.zzm.zzK));
                                zzeyVar2.zzh(0);
                                this.zzg.zzc(zzeyVar2, 18);
                                this.zzh = 6;
                            } else {
                                i2 = (bArrZzi[4] & 7) << 4;
                                b = bArrZzi[7];
                            }
                            i3 = b & 60;
                        } else {
                            i2 = (bArrZzi[5] & 1) << 6;
                            i3 = bArrZzi[4] & 252;
                        }
                        i4 = i3 >> 2;
                        this.zzl = zzhcr.zza(zzfq.zzu(((i2 | i4) + 1) * 32, this.zzm.zzK));
                        zzeyVar2.zzh(0);
                        this.zzg.zzc(zzeyVar2, 18);
                        this.zzh = 6;
                        break;
                    }
                    break;
                case 2:
                    zzey zzeyVar3 = this.zza;
                    if (zzg(zzeyVar, zzeyVar3.zzi(), 7)) {
                        this.zzq = zzagn.zzf(zzeyVar3.zzi());
                        this.zzh = 3;
                    }
                    break;
                case 3:
                    zzey zzeyVar4 = this.zza;
                    if (zzg(zzeyVar, zzeyVar4.zzi(), this.zzq)) {
                        zzagm zzagmVarZze = zzagn.zze(zzeyVar4.zzi());
                        zzi(zzagmVarZze);
                        this.zzn = zzagmVarZze.zzd;
                        long j = zzagmVarZze.zze;
                        if (j != C.TIME_UNSET) {
                            this.zzl = j;
                        }
                        zzeyVar4.zzh(0);
                        this.zzg.zzc(zzeyVar4, this.zzq);
                        this.zzh = 6;
                    }
                    break;
                case 4:
                    zzey zzeyVar5 = this.zza;
                    if (zzg(zzeyVar, zzeyVar5.zzi(), 6)) {
                        int iZzh = zzagn.zzh(zzeyVar5.zzi());
                        this.zzr = iZzh;
                        int i10 = this.zzi;
                        if (i10 > iZzh) {
                            int i11 = i10 - iZzh;
                            this.zzi = i10 - i11;
                            zzeyVar.zzh(zzeyVar.zzg() - i11);
                        }
                        this.zzh = 5;
                    }
                    break;
                case 5:
                    zzey zzeyVar6 = this.zza;
                    if (zzg(zzeyVar, zzeyVar6.zzi(), this.zzr)) {
                        zzagm zzagmVarZzg = zzagn.zzg(zzeyVar6.zzi(), this.zzb);
                        if (this.zzp == 3) {
                            zzi(zzagmVarZzg);
                        }
                        this.zzn = zzagmVarZzg.zzd;
                        long j2 = zzagmVarZzg.zze;
                        if (j2 == C.TIME_UNSET) {
                            j2 = 0;
                        }
                        this.zzl = j2;
                        zzeyVar6.zzh(0);
                        this.zzg.zzc(zzeyVar6, this.zzr);
                        this.zzh = 6;
                    }
                    break;
                case 6:
                    int iMin = Math.min(zzeyVar.zzd(), this.zzn - this.zzi);
                    this.zzg.zzc(zzeyVar, iMin);
                    int i12 = this.zzi + iMin;
                    this.zzi = i12;
                    int i13 = this.zzn;
                    if (i12 == i13) {
                        if (this.zzp != 1) {
                            zzgvz.zzh(this.zzt != C.TIME_UNSET);
                            int i14 = this.zzn;
                            int i15 = this.zzp;
                            if (i15 == 2) {
                                i5 = this.zzo;
                            } else {
                                i6 = i15;
                                i5 = 0;
                            }
                            int i16 = i14 + i5;
                            long j3 = this.zzt;
                            this.zzg.zze(j3, i6 == 4 ? 0 : 1, i16, 0, null);
                            this.zzt += this.zzl;
                            long j4 = this.zzu;
                            if (j4 != C.TIME_UNSET) {
                                if (j4 != j3) {
                                    this.zzt = j4;
                                }
                                this.zzu = C.TIME_UNSET;
                            }
                            this.zzo = 0;
                            this.zzh = 0;
                        } else {
                            this.zzo = i13;
                            this.zzi = 0;
                            this.zzj = 0;
                            this.zzh = 7;
                        }
                    }
                    break;
                default:
                    while (zzeyVar.zzd() > 0 && this.zzi < 4) {
                        int i17 = this.zzj << 8;
                        this.zzj = i17;
                        this.zzj = i17 | zzeyVar.zzs();
                        this.zzi++;
                    }
                    if (this.zzi == 4) {
                        if (zzagn.zzb(this.zzj) != 2) {
                            if (this.zzs) {
                                zzaia zzaiaVar = this.zzg;
                                zzv zzvVar = this.zzm;
                                zzvVar.getClass();
                                zzaiaVar.zzD(zzvVar);
                                this.zzs = false;
                            }
                            zzgvz.zzh(this.zzt != C.TIME_UNSET);
                            long j5 = this.zzt;
                            this.zzg.zze(j5, 1, this.zzo, 0, null);
                            this.zzt += this.zzl;
                            long j6 = this.zzu;
                            if (j6 != C.TIME_UNSET) {
                                if (j6 != j5) {
                                    this.zzt = j6;
                                }
                                this.zzu = C.TIME_UNSET;
                            }
                            this.zzo = 0;
                            int i18 = this.zzj;
                            this.zzk = i18;
                            this.zzj = 0;
                            int iZzb2 = zzagn.zzb(i18);
                            this.zzp = iZzb2;
                            if (iZzb2 == 3 || iZzb2 == 4) {
                                zzh(i18);
                                this.zzk = 0;
                                this.zzh = 4;
                            } else if (iZzb2 != 1) {
                                this.zzi = 0;
                                this.zzh = 0;
                            } else {
                                zzh(i18);
                                this.zzk = 0;
                                this.zzh = 1;
                            }
                        } else {
                            zzh(this.zzj);
                            this.zzp = 2;
                            this.zzj = 0;
                            this.zzh = 2;
                        }
                    }
                    break;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzm() {
        if (this.zzh == 7) {
            zzaia zzaiaVar = this.zzg;
            zzaiaVar.getClass();
            if (this.zzs) {
                zzv zzvVar = this.zzm;
                zzvVar.getClass();
                zzaiaVar.zzD(zzvVar);
                this.zzs = false;
            }
            long j = this.zzt;
            if (j != C.TIME_UNSET) {
                this.zzg.zze(j, 1, this.zzo, 0, null);
                this.zzt += this.zzl;
            }
            this.zzo = 0;
            this.zzi = 0;
            this.zzk = 0;
            this.zzj = 0;
            this.zzh = 0;
        }
    }
}
