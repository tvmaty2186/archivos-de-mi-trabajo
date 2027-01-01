package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgkv extends zzglw {
    private final Activity zza;
    private final View zzb;

    public zzgkv(zzayj zzayjVar, zzgko zzgkoVar, View view, Activity activity, zzgsw zzgswVar) {
        super("+SmdN/T+SJ12/2R6bMUr7VI7s72fTI6GlxddYMnYcTah9HUb6c8xGwTAeRr3Svpr", "4ulfbTBLXezZNDG60Q+yn+SWSNT5N/XNQ2Lpr21+nZ8=", zzayjVar, zzgkoVar, zzgswVar.zza(111));
        this.zzb = view;
        this.zza = activity;
    }

    @Override // com.google.android.gms.internal.ads.zzglw
    public final void zza(Method method, zzayj zzayjVar) throws IllegalAccessException, InvocationTargetException {
        Object[] objArr = (Object[]) method.invoke("", this.zzb, this.zza);
        objArr.getClass();
        synchronized (zzayjVar) {
            zzayjVar.zzV(((Long) objArr[0]).longValue());
            zzayjVar.zzW(((Long) objArr[1]).longValue());
            zzayjVar.zzX((String) objArr[2]);
        }
    }
}
