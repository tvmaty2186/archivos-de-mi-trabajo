package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdo {
    private int zzb;
    private int zzc;
    private int zzd = 7;
    private int[] zza = new int[8];

    public final void zza(int i2) {
        int[] iArr = this.zza;
        int i3 = this.zzc;
        iArr[i3] = i2;
        int i4 = this.zzd & (i3 + 1);
        this.zzc = i4;
        int i5 = this.zzb;
        if (i4 == i5) {
            int length = iArr.length;
            int i6 = length - i5;
            int i7 = length + length;
            int[] iArr2 = new int[i7];
            System.arraycopy(iArr, i5, iArr2, 0, i6);
            System.arraycopy(this.zza, 0, iArr2, i6, this.zzb);
            this.zza = iArr2;
            this.zzb = 0;
            this.zzc = length;
            this.zzd = i7 - 1;
        }
    }

    public final int zzb() {
        int i2 = this.zzb;
        if (i2 == this.zzc) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i3 = this.zza[i2];
        this.zzb = (i2 + 1) & this.zzd;
        return i3;
    }

    public final void zzc() {
        this.zzc = this.zzb;
    }

    public final boolean zzd() {
        return this.zzb == this.zzc;
    }
}
