package com.google.android.gms.internal.ads;

import defpackage.x7c;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhnj implements zzhfw {
    private static final ThreadLocal zza = new zzhnh();

    public static zzhfw zzb(zzhiv zzhivVar) throws GeneralSecurityException {
        return zzhlx.zzc(zzhivVar, zzhni.zza);
    }

    public static /* synthetic */ Cipher zzc() throws GeneralSecurityException {
        try {
            Cipher cipher = (Cipher) zza.get();
            if (cipher != null) {
                return cipher;
            }
            throw new GeneralSecurityException("AES GCM SIV cipher is invalid.");
        } catch (IllegalStateException e) {
            x7c.t("AES GCM SIV cipher is not available or is invalid.", e);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhfw
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        throw null;
    }
}
