package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.HandlerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zznn implements BaseGmsClient.BaseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener {
    protected final zznx zza;
    private final String zzb;
    private final String zzc;
    private final LinkedBlockingQueue zzd;
    private final HandlerThread zze;
    private final zznf zzf;
    private final long zzg;
    private final int zzh;

    public zznn(Context context, int i2, int i3, String str, String str2, String str3, zznf zznfVar) {
        this.zzb = str;
        this.zzh = i3;
        this.zzc = str2;
        this.zzf = zznfVar;
        HandlerThread handlerThread = new HandlerThread("GassDGClient");
        this.zze = handlerThread;
        handlerThread.start();
        this.zzg = System.currentTimeMillis();
        zznx zznxVar = new zznx(context, handlerThread.getLooper(), this, this, 19621000);
        this.zza = zznxVar;
        this.zzd = new LinkedBlockingQueue();
        zznxVar.checkAvailabilityAndConnect();
    }

    private final void zzd(int i2, long j, Exception exc) {
        this.zzf.zzc(i2, System.currentTimeMillis() - j, exc);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        zzoc zzocVarZzc = zzc();
        if (zzocVarZzc != null) {
            try {
                zzoj zzojVarZzf = zzocVarZzc.zzf(new zzoh(1, this.zzh, this.zzb, this.zzc));
                zzd(5011, this.zzg, null);
                this.zzd.put(zzojVarZzf);
            } catch (Throwable th) {
                try {
                    zzd(2010, this.zzg, new Exception(th));
                } finally {
                    zzb();
                    this.zze.quit();
                }
            }
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        try {
            zzd(4012, this.zzg, null);
            this.zzd.put(new zzoj(null, 1));
        } catch (InterruptedException unused) {
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int i2) {
        try {
            zzd(4011, this.zzg, null);
            this.zzd.put(new zzoj(null, 1));
        } catch (InterruptedException unused) {
        }
    }

    public final zzoj zza(int i2) {
        zzoj zzojVar;
        try {
            zzojVar = (zzoj) this.zzd.poll(50000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            zzd(2009, this.zzg, e);
            zzojVar = null;
        }
        zzd(3004, this.zzg, null);
        if (zzojVar != null) {
            if (zzojVar.zzc == 7) {
                zznf.zzg(3);
            } else {
                zznf.zzg(2);
            }
        }
        return zzojVar == null ? new zzoj(null, 1) : zzojVar;
    }

    public final void zzb() {
        zznx zznxVar = this.zza;
        if (zznxVar != null) {
            if (zznxVar.isConnected() || zznxVar.isConnecting()) {
                zznxVar.disconnect();
            }
        }
    }

    public final zzoc zzc() {
        try {
            return this.zza.zzp();
        } catch (DeadObjectException | IllegalStateException unused) {
            return null;
        }
    }
}
