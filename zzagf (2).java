package com.google.android.gms.internal.ads;

import defpackage.zg0;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzagf implements zzagp {
    private final zzj zzb;
    private final long zzc;
    private long zzd;
    private int zzf;
    private int zzg;
    private byte[] zze = new byte[65536];
    private final byte[] zza = new byte[4096];

    static {
        zzal.zzb("media3.extractor");
    }

    public zzagf(zzj zzjVar, long j, long j2) {
        this.zzb = zzjVar;
        this.zzd = j;
        this.zzc = j2;
    }

    private final void zzp(int i2) {
        int i3 = this.zzf + i2;
        int length = this.zze.length;
        if (i3 > length) {
            String str = zzfq.zza;
            this.zze = Arrays.copyOf(this.zze, Math.max(65536 + i3, Math.min(length + length, i3 + 524288)));
        }
    }

    private final int zzq(int i2) {
        int iMin = Math.min(this.zzg, i2);
        zzs(iMin);
        return iMin;
    }

    private final int zzr(byte[] bArr, int i2, int i3) {
        int i4 = this.zzg;
        if (i4 == 0) {
            return 0;
        }
        int iMin = Math.min(i4, i3);
        System.arraycopy(this.zze, 0, bArr, i2, iMin);
        zzs(iMin);
        return iMin;
    }

    private final void zzs(int i2) {
        int i3 = this.zzg - i2;
        this.zzg = i3;
        this.zzf = 0;
        byte[] bArr = this.zze;
        byte[] bArr2 = i3 < bArr.length + (-524288) ? new byte[65536 + i3] : bArr;
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        this.zze = bArr2;
    }

    private final int zzt(byte[] bArr, int i2, int i3, int i4, boolean z) throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int iZza = this.zzb.zza(bArr, i2 + i4, i3 - i4);
        if (iZza != -1) {
            return i4 + iZza;
        }
        if (i4 == 0 && z) {
            return -1;
        }
        zg0.g();
        return 0;
    }

    private final void zzu(int i2) {
        if (i2 != -1) {
            this.zzd += (long) i2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzagp, com.google.android.gms.internal.ads.zzj
    public final int zza(byte[] bArr, int i2, int i3) throws IOException {
        zzagf zzagfVar;
        int iZzr = zzr(bArr, i2, i3);
        if (iZzr == 0) {
            zzagfVar = this;
            iZzr = zzagfVar.zzt(bArr, i2, i3, 0, true);
        } else {
            zzagfVar = this;
        }
        zzagfVar.zzu(iZzr);
        return iZzr;
    }

    @Override // com.google.android.gms.internal.ads.zzagp
    public final boolean zzb(byte[] bArr, int i2, int i3, boolean z) throws IOException {
        int iZzr = zzr(bArr, i2, i3);
        while (iZzr < i3 && iZzr != -1) {
            iZzr = zzt(bArr, i2, i3, iZzr, z);
        }
        zzu(iZzr);
        return iZzr != -1;
    }

    @Override // com.google.android.gms.internal.ads.zzagp
    public final void zzc(byte[] bArr, int i2, int i3) throws IOException {
        zzb(bArr, i2, i3, false);
    }

    @Override // com.google.android.gms.internal.ads.zzagp
    public final int zzd(int i2) throws IOException {
        zzagf zzagfVar;
        int iZzq = zzq(1);
        if (iZzq == 0) {
            zzagfVar = this;
            iZzq = zzagfVar.zzt(this.zza, 0, Math.min(1, 4096), 0, true);
        } else {
            zzagfVar = this;
        }
        zzagfVar.zzu(iZzq);
        return iZzq;
    }

    @Override // com.google.android.gms.internal.ads.zzagp
    public final boolean zze(int i2, boolean z) throws IOException {
        int iZzq = zzq(i2);
        while (iZzq < i2 && iZzq != -1) {
            iZzq = zzt(this.zza, -iZzq, Math.min(i2, iZzq + 4096), iZzq, z);
        }
        zzu(iZzq);
        return iZzq != -1;
    }

    @Override // com.google.android.gms.internal.ads.zzagp
    public final void zzf(int i2) throws IOException {
        zze(i2, false);
    }

    @Override // com.google.android.gms.internal.ads.zzagp
    public final int zzg(byte[] bArr, int i2, int i3) throws IOException {
        zzagf zzagfVar;
        int iMin;
        zzp(i3);
        int i4 = this.zzg;
        int i5 = this.zzf;
        int i6 = i4 - i5;
        if (i6 == 0) {
            zzagfVar = this;
            iMin = zzagfVar.zzt(this.zze, i5, i3, 0, true);
            if (iMin == -1) {
                return -1;
            }
            zzagfVar.zzg += iMin;
        } else {
            zzagfVar = this;
            iMin = Math.min(i3, i6);
        }
        System.arraycopy(zzagfVar.zze, zzagfVar.zzf, bArr, i2, iMin);
        zzagfVar.zzf += iMin;
        return iMin;
    }

    @Override // com.google.android.gms.internal.ads.zzagp
    public final boolean zzh(byte[] bArr, int i2, int i3, boolean z) throws IOException {
        if (!zzj(i3, z)) {
            return false;
        }
        System.arraycopy(this.zze, this.zzf - i3, bArr, i2, i3);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzagp
    public final void zzi(byte[] bArr, int i2, int i3) throws IOException {
        zzh(bArr, i2, i3, false);
    }

    public final boolean zzj(int i2, boolean z) throws IOException {
        zzp(i2);
        int iZzt = this.zzg - this.zzf;
        while (iZzt < i2) {
            zzagf zzagfVar = this;
            int i3 = i2;
            boolean z2 = z;
            iZzt = zzagfVar.zzt(this.zze, this.zzf, i3, iZzt, z2);
            if (iZzt == -1) {
                return false;
            }
            zzagfVar.zzg = zzagfVar.zzf + iZzt;
            this = zzagfVar;
            i2 = i3;
            z = z2;
        }
        this.zzf += i2;
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzagp
    public final void zzk(int i2) throws IOException {
        zzj(i2, false);
    }

    @Override // com.google.android.gms.internal.ads.zzagp
    public final void zzl() {
        this.zzf = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzagp
    public final long zzm() {
        return this.zzd + ((long) this.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzagp
    public final long zzn() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzagp
    public final long zzo() {
        return this.zzc;
    }
}
