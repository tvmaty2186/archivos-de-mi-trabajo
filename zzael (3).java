package com.google.ads.interactivemedia.v3.internal;

import com.facebook.g0;
import io.bidmachine.protobuf.EventTypeExtended;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzael extends zzabt {
    static final int[] zza = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, EventTypeExtended.EVENT_TYPE_EXTENDED_RESUME_VALUE, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private final int zzc;
    private final zzabt zzd;
    private final zzabt zze;
    private final int zzf;
    private final int zzg;

    private zzael(zzabt zzabtVar, zzabt zzabtVar2) {
        this.zzd = zzabtVar;
        this.zze = zzabtVar2;
        int iZzc = zzabtVar.zzc();
        this.zzf = iZzc;
        this.zzc = zzabtVar2.zzc() + iZzc;
        this.zzg = Math.max(zzabtVar.zzf(), zzabtVar2.zzf()) + 1;
    }

    public static zzabt zzd(zzabt zzabtVar, zzabt zzabtVar2) {
        if (zzabtVar2.zzc() == 0) {
            return zzabtVar;
        }
        if (zzabtVar.zzc() == 0) {
            return zzabtVar2;
        }
        int iZzc = zzabtVar2.zzc() + zzabtVar.zzc();
        if (iZzc < 128) {
            return zzw(zzabtVar, zzabtVar2);
        }
        if (zzabtVar instanceof zzael) {
            zzael zzaelVar = (zzael) zzabtVar;
            zzabt zzabtVar3 = zzaelVar.zze;
            if (zzabtVar2.zzc() + zzabtVar3.zzc() < 128) {
                return new zzael(zzaelVar.zzd, zzw(zzabtVar3, zzabtVar2));
            }
            zzabt zzabtVar4 = zzaelVar.zzd;
            if (zzabtVar4.zzf() > zzabtVar3.zzf() && zzaelVar.zzg > zzabtVar2.zzf()) {
                return new zzael(zzabtVar4, new zzael(zzabtVar3, zzabtVar2));
            }
        }
        return iZzc >= zzh(Math.max(zzabtVar.zzf(), zzabtVar2.zzf()) + 1) ? new zzael(zzabtVar, zzabtVar2) : zzaej.zza(zzabtVar, zzabtVar2, new ArrayDeque());
    }

    public static int zzh(int i2) {
        int[] iArr = zza;
        int length = iArr.length;
        if (i2 >= 47) {
            return Integer.MAX_VALUE;
        }
        return iArr[i2];
    }

    private static zzabt zzw(zzabt zzabtVar, zzabt zzabtVar2) {
        int iZzc = zzabtVar.zzc();
        int iZzc2 = zzabtVar2.zzc();
        byte[] bArr = new byte[iZzc + iZzc2];
        zzabtVar.zzp(bArr, 0, 0, iZzc);
        zzabtVar2.zzp(bArr, 0, iZzc, iZzc2);
        return new zzabs(bArr);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabt
    public final boolean equals(Object obj) {
        zzabr zzabrVarZza;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzabt)) {
            return false;
        }
        zzabt zzabtVar = (zzabt) obj;
        int i2 = this.zzc;
        if (i2 != zzabtVar.zzc()) {
            return false;
        }
        if (i2 == 0) {
            return true;
        }
        int iZzr = zzr();
        int iZzr2 = zzabtVar.zzr();
        if (iZzr != 0 && iZzr2 != 0 && iZzr != iZzr2) {
            return false;
        }
        byte[] bArr = null;
        zzaek zzaekVar = new zzaek(this, bArr);
        zzabr zzabrVarZza2 = zzaekVar.next();
        zzaek zzaekVar2 = new zzaek(zzabtVar, bArr);
        zzabr zzabrVarZza3 = zzaekVar2.next();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int iZzc = zzabrVarZza2.zzc() - i3;
            int iZzc2 = zzabrVarZza3.zzc() - i4;
            int iMin = Math.min(iZzc, iZzc2);
            if (!(i3 == 0 ? zzabrVarZza2.zzh(zzabrVarZza3, i4, iMin) : zzabrVarZza3.zzh(zzabrVarZza2, i3, iMin))) {
                return false;
            }
            i5 += iMin;
            if (i5 >= i2) {
                if (i5 == i2) {
                    return true;
                }
                g0.e();
                return false;
            }
            if (iMin == iZzc) {
                zzabrVarZza = zzaekVar.next();
                i3 = 0;
            } else {
                i3 += iMin;
            }
            if (iMin == iZzc2) {
                zzabrVarZza2 = zzabrVarZza2;
                zzabrVarZza2 = zzabrVarZza;
                zzabrVarZza3 = zzaekVar2.next();
                i4 = 0;
            } else {
                zzabrVarZza2 = zzabrVarZza2;
                zzabrVarZza2 = zzabrVarZza;
                i4 += iMin;
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabt, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zzaei(this);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabt
    public final byte zza(int i2) {
        zzabt.zzs(i2, this.zzc);
        return zzb(i2);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabt
    public final byte zzb(int i2) {
        int i3 = this.zzf;
        return i2 < i3 ? this.zzd.zzb(i2) : this.zze.zzb(i2 - i3);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabt
    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabt
    public final void zze(byte[] bArr, int i2, int i3, int i4) {
        int i5 = i2 + i4;
        int i6 = this.zzf;
        if (i5 <= i6) {
            this.zzd.zze(bArr, i2, i3, i4);
        } else {
            if (i2 >= i6) {
                this.zze.zze(bArr, i2 - i6, i3, i4);
                return;
            }
            int i7 = i6 - i2;
            this.zzd.zze(bArr, i2, i3, i7);
            this.zze.zze(bArr, 0, i3 + i7, i4 - i7);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabt
    public final int zzf() {
        return this.zzg;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabt
    public final boolean zzg() {
        return this.zzc >= zzh(this.zzg);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabt
    public final zzabt zzi(int i2, int i3) {
        int i4 = this.zzc;
        int iZzt = zzabt.zzt(i2, i3, i4);
        if (iZzt == 0) {
            return zzabt.zzb;
        }
        if (iZzt == i4) {
            return this;
        }
        int i5 = this.zzf;
        if (i3 <= i5) {
            return this.zzd.zzi(i2, i3);
        }
        int i6 = i3 - i5;
        if (i2 >= i5) {
            return this.zze.zzi(i2 - i5, i6);
        }
        zzabt zzabtVar = this.zzd;
        return new zzael(zzabtVar.zzi(i2, zzabtVar.zzc()), this.zze.zzi(0, i6));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabt
    public final void zzj(zzabm zzabmVar) throws IOException {
        this.zzd.zzj(zzabmVar);
        this.zze.zzj(zzabmVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabt
    public final int zzk(int i2, int i3, int i4) {
        int i5 = i3 + i4;
        int i6 = this.zzf;
        if (i5 <= i6) {
            return this.zzd.zzk(i2, i3, i4);
        }
        if (i3 >= i6) {
            return this.zze.zzk(i2, i3 - i6, i4);
        }
        int i7 = i6 - i3;
        return this.zze.zzk(this.zzd.zzk(i2, i3, i7), 0, i4 - i7);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabt
    public final zzabv zzl() {
        throw null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabt
    /* JADX INFO: renamed from: zzm */
    public final zzabq iterator() {
        return new zzaei(this);
    }

    public final /* synthetic */ zzabt zzu() {
        return this.zzd;
    }

    public final /* synthetic */ zzabt zzv() {
        return this.zze;
    }

    public /* synthetic */ zzael(zzabt zzabtVar, zzabt zzabtVar2, byte[] bArr) {
        this(zzabtVar, zzabtVar2);
    }
}
