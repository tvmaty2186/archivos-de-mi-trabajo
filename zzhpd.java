package com.google.android.gms.internal.ads;

import defpackage.l2c;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhpd {
    public static final /* synthetic */ int zza = 0;
    private static final zzhoj zzc = zzhpc.zza;
    private static final zzhpd zzd = zzd();
    private final Map zzb = new HashMap();

    public static zzhpd zza() {
        return zzd;
    }

    private static zzhpd zzd() {
        zzhpd zzhpdVar = new zzhpd();
        try {
            zzhpdVar.zzb(zzc, zzhov.class);
            return zzhpdVar;
        } catch (GeneralSecurityException e) {
            l2c.q("unexpected error.", e);
            return null;
        }
    }

    private final synchronized zzhgc zze(zzhgt zzhgtVar, Integer num) throws GeneralSecurityException {
        zzhoj zzhojVar;
        zzhojVar = (zzhoj) this.zzb.get(zzhgtVar.getClass());
        if (zzhojVar == null) {
            String string = zzhgtVar.toString();
            StringBuilder sb = new StringBuilder(string.length() + 86);
            sb.append("Cannot create a new key for parameters ");
            sb.append(string);
            sb.append(": no key creator for this class was registered.");
            throw new GeneralSecurityException(sb.toString());
        }
        return zzhojVar.zza(zzhgtVar, num);
    }

    public final synchronized void zzb(zzhoj zzhojVar, Class cls) throws GeneralSecurityException {
        try {
            Map map = this.zzb;
            zzhoj zzhojVar2 = (zzhoj) map.get(cls);
            if (zzhojVar2 != null && !zzhojVar2.equals(zzhojVar)) {
                String string = cls.toString();
                StringBuilder sb = new StringBuilder(string.length() + 60);
                sb.append("Different key creator for parameters class ");
                sb.append(string);
                sb.append(" already inserted");
                throw new GeneralSecurityException(sb.toString());
            }
            map.put(cls, zzhojVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final zzhgc zzc(zzhgt zzhgtVar, Integer num) throws GeneralSecurityException {
        return zze(zzhgtVar, num);
    }
}
