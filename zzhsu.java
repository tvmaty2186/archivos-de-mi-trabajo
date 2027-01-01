package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhsu extends zzhsx {
    private final zzhsv zza;
    private final zzidz zzb;

    private zzhsu(zzhsv zzhsvVar, zzidz zzidzVar) {
        this.zza = zzhsvVar;
        this.zzb = zzidzVar;
    }

    public static zzhsu zzc(zzhsv zzhsvVar, zzidz zzidzVar) throws GeneralSecurityException {
        if (zzhsvVar.zzc() == zzidzVar.zzd()) {
            return new zzhsu(zzhsvVar, zzidzVar);
        }
        j2b.m("Key size mismatch");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzhsx, com.google.android.gms.internal.ads.zzhgc
    public final /* synthetic */ zzhgt zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzhgc
    public final Integer zzb() {
        return null;
    }

    public final zzidz zzd() {
        return this.zzb;
    }
}
