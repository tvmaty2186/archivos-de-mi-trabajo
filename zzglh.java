package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.InputEvent;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzglh extends zzglw {
    private final Map zza;
    private final Context zzb;

    public zzglh(zzayj zzayjVar, zzgko zzgkoVar, Map map, Context context, zzgsw zzgswVar) {
        super("dPrB1FLd/Bbo5RxKgSdvfibnIOv6FMtX1AY/D2kPsF68xRbDLjx5GOOKLLT66SVV", "W8iCLPrCMGpmWfg7tHbzyws4cx7ybwue/Yte0DtmBT8=", zzayjVar, zzgkoVar, zzgswVar.zza(126));
        this.zza = map;
        this.zzb = context;
    }

    @Override // com.google.android.gms.internal.ads.zzglw
    public final void zza(Method method, zzayj zzayjVar) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke = method.invoke("", (InputEvent) this.zza.get("evt"), this.zzb);
        objInvoke.getClass();
        Object[] objArr = (Object[]) objInvoke;
        zzays zzaysVarZza = zzayt.zza();
        zzaysVarZza.zza(((Long) objArr[0]).longValue());
        zzazv zzazvVarZzb = zzazv.zzb(((Long) objArr[1]).intValue());
        zzazvVarZzb.getClass();
        zzaysVarZza.zzb(zzazvVarZzb);
        zzazv zzazvVarZzb2 = zzazv.zzb(((Long) objArr[2]).intValue());
        zzazvVarZzb2.getClass();
        zzaysVarZza.zzc(zzazvVarZzb2);
        synchronized (zzayjVar) {
            zzayjVar.zzag((zzayt) zzaysVarZza.zzbu());
        }
    }
}
