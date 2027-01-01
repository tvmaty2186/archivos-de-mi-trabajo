package com.google.android.gms.internal.play_billing;

import defpackage.cp;
import defpackage.gha;
import defpackage.js1;
import defpackage.k5c;
import defpackage.kd4;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzic {
    private static final zzic zza = new zzic(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzic(int i2, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = i2;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }

    public static zzic zzc() {
        return zza;
    }

    public static zzic zze(zzic zzicVar, zzic zzicVar2) {
        int i2 = zzicVar.zzb + zzicVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzicVar.zzc, i2);
        System.arraycopy(zzicVar2.zzc, 0, iArrCopyOf, zzicVar.zzb, zzicVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzicVar.zzd, i2);
        System.arraycopy(zzicVar2.zzd, 0, objArrCopyOf, zzicVar.zzb, zzicVar2.zzb);
        return new zzic(i2, iArrCopyOf, objArrCopyOf, true);
    }

    public static zzic zzf() {
        return new zzic(0, new int[8], new Object[8], true);
    }

    private final void zzm(int i2) {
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

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzic)) {
            return false;
        }
        zzic zzicVar = (zzic) obj;
        int i2 = this.zzb;
        if (i2 == zzicVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzicVar.zzc;
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzicVar.zzd;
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
        int i3 = i2 + 527;
        int[] iArr = this.zzc;
        int iHashCode = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i2; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int iB = k5c.b(i3, 31, i4, 31);
        Object[] objArr = this.zzd;
        int i6 = this.zzb;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return iB + iHashCode;
    }

    public final int zza() {
        int iZzy;
        int iZzz;
        int iZzy2;
        int i2 = this.zze;
        if (i2 != -1) {
            return i2;
        }
        int iD = 0;
        for (int i3 = 0; i3 < this.zzb; i3++) {
            int i4 = this.zzc[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 == 2) {
                        int i7 = i5 << 3;
                        zzev zzevVar = (zzev) this.zzd[i3];
                        int iZzy3 = zzfc.zzy(i7);
                        int iZze = zzevVar.zze();
                        iD = k5c.D(iZze, iZze, iZzy3, iD);
                    } else if (i6 == 3) {
                        int iZzy4 = zzfc.zzy(i5 << 3);
                        iZzy = iZzy4 + iZzy4;
                        iZzz = ((zzic) this.zzd[i3]).zza();
                    } else {
                        if (i6 != 5) {
                            gha.q(new zzgb("Protocol message tag had invalid wire type."));
                            return 0;
                        }
                        ((Integer) this.zzd[i3]).getClass();
                        iZzy2 = zzfc.zzy(i5 << 3) + 4;
                    }
                } else {
                    ((Long) this.zzd[i3]).getClass();
                    iZzy2 = zzfc.zzy(i5 << 3) + 8;
                }
                iD = iZzy2 + iD;
            } else {
                int i8 = i5 << 3;
                long jLongValue = ((Long) this.zzd[i3]).longValue();
                iZzy = zzfc.zzy(i8);
                iZzz = zzfc.zzz(jLongValue);
            }
            iD = iZzz + iZzy + iD;
        }
        this.zze = iD;
        return iD;
    }

    public final int zzb() {
        int i2 = this.zze;
        if (i2 != -1) {
            return i2;
        }
        int iB = 0;
        for (int i3 = 0; i3 < this.zzb; i3++) {
            int i4 = this.zzc[i3] >>> 3;
            zzev zzevVar = (zzev) this.zzd[i3];
            int iZzy = zzfc.zzy(8);
            int iZzy2 = zzfc.zzy(i4) + zzfc.zzy(16);
            int iZzy3 = zzfc.zzy(24);
            int iZze = zzevVar.zze();
            iB = js1.b(iZzy + iZzy, iZzy2, k5c.C(iZze, iZze, iZzy3), iB);
        }
        this.zze = iB;
        return iB;
    }

    public final zzic zzd(zzic zzicVar) {
        if (zzicVar.equals(zza)) {
            return this;
        }
        zzg();
        int i2 = this.zzb + zzicVar.zzb;
        zzm(i2);
        System.arraycopy(zzicVar.zzc, 0, this.zzc, this.zzb, zzicVar.zzb);
        System.arraycopy(zzicVar.zzd, 0, this.zzd, this.zzb, zzicVar.zzb);
        this.zzb = i2;
        return this;
    }

    public final void zzg() {
        if (this.zzf) {
            return;
        }
        cp.g();
    }

    public final void zzh() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    public final void zzi(StringBuilder sb, int i2) {
        for (int i3 = 0; i3 < this.zzb; i3++) {
            zzhd.zzb(sb, i2, String.valueOf(this.zzc[i3] >>> 3), this.zzd[i3]);
        }
    }

    public final void zzj(int i2, Object obj) {
        zzg();
        zzm(this.zzb + 1);
        int[] iArr = this.zzc;
        int i3 = this.zzb;
        iArr[i3] = i2;
        this.zzd[i3] = obj;
        this.zzb = i3 + 1;
    }

    public final void zzk(zzit zzitVar) throws IOException {
        for (int i2 = 0; i2 < this.zzb; i2++) {
            zzitVar.zzx(this.zzc[i2] >>> 3, this.zzd[i2]);
        }
    }

    public final void zzl(zzit zzitVar) throws IOException {
        if (this.zzb != 0) {
            for (int i2 = 0; i2 < this.zzb; i2++) {
                int i3 = this.zzc[i2];
                Object obj = this.zzd[i2];
                int i4 = i3 & 7;
                int i5 = i3 >>> 3;
                if (i4 == 0) {
                    zzitVar.zzt(i5, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    zzitVar.zzm(i5, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    zzitVar.zzd(i5, (zzev) obj);
                } else if (i4 == 3) {
                    zzitVar.zzG(i5);
                    ((zzic) obj).zzl(zzitVar);
                    zzitVar.zzh(i5);
                } else {
                    if (i4 != 5) {
                        kd4.k(new zzgb("Protocol message tag had invalid wire type."));
                        return;
                    }
                    zzitVar.zzk(i5, ((Integer) obj).intValue());
                }
            }
        }
    }

    private zzic() {
        this(0, new int[8], new Object[8], true);
    }
}
