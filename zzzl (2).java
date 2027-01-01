package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzzl implements zzaia {

    @Nullable
    private zzv zzC;
    private boolean zzE;
    private boolean zzF;
    private long zzG;
    private int zzH;
    private final zzzg zza;

    @Nullable
    private final zzux zzd;

    @Nullable
    private final zzus zze;

    @Nullable
    private zzzk zzf;

    @Nullable
    private zzv zzg;

    @Nullable
    private zzuq zzh;
    private int zzp;
    private int zzq;
    private int zzr;
    private int zzs;
    private boolean zzz;
    private final zzzh zzb = new zzzh();
    private int zzi = 1000;
    private long[] zzj = new long[1000];
    private long[] zzk = new long[1000];
    private long[] zzn = new long[1000];
    private int[] zzm = new int[1000];
    private int[] zzl = new int[1000];
    private zzahz[] zzo = new zzahz[1000];
    private final zzzs zzc = new zzzs(zzzi.zza);
    private long zzt = Long.MIN_VALUE;
    private long zzv = Long.MIN_VALUE;
    private long zzw = Long.MIN_VALUE;
    private boolean zzB = true;
    private boolean zzA = true;
    private boolean zzD = true;
    private long zzu = Long.MIN_VALUE;
    private int zzx = -1;
    private int zzy = -1;

    public zzzl(zzabv zzabvVar, @Nullable zzux zzuxVar, @Nullable zzus zzusVar) {
        this.zzd = zzuxVar;
        this.zze = zzusVar;
        this.zza = new zzzg(zzabvVar);
    }

    private final void zzE(int i2, int i3) {
        if (i3 == 0) {
            zzzg zzzgVar = this.zza;
            zzzgVar.zzb(zzzgVar.zzg() - ((long) i2));
        }
    }

    private final synchronized void zzF() {
        this.zzs = 0;
        this.zza.zzc();
    }

    private final synchronized int zzG(zzme zzmeVar, zzjc zzjcVar, boolean z, boolean z2, zzzh zzzhVar) {
        try {
            int i2 = this.zzq + this.zzs;
            int i3 = this.zzx;
            boolean z3 = false;
            if (i3 != -1 && i2 >= i3) {
                z3 = true;
            }
            if (!zzM() || zzN() || z3) {
                if (!z2 && !this.zzz && !z3) {
                    zzv zzvVar = this.zzC;
                    if (zzvVar != null && (z || zzvVar != this.zzg)) {
                        zzO(zzvVar, zzmeVar);
                        return -5;
                    }
                }
                zzjcVar.zzg(4);
                zzjcVar.zzd = Long.MIN_VALUE;
                return -4;
            }
            zzv zzvVar2 = ((zzzj) this.zzc.zza(i2)).zza;
            if (!z && zzvVar2 == this.zzg) {
                int iZzT = zzT(this.zzs);
                if (zzP(iZzT)) {
                    zzjcVar.zzg(this.zzm[iZzT]);
                    if (this.zzs == this.zzp - 1 && (z2 || this.zzz)) {
                        zzjcVar.zzh(536870912);
                    }
                    zzjcVar.zzd = this.zzn[iZzT];
                    zzzhVar.zza = this.zzl[iZzT];
                    zzzhVar.zzb = this.zzk[iZzT];
                    zzzhVar.zzc = this.zzo[iZzT];
                    return -4;
                }
            }
            zzO(zzvVar2, zzmeVar);
            return -5;
            return -3;
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized boolean zzH(zzv zzvVar) {
        try {
            this.zzB = false;
            if (Objects.equals(zzvVar, this.zzC)) {
                return false;
            }
            zzzs zzzsVar = this.zzc;
            if (zzzsVar.zzg() || !((zzzj) zzzsVar.zzc()).zza.equals(zzvVar)) {
                this.zzC = zzvVar;
            } else {
                this.zzC = ((zzzj) zzzsVar.zzc()).zza;
            }
            boolean z = this.zzD;
            zzv zzvVar2 = this.zzC;
            String str = zzvVar2.zzp;
            this.zzD = z & (zzas.zzf(str) == 1 && zzas.zzd(str, zzvVar2.zzk));
            this.zzE = false;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x000f  */
    private final synchronized long zzI(long j, boolean z, boolean z2) throws Throwable {
        Throwable th;
        zzzl zzzlVar;
        try {
            try {
                int i2 = this.zzp;
                if (i2 != 0) {
                    long[] jArr = this.zzn;
                    int i3 = this.zzr;
                    if (j < jArr[i3]) {
                        zzzlVar = this;
                    } else {
                        if (z2) {
                            try {
                                int i4 = this.zzs;
                                if (i4 != i2) {
                                    i2 = i4 + 1;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        }
                        zzzlVar = this;
                        int iZzQ = zzzlVar.zzQ(i3, i2, j, false);
                        if (iZzQ != -1) {
                            long jZzR = zzzlVar.zzR(iZzQ);
                            return jZzR;
                        }
                    }
                } else {
                    zzzlVar = this;
                }
                return -1L;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        throw th;
    }

    private final synchronized long zzJ() {
        int i2 = this.zzp;
        if (i2 == 0) {
            return -1L;
        }
        return zzR(i2);
    }

    private final void zzK() {
        if (this.zzh != null) {
            this.zzh = null;
            this.zzg = null;
        }
    }

    private final synchronized void zzL(long j, int i2, long j2, int i3, @Nullable zzahz zzahzVar) {
        int i4;
        try {
            int i5 = this.zzp;
            if (i5 > 0) {
                int iZzT = zzT(i5 - 1);
                zzgvz.zza(this.zzk[iZzT] + ((long) this.zzl[iZzT]) <= j2);
            }
            int i6 = 536870912 & i2;
            this.zzz = i6 != 0;
            this.zzw = Math.max(this.zzw, j);
            int i7 = this.zzq;
            int i8 = this.zzp;
            int i9 = i7 + i8;
            long j3 = this.zzu;
            if (j3 != Long.MIN_VALUE && this.zzx == -1) {
                if (j >= j3) {
                    int i10 = this.zzy;
                    if (i10 == -1) {
                        this.zzy = i9;
                        i10 = i9;
                    }
                    int i11 = (i9 - i10) + 1;
                    int i12 = i2 & 1;
                    zzv zzvVar = this.zzC;
                    int i13 = 16;
                    if (zzvVar != null && (i4 = zzvVar.zzr) != -1) {
                        i13 = i4;
                    }
                    if (i11 >= i13 + 1 || i12 != 0 || i6 != 0) {
                        this.zzx = i10;
                    }
                }
                this.zzy = -1;
            }
            int iZzT2 = zzT(i8);
            this.zzn[iZzT2] = j;
            this.zzk[iZzT2] = j2;
            this.zzl[iZzT2] = i3;
            this.zzm[iZzT2] = i2;
            this.zzo[iZzT2] = zzahzVar;
            this.zzj[iZzT2] = 0;
            zzzs zzzsVar = this.zzc;
            if (zzzsVar.zzg() || !((zzzj) zzzsVar.zzc()).zza.equals(this.zzC)) {
                zzv zzvVar2 = this.zzC;
                if (zzvVar2 == null) {
                    throw null;
                }
                zzzsVar.zzb(this.zzq + this.zzp, new zzzj(zzvVar2, zzuw.zzb, null));
            }
            int i14 = this.zzp + 1;
            this.zzp = i14;
            int i15 = this.zzi;
            if (i14 == i15) {
                int i16 = i15 + 1000;
                long[] jArr = new long[i16];
                long[] jArr2 = new long[i16];
                long[] jArr3 = new long[i16];
                int[] iArr = new int[i16];
                int[] iArr2 = new int[i16];
                zzahz[] zzahzVarArr = new zzahz[i16];
                int i17 = this.zzr;
                int i18 = i15 - i17;
                System.arraycopy(this.zzk, i17, jArr2, 0, i18);
                System.arraycopy(this.zzn, this.zzr, jArr3, 0, i18);
                System.arraycopy(this.zzm, this.zzr, iArr, 0, i18);
                System.arraycopy(this.zzl, this.zzr, iArr2, 0, i18);
                System.arraycopy(this.zzo, this.zzr, zzahzVarArr, 0, i18);
                System.arraycopy(this.zzj, this.zzr, jArr, 0, i18);
                int i19 = this.zzr;
                System.arraycopy(this.zzk, 0, jArr2, i18, i19);
                System.arraycopy(this.zzn, 0, jArr3, i18, i19);
                System.arraycopy(this.zzm, 0, iArr, i18, i19);
                System.arraycopy(this.zzl, 0, iArr2, i18, i19);
                System.arraycopy(this.zzo, 0, zzahzVarArr, i18, i19);
                System.arraycopy(this.zzj, 0, jArr, i18, i19);
                this.zzk = jArr2;
                this.zzn = jArr3;
                this.zzm = iArr;
                this.zzl = iArr2;
                this.zzo = zzahzVarArr;
                this.zzj = jArr;
                this.zzr = 0;
                this.zzi = i16;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final boolean zzM() {
        return this.zzs != this.zzp;
    }

    private final boolean zzN() {
        int i2;
        return this.zzx == -1 && (i2 = this.zzy) != -1 && this.zzq + this.zzs >= i2;
    }

    private final void zzO(zzv zzvVar, zzme zzmeVar) {
        zzv zzvVar2 = this.zzg;
        zzq zzqVar = zzvVar2 == null ? null : zzvVar2.zzt;
        this.zzg = zzvVar;
        zzq zzqVar2 = zzvVar.zzt;
        zzux zzuxVar = this.zzd;
        zzmeVar.zzb = zzvVar.zzb(zzuxVar.zzb(zzvVar));
        zzmeVar.zza = this.zzh;
        if (zzvVar2 == null || !Objects.equals(zzqVar, zzqVar2)) {
            zzuq zzuqVarZza = zzuxVar.zza(this.zze, zzvVar);
            this.zzh = zzuqVarZza;
            zzmeVar.zza = zzuqVarZza;
        }
    }

    private final boolean zzP(int i2) {
        if (this.zzh == null) {
            return true;
        }
        int i3 = this.zzm[i2];
        return false;
    }

    private final int zzQ(int i2, int i3, long j, boolean z) {
        int i4 = -1;
        for (int i5 = 0; i5 < i3; i5++) {
            long j2 = this.zzn[i2];
            if (j2 > j) {
                break;
            }
            if (!z || (this.zzm[i2] & 1) != 0) {
                if (j2 == j) {
                    return i5;
                }
                i4 = i5;
            }
            i2++;
            if (i2 == this.zzi) {
                i2 = 0;
            }
        }
        return i4;
    }

    private final long zzR(int i2) {
        this.zzv = Math.max(this.zzv, zzS(i2));
        this.zzp -= i2;
        int i3 = this.zzq + i2;
        this.zzq = i3;
        int i4 = this.zzr + i2;
        this.zzr = i4;
        int i5 = this.zzi;
        if (i4 >= i5) {
            this.zzr = i4 - i5;
        }
        int i6 = this.zzs - i2;
        this.zzs = i6;
        if (i6 < 0) {
            this.zzs = 0;
        }
        this.zzc.zzd(i3);
        if (this.zzp != 0) {
            return this.zzk[this.zzr];
        }
        int i7 = this.zzr;
        if (i7 == 0) {
            i7 = this.zzi;
        }
        int i8 = i7 - 1;
        return this.zzk[i8] + ((long) this.zzl[i8]);
    }

    private final long zzS(int i2) {
        long jMax = Long.MIN_VALUE;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int iZzT = zzT(i2 - 1);
        for (int i3 = 0; i3 < i2; i3++) {
            jMax = Math.max(jMax, this.zzn[iZzT]);
            if ((this.zzm[iZzT] & 1) != 0) {
                return jMax;
            }
            iZzT--;
            if (iZzT == -1) {
                iZzT = this.zzi - 1;
            }
        }
        return jMax;
    }

    private final int zzT(int i2) {
        int i3 = this.zzr + i2;
        int i4 = this.zzi;
        return i3 < i4 ? i3 : i3 - i4;
    }

    public final void zzA(long j, boolean z, boolean z2) {
        this.zza.zzf(zzI(j, false, z2));
    }

    public final void zzB() {
        this.zza.zzf(zzJ());
    }

    public final void zzC(@Nullable zzzk zzzkVar) {
        this.zzf = zzzkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public final void zzD(zzv zzvVar) {
        boolean zZzH = zzH(zzvVar);
        zzzk zzzkVar = this.zzf;
        if (zzzkVar == null || !zZzH) {
            return;
        }
        zzzkVar.zzz(zzvVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public final int zzb(zzj zzjVar, int i2, boolean z, int i3) throws IOException {
        return this.zza.zzh(zzjVar, i2, z);
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public final void zzd(zzey zzeyVar, int i2, int i3) {
        this.zza.zzi(zzeyVar, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public final void zze(long j, int i2, int i3, int i4, @Nullable zzahz zzahzVar) {
        if (this.zzF) {
            if (Math.abs(j - this.zzG) <= 1000) {
                int i5 = this.zzH;
                if (i5 > 1) {
                    this.zzH = i5 - 1;
                } else {
                    this.zzF = false;
                }
                zzE(i3, i4);
                return;
            }
            if ((i2 & 1) == 0 || j <= this.zzw + 1000) {
                zzE(i3, i4);
                return;
            }
            this.zzF = false;
        }
        int i6 = i2 & 1;
        if (this.zzA) {
            if (i6 == 0) {
                zzE(i3, i4);
                return;
            }
            this.zzA = false;
        }
        if (this.zzD) {
            if (j < this.zzt) {
                zzE(i3, i4);
                return;
            } else if (i6 == 0) {
                if (!this.zzE) {
                    zzeh.zzc("SampleQueue", "Overriding unexpected non-sync sample for format: ".concat(String.valueOf(this.zzC)));
                    this.zzE = true;
                }
                i2 |= 1;
            }
        }
        zzL(j, i2, (this.zza.zzg() - ((long) i3)) - ((long) i4), i3, zzahzVar);
    }

    public final void zzf() {
        zzg(true);
        zzK();
    }

    public final void zzg(boolean z) {
        this.zza.zza();
        this.zzp = 0;
        this.zzq = 0;
        this.zzr = 0;
        this.zzs = 0;
        this.zzx = -1;
        this.zzy = -1;
        this.zzA = true;
        this.zzt = Long.MIN_VALUE;
        this.zzv = Long.MIN_VALUE;
        this.zzw = Long.MIN_VALUE;
        this.zzz = false;
        this.zzF = false;
        this.zzc.zzf();
        if (z) {
            this.zzC = null;
            this.zzB = true;
            this.zzD = true;
        }
    }

    public final void zzh(long j) {
        this.zzt = j;
    }

    public final synchronized void zzi(long j) {
        if (this.zzu == Long.MIN_VALUE) {
            return;
        }
        this.zzu = Long.MIN_VALUE;
        this.zzx = -1;
        this.zzy = -1;
    }

    public final void zzj() {
        int i2 = this.zzp;
        int i3 = 0;
        if (i2 <= 0) {
            this.zzF = false;
            this.zzH = 0;
            return;
        }
        this.zzA = false;
        int i4 = i2 - 1;
        this.zzG = this.zzn[zzT(i4)];
        while (i4 >= 0) {
            if (Math.abs(this.zzn[zzT(i4)] - this.zzG) > 1000) {
                break;
            }
            i3++;
            i4--;
        }
        this.zzH = i3;
        this.zzF = true;
    }

    public final int zzk() {
        return this.zzq + this.zzp;
    }

    public final void zzl(long j) {
        int i2;
        long j2;
        if (this.zzp == 0) {
            return;
        }
        zzgvz.zza(j > zzs());
        int i3 = this.zzp;
        int iZzT = zzT(i3 - 1);
        while (true) {
            i2 = this.zzs;
            if (i3 <= i2 || this.zzn[iZzT] < j) {
                break;
            }
            i3--;
            iZzT--;
            if (iZzT == -1) {
                iZzT = this.zzi - 1;
            }
        }
        int i4 = this.zzq;
        int i5 = i3 + i4;
        zzzg zzzgVar = this.zza;
        int i6 = this.zzp;
        int i7 = (i4 + i6) - i5;
        zzgvz.zza(i7 >= 0 && i7 <= i6 - i2);
        int i8 = this.zzp - i7;
        this.zzp = i8;
        this.zzw = Math.max(this.zzv, zzS(i8));
        this.zzz = i7 == 0 && this.zzz;
        int i9 = this.zzx;
        if (i9 != -1 && i5 < i9) {
            this.zzx = -1;
        }
        int i10 = this.zzy;
        if (i10 != -1 && i5 < i10) {
            this.zzy = -1;
        }
        this.zzc.zze(i5);
        int i11 = this.zzp;
        if (i11 != 0) {
            int iZzT2 = zzT(i11 - 1);
            j2 = this.zzk[iZzT2] + ((long) this.zzl[iZzT2]);
        } else {
            j2 = 0;
        }
        zzzgVar.zzb(j2);
    }

    public final void zzm() {
        zzB();
        zzK();
    }

    public final void zzn() throws IOException {
        zzuq zzuqVar = this.zzh;
        if (zzuqVar != null) {
            throw zzuqVar.zza();
        }
    }

    public final int zzo() {
        return this.zzq;
    }

    public final int zzp() {
        return this.zzq + this.zzs;
    }

    @Nullable
    public final synchronized zzv zzq() {
        if (this.zzB) {
            return null;
        }
        return this.zzC;
    }

    public final synchronized long zzr() {
        return this.zzw;
    }

    public final synchronized long zzs() {
        return Math.max(this.zzv, zzS(this.zzs));
    }

    public final synchronized boolean zzt() {
        return this.zzz;
    }

    public final synchronized boolean zzu(boolean z) {
        int i2 = this.zzq + this.zzs;
        int i3 = this.zzx;
        boolean z2 = true;
        if (i3 != -1 && i2 >= i3) {
            return true;
        }
        if (zzM() && !zzN()) {
            if (((zzzj) this.zzc.zza(i2)).zza != this.zzg) {
                return true;
            }
            return zzP(zzT(this.zzs));
        }
        if (!z && !this.zzz) {
            zzv zzvVar = this.zzC;
            if (zzvVar == null) {
                z2 = false;
            } else if (zzvVar == this.zzg) {
                return false;
            }
        }
        return z2;
    }

    public final int zzv(zzme zzmeVar, zzjc zzjcVar, int i2, boolean z) {
        boolean z2 = (i2 & 2) != 0;
        zzzh zzzhVar = this.zzb;
        int iZzG = zzG(zzmeVar, zzjcVar, z2, z, zzzhVar);
        if (iZzG != -4) {
            return iZzG;
        }
        if (!zzjcVar.zzb()) {
            int i3 = i2 & 1;
            if ((i2 & 4) == 0) {
                zzzg zzzgVar = this.zza;
                if (i3 != 0) {
                    zzzgVar.zze(zzjcVar, zzzhVar);
                    return -4;
                }
                zzzgVar.zzd(zzjcVar, zzzhVar);
            } else if (i3 != 0) {
                return -4;
            }
            this.zzs++;
        }
        return -4;
    }

    public final synchronized boolean zzw(int i2) {
        int i3;
        int i4;
        zzF();
        int i5 = this.zzq;
        if (i2 >= i5 && i2 <= this.zzp + i5 && (((i3 = this.zzx) == -1 || i2 < i3) && ((i4 = this.zzy) == -1 || i2 < i4))) {
            this.zzt = Long.MIN_VALUE;
            this.zzs = i2 - i5;
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    public final synchronized boolean zzx(long j, boolean z) throws Throwable {
        Throwable th;
        zzzl zzzlVar;
        long j2;
        int iZzQ;
        try {
            try {
                zzF();
                int iZzT = zzT(this.zzs);
                long j3 = this.zzu;
                long jMin = this.zzw;
                if (j3 != Long.MIN_VALUE) {
                    try {
                        jMin = Math.min(jMin, j3);
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                if (!zzM() || j < this.zzn[iZzT]) {
                    zzzlVar = this;
                } else {
                    if (j > jMin) {
                        if (z) {
                            z = true;
                        } else {
                            zzzlVar = this;
                        }
                    }
                    boolean z2 = this.zzD;
                    int i2 = this.zzp;
                    if (z2) {
                        int i3 = i2 - this.zzs;
                        int i4 = 0;
                        while (true) {
                            if (i4 >= i3) {
                                if (!z) {
                                    zzzlVar = this;
                                    j2 = j;
                                    iZzQ = -1;
                                    break;
                                }
                                zzzlVar = this;
                                iZzQ = i3;
                                j2 = j;
                                break;
                            }
                            if (this.zzn[iZzT] >= j) {
                                zzzlVar = this;
                                j2 = j;
                                iZzQ = i4;
                                break;
                            }
                            iZzT++;
                            if (iZzT == this.zzi) {
                                iZzT = 0;
                            }
                            i4++;
                        }
                    } else {
                        int i5 = i2 - this.zzs;
                        zzzlVar = this;
                        j2 = j;
                        iZzQ = zzzlVar.zzQ(iZzT, i5, j2, true);
                    }
                    if (iZzQ != -1) {
                        zzzlVar.zzt = j2;
                        zzzlVar.zzs += iZzQ;
                        return true;
                    }
                }
                return false;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        throw th;
    }

    public final synchronized int zzy(long j, boolean z) {
        Throwable th;
        try {
            try {
                int i2 = this.zzs;
                int iZzT = zzT(i2);
                if (!zzM() || j < this.zzn[iZzT]) {
                    return 0;
                }
                if (j <= this.zzw || !z) {
                    int iZzQ = zzQ(iZzT, this.zzp - i2, j, true);
                    if (iZzQ == -1) {
                        return 0;
                    }
                    return iZzQ;
                }
                try {
                    return this.zzp - i2;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
        }
        throw th;
    }

    public final synchronized void zzz(int i2) {
        boolean z = false;
        if (i2 >= 0) {
            try {
                if (this.zzs + i2 <= this.zzp) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        zzgvz.zza(z);
        this.zzs += i2;
    }
}
