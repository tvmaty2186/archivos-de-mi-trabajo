package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final /* synthetic */ class zzhio implements zzhoj {
    static final /* synthetic */ zzhio zza = new zzhio();

    private /* synthetic */ zzhio() {
    }

    @Override // com.google.android.gms.internal.ads.zzhoj
    public final /* synthetic */ zzhgc zza(zzhgt zzhgtVar, Integer num) throws GeneralSecurityException {
        zzhit zzhitVar = (zzhit) zzhgtVar;
        int i2 = zzhiq.zza;
        if (zzhitVar.zzc() == 24) {
            j2b.m("192 bit AES GCM Parameters are not valid");
            return null;
        }
        zzhil zzhilVar = new zzhil(null);
        zzhilVar.zza(zzhitVar);
        zzhilVar.zzc(num);
        zzhilVar.zzb(zzidz.zzb(zzhitVar.zzc()));
        return zzhilVar.zzd();
    }
}
