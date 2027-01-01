package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcyi implements zzbfr {

    @Nullable
    private final zzcly zza;
    private final Executor zzb;
    private final AtomicReference zzc = new AtomicReference();

    public zzcyi(@Nullable zzcly zzclyVar, Executor executor) {
        this.zza = zzclyVar;
        this.zzb = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzbfr
    public final synchronized void zzdk(zzbfq zzbfqVar) {
        final zzcly zzclyVar = this.zza;
        if (zzclyVar != null) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzox)).booleanValue()) {
                boolean z = zzbfqVar.zzj;
                AtomicReference atomicReference = this.zzc;
                if (z) {
                    Boolean bool = Boolean.TRUE;
                    if (!bool.equals(atomicReference.getAndSet(bool))) {
                        this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcyh
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                zzclyVar.onResume();
                            }
                        });
                    }
                } else {
                    Boolean bool2 = Boolean.FALSE;
                    if (!bool2.equals(atomicReference.getAndSet(bool2))) {
                        this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcyg
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                zzclyVar.onPause();
                            }
                        });
                    }
                }
            }
        }
    }
}
