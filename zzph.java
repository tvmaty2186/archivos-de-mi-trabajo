package com.google.android.gms.internal.consent_sdk;

import defpackage.a23;
import defpackage.dv9;
import defpackage.ij6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzph extends zzpk {
    public zzph(byte[] bArr, int i2, int i3) {
        super(bArr);
        zzpm.zzi(0, 47, bArr.length);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpk, com.google.android.gms.internal.consent_sdk.zzpm
    public final byte zza(int i2) {
        if (((47 - (i2 + 1)) | i2) >= 0) {
            return ((zzpk) this).zza[i2];
        }
        if (i2 < 0) {
            a23.h(dv9.h("Index < 0: ", i2));
            return (byte) 0;
        }
        a23.h(ij6.k(i2, "Index > length: ", ", 47"));
        return (byte) 0;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpk, com.google.android.gms.internal.consent_sdk.zzpm
    public final byte zzb(int i2) {
        return ((zzpk) this).zza[i2];
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpk
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpk, com.google.android.gms.internal.consent_sdk.zzpm
    public final int zzd() {
        return 47;
    }
}
