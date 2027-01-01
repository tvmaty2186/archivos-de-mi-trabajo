package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzady {
    private final Context zza;
    private final zzaek zzb;
    private zzbs zzc;
    private boolean zzd;
    private boolean zzf;
    private long zzg = 15000;
    private final zzael zzh = new zzael(1.0f);
    private zzdp zze = zzdp.zza;

    public zzady(Context context, zzaek zzaekVar) {
        this.zza = context.getApplicationContext();
        this.zzb = zzaekVar;
    }

    public final zzady zza(boolean z) {
        this.zzd = true;
        return this;
    }

    public final zzady zzb(zzdp zzdpVar) {
        this.zze = zzdpVar;
        return this;
    }

    public final zzady zzc(long j) {
        this.zzg = j;
        return this;
    }

    public final zzaeg zzd() {
        zzgvz.zzh(!this.zzf);
        if (this.zzc == null) {
            this.zzc = new zzaee(false);
        }
        zzaeg zzaegVar = new zzaeg(this, null);
        this.zzf = true;
        return zzaegVar;
    }

    public final /* synthetic */ Context zze() {
        return this.zza;
    }

    public final /* synthetic */ zzaek zzf() {
        return this.zzb;
    }

    public final /* synthetic */ zzbs zzg() {
        return this.zzc;
    }

    public final /* synthetic */ boolean zzh() {
        return this.zzd;
    }

    public final /* synthetic */ zzdp zzi() {
        return this.zze;
    }

    public final /* synthetic */ long zzj() {
        return this.zzg;
    }

    public final /* synthetic */ zzael zzk() {
        return this.zzh;
    }
}
