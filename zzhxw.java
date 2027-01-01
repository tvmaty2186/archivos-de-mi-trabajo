package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final /* synthetic */ class zzhxw implements zzhoj {
    static final /* synthetic */ zzhxw zza = new zzhxw();

    private /* synthetic */ zzhxw() {
    }

    @Override // com.google.android.gms.internal.ads.zzhoj
    public final /* synthetic */ zzhgc zza(zzhgt zzhgtVar, Integer num) throws GeneralSecurityException {
        zzhxu zzhxuVar = (zzhxu) zzhgtVar;
        if (zzhno.zza()) {
            j2b.m("Cannot create a new Ed25519 Key as FIPS mode is enabled.");
            return null;
        }
        zzicl zziclVarZzc = zzicl.zzc();
        return zzhxv.zzc(zzhyb.zzc(zzhxuVar.zzc(), zzidx.zza(zziclVarZzc.zza()), num), zzidz.zza(zziclVarZzc.zzb(), zzhga.zza()));
    }
}
