package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.rewarded.RewardItem;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzced extends zzcdi {
    private final String zza;
    private final int zzb;

    public zzced(@Nullable RewardItem rewardItem) {
        this(rewardItem != null ? rewardItem.mo484getType() : "", rewardItem != null ? rewardItem.getAmount() : 1);
    }

    @Override // com.google.android.gms.internal.ads.zzcdj
    public final String zze() throws RemoteException {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzcdj
    public final int zzf() throws RemoteException {
        return this.zzb;
    }

    public zzced(String str, int i2) {
        this.zza = str;
        this.zzb = i2;
    }
}
