package com.google.android.gms.internal.ads;

import defpackage.x7c;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzicv implements zzicw {
    private final zzidf zza;

    @Override // com.google.android.gms.internal.ads.zzicw
    public final Object zza(String str) throws GeneralSecurityException {
        Iterator it = zzicx.zza("GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt").iterator();
        Exception exc = null;
        while (it.hasNext()) {
            try {
                return this.zza.zza(str, (Provider) it.next());
            } catch (Exception e) {
                if (exc == null) {
                    exc = e;
                }
            }
        }
        x7c.t("No good Provider found.", exc);
        return null;
    }
}
