package com.google.android.gms.internal.ads;

import com.facebook.g0;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgfk {
    public static zu5 zza(Task task, CancellationTokenSource cancellationTokenSource) {
        final zzgfi zzgfiVar = new zzgfi(task, null);
        task.addOnCompleteListener(zzhey.zza(), new OnCompleteListener() { // from class: com.google.android.gms.internal.ads.zzgfj
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final /* synthetic */ void onComplete(Task task2) {
                zzgfi zzgfiVar2 = zzgfiVar;
                if (task2.isCanceled()) {
                    zzgfiVar2.cancel(false);
                    return;
                }
                if (task2.isSuccessful()) {
                    zzgfiVar2.zza(task2.getResult());
                    return;
                }
                Exception exception = task2.getException();
                if (exception != null) {
                    zzgfiVar2.zzb(exception);
                } else {
                    g0.e();
                }
            }
        });
        return zzgfiVar;
    }
}
