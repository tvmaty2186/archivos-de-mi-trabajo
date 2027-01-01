package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;
import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfcl implements zzfdv {

    @Nullable
    private final Bundle zza;

    public zzfcl(@Nullable Bundle bundle) {
        this.zza = bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final zu5 zza() {
        return zzheh.zza(new zzfcm(this.zza));
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 30;
    }
}
