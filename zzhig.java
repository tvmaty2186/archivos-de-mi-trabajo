package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final /* synthetic */ class zzhig implements zzhoj {
    static final /* synthetic */ zzhig zza = new zzhig();

    private /* synthetic */ zzhig() {
    }

    @Override // com.google.android.gms.internal.ads.zzhoj
    public final /* synthetic */ zzhgc zza(zzhgt zzhgtVar, Integer num) throws GeneralSecurityException {
        zzhik zzhikVar = (zzhik) zzhgtVar;
        int i2 = zzhih.zza;
        if (zzhikVar.zzc() == 24) {
            j2b.m("192 bit AES EAX Parameters are not valid");
            return null;
        }
        zzhid zzhidVar = new zzhid(null);
        zzhidVar.zza(zzhikVar);
        zzhidVar.zzc(num);
        zzhidVar.zzb(zzidz.zzb(zzhikVar.zzc()));
        return zzhidVar.zzd();
    }
}
