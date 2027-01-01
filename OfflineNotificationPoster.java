package com.google.android.gms.ads.internal.offline.buffering;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.ads.zzbwc;
import com.google.android.gms.internal.ads.zzbzy;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.cv5;
import defpackage.fv5;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@KeepForSdk
public class OfflineNotificationPoster extends Worker {
    private final zzbzy zza;

    public OfflineNotificationPoster(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.zza = zzay.zzb().zzj(context, new zzbwc());
    }

    @Override // androidx.work.Worker
    @NonNull
    public final fv5 doWork() {
        try {
            this.zza.zzj(new vb7(getApplicationContext()), new zza(getInputData().b("uri"), getInputData().b("gws_query_id"), getInputData().b(CampaignEx.JSON_KEY_IMAGE_URL)));
            return fv5.a();
        } catch (RemoteException unused) {
            return new cv5();
        }
    }
}
