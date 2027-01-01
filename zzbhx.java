package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbhx implements BaseGmsClient.BaseOnConnectionFailedListener {
    final /* synthetic */ zzbhy zza;

    public zzbhx(zzbhy zzbhyVar) {
        Objects.requireNonNull(zzbhyVar);
        this.zza = zzbhyVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        zzbhy zzbhyVar = this.zza;
        synchronized (zzbhyVar.zzh()) {
            try {
                zzbhyVar.zzk(null);
                if (zzbhyVar.zzi() != null) {
                    zzbhyVar.zzj(null);
                }
                zzbhyVar.zzh().notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
