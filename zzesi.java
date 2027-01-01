package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzesi extends zzcwx {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzesi(zzesm zzesmVar, View view, zzcly zzclyVar, zzcyw zzcywVar, zzflr zzflrVar) {
        super(view, null, zzcywVar, zzflrVar);
        Objects.requireNonNull(zzesmVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcwx
    public final zzdfo zze(Set set) {
        return new zzdfo(Collections.EMPTY_SET);
    }
}
