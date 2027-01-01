package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeir {
    private final zzcoo zza;
    private final Context zzb;
    private final Executor zzc;

    public zzeir(zzcoo zzcooVar, Context context, Executor executor) {
        this.zza = zzcooVar;
        this.zzb = context;
        this.zzc = executor;
    }

    public final void zza() {
        this.zzc.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeiq
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzb();
            }
        });
    }

    public final /* synthetic */ void zzb() {
        zzeit zzeitVarZzh = this.zza.zzh();
        zzeitVarZzh.zzb(this.zzb);
        zzeitVarZzh.zza().zza().zza();
    }
}
