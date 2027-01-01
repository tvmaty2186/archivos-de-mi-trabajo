package com.google.android.gms.internal.pal;

import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzqe extends zzqt {
    private final zzqj zza;
    private final zzyw zzb;
    private final Integer zzc;

    private zzqe(zzqj zzqjVar, zzyw zzywVar, Integer num) {
        this.zza = zzqjVar;
        this.zzb = zzywVar;
        this.zzc = num;
    }

    public static zzqe zzb(zzqj zzqjVar, zzyw zzywVar, Integer num) throws GeneralSecurityException {
        if (zzywVar.zza() != 32) {
            j2b.m("Invalid key size");
            return null;
        }
        if (zzqjVar.zzc() && num == null) {
            j2b.m("Cannot create key without ID requirement with format with ID requirement");
            return null;
        }
        if (zzqjVar.zzc() || num == null) {
            return new zzqe(zzqjVar, zzywVar, num);
        }
        j2b.m("Cannot create key with ID requirement with format without ID requirement");
        return null;
    }

    @Override // com.google.android.gms.internal.pal.zzqt, com.google.android.gms.internal.pal.zzka
    public final /* synthetic */ zzks zza() {
        return this.zza;
    }
}
