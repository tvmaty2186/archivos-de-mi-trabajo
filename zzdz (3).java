package com.google.android.gms.internal.auth;

import defpackage.a23;
import defpackage.dv9;
import defpackage.jl5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzdz extends zzec {
    private final int zzc;

    public zzdz(byte[] bArr, int i2, int i3) {
        super(bArr);
        zzef.zzi(0, i3, bArr.length);
        this.zzc = i3;
    }

    @Override // com.google.android.gms.internal.auth.zzec, com.google.android.gms.internal.auth.zzef
    public final byte zza(int i2) {
        int i3 = this.zzc;
        if (((i3 - (i2 + 1)) | i2) >= 0) {
            return this.zza[i2];
        }
        if (i2 < 0) {
            a23.h(dv9.h("Index < 0: ", i2));
            return (byte) 0;
        }
        a23.h(jl5.e(i2, i3, "Index > length: ", ", "));
        return (byte) 0;
    }

    @Override // com.google.android.gms.internal.auth.zzec, com.google.android.gms.internal.auth.zzef
    public final byte zzb(int i2) {
        return this.zza[i2];
    }

    @Override // com.google.android.gms.internal.auth.zzec
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.auth.zzec, com.google.android.gms.internal.auth.zzef
    public final int zzd() {
        return this.zzc;
    }
}
