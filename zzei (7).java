package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.webkit.WebSettings;
import defpackage.zu5;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzei {
    private static zzpl zza = zzpl.zzf();

    private zzei() {
    }

    public static zu5 zza(final Context context, ExecutorService executorService) {
        if (zza.zza()) {
            return (zu5) zza.zzb();
        }
        synchronized (zzei.class) {
            try {
                if (!zza.zza()) {
                    zza = zzpl.zzg(zzuh.zzb(executorService).submit(new Callable() { // from class: com.google.ads.interactivemedia.v3.internal.zzeh
                        @Override // java.util.concurrent.Callable
                        public final /* synthetic */ Object call() {
                            return WebSettings.getDefaultUserAgent(context);
                        }
                    }));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return (zu5) zza.zzb();
    }
}
