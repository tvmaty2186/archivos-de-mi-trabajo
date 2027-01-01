package com.google.android.gms.internal.ads;

import android.content.Context;
import defpackage.zu5;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbbr {
    private final zu5 zza;

    public zzbbr(final Context context, Executor executor) {
        this.zza = zzheh.zzd(new Callable(this) { // from class: com.google.android.gms.internal.ads.zzbbq
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                Context context2 = context;
                try {
                    return zzgae.zza(context2, context2.getPackageName(), Integer.toString(context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionCode));
                } catch (Throwable unused) {
                    return null;
                }
            }
        }, executor);
    }

    public final zu5 zza() {
        return this.zza;
    }
}
