package com.google.android.gms.internal.ads;

import defpackage.gha;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzhlp extends ThreadLocal {
    public static final Cipher zza() {
        try {
            return (Cipher) zzicx.zza.zzb("AES/GCM/NoPadding");
        } catch (GeneralSecurityException e) {
            gha.q(e);
            return null;
        }
    }

    @Override // java.lang.ThreadLocal
    public final /* bridge */ /* synthetic */ Object initialValue() {
        return zza();
    }
}
