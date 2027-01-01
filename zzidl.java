package com.google.android.gms.internal.ads;

import defpackage.gha;
import java.security.GeneralSecurityException;
import java.util.Objects;
import javax.crypto.Mac;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzidl extends ThreadLocal {
    final /* synthetic */ zzidm zza;

    public zzidl(zzidm zzidmVar) {
        Objects.requireNonNull(zzidmVar);
        this.zza = zzidmVar;
    }

    @Override // java.lang.ThreadLocal
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Mac initialValue() {
        try {
            zzicx zzicxVar = zzicx.zzb;
            zzidm zzidmVar = this.zza;
            Mac mac = (Mac) zzicxVar.zzb(zzidmVar.zzb());
            mac.init(zzidmVar.zzc());
            return mac;
        } catch (GeneralSecurityException e) {
            gha.q(e);
            return null;
        }
    }
}
