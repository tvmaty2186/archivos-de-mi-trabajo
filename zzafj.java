package com.google.android.gms.internal.pal;

import defpackage.cp;
import defpackage.gha;
import defpackage.k5c;
import defpackage.kd4;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzafj {
    private static final zzafj zza = new zzafj(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzafj(int i2, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = i2;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }

    public static zzafj zzc() {
        return zza;
    }

    public static zzafj zzd(zzafj zzafjVar, zzafj zzafjVar2) {
        int i2 = zzafjVar.zzb + zzafjVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzafjVar.zzc, i2);
        System.arraycopy(zzafjVar2.zzc, 0, iArrCopyOf, zzafjVar.zzb, zzafjVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzafjVar.zzd, i2);
        System.arraycopy(zzafjVar2.zzd, 0, objArrCopyOf, zzafjVar.zzb, zzafjVar2.zzb);
        return new zzafj(i2, iArrCopyOf, objArrCopyOf, true);
    }

    public static zzafj zze() {
        return new zzafj(0, new int[8], new Object[8], true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzafj)) {
            return false;
        }
        zzafj zzafjVar = (zzafj) obj;
        int i2 = this.zzb;
        if (i2 == zzafjVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzafjVar.zzc;
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzafjVar.zzd;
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
        int iZzA;
        int iZzB;
        int i2 = this.zze;
        if (i2 != -1) {
            return i2;
        }
        int iA = 0;
        for (int i3 = 0; i3 < this.zzb; i3++) {
            int i4 = this.zzc[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 == 1) {
                    ((Long) this.zzd[i3]).getClass();
                    iA = k5c.A(i5 << 3, 8, iA);
                } else if (i6 == 2) {
                    zzaby zzabyVar = (zzaby) this.zzd[i3];
                    int iZzA2 = zzach.zzA(i5 << 3);
                    int iZzd = zzabyVar.zzd();
                    iA = k5c.y(iZzd, iZzd, iZzA2, iA);
                } else if (i6 == 3) {
                    int iZzz = zzach.zzz(i5);
                    iZzA = iZzz + iZzz;
                    iZzB = ((zzafj) this.zzd[i3]).zza();
                } else {
                    if (i6 != 5) {
                        gha.q(zzadi.zza());
                        return 0;
                    }
                    ((Integer) this.zzd[i3]).getClass();
                    iA = k5c.A(i5 << 3, 4, iA);
                }
            } else {
                long jLongValue = ((Long) this.zzd[i3]).longValue();
                iZzA = zzach.zzA(i5 << 3);
                iZzB = zzach.zzB(jLongValue);
            }
            iA = iZzB + iZzA + iA;
        }
        this.zze = iA;
        return iA;
    }

    public final int zzb() {
        int i2 = this.zze;
        if (i2 != -1) {
            return i2;
        }
        int iZzA = 0;
        for (int i3 = 0; i3 < this.zzb; i3++) {
            int i4 = this.zzc[i3];
            zzaby zzabyVar = (zzaby) this.zzd[i3];
            int iZzA2 = zzach.zzA(8);
            int iZzd = zzabyVar.zzd();
            iZzA += zzach.zzA(iZzd) + iZzd + zzach.zzA(24) + k5c.A(i4 >>> 3, zzach.zzA(16), iZzA2 + iZzA2);
        }
        this.zze = iZzA;
        return iZzA;
    }

    public final void zzf() {
        this.zzf = false;
    }

    public final void zzg(StringBuilder sb, int i2) {
        for (int i3 = 0; i3 < this.zzb; i3++) {
            zzaeh.zzb(sb, i2, String.valueOf(this.zzc[i3] >>> 3), this.zzd[i3]);
        }
    }

    public final void zzh(int i2, Object obj) {
        if (!this.zzf) {
            cp.g();
            return;
        }
        int i3 = this.zzb;
        int[] iArr = this.zzc;
        if (i3 == iArr.length) {
            int i4 = i3 + (i3 < 4 ? 8 : i3 >> 1);
            this.zzc = Arrays.copyOf(iArr, i4);
            this.zzd = Arrays.copyOf(this.zzd, i4);
        }
        int[] iArr2 = this.zzc;
        int i5 = this.zzb;
        iArr2[i5] = i2;
        this.zzd[i5] = obj;
        this.zzb = i5 + 1;
    }

    public final void zzi(zzaga zzagaVar) throws IOException {
        if (this.zzb != 0) {
            for (int i2 = 0; i2 < this.zzb; i2++) {
                int i3 = this.zzc[i2];
                Object obj = this.zzd[i2];
                int i4 = i3 >>> 3;
                int i5 = i3 & 7;
                if (i5 == 0) {
                    zzagaVar.zzt(i4, ((Long) obj).longValue());
                } else if (i5 == 1) {
                    zzagaVar.zzm(i4, ((Long) obj).longValue());
                } else if (i5 == 2) {
                    zzagaVar.zzd(i4, (zzaby) obj);
                } else if (i5 == 3) {
                    zzagaVar.zzE(i4);
                    ((zzafj) obj).zzi(zzagaVar);
                    zzagaVar.zzh(i4);
                } else {
                    if (i5 != 5) {
                        kd4.k(zzadi.zza());
                        return;
                    }
                    zzagaVar.zzk(i4, ((Integer) obj).intValue());
                }
            }
        }
    }

    private zzafj() {
        this(0, new int[8], new Object[8], true);
    }
}
