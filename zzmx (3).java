package com.google.android.gms.internal.measurement;

import defpackage.cp;
import defpackage.gha;
import defpackage.kd4;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzmx {
    private static final zzmx zza = new zzmx(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzmx(int i2, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = i2;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }

    public static zzmx zzc() {
        return zza;
    }

    public static zzmx zzd() {
        return new zzmx();
    }

    private final void zzf() {
        if (this.zzf) {
            return;
        }
        cp.g();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzmx)) {
            return false;
        }
        zzmx zzmxVar = (zzmx) obj;
        int i2 = this.zzb;
        if (i2 == zzmxVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzmxVar.zzc;
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzmxVar.zzd;
                    int i4 = this.zzb;
                    for (int i5 = 0; i5 < i4; i5++) {
                        if (!objArr[i5].equals(objArr2[i5])) {
                            break;
                        }
                    }
                    return true;
                }
                if (iArr[i3] != iArr2[i3]) {
                    break;
                }
                i3++;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = this.zzb;
        int i3 = (i2 + 527) * 31;
        int[] iArr = this.zzc;
        int iHashCode = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i2; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = (i3 + i4) * 31;
        Object[] objArr = this.zzd;
        int i7 = this.zzb;
        for (int i8 = 0; i8 < i7; i8++) {
            iHashCode = (iHashCode * 31) + objArr[i8].hashCode();
        }
        return i6 + iHashCode;
    }

    public final int zza() {
        int iZze;
        int i2 = this.zze;
        if (i2 != -1) {
            return i2;
        }
        int iZza = 0;
        for (int i3 = 0; i3 < this.zzb; i3++) {
            int i4 = this.zzc[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 == 0) {
                iZze = zzjn.zze(i5, ((Long) this.zzd[i3]).longValue());
            } else if (i6 == 1) {
                iZze = zzjn.zza(i5, ((Long) this.zzd[i3]).longValue());
            } else if (i6 != 2) {
                if (i6 == 3) {
                    iZza = ((zzmx) this.zzd[i3]).zza() + (zzjn.zzf(i5) << 1) + iZza;
                } else {
                    if (i6 != 5) {
                        gha.q(zzkp.zza());
                        return 0;
                    }
                    iZze = zzjn.zzb(i5, ((Integer) this.zzd[i3]).intValue());
                }
            } else {
                iZze = zzjn.zza(i5, (zziy) this.zzd[i3]);
            }
            iZza = iZze + iZza;
        }
        this.zze = iZza;
        return iZza;
    }

    public final void zzb(zznl zznlVar) throws IOException {
        if (this.zzb == 0) {
            return;
        }
        if (zznlVar.zza() == 1) {
            for (int i2 = 0; i2 < this.zzb; i2++) {
                zza(this.zzc[i2], this.zzd[i2], zznlVar);
            }
            return;
        }
        for (int i3 = this.zzb - 1; i3 >= 0; i3--) {
            zza(this.zzc[i3], this.zzd[i3], zznlVar);
        }
    }

    public final void zze() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    private zzmx() {
        this(0, new int[8], new Object[8], true);
    }

    public final int zzb() {
        int i2 = this.zze;
        if (i2 != -1) {
            return i2;
        }
        int iZzb = 0;
        for (int i3 = 0; i3 < this.zzb; i3++) {
            iZzb += zzjn.zzb(this.zzc[i3] >>> 3, (zziy) this.zzd[i3]);
        }
        this.zze = iZzb;
        return iZzb;
    }

    public final zzmx zza(zzmx zzmxVar) {
        if (zzmxVar.equals(zza)) {
            return this;
        }
        zzf();
        int i2 = this.zzb + zzmxVar.zzb;
        zza(i2);
        System.arraycopy(zzmxVar.zzc, 0, this.zzc, this.zzb, zzmxVar.zzb);
        System.arraycopy(zzmxVar.zzd, 0, this.zzd, this.zzb, zzmxVar.zzb);
        this.zzb = i2;
        return this;
    }

    public static zzmx zza(zzmx zzmxVar, zzmx zzmxVar2) {
        int i2 = zzmxVar.zzb + zzmxVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzmxVar.zzc, i2);
        System.arraycopy(zzmxVar2.zzc, 0, iArrCopyOf, zzmxVar.zzb, zzmxVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzmxVar.zzd, i2);
        System.arraycopy(zzmxVar2.zzd, 0, objArrCopyOf, zzmxVar.zzb, zzmxVar2.zzb);
        return new zzmx(i2, iArrCopyOf, objArrCopyOf, true);
    }

    private final void zza(int i2) {
        int[] iArr = this.zzc;
        if (i2 > iArr.length) {
            int i3 = this.zzb;
            int i4 = (i3 / 2) + i3;
            if (i4 >= i2) {
                i2 = i4;
            }
            if (i2 < 8) {
                i2 = 8;
            }
            this.zzc = Arrays.copyOf(iArr, i2);
            this.zzd = Arrays.copyOf(this.zzd, i2);
        }
    }

    public final void zza(StringBuilder sb, int i2) {
        for (int i3 = 0; i3 < this.zzb; i3++) {
            zzlr.zza(sb, i2, String.valueOf(this.zzc[i3] >>> 3), this.zzd[i3]);
        }
    }

    public final void zza(int i2, Object obj) {
        zzf();
        zza(this.zzb + 1);
        int[] iArr = this.zzc;
        int i3 = this.zzb;
        iArr[i3] = i2;
        this.zzd[i3] = obj;
        this.zzb = i3 + 1;
    }

    public final void zza(zznl zznlVar) throws IOException {
        if (zznlVar.zza() == 2) {
            for (int i2 = this.zzb - 1; i2 >= 0; i2--) {
                zznlVar.zza(this.zzc[i2] >>> 3, this.zzd[i2]);
            }
            return;
        }
        for (int i3 = 0; i3 < this.zzb; i3++) {
            zznlVar.zza(this.zzc[i3] >>> 3, this.zzd[i3]);
        }
    }

    private static void zza(int i2, Object obj, zznl zznlVar) throws IOException {
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            zznlVar.zzb(i3, ((Long) obj).longValue());
            return;
        }
        if (i4 == 1) {
            zznlVar.zza(i3, ((Long) obj).longValue());
            return;
        }
        if (i4 == 2) {
            zznlVar.zza(i3, (zziy) obj);
            return;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                zznlVar.zzb(i3, ((Integer) obj).intValue());
                return;
            } else {
                kd4.k(zzkp.zza());
                return;
            }
        }
        if (zznlVar.zza() == 1) {
            zznlVar.zzb(i3);
            ((zzmx) obj).zzb(zznlVar);
            zznlVar.zza(i3);
        } else {
            zznlVar.zza(i3);
            ((zzmx) obj).zzb(zznlVar);
            zznlVar.zzb(i3);
        }
    }
}
