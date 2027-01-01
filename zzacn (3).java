package com.google.ads.interactivemedia.v3.internal;

import defpackage.x7c;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzacn implements zzadv {
    private static final zzacn zza = new zzacn();

    private zzacn() {
    }

    public static zzacn zza() {
        return zza;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzadv
    public final boolean zzb(Class cls) {
        return zzacs.class.isAssignableFrom(cls);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzadv
    public final zzadu zzc(Class cls) {
        if (!zzacs.class.isAssignableFrom(cls)) {
            zg0.p("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (zzadu) zzacs.zzaC(cls.asSubclass(zzacs.class)).zzm(3, null, null);
        } catch (Exception e) {
            x7c.o("Unable to get message info for ".concat(cls.getName()), e);
            return null;
        }
    }
}
