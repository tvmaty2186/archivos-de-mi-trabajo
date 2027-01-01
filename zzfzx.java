package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class zzfzx {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzf = 1;
    private final Context zzb;
    private final Executor zzc;
    private final Task zzd;
    private final boolean zze;

    public zzfzx(@NonNull Context context, @NonNull Executor executor, @NonNull Task task, boolean z) {
        this.zzb = context;
        this.zzc = executor;
        this.zzd = task;
        this.zze = z;
    }

    public static zzfzx zza(@NonNull final Context context, @NonNull Executor executor, boolean z) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        if (z) {
            executor.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfzt
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    taskCompletionSource.setResult(zzgbu.zzb(context, "GLAS", null));
                }
            });
        } else {
            executor.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfzv
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    taskCompletionSource.setResult(zzgbu.zzc());
                }
            });
        }
        return new zzfzx(context, executor, taskCompletionSource.getTask(), z);
    }

    public static void zzg(int i2) {
        zzf = i2;
    }

    private final Task zzh(final int i2, long j, Exception exc, String str, Map map, String str2) {
        if (!this.zze) {
            return this.zzd.continueWith(this.zzc, zzfzw.zza);
        }
        Context context = this.zzb;
        final zzaxp zzaxpVarZza = zzaxt.zza();
        zzaxpVarZza.zza(context.getPackageName());
        zzaxpVarZza.zzb(j);
        zzaxpVarZza.zzg(zzf);
        if (exc != null) {
            int i3 = zzgwv.zza;
            StringWriter stringWriter = new StringWriter();
            exc.printStackTrace(new PrintWriter(stringWriter));
            zzaxpVarZza.zzc(stringWriter.toString());
            zzaxpVarZza.zzd(exc.getClass().getName());
        }
        if (str2 != null) {
            zzaxpVarZza.zze(str2);
        }
        if (str != null) {
            zzaxpVarZza.zzf(str);
        }
        return this.zzd.continueWith(this.zzc, new Continuation() { // from class: com.google.android.gms.internal.ads.zzfzu
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task) {
                if (!task.isSuccessful()) {
                    return Boolean.FALSE;
                }
                int i4 = i2;
                zzgbt zzgbtVarZza = ((zzgbu) task.getResult()).zza(((zzaxt) zzaxpVarZza.zzbu()).zzaN());
                zzgbtVarZza.zzc(i4);
                zzgbtVarZza.zza();
                return Boolean.TRUE;
            }
        });
    }

    public Task zzb(int i2, long j) {
        return zzh(i2, j, null, null, null, null);
    }

    public Task zzc(int i2, long j, Exception exc) {
        return zzh(i2, j, exc, null, null, null);
    }

    public final Task zzd(int i2, long j, String str, Map map) {
        return zzh(i2, j, null, str, null, null);
    }

    public Task zze(int i2, String str) {
        return zzh(i2, 0L, null, null, null, str);
    }

    public final Task zzf(int i2, long j, String str) {
        return zzh(i2, j, null, null, null, str);
    }
}
