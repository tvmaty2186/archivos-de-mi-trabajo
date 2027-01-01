package com.google.ads.interactivemedia.v3.internal;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzxo extends zzxs {
    final /* synthetic */ Method zza;
    final /* synthetic */ Object zzb;

    public zzxo(Method method, Object obj) {
        this.zza = method;
        this.zzb = obj;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzxs
    public final Object zza(Class cls) throws Exception {
        zzxs.zzb(cls);
        return this.zza.invoke(this.zzb, cls);
    }
}
