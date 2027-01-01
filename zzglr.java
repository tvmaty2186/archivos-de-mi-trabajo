package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import defpackage.zu5;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzglr extends zzglw {
    private final Context zza;
    private final Map zzb;

    public zzglr(zzayj zzayjVar, zzgko zzgkoVar, Map map, Context context, zzgsw zzgswVar) {
        super("vNyRaB4zU49iDzJI9btlnJqCQsi6E6aIS+iXWanlIyAREoli+vP8FFBlQwxQKV4e", "7M9jM0waRvG3HUTqX6pvU9vQVA2SV4G9z9f3c0DPHGQ=", zzayjVar, zzgkoVar, zzgswVar.zza(120));
        this.zza = context;
        this.zzb = map;
    }

    @Override // com.google.android.gms.internal.ads.zzglw
    public final void zza(Method method, zzayj zzayjVar) throws IllegalAccessException, InvocationTargetException {
        zzazk zzazkVar;
        Long lValueOf = -1L;
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                Long l = (Long) method.invoke("", this.zza);
                if (l == null) {
                    throw null;
                }
                lValueOf = l;
            } else {
                zu5 zu5Var = (zu5) this.zzb.get("gs");
                if (zu5Var != null && zu5Var.isDone() && (zzazkVar = (zzazk) zu5Var.get()) != null) {
                    lValueOf = Long.valueOf(zzazkVar.zzh());
                }
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        } catch (ExecutionException unused2) {
        }
        synchronized (zzayjVar) {
            zzayjVar.zzU(lValueOf.longValue());
        }
    }
}
