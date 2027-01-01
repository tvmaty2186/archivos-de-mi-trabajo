package com.google.android.gms.internal.ads;

import android.util.DisplayMetrics;
import android.view.View;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgmb extends zzglw {
    private final DisplayMetrics zza;
    private final View zzb;

    public zzgmb(zzayj zzayjVar, zzgko zzgkoVar, DisplayMetrics displayMetrics, View view, zzgsw zzgswVar) {
        super("v/A8hKoqflb8uQc/N8/cZr4I3bjbR2AHVOWoGsz3PlSJp85s+ljQhf9E1tYq+mhV", "HSv9AQAKi+xC3Vva/4/bEBGdao0CIwcQtGQZuJDap9c=", zzayjVar, zzgkoVar, zzgswVar.zza(Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE));
        this.zza = displayMetrics;
        this.zzb = view;
    }

    @Override // com.google.android.gms.internal.ads.zzglw
    public final void zza(Method method, zzayj zzayjVar) throws IllegalAccessException, InvocationTargetException {
        View view = this.zzb;
        if (view == null) {
            return;
        }
        Object objInvoke = method.invoke("", this.zza, view);
        objInvoke.getClass();
        Long[] lArr = (Long[]) objInvoke;
        zzazi zzaziVarZza = zzazj.zza();
        zzaziVarZza.zzb(lArr[2].longValue());
        zzaziVarZza.zzc(lArr[1].longValue());
        zzaziVarZza.zzd(lArr[0].longValue());
        zzaziVarZza.zza(lArr[3].longValue());
        zzaziVarZza.zze(lArr[4].longValue());
        synchronized (zzayjVar) {
            zzayjVar.zzP((zzazj) zzaziVarZza.zzbu());
        }
    }
}
