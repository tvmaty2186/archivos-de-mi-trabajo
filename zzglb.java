package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzglb extends zzglw {
    public zzglb(zzayj zzayjVar, zzgko zzgkoVar, zzgsw zzgswVar) {
        super("wZmsDxUwnWOYfEC6IybPugMC/+F8MJaGF4Dq7bWHWWfeEwGSZNHRv1ZpVdsal+NX", "S5hQu2fMXVVHeAr+s6ADiWuGqeaYSIiJFoJ3EF3pgvI=", zzayjVar, zzgkoVar, zzgswVar.zza(114));
    }

    @Override // com.google.android.gms.internal.ads.zzglw
    public final void zza(Method method, zzayj zzayjVar) throws IllegalAccessException, InvocationTargetException {
        synchronized (zzayjVar) {
            zzayjVar.zza("E");
            zzayjVar.zzB(0L);
            zzayjVar.zzaa("D");
        }
        Object[] objArr = (Object[]) method.invoke("", null);
        objArr.getClass();
        synchronized (zzayjVar) {
            zzayjVar.zza((String) objArr[0]);
            zzayjVar.zzB(((Long) objArr[1]).longValue());
            zzayjVar.zzaa((String) objArr[2]);
        }
    }
}
