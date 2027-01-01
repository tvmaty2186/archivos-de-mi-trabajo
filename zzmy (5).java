package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@ShowFirstParty
public final class zzmy extends GoogleApi implements zzmr {
    private static final Api.ClientKey zza;
    private static final Api.AbstractClientBuilder zzb;
    private static final Api zzc;

    static {
        Api.ClientKey clientKey = new Api.ClientKey();
        zza = clientKey;
        zzmt zzmtVar = new zzmt();
        zzb = zzmtVar;
        zzc = new Api("SignalSdk.API", zzmtVar, clientKey);
    }

    public zzmy(@NonNull Context context) {
        super(context, (Api<Api.ApiOptions.NoOptions>) zzc, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzmr
    public final Task zza(final Bundle bundle) {
        return doRead(TaskApiCall.builder().setAutoResolveMissingFeatures(false).setFeatures(zzow.zza).run(new RemoteCall() { // from class: com.google.ads.interactivemedia.v3.internal.zzmx
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzmm) ((zzmz) obj).getService()).zze(bundle, new zzmu(this.zza, (TaskCompletionSource) obj2));
            }
        }).build());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzmr
    public final Task zzb(final String str, final int i2, final String str2, boolean z) {
        return z ? Tasks.forException(new zzms(8)) : doRead(TaskApiCall.builder().setFeatures(zzow.zzb).setAutoResolveMissingFeatures(false).run(new RemoteCall() { // from class: com.google.ads.interactivemedia.v3.internal.zzmw
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzmm) ((zzmz) obj).getService()).zzf(new zzmn(str, i2, str2), new zzmv(this.zza, (TaskCompletionSource) obj2));
            }
        }).build());
    }
}
