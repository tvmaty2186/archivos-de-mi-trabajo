package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import defpackage.zu5;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzehp extends zzehn {
    private final Context zzg;
    private final Executor zzh;

    public zzehp(Context context, Executor executor) {
        this.zzg = context;
        this.zzh = executor;
        this.zzf = new zzcbj(context, com.google.android.gms.ads.internal.zzt.zzs().zza(), this, this);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        synchronized (this.zzb) {
            try {
                if (!this.zzd) {
                    this.zzd = true;
                    try {
                        this.zzf.zzu().zzf(this.zze, ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoZ)).booleanValue() ? new zzehm(this.zza, this.zze) : new zzehl(this));
                    } catch (RemoteException | IllegalArgumentException unused) {
                        this.zza.zzd(new zzeic(1));
                    } catch (Throwable th) {
                        com.google.android.gms.ads.internal.zzt.zzh().zzh(th, "RemoteSignalsClientTask.onConnected");
                        this.zza.zzd(new zzeic(1));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final zu5 zza(zzcch zzcchVar) {
        synchronized (this.zzb) {
            try {
                if (this.zzc) {
                    return this.zza;
                }
                this.zzc = true;
                this.zze = zzcchVar;
                this.zzf.checkAvailabilityAndConnect();
                zzcha zzchaVar = this.zza;
                zzchaVar.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeho
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.zza.zzb();
                    }
                }, zzcgv.zzh);
                zzehn.zzc(this.zzg, zzchaVar, this.zzh);
                return zzchaVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
