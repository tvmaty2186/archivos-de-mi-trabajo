package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaql implements zzaqp {
    private static final byte[] zza = {73, 68, 51};
    private final boolean zzb;

    @Nullable
    private final String zze;
    private final int zzf;
    private final String zzg;
    private String zzh;
    private zzaia zzi;
    private zzaia zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private boolean zzn;
    private boolean zzo;
    private int zzr;
    private boolean zzs;
    private int zzu;
    private zzaia zzw;
    private long zzx;
    private final zzet zzc = new zzet(new byte[7], 7);
    private final zzey zzd = new zzey(Arrays.copyOf(zza, 10));
    private int zzp = -1;
    private int zzq = -1;
    private long zzt = C.TIME_UNSET;
    private long zzv = C.TIME_UNSET;

    public zzaql(boolean z, @Nullable String str, int i2, String str2) {
        this.zzb = z;
        this.zze = str;
        this.zzf = i2;
        this.zzg = str2;
        zzi();
    }

    public static boolean zze(int i2) {
        return (i2 & 65526) == 65520;
    }

    private final void zzg() {
        this.zzo = false;
        zzi();
    }

    private final boolean zzh(zzey zzeyVar, byte[] bArr, int i2) {
        int iMin = Math.min(zzeyVar.zzd(), i2 - this.zzl);
        zzeyVar.zzm(bArr, this.zzl, iMin);
        int i3 = this.zzl + iMin;
        this.zzl = i3;
        return i3 == i2;
    }

    private final void zzi() {
        this.zzk = 0;
        this.zzl = 0;
        this.zzm = 256;
    }

    private final void zzj(zzaia zzaiaVar, long j, int i2, int i3) {
        this.zzk = 4;
        this.zzl = i2;
        this.zzw = zzaiaVar;
        this.zzx = j;
        this.zzu = i3;
    }

    private final void zzk() {
        this.zzk = 3;
        this.zzl = 0;
    }

    private static final boolean zzl(zzey zzeyVar, byte[] bArr, int i2) {
        if (zzeyVar.zzd() < i2) {
            return false;
        }
        zzeyVar.zzm(bArr, 0, i2);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zza() {
        this.zzv = C.TIME_UNSET;
        zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzb(zzagr zzagrVar, zzasd zzasdVar) {
        zzasdVar.zza();
        this.zzh = zzasdVar.zzc();
        zzaia zzaiaVarZzt = zzagrVar.zzt(zzasdVar.zzb(), 1);
        this.zzi = zzaiaVarZzt;
        this.zzw = zzaiaVarZzt;
        if (!this.zzb) {
            this.zzj = new zzagl();
            return;
        }
        zzasdVar.zza();
        zzaia zzaiaVarZzt2 = zzagrVar.zzt(zzasdVar.zzb(), 5);
        this.zzj = zzaiaVarZzt2;
        zzt zztVar = new zzt();
        zztVar.zza(zzasdVar.zzc());
        zztVar.zzn(this.zzg);
        zztVar.zzo(MimeTypes.APPLICATION_ID3);
        zzaiaVarZzt2.zzD(zztVar.zzQ());
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzc(long j, int i2) {
        this.zzv = j;
    }

    /* JADX WARN: Code duplicated, block: B:143:0x0252 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x0252 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x0252 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:71:0x0206  */
    /* JADX WARN: Code duplicated, block: B:73:0x0214  */
    /* JADX WARN: Code duplicated, block: B:75:0x021f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0223  */
    /* JADX WARN: Code duplicated, block: B:79:0x0227  */
    /* JADX WARN: Code duplicated, block: B:84:0x023a  */
    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzd(zzey zzeyVar) throws zzat {
        int i2;
        boolean z;
        int i3;
        int iZzj;
        byte[] bArrZzi;
        int iZze;
        int i4;
        byte b;
        int i5;
        int i6;
        int i7;
        byte b2;
        this.zzi.getClass();
        String str = zzfq.zza;
        while (zzeyVar.zzd() > 0) {
            int i8 = this.zzk;
            char c = 7;
            int i9 = 3;
            int i10 = 2;
            if (i8 == 0) {
                byte[] bArrZzi2 = zzeyVar.zzi();
                int iZzg = zzeyVar.zzg();
                int iZze2 = zzeyVar.zze();
                while (true) {
                    if (iZzg < iZze2) {
                        int i11 = iZzg + 1;
                        byte b3 = bArrZzi2[iZzg];
                        int i12 = b3 & 255;
                        int i13 = i9;
                        if (this.zzm == 512 && zze((((byte) i12) & 255) | 65280)) {
                            if (!this.zzo) {
                                int i14 = iZzg - 1;
                                zzeyVar.zzh(iZzg);
                                zzet zzetVar = this.zzc;
                                if (zzl(zzeyVar, zzetVar.zza, 1)) {
                                    zzetVar.zzf(4);
                                    int iZzj2 = zzetVar.zzj(1);
                                    int i15 = this.zzp;
                                    if (i15 != -1 && iZzj2 != i15) {
                                        c = 7;
                                    } else if (this.zzq == -1) {
                                        if (zzl(zzeyVar, zzetVar.zza, 4)) {
                                            zzetVar.zzf(14);
                                            iZzj = zzetVar.zzj(13);
                                            c = 7;
                                            if (iZzj >= 7) {
                                                bArrZzi = zzeyVar.zzi();
                                                iZze = zzeyVar.zze();
                                                i4 = i14 + iZzj;
                                                if (i4 >= iZze) {
                                                    b = bArrZzi[i4];
                                                    if (b == -1) {
                                                        i7 = i4 + 1;
                                                        if (i7 != iZze) {
                                                            b2 = bArrZzi[i7];
                                                            if (zze((b2 & 255) | 65280) || ((b2 & 8) >> 3) != iZzj2) {
                                                            }
                                                        }
                                                    } else if (b == 73 || ((i5 = i4 + 1) != iZze && (bArrZzi[i5] != 68 || ((i6 = i4 + 2) != iZze && bArrZzi[i6] != 51)))) {
                                                    }
                                                }
                                            }
                                        }
                                    } else if (zzl(zzeyVar, zzetVar.zza, 1)) {
                                        zzetVar.zzf(i10);
                                        if (zzetVar.zzj(4) == this.zzq) {
                                            zzeyVar.zzh(iZzg + 1);
                                            if (zzl(zzeyVar, zzetVar.zza, 4)) {
                                                zzetVar.zzf(14);
                                                iZzj = zzetVar.zzj(13);
                                                c = 7;
                                                if (iZzj >= 7) {
                                                    bArrZzi = zzeyVar.zzi();
                                                    iZze = zzeyVar.zze();
                                                    i4 = i14 + iZzj;
                                                    if (i4 >= iZze) {
                                                        b = bArrZzi[i4];
                                                        if (b == -1) {
                                                            i7 = i4 + 1;
                                                            if (i7 != iZze) {
                                                                b2 = bArrZzi[i7];
                                                                if (zze((b2 & 255) | 65280)) {
                                                                }
                                                            }
                                                        } else if (b == 73) {
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            c = 7;
                                        }
                                    }
                                } else {
                                    c = 7;
                                }
                            }
                            this.zzr = (b3 & 8) >> 3;
                            this.zzn = 1 == ((b3 & 1) ^ 1);
                            if (this.zzo) {
                                zzk();
                            } else {
                                this.zzk = 1;
                                this.zzl = 0;
                            }
                            zzeyVar.zzh(i11);
                        } else {
                            c = c;
                        }
                        int i16 = this.zzm;
                        int i17 = i16 | i12;
                        if (i17 == 329) {
                            i2 = 2;
                            z = false;
                            i3 = 768;
                        } else if (i17 == 511) {
                            i2 = 2;
                            z = false;
                            i3 = 512;
                        } else if (i17 == 836) {
                            i2 = 2;
                            z = false;
                            i3 = 1024;
                        } else if (i17 == 1075) {
                            this.zzk = 2;
                            this.zzl = i13;
                            this.zzu = 0;
                            this.zzd.zzh(0);
                            zzeyVar.zzh(i11);
                        } else if (i16 != 256) {
                            this.zzm = 256;
                            i9 = i13;
                            i10 = 2;
                        } else {
                            i13 = i13;
                            i2 = 2;
                            z = false;
                            iZzg = i11;
                            i9 = i13;
                            i10 = i2;
                        }
                        this.zzm = i3;
                        iZzg = i11;
                        i9 = i13;
                        i10 = i2;
                    } else {
                        zzeyVar.zzh(iZzg);
                    }
                }
            } else if (i8 != 1) {
                if (i8 == 2) {
                    zzey zzeyVar2 = this.zzd;
                    if (zzh(zzeyVar, zzeyVar2.zzi(), 10)) {
                        this.zzj.zzc(zzeyVar2, 10);
                        zzeyVar2.zzh(6);
                        zzj(this.zzj, 0L, 10, zzeyVar2.zzG() + 10);
                    }
                } else if (i8 != 3) {
                    int iMin = Math.min(zzeyVar.zzd(), this.zzu - this.zzl);
                    this.zzw.zzc(zzeyVar, iMin);
                    int i18 = this.zzl + iMin;
                    this.zzl = i18;
                    if (i18 == this.zzu) {
                        zzgvz.zzh(this.zzv != C.TIME_UNSET);
                        this.zzw.zze(this.zzv, 1, this.zzu, 0, null);
                        this.zzv += this.zzx;
                        zzi();
                    }
                } else {
                    int i19 = true != this.zzn ? 5 : 7;
                    zzet zzetVar2 = this.zzc;
                    if (zzh(zzeyVar, zzetVar2.zza, i19)) {
                        zzetVar2.zzf(0);
                        if (this.zzs) {
                            zzetVar2.zzh(10);
                        } else {
                            int iZzj3 = zzetVar2.zzj(2) + 1;
                            if (iZzj3 != 2) {
                                StringBuilder sb = new StringBuilder(String.valueOf(iZzj3).length() + 50);
                                sb.append("Detected audio object type: ");
                                sb.append(iZzj3);
                                sb.append(", but assuming AAC LC.");
                                zzeh.zzc("AdtsReader", sb.toString());
                            }
                            zzetVar2.zzh(5);
                            int iZzj4 = zzetVar2.zzj(3);
                            int i20 = this.zzq;
                            byte[] bArr = {(byte) (((i20 >> 1) & 7) | 16), (byte) (((iZzj4 << 3) & 120) | ((i20 << 7) & 128))};
                            zzafl zzaflVarZza = zzafm.zza(bArr);
                            zzt zztVar = new zzt();
                            zztVar.zza(this.zzh);
                            zztVar.zzn(this.zzg);
                            zztVar.zzo(MimeTypes.AUDIO_AAC);
                            zztVar.zzk(zzaflVarZza.zzc);
                            zztVar.zzH(zzaflVarZza.zzb);
                            zztVar.zzJ(zzaflVarZza.zza);
                            zztVar.zzr(Collections.singletonList(bArr));
                            zztVar.zze(this.zze);
                            zztVar.zzg(this.zzf);
                            zzv zzvVarZzQ = zztVar.zzQ();
                            this.zzt = 1024000000 / ((long) zzvVarZzQ.zzK);
                            this.zzi.zzD(zzvVarZzQ);
                            this.zzs = true;
                        }
                        zzetVar2.zzh(4);
                        int iZzj5 = zzetVar2.zzj(13);
                        int i21 = iZzj5 - 7;
                        if (this.zzn) {
                            i21 = iZzj5 - 9;
                        }
                        zzj(this.zzi, this.zzt, 0, i21);
                    }
                }
            } else if (zzeyVar.zzd() != 0) {
                zzet zzetVar3 = this.zzc;
                zzetVar3.zza[0] = zzeyVar.zzi()[zzeyVar.zzg()];
                zzetVar3.zzf(2);
                int iZzj6 = zzetVar3.zzj(4);
                int i22 = this.zzq;
                if (i22 == -1 || iZzj6 == i22) {
                    if (!this.zzo) {
                        this.zzo = true;
                        this.zzp = this.zzr;
                        this.zzq = iZzj6;
                    }
                    zzk();
                } else {
                    zzg();
                }
            }
        }
    }
}
