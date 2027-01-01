package com.google.android.gms.internal.play_billing;

import defpackage.a23;
import defpackage.dv9;
import defpackage.jl5;
import defpackage.zg0;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzep extends zzes {
    private final byte[] zzb;
    private final int zzc;
    private final int zzd;

    public zzep(byte[] bArr, int i2, int i3) {
        super(null);
        zzev.zzj(i2, i2 + i3, bArr.length);
        this.zzb = bArr;
        this.zzc = i2;
        this.zzd = i3;
    }

    @Override // com.google.android.gms.internal.play_billing.zzev
    public final byte zza(int i2) {
        int i3 = this.zzd;
        if (((i3 - (i2 + 1)) | i2) >= 0) {
            return this.zzb[this.zzc + i2];
        }
        if (i2 < 0) {
            a23.h(dv9.h("Index < 0: ", i2));
            return (byte) 0;
        }
        a23.h(jl5.e(i2, i3, "Index > length: ", ", "));
        return (byte) 0;
    }

    @Override // com.google.android.gms.internal.play_billing.zzev
    public final byte zzb(int i2) {
        return this.zzb[this.zzc + i2];
    }

    @Override // com.google.android.gms.internal.play_billing.zzev
    public final int zzd(int i2, int i3, int i4) {
        return zzga.zzb(i2, this.zzb, this.zzc, i4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzev
    public final int zze() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.play_billing.zzev
    public final zzev zzf(int i2, int i3) {
        int iZzj = zzev.zzj(i2, i3, this.zzd);
        return iZzj == 0 ? zzev.zza : new zzep(this.zzb, this.zzc + i2, iZzj);
    }

    @Override // com.google.android.gms.internal.play_billing.zzev
    public final void zzg(zzem zzemVar) throws IOException {
        ((zzez) zzemVar).zzc(this.zzb, this.zzc, this.zzd);
    }

    @Override // com.google.android.gms.internal.play_billing.zzev
    public final boolean zzh(zzev zzevVar) {
        boolean z = zzevVar instanceof zzet;
        if (!z && !(zzevVar instanceof zzep)) {
            return zzevVar.zzh(this);
        }
        int i2 = this.zzd;
        if (i2 > zzevVar.zze()) {
            throw new IllegalArgumentException("Length too large: " + i2 + i2);
        }
        if (i2 > zzevVar.zze()) {
            zg0.p(jl5.e(i2, zzevVar.zze(), "Ran off end of other: 0, ", ", "));
            return false;
        }
        if (z) {
            return zzev.zzl(this.zzb, this.zzc, ((zzet) zzevVar).zzb, 0, i2);
        }
        if (zzevVar instanceof zzep) {
            zzep zzepVar = (zzep) zzevVar;
            return zzev.zzl(this.zzb, this.zzc, zzepVar.zzb, zzepVar.zzc, i2);
        }
        zzev zzevVarZzf = zzevVar.zzf(0, i2);
        int i3 = this.zzc;
        return zzevVarZzf.equals(zzf(i3, i2 + i3));
    }
}
