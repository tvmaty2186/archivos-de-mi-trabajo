package com.google.android.gms.internal.ads;

import defpackage.cp;
import defpackage.gha;
import defpackage.js1;
import defpackage.k5c;
import defpackage.kd4;
import defpackage.x7c;
import defpackage.yz0;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzijl {
    private static final zzijl zza = new zzijl(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzijl(int i2, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = i2;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }

    public static zzijl zza() {
        return zza;
    }

    public static zzijl zzb() {
        return new zzijl();
    }

    public static zzijl zzc(zzijl zzijlVar, zzijl zzijlVar2) {
        int i2 = zzijlVar.zzb + zzijlVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzijlVar.zzc, i2);
        System.arraycopy(zzijlVar2.zzc, 0, iArrCopyOf, zzijlVar.zzb, zzijlVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzijlVar.zzd, i2);
        System.arraycopy(zzijlVar2.zzd, 0, objArrCopyOf, zzijlVar.zzb, zzijlVar2.zzb);
        return new zzijl(i2, iArrCopyOf, objArrCopyOf, true);
    }

    private final void zzn(int i2) {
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
        if (obj == null || !(obj instanceof zzijl)) {
            return false;
        }
        zzijl zzijlVar = (zzijl) obj;
        int i2 = this.zzb;
        if (i2 == zzijlVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzijlVar.zzc;
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzijlVar.zzd;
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

    public final void zzf(zzigi zzigiVar) throws IOException {
        for (int i2 = 0; i2 < this.zzb; i2++) {
            zzigiVar.zzv(this.zzc[i2] >>> 3, this.zzd[i2]);
        }
    }

    public final void zzg(zzigi zzigiVar) throws IOException {
        if (this.zzb != 0) {
            for (int i2 = 0; i2 < this.zzb; i2++) {
                int i3 = this.zzc[i2];
                Object obj = this.zzd[i2];
                int i4 = i3 >>> 3;
                int i5 = i3 & 7;
                if (i5 == 0) {
                    zzigiVar.zzc(i4, ((Long) obj).longValue());
                } else if (i5 == 1) {
                    zzigiVar.zzj(i4, ((Long) obj).longValue());
                } else if (i5 == 2) {
                    zzigiVar.zzn(i4, (zzifx) obj);
                } else if (i5 == 3) {
                    zzigiVar.zzt(i4);
                    ((zzijl) obj).zzg(zzigiVar);
                    zzigiVar.zzu(i4);
                } else {
                    if (i5 != 5) {
                        kd4.k(new zziht("Protocol message tag had invalid wire type."));
                        return;
                    }
                    zzigiVar.zzk(i4, ((Integer) obj).intValue());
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
            zzifx zzifxVar = (zzifx) this.zzd[i3];
            int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(8) * 9;
            int iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(16) * 9;
            int iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i4) * 9;
            int iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(24) * 9;
            int iZzb = zzifxVar.zzb();
            int i5 = (352 - iNumberOfLeadingZeros) >>> 6;
            iB = js1.b((352 - iNumberOfLeadingZeros4) >>> 6, (yz0.a(iZzb, 9, 352) >>> 6) + iZzb, ((352 - iNumberOfLeadingZeros2) >>> 6) + ((352 - iNumberOfLeadingZeros3) >>> 6) + i5 + i5, iB);
        }
        this.zze = iB;
        return iB;
    }

    public final int zzi() {
        int iNumberOfLeadingZeros;
        int i2 = this.zze;
        if (i2 != -1) {
            return i2;
        }
        int iB = 0;
        for (int i3 = 0; i3 < this.zzb; i3++) {
            int i4 = this.zzc[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 == 0) {
                iNumberOfLeadingZeros = ((352 - (Integer.numberOfLeadingZeros(i5 << 3) * 9)) >>> 6) + ((640 - (Long.numberOfLeadingZeros(((Long) this.zzd[i3]).longValue()) * 9)) >>> 6);
            } else if (i6 == 1) {
                ((Long) this.zzd[i3]).getClass();
                iNumberOfLeadingZeros = ((352 - (Integer.numberOfLeadingZeros(i5 << 3) * 9)) >>> 6) + 8;
            } else if (i6 != 2) {
                if (i6 == 3) {
                    int iNumberOfLeadingZeros2 = (352 - (Integer.numberOfLeadingZeros(i5 << 3) * 9)) >>> 6;
                    iB = js1.b(iNumberOfLeadingZeros2, iNumberOfLeadingZeros2, ((zzijl) this.zzd[i3]).zzi(), iB);
                } else {
                    if (i6 != 5) {
                        gha.q(new zziht("Protocol message tag had invalid wire type."));
                        return 0;
                    }
                    ((Integer) this.zzd[i3]).getClass();
                    iNumberOfLeadingZeros = ((352 - (Integer.numberOfLeadingZeros(i5 << 3) * 9)) >>> 6) + 4;
                }
            } else {
                int i7 = i5 << 3;
                zzifx zzifxVar = (zzifx) this.zzd[i3];
                int iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i7) * 9;
                int iZzb = zzifxVar.zzb();
                iNumberOfLeadingZeros = ((352 - iNumberOfLeadingZeros3) >>> 6) + (yz0.a(iZzb, 9, 352) >>> 6) + iZzb;
            }
            iB = iNumberOfLeadingZeros + iB;
        }
        this.zze = iB;
        return iB;
    }

    public final void zzj(StringBuilder sb, int i2) {
        for (int i3 = 0; i3 < this.zzb; i3++) {
            zziik.zzb(sb, i2, String.valueOf(this.zzc[i3] >>> 3), this.zzd[i3]);
        }
    }

    public final void zzk(int i2, Object obj) {
        zze();
        zzn(this.zzb + 1);
        int[] iArr = this.zzc;
        int i3 = this.zzb;
        iArr[i3] = i2;
        this.zzd[i3] = obj;
        this.zzb = i3 + 1;
    }

    public final boolean zzl(int i2, zzigb zzigbVar) throws IOException {
        int iZza;
        zze();
        int i3 = i2 & 7;
        if (i3 == 0) {
            zzk(i2, Long.valueOf(zzigbVar.zzg()));
            return true;
        }
        if (i3 == 1) {
            zzk(i2, Long.valueOf(zzigbVar.zzi()));
            return true;
        }
        if (i3 == 2) {
            zzk(i2, zzigbVar.zzn());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                zzigbVar.zzL();
                return false;
            }
            if (i3 == 5) {
                zzk(i2, Integer.valueOf(zzigbVar.zzj()));
                return true;
            }
            x7c.q();
            return false;
        }
        zzigbVar.zzK();
        zzigbVar.zzb++;
        zzijl zzijlVar = new zzijl();
        do {
            iZza = zzigbVar.zza();
            if (iZza == 0) {
                break;
            }
        } while (zzijlVar.zzl(iZza, zzigbVar));
        zzigbVar.zzb--;
        zzigbVar.zzb(4 | ((i2 >>> 3) << 3));
        zzk(i2, zzijlVar);
        return true;
    }

    public final zzijl zzm(zzijl zzijlVar) {
        if (zzijlVar.equals(zza)) {
            return this;
        }
        zze();
        int i2 = this.zzb + zzijlVar.zzb;
        zzn(i2);
        System.arraycopy(zzijlVar.zzc, 0, this.zzc, this.zzb, zzijlVar.zzb);
        System.arraycopy(zzijlVar.zzd, 0, this.zzd, this.zzb, zzijlVar.zzb);
        this.zzb = i2;
        return this;
    }

    private zzijl() {
        this(0, new int[8], new Object[8], true);
    }
}
