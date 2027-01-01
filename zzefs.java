package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final /* synthetic */ class zzefs implements zzhdo {
    static final /* synthetic */ zzefs zza = new zzefs();

    private /* synthetic */ zzefs() {
    }

    @Override // com.google.android.gms.internal.ads.zzhdo
    public final /* synthetic */ zu5 zza(Object obj) {
        Throwable cause = (ExecutionException) obj;
        if (cause.getCause() != null) {
            cause = cause.getCause();
        }
        return zzheh.zzc(cause);
    }
}
