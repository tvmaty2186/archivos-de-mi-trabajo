package com.google.android.gms.internal.ads;

import android.content.Context;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgld extends zzglw {
    private final Context zza;

    public zzgld(zzayj zzayjVar, zzgko zzgkoVar, Context context, zzgsw zzgswVar) {
        super("cvLOBQjS+NNcDN0BMHTMw2kgSh7D0xH8xQUNcjoEhafXaafm0kxkj1eABekgW7gS", "//iHdvX+jWtTSFmMTH29fLyV4n+m0b019C+AOebz3cw=", zzayjVar, zzgkoVar, zzgswVar.zza(115));
        this.zza = context;
    }

    @Override // com.google.android.gms.internal.ads.zzglw
    public final void zza(Method method, zzayj zzayjVar) throws IllegalAccessException, InvocationTargetException {
        Object[] objArr = (Object[]) method.invoke("", this.zza);
        objArr.getClass();
        synchronized (zzayjVar) {
            try {
                zzayjVar.zzR(((Integer) objArr[0]).intValue());
                zzayjVar.zzd(((Integer) objArr[1]).intValue());
                zzayjVar.zze(((Integer) objArr[2]).intValue());
                zzayjVar.zzah(((Integer) objArr[3]).intValue());
                Boolean bool = (Boolean) objArr[4];
                if (bool == null) {
                    zzayjVar.zzG(zzazv.ENUM_FAILURE);
                } else {
                    zzayjVar.zzG(bool.booleanValue() ? zzazv.ENUM_TRUE : zzazv.ENUM_FALSE);
                }
                Boolean bool2 = (Boolean) objArr[5];
                if (bool2 == null) {
                    zzayjVar.zzF(zzazv.ENUM_FAILURE);
                } else {
                    zzayjVar.zzF(bool2.booleanValue() ? zzazv.ENUM_TRUE : zzazv.ENUM_FALSE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
