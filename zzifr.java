package com.google.android.gms.internal.ads;

import defpackage.jl5;
import defpackage.v10;
import defpackage.x7c;
import defpackage.zg0;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzifr extends zzifu {
    private final byte[] zzb;
    private final int zzc;
    private final int zzd;

    public zzifr(byte[] bArr, int i2, int i3) {
        super(null);
        zzifx.zzD(i2, i2 + i3, bArr.length);
        this.zzb = bArr;
        this.zzc = i2;
        this.zzd = i3;
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final byte zza(int i2) {
        return this.zzb[this.zzc + i2];
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final int zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final zzifx zzc(int i2, int i3) {
        int iZzD = zzifx.zzD(i2, i3, this.zzd);
        return iZzD == 0 ? zzifx.zza : new zzifr(this.zzb, this.zzc + i2, iZzD);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final zzifx zzd(int i2, int i3) {
        int iZzD = zzifx.zzD(i2, i3, this.zzd);
        return iZzD == 0 ? zzifx.zza : new zzifr(this.zzb, this.zzc + i2, iZzD);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final void zze(byte[] bArr, int i2, int i3, int i4) {
        System.arraycopy(this.zzb, this.zzc + i2, bArr, i3, i4);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final ByteBuffer zzf() {
        return ByteBuffer.wrap(this.zzb, this.zzc, this.zzd).asReadOnlyBuffer();
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final void zzg(zzifo zzifoVar) throws IOException {
        zzifoVar.zza(this.zzb, this.zzc, this.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final String zzh(Charset charset) {
        return new String(this.zzb, this.zzc, this.zzd, charset);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final boolean zzi() {
        byte[] bArr = this.zzb;
        int i2 = this.zzc;
        return zzijw.zzb(bArr, i2, this.zzd + i2);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final boolean zzj(zzifx zzifxVar) {
        return ((zzifxVar instanceof zzifv) || (zzifxVar instanceof zzifr)) ? zzk(zzifxVar, 0, this.zzd) : zzifxVar.zzj(this);
    }

    @Override // com.google.android.gms.internal.ads.zzifu
    public final boolean zzk(zzifx zzifxVar, int i2, int i3) {
        if (i3 > zzifxVar.zzb()) {
            int i4 = this.zzd;
            x7c.g(String.valueOf(i3).length() + 18 + String.valueOf(i4).length(), i3, i4);
            return false;
        }
        int i5 = i2 + i3;
        if (i5 > zzifxVar.zzb()) {
            int iZzb = zzifxVar.zzb();
            int length = String.valueOf(i2).length();
            StringBuilder sb = new StringBuilder(length + 24 + String.valueOf(i3).length() + 2 + String.valueOf(iZzb).length());
            v10.p(i2, i3, "Ran off end of other: ", ", ", sb);
            zg0.p(jl5.j(sb, ", ", iZzb));
            return false;
        }
        if (zzifxVar instanceof zzifv) {
            return zzifx.zzE(this.zzb, this.zzc, ((zzifv) zzifxVar).zzn(), i2, i3);
        }
        if (zzifxVar instanceof zzifr) {
            zzifr zzifrVar = (zzifr) zzifxVar;
            return zzifx.zzE(this.zzb, this.zzc, zzifrVar.zzb, zzifrVar.zzc + i2, i3);
        }
        zzifx zzifxVarZzd = zzifxVar.zzd(i2, i5);
        int i6 = this.zzc;
        return zzifxVarZzd.equals(zzd(i6, i3 + i6));
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final int zzl(int i2, int i3, int i4) {
        return zzihp.zzc(i2, this.zzb, this.zzc + i3, i4);
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    public final zzigb zzm() {
        return zzigb.zzJ(this.zzb, this.zzc, this.zzd, true);
    }

    public final /* synthetic */ byte[] zzn() {
        return this.zzb;
    }

    public final /* synthetic */ int zzo() {
        return this.zzc;
    }
}
