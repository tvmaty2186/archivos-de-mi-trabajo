package com.google.android.gms.internal.fido;

import defpackage.a23;
import defpackage.dv9;
import defpackage.jl5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgr extends zzgu {
    private final int zzc;
    private final int zzd;

    public zzgr(byte[] bArr, int i2, int i3) {
        super(bArr);
        zzgx.zzj(i2, i2 + i3, bArr.length);
        this.zzc = i2;
        this.zzd = i3;
    }

    @Override // com.google.android.gms.internal.fido.zzgu, com.google.android.gms.internal.fido.zzgx
    public final byte zza(int i2) {
        int i3 = this.zzd;
        if (((i3 - (i2 + 1)) | i2) >= 0) {
            return this.zza[this.zzc + i2];
        }
        if (i2 < 0) {
            a23.h(dv9.h("Index < 0: ", i2));
            return (byte) 0;
        }
        a23.h(jl5.e(i2, i3, "Index > length: ", ", "));
        return (byte) 0;
    }

    @Override // com.google.android.gms.internal.fido.zzgu, com.google.android.gms.internal.fido.zzgx
    public final byte zzb(int i2) {
        return this.zza[this.zzc + i2];
    }

    @Override // com.google.android.gms.internal.fido.zzgu
    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.fido.zzgu, com.google.android.gms.internal.fido.zzgx
    public final int zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.fido.zzgu, com.google.android.gms.internal.fido.zzgx
    public final void zze(byte[] bArr, int i2, int i3, int i4) {
        System.arraycopy(this.zza, this.zzc, bArr, 0, i4);
    }
}
