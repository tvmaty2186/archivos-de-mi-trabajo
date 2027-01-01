package com.google.android.gms.internal.pal;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzxw {
    private final ECPublicKey zza;

    public zzxw(ECPublicKey eCPublicKey) {
        this.zza = eCPublicKey;
    }

    public final zzxv zza(String str, byte[] bArr, byte[] bArr2, int i2, int i3) throws GeneralSecurityException {
        KeyPair keyPairZzc = zzxx.zzc(this.zza.getParams());
        ECPublicKey eCPublicKey = (ECPublicKey) keyPairZzc.getPublic();
        byte[] bArrZzg = zzxx.zzg((ECPrivateKey) keyPairZzc.getPrivate(), this.zza);
        byte[] bArrZzl = zzxx.zzl(eCPublicKey.getParams().getCurve(), i3, eCPublicKey.getW());
        byte[] bArrZzc = zzxo.zzc(bArrZzl, bArrZzg);
        Mac mac = (Mac) zzxz.zzb.zza(str);
        if (i2 > mac.getMacLength() * 255) {
            j2b.m("size too large");
            return null;
        }
        if (bArr == null || bArr.length == 0) {
            mac.init(new SecretKeySpec(new byte[mac.getMacLength()], str));
        } else {
            mac.init(new SecretKeySpec(bArr, str));
        }
        byte[] bArr3 = new byte[i2];
        mac.init(new SecretKeySpec(mac.doFinal(bArrZzc), str));
        byte[] bArrDoFinal = new byte[0];
        int i4 = 1;
        int i5 = 0;
        while (true) {
            mac.update(bArrDoFinal);
            mac.update(bArr2);
            mac.update((byte) i4);
            bArrDoFinal = mac.doFinal();
            int length = bArrDoFinal.length;
            int i6 = i5 + length;
            if (i6 >= i2) {
                System.arraycopy(bArrDoFinal, 0, bArr3, i5, i2 - i5);
                return new zzxv(bArrZzl, bArr3);
            }
            System.arraycopy(bArrDoFinal, 0, bArr3, i5, length);
            i4++;
            i5 = i6;
        }
    }
}
