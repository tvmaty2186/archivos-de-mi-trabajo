package com.google.android.gms.internal.ads;

import defpackage.zg0;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzzg {
    private final zzabv zza;
    private final zzey zzb = new zzey(32);
    private zzzf zzc;
    private zzzf zzd;
    private zzzf zze;
    private long zzf;

    public zzzg(zzabv zzabvVar) {
        this.zza = zzabvVar;
        zzzf zzzfVar = new zzzf(0L, 65536);
        this.zzc = zzzfVar;
        this.zzd = zzzfVar;
        this.zze = zzzfVar;
    }

    private final void zzj(zzzf zzzfVar) {
        if (zzzfVar.zzc == null) {
            return;
        }
        this.zza.zzc(zzzfVar);
        zzzfVar.zzc();
    }

    private final int zzk(int i2) {
        zzzf zzzfVar = this.zze;
        if (zzzfVar.zzc == null) {
            zzabt zzabtVarZza = this.zza.zza();
            zzzf zzzfVar2 = new zzzf(this.zze.zzb, 65536);
            zzzfVar.zzc = zzabtVarZza;
            zzzfVar.zzd = zzzfVar2;
        }
        return Math.min(i2, (int) (this.zze.zzb - this.zzf));
    }

    private final void zzl(int i2) {
        long j = this.zzf + ((long) i2);
        this.zzf = j;
        zzzf zzzfVar = this.zze;
        if (j == zzzfVar.zzb) {
            this.zze = zzzfVar.zzd;
        }
    }

    private static zzzf zzm(zzzf zzzfVar, zzjc zzjcVar, zzzh zzzhVar, zzey zzeyVar) {
        zzzf zzzfVarZzo;
        if (zzjcVar.zzl()) {
            long j = zzzhVar.zzb;
            int iZzt = 1;
            zzeyVar.zza(1);
            zzzf zzzfVarZzo2 = zzo(zzzfVar, j, zzeyVar.zzi(), 1);
            long j2 = j + 1;
            byte b = zzeyVar.zzi()[0];
            int i2 = b & 128;
            int i3 = b & 127;
            zziz zzizVar = zzjcVar.zzb;
            byte[] bArr = zzizVar.zza;
            if (bArr == null) {
                zzizVar.zza = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            boolean z = i2 != 0;
            zzzfVarZzo = zzo(zzzfVarZzo2, j2, zzizVar.zza, i3);
            long j3 = j2 + ((long) i3);
            if (z) {
                zzeyVar.zza(2);
                zzzfVarZzo = zzo(zzzfVarZzo, j3, zzeyVar.zzi(), 2);
                j3 += 2;
                iZzt = zzeyVar.zzt();
            }
            int i4 = iZzt;
            int[] iArr = zzizVar.zzd;
            if (iArr == null || iArr.length < i4) {
                iArr = new int[i4];
            }
            int[] iArr2 = iArr;
            int[] iArr3 = zzizVar.zze;
            if (iArr3 == null || iArr3.length < i4) {
                iArr3 = new int[i4];
            }
            int[] iArr4 = iArr3;
            if (z) {
                int i5 = i4 * 6;
                zzeyVar.zza(i5);
                zzzfVarZzo = zzo(zzzfVarZzo, j3, zzeyVar.zzi(), i5);
                j3 += (long) i5;
                zzeyVar.zzh(0);
                for (int i6 = 0; i6 < i4; i6++) {
                    iArr2[i6] = zzeyVar.zzt();
                    iArr4[i6] = zzeyVar.zzH();
                }
            } else {
                iArr2[0] = 0;
                iArr4[0] = zzzhVar.zza - ((int) (j3 - zzzhVar.zzb));
            }
            zzahz zzahzVar = zzzhVar.zzc;
            String str = zzfq.zza;
            zzizVar.zza(i4, iArr2, iArr4, zzahzVar.zzb, zzizVar.zza, zzahzVar.zza, zzahzVar.zzc, zzahzVar.zzd);
            long j4 = zzzhVar.zzb;
            int i7 = (int) (j3 - j4);
            zzzhVar.zzb = j4 + ((long) i7);
            zzzhVar.zza -= i7;
        } else {
            zzzfVarZzo = zzzfVar;
        }
        if (!zzjcVar.zze()) {
            zzjcVar.zzk(zzzhVar.zza);
            return zzn(zzzfVarZzo, zzzhVar.zzb, zzjcVar.zzc, zzzhVar.zza);
        }
        zzeyVar.zza(4);
        zzzf zzzfVarZzo3 = zzo(zzzfVarZzo, zzzhVar.zzb, zzeyVar.zzi(), 4);
        int iZzH = zzeyVar.zzH();
        zzzhVar.zzb += 4;
        zzzhVar.zza -= 4;
        zzjcVar.zzk(iZzH);
        zzzf zzzfVarZzn = zzn(zzzfVarZzo3, zzzhVar.zzb, zzjcVar.zzc, iZzH);
        zzzhVar.zzb += (long) iZzH;
        int i8 = zzzhVar.zza - iZzH;
        zzzhVar.zza = i8;
        zzjcVar.zzj(i8);
        return zzn(zzzfVarZzn, zzzhVar.zzb, zzjcVar.zze, zzzhVar.zza);
    }

    private static zzzf zzn(zzzf zzzfVar, long j, ByteBuffer byteBuffer, int i2) {
        zzzf zzzfVarZzp = zzp(zzzfVar, j);
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (zzzfVarZzp.zzb - j));
            byteBuffer.put(zzzfVarZzp.zzc.zza, zzzfVarZzp.zzb(j), iMin);
            i2 -= iMin;
            j += (long) iMin;
            if (j == zzzfVarZzp.zzb) {
                zzzfVarZzp = zzzfVarZzp.zzd;
            }
        }
        return zzzfVarZzp;
    }

    private static zzzf zzo(zzzf zzzfVar, long j, byte[] bArr, int i2) {
        zzzf zzzfVarZzp = zzp(zzzfVar, j);
        int i3 = i2;
        while (i3 > 0) {
            int iMin = Math.min(i3, (int) (zzzfVarZzp.zzb - j));
            System.arraycopy(zzzfVarZzp.zzc.zza, zzzfVarZzp.zzb(j), bArr, i2 - i3, iMin);
            i3 -= iMin;
            j += (long) iMin;
            if (j == zzzfVarZzp.zzb) {
                zzzfVarZzp = zzzfVarZzp.zzd;
            }
        }
        return zzzfVarZzp;
    }

    private static zzzf zzp(zzzf zzzfVar, long j) {
        while (j >= zzzfVar.zzb) {
            zzzfVar = zzzfVar.zzd;
        }
        return zzzfVar;
    }

    public final void zza() {
        zzj(this.zzc);
        this.zzc.zza(0L, 65536);
        zzzf zzzfVar = this.zzc;
        this.zzd = zzzfVar;
        this.zze = zzzfVar;
        this.zzf = 0L;
        this.zza.zzd();
    }

    public final void zzb(long j) {
        zzzf zzzfVar;
        zzgvz.zza(j <= this.zzf);
        this.zzf = j;
        if (j != 0) {
            zzzf zzzfVar2 = this.zzc;
            if (j != zzzfVar2.zza) {
                while (true) {
                    long j2 = this.zzf;
                    long j3 = zzzfVar2.zzb;
                    zzzfVar = zzzfVar2.zzd;
                    if (j2 <= j3) {
                        break;
                    } else {
                        zzzfVar2 = zzzfVar;
                    }
                }
                zzzfVar.getClass();
                zzj(zzzfVar);
                zzzf zzzfVar3 = new zzzf(zzzfVar2.zzb, 65536);
                zzzfVar2.zzd = zzzfVar3;
                if (this.zzf == zzzfVar2.zzb) {
                    zzzfVar2 = zzzfVar3;
                }
                this.zze = zzzfVar2;
                if (this.zzd == zzzfVar) {
                    this.zzd = zzzfVar3;
                    return;
                }
                return;
            }
        }
        zzj(this.zzc);
        zzzf zzzfVar4 = new zzzf(this.zzf, 65536);
        this.zzc = zzzfVar4;
        this.zzd = zzzfVar4;
        this.zze = zzzfVar4;
    }

    public final void zzc() {
        this.zzd = this.zzc;
    }

    public final void zzd(zzjc zzjcVar, zzzh zzzhVar) {
        this.zzd = zzm(this.zzd, zzjcVar, zzzhVar, this.zzb);
    }

    public final void zze(zzjc zzjcVar, zzzh zzzhVar) {
        zzm(this.zzd, zzjcVar, zzzhVar, this.zzb);
    }

    public final void zzf(long j) {
        zzzf zzzfVar;
        if (j != -1) {
            while (true) {
                zzzfVar = this.zzc;
                if (j < zzzfVar.zzb) {
                    break;
                }
                this.zza.zzb(zzzfVar.zzc);
                this.zzc = this.zzc.zzc();
            }
            if (this.zzd.zza < zzzfVar.zza) {
                this.zzd = zzzfVar;
            }
        }
    }

    public final long zzg() {
        return this.zzf;
    }

    public final int zzh(zzj zzjVar, int i2, boolean z) throws IOException {
        int iZzk = zzk(i2);
        zzzf zzzfVar = this.zze;
        int iZza = zzjVar.zza(zzzfVar.zzc.zza, zzzfVar.zzb(this.zzf), iZzk);
        if (iZza != -1) {
            zzl(iZza);
            return iZza;
        }
        if (z) {
            return -1;
        }
        zg0.g();
        return 0;
    }

    public final void zzi(zzey zzeyVar, int i2) {
        while (i2 > 0) {
            int iZzk = zzk(i2);
            zzzf zzzfVar = this.zze;
            zzeyVar.zzm(zzzfVar.zzc.zza, zzzfVar.zzb(this.zzf), iZzk);
            i2 -= iZzk;
            zzl(iZzk);
        }
    }
}
