package com.google.android.gms.internal.ads;

import android.app.Activity;
import androidx.annotation.Nullable;
import defpackage.j2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzelh extends zzemd {
    private Activity zza;
    private com.google.android.gms.ads.internal.overlay.zzm zzb;
    private String zzc;
    private String zzd;

    @Override // com.google.android.gms.internal.ads.zzemd
    public final zzemd zza(Activity activity) {
        if (activity != null) {
            this.zza = activity;
            return this;
        }
        j2b.o("Null activity");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzemd
    public final zzemd zzb(@Nullable com.google.android.gms.ads.internal.overlay.zzm zzmVar) {
        this.zzb = zzmVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzemd
    public final zzemd zzc(@Nullable String str) {
        this.zzc = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzemd
    public final zzemd zzd(@Nullable String str) {
        this.zzd = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzemd
    public final zzeme zze() {
        Activity activity = this.zza;
        if (activity != null) {
            return new zzeli(activity, this.zzb, this.zzc, this.zzd, null);
        }
        j2b.h("Missing required properties: activity");
        return null;
    }
}
