package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgkx implements zzglv {
    private final Map zza;
    private final zzayj zzb;
    private final zzgsw zzc;
    private final zzgsu zzd;
    private final long zze;

    public zzgkx(zzayj zzayjVar, Map map, zzgfx zzgfxVar, zzgsw zzgswVar) {
        this.zza = map;
        this.zzb = zzayjVar;
        this.zzc = zzgswVar;
        this.zzd = zzgswVar.zza(112);
        this.zze = zzgfxVar.zzl();
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        zza();
        return null;
    }

    public final Void zza() throws Exception {
        zzgsu zzgsuVar;
        zzazk zzazkVar;
        try {
            try {
                try {
                    try {
                        this.zzd.zza();
                        zu5 zu5Var = (zu5) this.zza.get("gs");
                        if (zu5Var != null && (zzazkVar = (zzazk) zu5Var.get(this.zze, TimeUnit.MILLISECONDS)) != null) {
                            zzayj zzayjVar = this.zzb;
                            synchronized (zzayjVar) {
                                try {
                                    zzayjVar.zzak(zzazkVar.zzj());
                                    zzayjVar.zzQ(zzazkVar.zzg());
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        zzgsuVar = this.zzd;
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        zzgsuVar = this.zzd;
                    }
                } catch (ClassCastException e) {
                    zzgsu zzgsuVar2 = this.zzd;
                    zzgsuVar2.zzb(e);
                    zzgsuVar2.zzc();
                    return null;
                }
            } catch (ExecutionException e2) {
                e = e2;
                Throwable cause = e.getCause();
                zzgsu zzgsuVar3 = this.zzd;
                if (cause != null) {
                    e = cause;
                }
                zzgsuVar3.zzb(e);
                zzgsuVar3.zzc();
                return null;
            } catch (TimeoutException unused2) {
                this.zzc.zzb(127);
                zzgsuVar = this.zzd;
            }
            zzgsuVar.zzc();
            return null;
        } catch (Throwable th2) {
            this.zzd.zzc();
            throw th2;
        }
    }
}
