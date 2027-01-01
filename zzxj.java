package com.google.android.gms.internal.pal;

import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzxj implements zzjt {
    private final zzmq zza;

    public zzxj(byte[] bArr) throws GeneralSecurityException {
        if (zzna.zza(2)) {
            this.zza = new zzmq(bArr, true);
        } else {
            j2b.m("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.pal.zzjt
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        return this.zza.zza(zzyq.zza(12), bArr, bArr2);
    }
}
