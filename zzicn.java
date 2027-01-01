package com.google.android.gms.internal.ads;

import defpackage.gha;
import defpackage.j2b;
import defpackage.zg0;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzicn implements zzhhb {
    private final byte[] zza;
    private final byte[] zzb;
    private final byte[] zzc;

    public /* synthetic */ zzicn(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        if (!zzhnn.zza(1)) {
            gha.q(new GeneralSecurityException("Can not use Ed25519 in FIPS-mode."));
            throw null;
        }
        if (bArr.length != 32) {
            zg0.p("Given public key's length is not 32.");
            throw null;
        }
        this.zza = (byte[]) bArr.clone();
        this.zzb = bArr2;
        this.zzc = bArr3;
        zzhny.zzd();
    }

    private final void zzb(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length != 64) {
            j2b.m("The length of the signature is not 64.");
        } else {
            if (zzhny.zzc(bArr2, bArr, this.zza)) {
                return;
            }
            j2b.m("Signature check failed.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhhb
    public final void zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zzb;
        int length = bArr3.length;
        if (length == 0 && this.zzc.length == 0) {
            zzb(bArr, bArr2);
            return;
        }
        if (!zzhqq.zzc(bArr3, bArr)) {
            j2b.m("Invalid signature (output prefix mismatch)");
            return;
        }
        byte[] bArr4 = this.zzc;
        if (bArr4.length != 0) {
            bArr2 = zzicj.zza(bArr2, bArr4);
        }
        zzb(Arrays.copyOfRange(bArr, length, bArr.length), bArr2);
    }
}
