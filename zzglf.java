package com.google.android.gms.internal.ads;

import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzglf extends zzglw {
    private final zzgfx zza;

    public zzglf(zzayj zzayjVar, zzgko zzgkoVar, zzgfx zzgfxVar, zzgsw zzgswVar) {
        super("ArAxZLR2ClYTRfrFtS5JWp8P4plPN4/dY7owCYt/AAsuWgW1cXT8x9EzMBASywXs", "3DBHKWVTYL/MWwYC53wcKZpqFt/vGpwyZfirM9Xf3v8=", zzayjVar, zzgkoVar, zzgswVar.zza(Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE));
        this.zza = zzgfxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzglw
    public final void zza(Method method, zzayj zzayjVar) throws IllegalAccessException, InvocationTargetException {
        Object[] objArr = (Object[]) method.invoke("", this.zza.zzd());
        objArr.getClass();
        synchronized (zzayjVar) {
            zzayjVar.zzb((String) objArr[0]);
            zzayjVar.zzaf((String) objArr[1]);
        }
    }
}
