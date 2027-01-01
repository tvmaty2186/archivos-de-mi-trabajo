package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.View;
import defpackage.zu5;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgfs {
    private static final Object zza = new Object();
    private static zzgfs zzb;
    private final zzgfq zzc;

    private zzgfs(Context context, ExecutorService executorService, zzgfx zzgfxVar) {
        zzggf zzggfVar = new zzggf(null);
        zzggfVar.zzc(context);
        zzggfVar.zzb(executorService);
        zzggfVar.zzd(zzgfxVar);
        this.zzc = (zzgfq) ((zzgge) zzggfVar.zza()).zzK.zzb();
    }

    public static zzgfs zza(Context context, ExecutorService executorService, zzgfx zzgfxVar) {
        zzgfs zzgfsVar;
        synchronized (zza) {
            try {
                if (zzb == null) {
                    zzb = new zzgfs(context, executorService, zzgfxVar);
                }
                zzgfsVar = zzb;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzgfsVar;
    }

    public final zu5 zzb() {
        return this.zzc.zza();
    }

    public final String zzc(Context context) {
        return this.zzc.zzb(context);
    }

    public final String zzd(Context context, String str, View view, Activity activity) {
        return this.zzc.zzc(context, null, view, activity);
    }

    public final String zze(Context context, String str, View view, Activity activity) {
        return this.zzc.zzd(context, str, view, null);
    }

    public final void zzf(List list) {
        this.zzc.zze(list);
    }

    public final void zzg(InputEvent inputEvent) {
        this.zzc.zzf(inputEvent);
    }

    public final int zzh() {
        return this.zzc.zzj();
    }
}
