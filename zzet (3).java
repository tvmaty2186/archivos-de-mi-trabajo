package com.google.android.gms.internal.play_billing;

import defpackage.jl5;
import defpackage.zg0;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzet extends zzes {
    private final byte[] zzb;

    public zzet(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.zzb = bArr;
    }

    @Override // com.google.android.gms.internal.play_billing.zzev
    public final byte zza(int i2) {
        return this.zzb[i2];
    }

    @Override // com.google.android.gms.internal.play_billing.zzev
    public final byte zzb(int i2) {
        return this.zzb[i2];
    }

    @Override // com.google.android.gms.internal.play_billing.zzev
    public final int zzd(int i2, int i3, int i4) {
        return zzga.zzb(i2, this.zzb, 0, i4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzev
    public final int zze() {
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.play_billing.zzev
    public final zzev zzf(int i2, int i3) {
        byte[] bArr = this.zzb;
        int iZzj = zzev.zzj(0, i3, bArr.length);
        return iZzj == 0 ? zzev.zza : new zzep(bArr, 0, iZzj);
    }

    @Override // com.google.android.gms.internal.play_billing.zzev
    public final void zzg(zzem zzemVar) throws IOException {
        byte[] bArr = this.zzb;
        ((zzez) zzemVar).zzc(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.play_billing.zzev
    public final boolean zzh(zzev zzevVar) {
        boolean z = zzevVar instanceof zzet;
        if (z) {
            return Arrays.equals(this.zzb, ((zzet) zzevVar).zzb);
        }
        boolean z2 = zzevVar instanceof zzep;
        if (!z2) {
            return zzevVar.zzh(this);
        }
        byte[] bArr = this.zzb;
        int iZze = zzevVar.zze();
        int length = bArr.length;
        if (length > iZze) {
            throw new IllegalArgumentException("Length too large: " + length + length);
        }
        if (length > zzevVar.zze()) {
            zg0.p(jl5.e(length, zzevVar.zze(), "Ran off end of other: 0, ", ", "));
            return false;
        }
        if (z) {
            return zzev.zzl(bArr, 0, ((zzet) zzevVar).zzb, 0, length);
        }
        if (!z2) {
            return zzevVar.zzf(0, length).equals(zzf(0, length));
        }
        zzep zzepVar = (zzep) zzevVar;
        return zzev.zzl(bArr, 0, zzepVar.zzb, zzepVar.zzc, length);
    }
}
