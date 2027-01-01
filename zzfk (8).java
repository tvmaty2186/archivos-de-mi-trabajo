package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import com.google.ads.interactivemedia.v3.api.signals.SecureSignalsAdapter;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzfk {
    private final SecureSignalsAdapter zza;
    private final Context zzb;
    private final String zzc;
    private final TaskCompletionSource zzd = new TaskCompletionSource();

    public zzfk(SecureSignalsAdapter secureSignalsAdapter, String str, Context context) {
        this.zza = secureSignalsAdapter;
        this.zzc = str;
        this.zzb = context;
    }

    public final String zza() {
        return this.zzc;
    }

    public final String zzb() {
        return this.zza.getVersion().toString();
    }

    public final Task zzc() {
        this.zza.initialize(this.zzb, new zzfi(this));
        return this.zzd.getTask();
    }

    public final Task zzd() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.zza.collectSignals(this.zzb, new zzfj(this, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    public final /* synthetic */ SecureSignalsAdapter zze() {
        return this.zza;
    }

    public final /* synthetic */ TaskCompletionSource zzf() {
        return this.zzd;
    }
}
