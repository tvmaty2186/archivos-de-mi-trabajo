package com.google.android.gms.internal.pal;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzqp extends zzpq {
    public zzqp(Class cls) {
        super(cls);
    }

    @Override // com.google.android.gms.internal.pal.zzpq
    public final /* bridge */ /* synthetic */ Object zza(zzaef zzaefVar) throws GeneralSecurityException {
        zzup zzupVar = (zzup) zzaefVar;
        int iZzg = zzupVar.zzg().zzg();
        SecretKeySpec secretKeySpec = new SecretKeySpec(zzupVar.zzh().zzt(), "HMAC");
        int iZza = zzupVar.zzg().zza();
        int i2 = iZzg - 2;
        if (i2 == 1) {
            return new zzyo(new zzyn("HMACSHA1", secretKeySpec), iZza);
        }
        if (i2 == 2) {
            return new zzyo(new zzyn("HMACSHA384", secretKeySpec), iZza);
        }
        if (i2 == 3) {
            return new zzyo(new zzyn("HMACSHA256", secretKeySpec), iZza);
        }
        if (i2 == 4) {
            return new zzyo(new zzyn("HMACSHA512", secretKeySpec), iZza);
        }
        if (i2 == 5) {
            return new zzyo(new zzyn("HMACSHA224", secretKeySpec), iZza);
        }
        j2b.m("unknown hash");
        return null;
    }
}
