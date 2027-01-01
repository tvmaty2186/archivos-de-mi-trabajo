package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;
import defpackage.oy1;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbkn extends oy1 {
    final /* synthetic */ zzbkq zza;

    public zzbkn(zzbkq zzbkqVar) {
        Objects.requireNonNull(zzbkqVar);
        this.zza = zzbkqVar;
    }

    @Override // defpackage.oy1
    public final void onNavigationEvent(int i2, @Nullable Bundle bundle) {
        this.zza.zzc(i2);
    }
}
