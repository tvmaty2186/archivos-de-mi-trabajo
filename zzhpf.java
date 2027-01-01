package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhpf {
    private static final zzhpf zzb = new zzhpf();
    private final ConcurrentMap zza = new ConcurrentHashMap();

    public static zzhpf zza() {
        return zzb;
    }

    public final void zzb(zzhpe zzhpeVar, Class cls) throws GeneralSecurityException {
        zzhpe zzhpeVar2 = (zzhpe) this.zza.putIfAbsent(cls, zzhpeVar);
        if (zzhpeVar2 == null || zzhpeVar2.equals(zzhpeVar)) {
            return;
        }
        j2b.m("Different key creator for parameters class already inserted");
    }
}
