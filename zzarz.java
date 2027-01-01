package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzarz implements zzago {
    private final int zza;
    private final List zzb;
    private final zzey zzc;
    private final SparseIntArray zzd;
    private final zzasc zze;
    private final zzaof zzf;
    private final SparseArray zzg;
    private final SparseBooleanArray zzh;
    private final SparseBooleanArray zzi;
    private final zzarv zzj;
    private zzaru zzk;
    private zzagr zzl;
    private int zzm;
    private boolean zzn;
    private boolean zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;

    public zzarz(int i2, int i3, zzaof zzaofVar, zzfn zzfnVar, zzasc zzascVar, int i4) {
        this.zze = zzascVar;
        this.zza = i3;
        this.zzf = zzaofVar;
        this.zzb = Collections.singletonList(zzfnVar);
        this.zzc = new zzey(new byte[9400], 0);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.zzh = sparseBooleanArray;
        this.zzi = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.zzg = sparseArray;
        this.zzd = new SparseIntArray();
        this.zzj = new zzarv(112800);
        this.zzl = zzagr.zza;
        this.zzr = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArrayZza = zzascVar.zza();
        int size = sparseArrayZza.size();
        int i5 = 0;
        while (true) {
            SparseArray sparseArray2 = this.zzg;
            if (i5 >= size) {
                sparseArray2.put(0, new zzarq(new zzarw(this)));
                return;
            } else {
                sparseArray2.put(sparseArrayZza.keyAt(i5), (zzase) sparseArrayZza.valueAt(i5));
                i5++;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        byte[] bArrZzi = this.zzc.zzi();
        zzagpVar.zzi(bArrZzi, 0, 940);
        for (int i2 = 0; i2 < 188; i2++) {
            int i3 = 0;
            while (true) {
                if (i3 >= 5) {
                    zzagpVar.zzf(i2);
                    return true;
                }
                if (bArrZzi[(i3 * 188) + i2] != 71) {
                    break;
                }
                i3++;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        if (this.zza == 0) {
            zzagrVar = new zzaoi(zzagrVar, this.zzf);
        }
        this.zzl = zzagrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final int zzd(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        long j;
        long jZzo = zzagpVar.zzo();
        long j2 = -1;
        if (this.zzn) {
            if (jZzo != -1) {
                zzarv zzarvVar = this.zzj;
                if (!zzarvVar.zza()) {
                    return zzarvVar.zzb(zzagpVar, zzahoVar, this.zzr);
                }
            }
            if (this.zzo) {
                j = 0;
            } else {
                this.zzo = true;
                zzarv zzarvVar2 = this.zzj;
                if (zzarvVar2.zzc() != C.TIME_UNSET) {
                    j = 0;
                    zzaru zzaruVar = new zzaru(zzarvVar2.zzd(), zzarvVar2.zzc(), jZzo, this.zzr, 112800);
                    this.zzk = zzaruVar;
                    this.zzl.zzx(zzaruVar.zza());
                } else {
                    j = 0;
                    this.zzl.zzx(new zzahq(zzarvVar2.zzc(), 0L));
                }
            }
            if (this.zzp) {
                this.zzp = false;
                zze(j, j);
                if (zzagpVar.zzn() != j) {
                    zzahoVar.zza = j;
                    return 1;
                }
            }
            zzaru zzaruVar2 = this.zzk;
            if (zzaruVar2 != null && zzaruVar2.zzc()) {
                return zzaruVar2.zzd(zzagpVar, zzahoVar);
            }
        } else {
            j2 = -1;
        }
        zzey zzeyVar = this.zzc;
        byte[] bArrZzi = zzeyVar.zzi();
        if (9400 - zzeyVar.zzg() < 188) {
            int iZzd = zzeyVar.zzd();
            if (iZzd > 0) {
                System.arraycopy(bArrZzi, zzeyVar.zzg(), bArrZzi, 0, iZzd);
            }
            zzeyVar.zzb(bArrZzi, iZzd);
        }
        while (zzeyVar.zzd() < 188) {
            int iZze = zzeyVar.zze();
            int iZza = zzagpVar.zza(bArrZzi, iZze, 9400 - iZze);
            if (iZza == -1) {
                int i2 = 0;
                while (true) {
                    SparseArray sparseArray = this.zzg;
                    if (i2 >= sparseArray.size()) {
                        return -1;
                    }
                    zzase zzaseVar = (zzase) sparseArray.valueAt(i2);
                    if (zzaseVar instanceof zzari) {
                        zzari zzariVar = (zzari) zzaseVar;
                        if (zzariVar.zzd(false)) {
                            zzariVar.zzc(new zzey(), 1);
                        }
                    }
                    i2++;
                }
            } else {
                zzeyVar.zzf(iZze + iZza);
            }
        }
        int iZzg = zzeyVar.zzg();
        int iZze2 = zzeyVar.zze();
        int iZza2 = zzasf.zza(zzeyVar.zzi(), iZzg, iZze2);
        zzeyVar.zzh(iZza2);
        int i3 = iZza2 + 188;
        if (i3 > iZze2) {
            this.zzq = (iZza2 - iZzg) + this.zzq;
        } else {
            this.zzq = 0;
        }
        int iZze3 = zzeyVar.zze();
        if (i3 > iZze3) {
            return 0;
        }
        int iZzB = zzeyVar.zzB();
        if ((8388608 & iZzB) != 0) {
            zzeyVar.zzh(i3);
            return 0;
        }
        int i4 = (4194304 & iZzB) != 0 ? 1 : 0;
        int i5 = iZzB & 32;
        int i6 = (iZzB >> 8) & 8191;
        zzase zzaseVar2 = (iZzB & 16) != 0 ? (zzase) this.zzg.get(i6) : null;
        if (zzaseVar2 == null) {
            zzeyVar.zzh(i3);
            return 0;
        }
        int i7 = iZzB & 15;
        SparseIntArray sparseIntArray = this.zzd;
        int i8 = sparseIntArray.get(i6, i7 - 1);
        sparseIntArray.put(i6, i7);
        if (i8 == i7) {
            zzeyVar.zzh(i3);
            return 0;
        }
        if (i7 != ((i8 + 1) & 15)) {
            zzaseVar2.zzb();
        }
        if (i5 != 0) {
            int iZzs = zzeyVar.zzs();
            i4 |= (zzeyVar.zzs() & 64) != 0 ? 2 : 0;
            zzeyVar.zzk(iZzs - 1);
        }
        boolean z = this.zzn;
        if (z || !this.zzi.get(i6, false)) {
            zzeyVar.zzf(i3);
            zzaseVar2.zzc(zzeyVar, i4);
            zzeyVar.zzf(iZze3);
        }
        if (!z && this.zzn && jZzo != j2) {
            this.zzp = true;
        }
        zzeyVar.zzh(i3);
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        zzaru zzaruVar;
        List list = this.zzb;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            zzfn zzfnVar = (zzfn) list.get(i2);
            if (zzfnVar.zzc() != C.TIME_UNSET) {
                long jZza = zzfnVar.zza();
                if (jZza != C.TIME_UNSET && jZza != 0 && jZza != j2) {
                    zzfnVar.zzd(j2);
                }
            } else {
                zzfnVar.zzd(j2);
            }
        }
        if (j2 != 0 && (zzaruVar = this.zzk) != null) {
            zzaruVar.zzb(j2);
        }
        this.zzc.zza(0);
        this.zzd.clear();
        int i3 = 0;
        while (true) {
            SparseArray sparseArray = this.zzg;
            if (i3 >= sparseArray.size()) {
                this.zzq = 0;
                return;
            } else {
                ((zzase) sparseArray.valueAt(i3)).zzb();
                i3++;
            }
        }
    }

    public final /* synthetic */ List zzh() {
        return this.zzb;
    }

    public final /* synthetic */ zzasc zzi() {
        return this.zze;
    }

    public final /* synthetic */ SparseArray zzj() {
        return this.zzg;
    }

    public final /* synthetic */ SparseBooleanArray zzk() {
        return this.zzh;
    }

    public final /* synthetic */ SparseBooleanArray zzl() {
        return this.zzi;
    }

    public final /* synthetic */ zzagr zzm() {
        return this.zzl;
    }

    public final /* synthetic */ int zzn() {
        return this.zzm;
    }

    public final /* synthetic */ void zzo(int i2) {
        this.zzm = i2;
    }

    public final /* synthetic */ void zzp(boolean z) {
        this.zzn = true;
    }

    public final /* synthetic */ void zzq(int i2) {
        this.zzr = i2;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }

    @Deprecated
    public zzarz() {
        this(1, 1, zzaof.zza, new zzfn(0L), new zzaqm(0), 112800);
    }
}
