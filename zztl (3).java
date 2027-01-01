package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zztl {

    @Nullable
    private final Context zza;
    private zztt zzb;

    @Nullable
    private zzqp zzc;
    private zztr zzd;

    public zztl(@Nullable Context context) {
        this.zza = context != null ? context.getApplicationContext() : null;
        this.zzb = zztt.zza;
        if (context == null) {
            this.zzc = zzqp.zza;
        }
    }

    public final zztl zza(zztt zzttVar) {
        this.zzb = zzttVar;
        return this;
    }

    public final zztl zzb(@Nullable zzqp zzqpVar) {
        if (this.zza == null) {
            this.zzc = zzqpVar;
        }
        return this;
    }

    public final zztn zzc() {
        if (this.zzd == null) {
            this.zzd = new zztr(this.zza);
        }
        return new zztn(this, null);
    }

    public final /* synthetic */ Context zzd() {
        return this.zza;
    }

    public final /* synthetic */ zzqp zze() {
        return this.zzc;
    }

    public final zztl zzf(zztr zztrVar) {
        this.zzd = zztrVar;
        return this;
    }

    public final /* synthetic */ zztr zzg() {
        return this.zzd;
    }
}
