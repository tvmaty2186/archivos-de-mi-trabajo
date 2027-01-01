package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdwx extends zzcyy {
    private final Context zzc;
    private final WeakReference zzd;
    private final zzdoz zze;
    private final zzdln zzf;
    private final zzdep zzg;
    private final zzdfw zzh;
    private final zzczt zzi;
    private final zzcdj zzj;
    private final zzgah zzk;
    private final zzfmd zzl;
    private final zzeaw zzm;
    private boolean zzn;

    public zzdwx(zzcyx zzcyxVar, Context context, @Nullable zzcly zzclyVar, zzdoz zzdozVar, zzdln zzdlnVar, zzdep zzdepVar, zzdfw zzdfwVar, zzczt zzcztVar, zzflq zzflqVar, zzgah zzgahVar, zzfmd zzfmdVar, zzeaw zzeawVar) {
        super(zzcyxVar);
        this.zzn = false;
        this.zzc = context;
        this.zze = zzdozVar;
        this.zzd = new WeakReference(zzclyVar);
        this.zzf = zzdlnVar;
        this.zzg = zzdepVar;
        this.zzh = zzdfwVar;
        this.zzi = zzcztVar;
        this.zzk = zzgahVar;
        zzcdf zzcdfVar = zzflqVar.zzl;
        this.zzj = new zzced(zzcdfVar != null ? zzcdfVar.zza : "", zzcdfVar != null ? zzcdfVar.zzb : 1);
        this.zzl = zzfmdVar;
        this.zzm = zzeawVar;
    }

    public final void finalize() throws Throwable {
        try {
            final zzcly zzclyVar = (zzcly) this.zzd.get();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhT)).booleanValue()) {
                if (!this.zzn && zzclyVar != null) {
                    zzcgv.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdww
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            zzclyVar.destroy();
                        }
                    });
                }
            } else if (zzclyVar != null) {
                zzclyVar.destroy();
            }
        } finally {
            super.finalize();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean zza(boolean z, @Nullable Activity activity) {
        Context context;
        com.google.android.gms.ads.internal.zzt.zzc();
        zzdoz zzdozVar = this.zze;
        if (!com.google.android.gms.ads.internal.util.zzs.zzR(zzdozVar.zzb())) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpF)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.zzc();
                com.google.android.gms.ads.internal.util.zzs.zzQ(this.zzc, this.zzb, this.zzm);
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbv)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.zzc();
                if (com.google.android.gms.ads.internal.util.zzs.zzJ(this.zzc)) {
                    int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("Rewarded ads that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit https://goo.gle/admob-interstitial-policies");
                    this.zzg.zze();
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbw)).booleanValue()) {
                        this.zzk.zza(this.zza.zzb.zzb.zzb);
                    }
                    return false;
                }
            }
        }
        if (this.zzn) {
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("The rewarded ad have been showed.");
            this.zzg.zzc(zzfnl.zzd(10, null, null));
            return false;
        }
        this.zzn = true;
        zzdln zzdlnVar = this.zzf;
        zzdlnVar.zza();
        if (activity == null) {
            context = activity;
            context = this.zzc;
        }
        try {
            context = activity;
            zzdozVar.zza(z, context, this.zzg);
            zzdlnVar.zzb();
            return true;
        } catch (zzdoy e) {
            this.zzg.zzd(e);
            return false;
        }
    }

    public final boolean zzb() {
        return this.zzn;
    }

    public final zzcdj zzc() {
        return this.zzj;
    }

    public final boolean zze() {
        return this.zzi.zzl();
    }

    public final boolean zzf() {
        zzcly zzclyVar = (zzcly) this.zzd.get();
        return (zzclyVar == null || zzclyVar.zzaB()) ? false : true;
    }

    public final Bundle zzg() {
        return this.zzh.zzb();
    }

    public final zzfmd zzh() {
        return this.zzl;
    }
}
