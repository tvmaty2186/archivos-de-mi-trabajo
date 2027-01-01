package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Handler;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzadr {
    private final Context zza;
    private boolean zzb;
    private zzwh zzc = zzwh.zzb;
    private final zzvs zzd;

    @Nullable
    private Handler zze;

    @Nullable
    private zzaff zzf;

    public zzadr(Context context) {
        this.zza = context;
        this.zzd = new zzvm(context, null, null);
    }

    public final zzadr zza(zzwh zzwhVar) {
        this.zzc = zzwhVar;
        return this;
    }

    public final zzadr zzb(@Nullable Handler handler) {
        this.zze = handler;
        return this;
    }

    public final zzadr zzc(@Nullable zzaff zzaffVar) {
        this.zzf = zzaffVar;
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0010  */
    public final zzadu zzd() {
        boolean z;
        zzgvz.zzh(!this.zzb);
        Handler handler = this.zze;
        if (handler == null && this.zzf == null) {
            z = true;
        } else {
            z = false;
            if (handler != null && this.zzf != null) {
                z = true;
            }
        }
        zzgvz.zzh(z);
        this.zzb = true;
        return new zzadu(this);
    }

    public final /* synthetic */ Context zze() {
        return this.zza;
    }

    public final /* synthetic */ zzwh zzf() {
        return this.zzc;
    }

    public final /* synthetic */ zzvs zzg() {
        return this.zzd;
    }

    public final /* synthetic */ Handler zzh() {
        return this.zze;
    }

    public final /* synthetic */ zzaff zzi() {
        return this.zzf;
    }
}
