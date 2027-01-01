package com.google.ads.interactivemedia.v3.internal;

import defpackage.cp;
import defpackage.gha;
import defpackage.js1;
import defpackage.k5c;
import defpackage.kd4;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzaey {
    private static final zzaey zza = new zzaey(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzaey(int i2, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = i2;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }

    public static zzaey zza() {
        return zza;
    }

    public static zzaey zzb() {
        return new zzaey(0, new int[8], new Object[8], true);
    }

    public static zzaey zzc(zzaey zzaeyVar, zzaey zzaeyVar2) {
        int i2 = zzaeyVar.zzb + zzaeyVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzaeyVar.zzc, i2);
        System.arraycopy(zzaeyVar2.zzc, 0, iArrCopyOf, zzaeyVar.zzb, zzaeyVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzaeyVar.zzd, i2);
        System.arraycopy(zzaeyVar2.zzd, 0, objArrCopyOf, zzaeyVar.zzb, zzaeyVar2.zzb);
        return new zzaey(i2, iArrCopyOf, objArrCopyOf, true);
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
        if (obj == null || !(obj instanceof zzaey)) {
            return false;
        }
        zzaey zzaeyVar = (zzaey) obj;
        int i2 = this.zzb;
        if (i2 == zzaeyVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzaeyVar.zzc;
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzaeyVar.zzd;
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

    public final void zzd() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    public final void zze() {
        if (this.zzf) {
            return;
        }
        cp.g();
    }

    public final void zzf(zzafk zzafkVar) throws IOException {
        for (int i2 = 0; i2 < this.zzb; i2++) {
            zzafkVar.zzv(this.zzc[i2] >>> 3, this.zzd[i2]);
        }
    }

    public final void zzg(zzafk zzafkVar) throws IOException {
        if (this.zzb != 0) {
            for (int i2 = 0; i2 < this.zzb; i2++) {
                int i3 = this.zzc[i2];
                Object obj = this.zzd[i2];
                int i4 = i3 & 7;
                int i5 = i3 >>> 3;
                if (i4 == 0) {
                    zzafkVar.zzc(i5, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    zzafkVar.zzj(i5, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    zzafkVar.zzn(i5, (zzabt) obj);
                } else if (i4 == 3) {
                    zzafkVar.zzt(i5);
                    ((zzaey) obj).zzg(zzafkVar);
                    zzafkVar.zzu(i5);
                } else {
                    if (i4 != 5) {
                        kd4.k(new zzadc("Protocol message tag had invalid wire type."));
                        return;
                    }
                    zzafkVar.zzk(i5, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final int zzh() {
        int i2 = this.zze;
        if (i2 != -1) {
            return i2;
        }
        int iB = 0;
        for (int i3 = 0; i3 < this.zzb; i3++) {
            int i4 = this.zzc[i3] >>> 3;
            zzabt zzabtVar = (zzabt) this.zzd[i3];
            int iZzv = zzabz.zzv(8);
            int iZzv2 = zzabz.zzv(i4) + zzabz.zzv(16);
            int iZzv3 = zzabz.zzv(24);
            int iZzc = zzabtVar.zzc();
            iB = js1.b(iZzv + iZzv, iZzv2, k5c.a(iZzc, iZzc, iZzv3), iB);
        }
        this.zze = iB;
        return iB;
    }

    public final int zzi() {
        int iZzv;
        int iZzw;
        int iZzv2;
        int i2 = this.zze;
        if (i2 != -1) {
            return i2;
        }
        int iZzv3 = 0;
        for (int i3 = 0; i3 < this.zzb; i3++) {
            int i4 = this.zzc[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 == 2) {
                        int i7 = i5 << 3;
                        zzabt zzabtVar = (zzabt) this.zzd[i3];
                        int iZzv4 = zzabz.zzv(i7);
                        int iZzc = zzabtVar.zzc();
                        iZzv3 = zzabz.zzv(iZzc) + iZzc + iZzv4 + iZzv3;
                    } else if (i6 == 3) {
                        int iZzv5 = zzabz.zzv(i5 << 3);
                        iZzv = iZzv5 + iZzv5;
                        iZzw = ((zzaey) this.zzd[i3]).zzi();
                    } else {
                        if (i6 != 5) {
                            gha.q(new zzadc("Protocol message tag had invalid wire type."));
                            return 0;
                        }
                        ((Integer) this.zzd[i3]).getClass();
                        iZzv2 = zzabz.zzv(i5 << 3) + 4;
                    }
                } else {
                    ((Long) this.zzd[i3]).getClass();
                    iZzv2 = zzabz.zzv(i5 << 3) + 8;
                }
                iZzv3 = iZzv2 + iZzv3;
            } else {
                int i8 = i5 << 3;
                long jLongValue = ((Long) this.zzd[i3]).longValue();
                iZzv = zzabz.zzv(i8);
                iZzw = zzabz.zzw(jLongValue);
            }
            iZzv3 = iZzw + iZzv + iZzv3;
        }
        this.zze = iZzv3;
        return iZzv3;
    }

    public final void zzj(StringBuilder sb, int i2) {
        for (int i3 = 0; i3 < this.zzb; i3++) {
            zzadz.zzb(sb, i2, String.valueOf(this.zzc[i3] >>> 3), this.zzd[i3]);
        }
    }

    public final void zzk(int i2, Object obj) {
        zze();
        zzm(this.zzb + 1);
        int[] iArr = this.zzc;
        int i3 = this.zzb;
        iArr[i3] = i2;
        this.zzd[i3] = obj;
        this.zzb = i3 + 1;
    }

    public final zzaey zzl(zzaey zzaeyVar) {
        if (zzaeyVar.equals(zza)) {
            return this;
        }
        zze();
        int i2 = this.zzb + zzaeyVar.zzb;
        zzm(i2);
        System.arraycopy(zzaeyVar.zzc, 0, this.zzc, this.zzb, zzaeyVar.zzb);
        System.arraycopy(zzaeyVar.zzd, 0, this.zzd, this.zzb, zzaeyVar.zzb);
        this.zzb = i2;
        return this;
    }

    private zzaey() {
        this(0, new int[8], new Object[8], true);
    }
}
