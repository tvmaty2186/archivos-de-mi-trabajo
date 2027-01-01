package com.google.android.gms.internal.pal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzvl extends zzacv implements zzaeg {
    private zzvl() {
        super(zzvo.zzb);
    }

    public final zzvl zza(zzvn zzvnVar) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        ((zzvo) this.zza).zzg = zzvnVar.zza();
        return this;
    }

    public final zzvl zzb(String str) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        zzvo.zzh((zzvo) this.zza, str);
        return this;
    }

    public final zzvl zzc(zzaby zzabyVar) {
        if (this.zzb) {
            zzar();
            this.zzb = false;
        }
        ((zzvo) this.zza).zzf = zzabyVar;
        return this;
    }

    public /* synthetic */ zzvl(zzvk zzvkVar) {
        super(zzvo.zzb);
    }
}
