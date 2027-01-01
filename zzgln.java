package com.google.android.gms.internal.ads;

import android.net.NetworkCapabilities;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgln extends zzglw {
    private final Map zza;

    public zzgln(zzayj zzayjVar, zzgko zzgkoVar, Map map, zzgsw zzgswVar) {
        super("JHPgrF/GJ+xfdFc5M0Va3VgcDOPprwjcv3t5xEePlXbcDZRjC1x7kZViVabklJhB", "PXMSyPL2PaN0Txfytv/w/tYKy/8JjWBBsH5AksHt7WE=", zzayjVar, zzgkoVar, zzgswVar.zza(Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE));
        this.zza = map;
    }

    @Override // com.google.android.gms.internal.ads.zzglw
    public final void zza(Method method, zzayj zzayjVar) throws IllegalAccessException, InvocationTargetException {
        Object obj;
        Map map = this.zza;
        Object[] objArr = (Object[]) method.invoke("", (NetworkCapabilities) map.get("ntc"), (Long) map.get("vs"), (Long) map.get("vf"));
        objArr.getClass();
        synchronized (zzayjVar) {
            try {
                zzayjVar.zzf(((Long) objArr[0]).longValue());
                long jLongValue = ((Long) objArr[1]).longValue();
                if (jLongValue >= 0) {
                    zzayjVar.zzab(jLongValue);
                }
                long jLongValue2 = ((Long) objArr[2]).longValue();
                if (jLongValue2 >= 0) {
                    zzayjVar.zzac(jLongValue2);
                }
                if (objArr.length > 3 && (obj = objArr[3]) != null) {
                    zzazv zzazvVarZzb = zzazv.zzb(((Long) obj).intValue());
                    if (zzazvVarZzb == null) {
                        throw null;
                    }
                    zzayjVar.zzY(zzazvVarZzb);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
