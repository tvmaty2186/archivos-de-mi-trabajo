package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zznf {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzf = 1;
    private final Context zzb;
    private final Executor zzc;
    private final Task zzd;
    private final boolean zze;

    public zznf(@NonNull Context context, @NonNull Executor executor, @NonNull Task task, boolean z) {
        this.zzb = context;
        this.zzc = executor;
        this.zzd = task;
        this.zze = z;
    }

    public static zznf zza(@NonNull final Context context, @NonNull Executor executor, boolean z) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        if (z) {
            executor.execute(new Runnable() { // from class: com.google.ads.interactivemedia.v3.internal.zznb
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    taskCompletionSource.setResult(zzor.zzb(context, "GLAS", null));
                }
            });
        } else {
            executor.execute(new Runnable() { // from class: com.google.ads.interactivemedia.v3.internal.zznd
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    taskCompletionSource.setResult(zzor.zzc());
                }
            });
        }
        return new zznf(context, executor, taskCompletionSource.getTask(), z);
    }

    public static void zzg(int i2) {
        zzf = i2;
    }

    private final Task zzh(final int i2, long j, Exception exc, String str, Map map, String str2) {
        if (!this.zze) {
            return this.zzd.continueWith(this.zzc, zzne.zza);
        }
        Context context = this.zzb;
        final zzn zznVarZza = zzr.zza();
        zznVarZza.zza(context.getPackageName());
        zznVarZza.zzb(j);
        zznVarZza.zzg(zzf);
        if (exc != null) {
            zznVarZza.zzc(zzpu.zza(exc));
            zznVarZza.zzd(exc.getClass().getName());
        }
        if (str2 != null) {
            zznVarZza.zze(str2);
        }
        if (str != null) {
            zznVarZza.zzf(str);
        }
        return this.zzd.continueWith(this.zzc, new Continuation() { // from class: com.google.ads.interactivemedia.v3.internal.zznc
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task) {
                if (!task.isSuccessful()) {
                    return Boolean.FALSE;
                }
                int i3 = i2;
                zzoq zzoqVarZza = ((zzor) task.getResult()).zza(((zzr) zznVarZza.zzal()).zzaq());
                zzoqVarZza.zzc(i3);
                zzoqVarZza.zza();
                return Boolean.TRUE;
            }
        });
    }

    public final Task zzb(int i2, long j) {
        return zzh(i2, j, null, null, null, null);
    }

    public final Task zzc(int i2, long j, Exception exc) {
        return zzh(i2, j, exc, null, null, null);
    }

    public final Task zzd(int i2, long j, String str, Map map) {
        return zzh(i2, j, null, str, null, null);
    }

    public final Task zze(int i2, String str) {
        return zzh(i2, 0L, null, null, null, str);
    }

    public final Task zzf(int i2, long j, String str) {
        return zzh(i2, j, null, null, null, str);
    }
}
