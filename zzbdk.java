package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbdk implements Callable {
    private final zzbcr zza;
    private final zzayj zzb;

    public zzbdk(zzbcr zzbcrVar, zzayj zzayjVar) {
        this.zza = zzbcrVar;
        this.zzb = zzayjVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        zzbcr zzbcrVar = this.zza;
        if (zzbcrVar.zzm() != null) {
            zzbcrVar.zzm().get();
        }
        zzazk zzazkVarZzl = zzbcrVar.zzl();
        if (zzazkVarZzl == null) {
            return null;
        }
        try {
            zzayj zzayjVar = this.zzb;
            synchronized (zzayjVar) {
                try {
                    zzayjVar.zzaY(zzazkVarZzl.zzaN(), zzigm.zzb());
                } catch (Throwable th) {
                    throw th;
                }
            }
            return null;
        } catch (zzihu | NullPointerException unused) {
            return null;
        }
    }
}
