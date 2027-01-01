package com.google.ads.interactivemedia.v3.internal;

import com.facebook.g0;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzoz {
    public static zu5 zza(Task task, CancellationTokenSource cancellationTokenSource) {
        final zzox zzoxVar = new zzox(task, null);
        task.addOnCompleteListener(zzuh.zza(), new OnCompleteListener() { // from class: com.google.ads.interactivemedia.v3.internal.zzoy
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final /* synthetic */ void onComplete(Task task2) {
                zzox zzoxVar2 = zzoxVar;
                if (task2.isCanceled()) {
                    zzoxVar2.cancel(false);
                    return;
                }
                if (task2.isSuccessful()) {
                    zzoxVar2.zza(task2.getResult());
                    return;
                }
                Exception exception = task2.getException();
                if (exception != null) {
                    zzoxVar2.zzb(exception);
                } else {
                    g0.e();
                }
            }
        });
        return zzoxVar;
    }
}
