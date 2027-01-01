package com.google.android.gms.internal.ads;

import com.facebook.g0;
import io.bidmachine.protobuf.EventTypeExtended;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zziiy extends zzifx {
    static final int[] zzb = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, EventTypeExtended.EVENT_TYPE_EXTENDED_RESUME_VALUE, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private final int zzc;
    private final zzifx zzd;
    private final zzifx zze;
    private final int zzf;
    private final int zzg;

    private zziiy(zzifx zzifxVar, zzifx zzifxVar2) {
        this.zzd = zzifxVar;
        this.zze = zzifxVar2;
        int iZzb = zzifxVar.zzb();
        this.zzf = iZzb;
        this.zzc = zzifxVar2.zzb() + iZzb;
        this.zzg = Math.max(zzifxVar.zzp(), zzifxVar2.zzp()) + 1;
    }

    private static zzifx zzG(zzifx zzifxVar, zzifx zzifxVar2) {
        int iZzb = zzifxVar.zzb();
        int iZzb2 = zzifxVar2.zzb();
        byte[] bArr = new byte[iZzb + iZzb2];
        zzifxVar.zzz(bArr, 0, 0, iZzb);
        zzifxVar2.zzz(bArr, 0, iZzb, iZzb2);
        return zzifx.zzv(bArr);
    }

    public static zzifx zzk(zzifx zzifxVar, zzifx zzifxVar2) {
        if (zzifxVar2.zzb() == 0) {
            return zzifxVar;
        }
        if (zzifxVar.zzb() == 0) {
            return zzifxVar2;
        }
        int iZzb = zzifxVar2.zzb() + zzifxVar.zzb();
        if (iZzb < 128) {
            return zzG(zzifxVar, zzifxVar2);
        }
        if (zzifxVar instanceof zziiy) {
            zziiy zziiyVar = (zziiy) zzifxVar;
            zzifx zzifxVar3 = zziiyVar.zze;
            if (zzifxVar2.zzb() + zzifxVar3.zzb() < 128) {
                return new zziiy(zziiyVar.zzd, zzG(zzifxVar3, zzifxVar2));
            }
            zzifx zzifxVar4 = zziiyVar.zzd;
            if (zzifxVar4.zzp() > zzifxVar3.zzp() && zziiyVar.zzg > zzifxVar2.zzp()) {
                return new zziiy(zzifxVar4, new zziiy(zzifxVar3, zzifxVar2));
            }
        }
        return iZzb >= zzn(Math.max(zzifxVar.zzp(), zzifxVar2.zzp()) + 1) ? new zziiy(zzifxVar, zzifxVar2) : zziiw.zza(zzifxVar, zzifxVar2, new ArrayDeque());
    }

    public static int zzn(int i2) {
        int[] iArr = zzb;
        int length = iArr.length;
        if (i2 >= 47) {
            return Integer.MAX_VALUE;
        }
        return iArr[i2];
    }

    @Override // com.google.android.gms.internal.ads.zzifx, java.lang.Iterable
    public final /* synthetic */ Iterator<Byte> iterator() {
        return new zziiv(this);
    }

    public final /* synthetic */ zzifx zzF() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final byte zza(int i2) {
        int i3 = this.zzf;
        return i2 < i3 ? this.zzd.zza(i2) : this.zze.zza(i2 - i3);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final int zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final zzifx zzc(int i2, int i3) {
        return zzd(i2, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final zzifx zzd(int i2, int i3) {
        int i4 = this.zzc;
        int iZzD = zzifx.zzD(i2, i3, i4);
        if (iZzD == 0) {
            return zzifx.zza;
        }
        if (iZzD == i4) {
            return this;
        }
        int i5 = this.zzf;
        if (i3 <= i5) {
            return this.zzd.zzc(i2, i3);
        }
        int i6 = i3 - i5;
        if (i2 >= i5) {
            return this.zze.zzc(i2 - i5, i6);
        }
        zzifx zzifxVar = this.zzd;
        return new zziiy(zzifxVar.zzc(i2, zzifxVar.zzb()), this.zze.zzc(0, i6));
    }

    @Override // com.google.android.gms.internal.ads.zzifx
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

    @Override // com.google.android.gms.internal.ads.zzifx
    public final ByteBuffer zzf() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final void zzg(zzifo zzifoVar) throws IOException {
        this.zzd.zzg(zzifoVar);
        this.zze.zzg(zzifoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final String zzh(Charset charset) {
        return new String(zzA(), charset);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final boolean zzi() {
        zziix zziixVar = new zziix(this, null);
        while (zziixVar.hasNext()) {
            if (!zziixVar.next().zzi()) {
                return zzijw.zza(zzA());
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final boolean zzj(zzifx zzifxVar) {
        zzifu zzifuVarZza;
        byte[] bArr = null;
        zziix zziixVar = new zziix(this, bArr);
        zzifu zzifuVarZza2 = zziixVar.next();
        zziix zziixVar2 = new zziix(zzifxVar, bArr);
        zzifu zzifuVarZza3 = zziixVar2.next();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int iZzb = zzifuVarZza2.zzb() - i2;
            int iZzb2 = zzifuVarZza3.zzb() - i3;
            int iMin = Math.min(iZzb, iZzb2);
            if (!(i2 == 0 ? zzifuVarZza2.zzk(zzifuVarZza3, i3, iMin) : zzifuVarZza3.zzk(zzifuVarZza2, i2, iMin))) {
                return false;
            }
            i4 += iMin;
            int i5 = this.zzc;
            if (i4 >= i5) {
                if (i4 == i5) {
                    return true;
                }
                g0.e();
                return false;
            }
            if (iMin == iZzb) {
                zzifuVarZza = zziixVar.next();
                i2 = 0;
            } else {
                i2 += iMin;
            }
            if (iMin == iZzb2) {
                zzifuVarZza2 = zzifuVarZza2;
                zzifuVarZza2 = zzifuVarZza;
                zzifuVarZza3 = zziixVar2.next();
                i3 = 0;
            } else {
                zzifuVarZza2 = zzifuVarZza2;
                zzifuVarZza2 = zzifuVarZza;
                i3 += iMin;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final int zzl(int i2, int i3, int i4) {
        int i5 = i3 + i4;
        int i6 = this.zzf;
        if (i5 <= i6) {
            return this.zzd.zzl(i2, i3, i4);
        }
        if (i3 >= i6) {
            return this.zze.zzl(i2, i3 - i6, i4);
        }
        int i7 = i6 - i3;
        return this.zze.zzl(this.zzd.zzl(i2, i3, i7), 0, i4 - i7);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final zzigb zzm() {
        ArrayList arrayList = new ArrayList();
        zziix zziixVar = new zziix(this, null);
        while (zziixVar.hasNext()) {
            arrayList.add(zziixVar.next().zzf());
        }
        return zzigb.zzI(new zzihv(arrayList), 4096);
    }

    public final /* synthetic */ zzifx zzo() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final int zzp() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final boolean zzq() {
        return this.zzc >= zzn(this.zzg);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    /* JADX INFO: renamed from: zzr */
    public final zzifs iterator() {
        return new zziiv(this);
    }

    public /* synthetic */ zziiy(zzifx zzifxVar, zzifx zzifxVar2, byte[] bArr) {
        this(zzifxVar, zzifxVar2);
    }
}
