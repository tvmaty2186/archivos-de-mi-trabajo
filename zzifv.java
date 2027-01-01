package com.google.android.gms.internal.ads;

import defpackage.jl5;
import defpackage.v10;
import defpackage.x7c;
import defpackage.zg0;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzifv extends zzifu {
    private final byte[] zzb;

    public zzifv(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.zzb = bArr;
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final byte zza(int i2) {
        return this.zzb[i2];
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final int zzb() {
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final zzifx zzc(int i2, int i3) {
        byte[] bArr = this.zzb;
        int iZzD = zzifx.zzD(i2, i3, bArr.length);
        return iZzD == 0 ? zzifx.zza : new zzifr(bArr, i2, iZzD);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final zzifx zzd(int i2, int i3) {
        byte[] bArr = this.zzb;
        int iZzD = zzifx.zzD(i2, i3, bArr.length);
        return iZzD == 0 ? zzifx.zza : new zzifr(bArr, i2, iZzD);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final void zze(byte[] bArr, int i2, int i3, int i4) {
        System.arraycopy(this.zzb, i2, bArr, i3, i4);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final ByteBuffer zzf() {
        return ByteBuffer.wrap(this.zzb).asReadOnlyBuffer();
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final void zzg(zzifo zzifoVar) throws IOException {
        byte[] bArr = this.zzb;
        zzifoVar.zza(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final String zzh(Charset charset) {
        return new String(this.zzb, charset);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final boolean zzi() {
        return zzijw.zza(this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final boolean zzj(zzifx zzifxVar) {
        if (zzifxVar instanceof zzifv) {
            return Arrays.equals(this.zzb, ((zzifv) zzifxVar).zzb);
        }
        return zzifxVar instanceof zzifr ? zzk(zzifxVar, 0, this.zzb.length) : zzifxVar.zzj(this);
    }

    @Override // com.google.android.gms.internal.ads.zzifu
    public final boolean zzk(zzifx zzifxVar, int i2, int i3) {
        if (i3 > zzifxVar.zzb()) {
            byte[] bArr = this.zzb;
            int length = String.valueOf(i3).length();
            int length2 = bArr.length;
            x7c.g(length + 18 + String.valueOf(length2).length(), i3, length2);
            return false;
        }
        int i4 = i2 + i3;
        if (i4 <= zzifxVar.zzb()) {
            if (zzifxVar instanceof zzifv) {
                return zzifx.zzE(this.zzb, 0, ((zzifv) zzifxVar).zzb, i2, i3);
            }
            if (!(zzifxVar instanceof zzifr)) {
                return zzifxVar.zzd(i2, i4).equals(zzd(0, i3));
            }
            zzifr zzifrVar = (zzifr) zzifxVar;
            return zzifx.zzE(this.zzb, 0, zzifrVar.zzn(), zzifrVar.zzo() + i2, i3);
        }
        int iZzb = zzifxVar.zzb();
        int length3 = String.valueOf(i2).length();
        StringBuilder sb = new StringBuilder(length3 + 24 + String.valueOf(i3).length() + 2 + String.valueOf(iZzb).length());
        v10.p(i2, i3, "Ran off end of other: ", ", ", sb);
        zg0.p(jl5.j(sb, ", ", iZzb));
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final int zzl(int i2, int i3, int i4) {
        return zzihp.zzc(i2, this.zzb, i3, i4);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final zzigb zzm() {
        byte[] bArr = this.zzb;
        return zzigb.zzJ(bArr, 0, bArr.length, true);
    }

    public final /* synthetic */ byte[] zzn() {
        return this.zzb;
    }
}
