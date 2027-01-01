package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.View;
import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgnc implements zzgim {
    private final zzioz zza;
    private final zzioz zzb;
    private final zzioz zzc;
    private final boolean zzd;
    private final long zze;
    private final boolean zzf;
    private final boolean zzg;

    public zzgnc(zzioz zziozVar, zzioz zziozVar2, zzioz zziozVar3, boolean z, long j, boolean z2, boolean z3) {
        this.zza = zziozVar;
        this.zzb = zziozVar2;
        this.zzc = zziozVar3;
        this.zzd = z;
        this.zze = j;
        this.zzf = z2;
        this.zzg = z3;
    }

    @Override // com.google.android.gms.internal.ads.zzgim
    public final String zza() {
        return ((zzgoh) this.zzb.zzb()).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzgim
    public final zu5 zzb() {
        if (((zzgoh) this.zzb.zzb()).zzg() == 4 && this.zzf && this.zzg) {
            return (zzhdy) zzheh.zzj((zzhdy) zzheh.zzg(zzhdy.zzw(((zzgqg) this.zzc.zzb()).zza()), Throwable.class, zzgnb.zza, zzhey.zza()), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzgmu
                @Override // com.google.android.gms.internal.ads.zzhdo
                public final /* synthetic */ zu5 zza(Object obj) {
                    return this.zza.zzh((Boolean) obj);
                }
            }, zzhey.zza());
        }
        if (this.zzd) {
            return (zzhdy) zzheh.zzj((zzhdy) zzheh.zzj((zzhdy) zzheh.zzg(zzhdy.zzw(((zzgnu) this.zza.zzb()).zzb()), Throwable.class, zzgmy.zza, zzhey.zza()), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzgmz
                @Override // com.google.android.gms.internal.ads.zzhdo
                public final /* synthetic */ zu5 zza(Object obj) {
                    return this.zza.zzk((zzgnt) obj);
                }
            }, zzhey.zza()), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzgna
                @Override // com.google.android.gms.internal.ads.zzhdo
                public final /* synthetic */ zu5 zza(Object obj) {
                    return this.zza.zzl((Boolean) obj);
                }
            }, zzhey.zza());
        }
        zzhdy zzhdyVar = (zzhdy) zzheh.zzj((zzhdy) zzheh.zzg(zzhdy.zzw(((zzgqg) this.zzc.zzb()).zza()), Throwable.class, zzgmv.zza, zzhey.zza()), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzgmw
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzi((Boolean) obj);
            }
        }, zzhey.zza());
        zzhdyVar.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgmx
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzj();
            }
        }, zzhey.zza());
        return zzhdyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgim
    public final zu5 zzc(Context context) {
        return ((zzgoh) this.zzb.zzb()).zzc(context);
    }

    @Override // com.google.android.gms.internal.ads.zzgim
    public final zu5 zzd(Context context, String str, View view, Activity activity) {
        return ((zzgoh) this.zzb.zzb()).zzd(context, null, view, activity);
    }

    @Override // com.google.android.gms.internal.ads.zzgim
    public final zu5 zze(Context context, String str, View view, Activity activity) {
        return ((zzgoh) this.zzb.zzb()).zze(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.zzgim
    public final void zzf(InputEvent inputEvent) {
        ((zzgoh) this.zzb.zzb()).zzf(inputEvent);
    }

    @Override // com.google.android.gms.internal.ads.zzgim
    public final int zzg() {
        return ((zzgoh) this.zzb.zzb()).zzg();
    }

    public final /* synthetic */ zu5 zzh(Boolean bool) {
        return ((zzgoh) this.zzb.zzb()).zzb();
    }

    public final /* synthetic */ zu5 zzi(Boolean bool) {
        return ((zzgoh) this.zzb.zzb()).zzb();
    }

    public final /* synthetic */ void zzj() {
        ((zzgnu) this.zza.zzb()).zza(this.zze);
    }

    public final /* synthetic */ zu5 zzk(zzgnt zzgntVar) {
        return ((zzgqg) this.zzc.zzb()).zza();
    }

    public final /* synthetic */ zu5 zzl(Boolean bool) {
        return ((zzgoh) this.zzb.zzb()).zzb();
    }
}
