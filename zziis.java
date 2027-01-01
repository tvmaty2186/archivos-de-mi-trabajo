package com.google.android.gms.internal.ads;

import defpackage.x7c;
import defpackage.zg0;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zziis {
    private static final zziis zza = new zziis();
    private final ConcurrentMap zzb = new ConcurrentHashMap();

    private zziis() {
        zzigv.zza();
    }

    public static zziis zza() {
        return zza;
    }

    private <T extends zzihc> zziiz<T> zzc(Class<T> cls) {
        Class<T> cls2;
        zziiz<T> zziizVarZzm;
        int i2 = zzifk.zza;
        if (!zzihc.class.isAssignableFrom(cls)) {
            zg0.p("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            zziig zziigVar = (zziig) zzihc.zzbu(cls.asSubclass(zzihc.class)).zzbs();
            if (zziigVar.zza()) {
                zziizVarZzm = zziim.zzh(zzija.zzC(), zzigp.zza(), zziigVar.zzb());
                cls2 = cls;
            } else {
                cls2 = cls;
                zziizVarZzm = zziil.zzm(cls2, zziigVar, zziip.zza(), zzihz.zza(), zzija.zzC(), zziigVar.zzc() + (-1) != 1 ? zzigp.zza() : null, zziif.zza());
            }
            zziiz<T> zziizVar = (zziiz) this.zzb.putIfAbsent(cls2, zziizVarZzm);
            return zziizVar != null ? zziizVar : zziizVarZzm;
        } catch (Exception e) {
            x7c.o("Unable to get message info for ".concat(cls.getName()), e);
            return null;
        }
    }

    public final zziiz zzb(Class cls) {
        Object obj = this.zzb.get(cls);
        return obj == null ? zzc(cls) : (zziiz) obj;
    }
}
