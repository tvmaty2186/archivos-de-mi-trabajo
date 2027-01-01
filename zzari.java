package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.k5c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzari implements zzase {
    private final zzaqp zza;
    private final zzet zzb = new zzet(new byte[10], 10);
    private int zzc = 0;
    private int zzd;
    private zzfn zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;
    private boolean zzk;

    public zzari(zzaqp zzaqpVar) {
        this.zza = zzaqpVar;
    }

    private final void zze(int i2) {
        this.zzc = i2;
        this.zzd = 0;
    }

    private final boolean zzf(zzey zzeyVar, @Nullable byte[] bArr, int i2) {
        int iMin = Math.min(zzeyVar.zzd(), i2 - this.zzd);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            zzeyVar.zzk(iMin);
        } else {
            zzeyVar.zzm(bArr, this.zzd, iMin);
        }
        int i3 = this.zzd + iMin;
        this.zzd = i3;
        return i3 == i2;
    }

    @Override // com.google.android.gms.internal.ads.zzase
    public final void zza(zzfn zzfnVar, zzagr zzagrVar, zzasd zzasdVar) {
        this.zze = zzfnVar;
        this.zza.zzb(zzagrVar, zzasdVar);
    }

    @Override // com.google.android.gms.internal.ads.zzase
    public final void zzb() {
        this.zzc = 0;
        this.zzd = 0;
        this.zzh = false;
        this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzase
    public final void zzc(zzey zzeyVar, int i2) throws zzat {
        int i3;
        int i4;
        long jZze;
        this.zze.getClass();
        int i5 = -1;
        int i6 = 2;
        if ((i2 & 1) != 0) {
            int i7 = this.zzc;
            if (i7 != 0 && i7 != 1) {
                if (i7 != 2) {
                    int i8 = this.zzj;
                    if (i8 != -1) {
                        StringBuilder sb = new StringBuilder(String.valueOf(i8).length() + 48);
                        sb.append("Unexpected start indicator: expected ");
                        sb.append(i8);
                        sb.append(" more bytes");
                        zzeh.zzc("PesReader", sb.toString());
                    }
                    this.zza.zzf();
                } else {
                    zzeh.zzc("PesReader", "Unexpected start indicator reading extended header");
                }
            }
            if (zzeyVar.zze() == 0) {
                this.zza.zzm();
            }
            zze(1);
        }
        int i9 = i2;
        while (zzeyVar.zzd() > 0) {
            int i10 = this.zzc;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != i6) {
                        int iZzd = zzeyVar.zzd();
                        int i11 = this.zzj;
                        int i12 = i11 != i5 ? iZzd - i11 : 0;
                        if (i12 > 0) {
                            iZzd -= i12;
                            zzeyVar.zzf(zzeyVar.zzg() + iZzd);
                        }
                        zzaqp zzaqpVar = this.zza;
                        zzaqpVar.zzd(zzeyVar);
                        int i13 = this.zzj;
                        if (i13 != i5) {
                            int i14 = i13 - iZzd;
                            this.zzj = i14;
                            if (i14 == 0) {
                                zzaqpVar.zzf();
                                zze(1);
                            }
                        }
                    } else {
                        int iMin = Math.min(10, this.zzi);
                        zzet zzetVar = this.zzb;
                        if (zzf(zzeyVar, zzetVar.zza, iMin) && zzf(zzeyVar, null, this.zzi)) {
                            zzetVar.zzf(0);
                            if (this.zzf) {
                                zzetVar.zzh(4);
                                long jZzj = zzetVar.zzj(3);
                                zzetVar.zzh(1);
                                int iZzj = zzetVar.zzj(15) << 15;
                                zzetVar.zzh(1);
                                long jZzj2 = zzetVar.zzj(15);
                                zzetVar.zzh(1);
                                if (!this.zzh && this.zzg) {
                                    zzetVar.zzh(4);
                                    long jZzj3 = ((long) zzetVar.zzj(3)) << 30;
                                    zzetVar.zzh(1);
                                    int iZzj2 = zzetVar.zzj(15) << 15;
                                    zzetVar.zzh(1);
                                    long jZzj4 = zzetVar.zzj(15);
                                    zzetVar.zzh(1);
                                    this.zze.zze(jZzj3 | ((long) iZzj2) | jZzj4);
                                    this.zzh = true;
                                }
                                jZze = this.zze.zze(jZzj2 | (jZzj << 30) | ((long) iZzj));
                            } else {
                                jZze = C.TIME_UNSET;
                            }
                            i9 |= true != this.zzk ? 0 : 4;
                            this.zza.zzc(jZze, i9);
                            zze(3);
                            i5 = -1;
                            i6 = 2;
                        }
                    }
                    i3 = i6;
                } else {
                    zzet zzetVar2 = this.zzb;
                    if (zzf(zzeyVar, zzetVar2.zza, 9)) {
                        zzetVar2.zzf(0);
                        int iZzj3 = zzetVar2.zzj(24);
                        if (iZzj3 != 1) {
                            k5c.v(new StringBuilder(String.valueOf(iZzj3).length() + 30), "Unexpected start code prefix: ", iZzj3, "PesReader");
                            i5 = -1;
                            this.zzj = -1;
                            i4 = 0;
                            i3 = 2;
                        } else {
                            zzetVar2.zzh(8);
                            int iZzj4 = zzetVar2.zzj(16);
                            zzetVar2.zzh(5);
                            this.zzk = zzetVar2.zzi();
                            i3 = 2;
                            zzetVar2.zzh(2);
                            this.zzf = zzetVar2.zzi();
                            this.zzg = zzetVar2.zzi();
                            zzetVar2.zzh(6);
                            int iZzj5 = zzetVar2.zzj(8);
                            this.zzi = iZzj5;
                            if (iZzj4 == 0) {
                                this.zzj = -1;
                                i5 = -1;
                            } else {
                                int i15 = (iZzj4 - 3) - iZzj5;
                                this.zzj = i15;
                                if (i15 < 0) {
                                    k5c.v(new StringBuilder(String.valueOf(i15).length() + 36), "Found negative packet payload size: ", i15, "PesReader");
                                    i5 = -1;
                                    this.zzj = -1;
                                } else {
                                    i5 = -1;
                                }
                            }
                            i4 = 2;
                        }
                        zze(i4);
                    } else {
                        i5 = -1;
                        i3 = 2;
                    }
                }
            } else {
                i3 = i6;
                zzeyVar.zzk(zzeyVar.zzd());
            }
            i6 = i3;
        }
    }

    public final boolean zzd(boolean z) {
        int i2 = this.zzc;
        if (i2 == 3) {
            if (this.zzj != -1) {
                return false;
            }
        } else if (i2 != 1) {
            return false;
        }
        return true;
    }
}
