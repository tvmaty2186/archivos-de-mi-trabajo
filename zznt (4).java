package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zznt {
    private final Context zza;
    private final Executor zzb;
    private final zznf zzc;
    private final zzns zzd;
    private Task zze;

    public zznt(Context context, Executor executor, zznf zznfVar, zznh zznhVar, zznp zznpVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zznfVar;
        this.zzd = zznpVar;
    }

    public static zznt zza(@NonNull Context context, @NonNull Executor executor, @NonNull zznf zznfVar, @NonNull zznh zznhVar) {
        final zznt zzntVar = new zznt(context, executor, zznfVar, zznhVar, new zznp());
        Callable callable = new Callable() { // from class: com.google.ads.interactivemedia.v3.internal.zznr
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzc();
            }
        };
        Executor executor2 = zzntVar.zzb;
        zzntVar.zze = Tasks.call(executor2, callable).addOnFailureListener(executor2, new OnFailureListener() { // from class: com.google.ads.interactivemedia.v3.internal.zznq
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final /* synthetic */ void onFailure(Exception exc) {
                this.zza.zzd(exc);
            }
        });
        return zzntVar;
    }

    public final zzba zzb() {
        zzns zznsVar = this.zzd;
        Task task = this.zze;
        return !task.isSuccessful() ? zznsVar.zza() : (zzba) task.getResult();
    }

    public final /* synthetic */ zzba zzc() throws PackageManager.NameNotFoundException {
        Context context = this.zza;
        return zznm.zza(context, context.getPackageName(), Integer.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode));
    }

    public final /* synthetic */ void zzd(Exception exc) {
        if (exc instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
        this.zzc.zzc(2025, -1L, exc);
    }
}
