package com.google.ads.interactivemedia.v3.internal;

import android.content.SharedPreferences;
import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzec implements SharedPreferences.OnSharedPreferenceChangeListener {
    final /* synthetic */ zzeg zza;

    public zzec(zzeg zzegVar) {
        Objects.requireNonNull(zzegVar);
        this.zza = zzegVar;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, @Nullable String str) {
        zzeg zzegVar = this.zza;
        zzegVar.zze(zzegVar.zzd());
    }
}
