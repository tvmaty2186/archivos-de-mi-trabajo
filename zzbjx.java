package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class zzbjx {
    public static final void zza(zzbjw zzbjwVar, @Nullable zzbju zzbjuVar) {
        if (zzbjuVar.zzb() == null) {
            zg0.p("Context can't be null. Please set up context in CsiConfiguration.");
        } else if (TextUtils.isEmpty(zzbjuVar.zzc())) {
            zg0.p("AfmaVersion can't be null or empty. Please set up afmaVersion in CsiConfiguration.");
        } else {
            zzbjwVar.zza(zzbjuVar.zzb(), zzbjuVar.zzc(), zzbjuVar.zza(), zzbjuVar.zzd());
        }
    }
}
