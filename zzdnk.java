package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdnk extends zzcyy {
    private final Context zzc;
    private final WeakReference zzd;
    private final zzdln zze;
    private final zzdoz zzf;
    private final zzczt zzg;
    private final zzgah zzh;
    private final zzdep zzi;
    private final zzcgm zzj;
    private final zzeaw zzk;
    private boolean zzl;

    public zzdnk(zzcyx zzcyxVar, Context context, zzcly zzclyVar, zzdln zzdlnVar, zzdoz zzdozVar, zzczt zzcztVar, zzgah zzgahVar, zzdep zzdepVar, zzcgm zzcgmVar, zzeaw zzeawVar) {
        super(zzcyxVar);
        this.zzl = false;
        this.zzc = context;
        this.zzd = new WeakReference(zzclyVar);
        this.zze = zzdlnVar;
        this.zzf = zzdozVar;
        this.zzg = zzcztVar;
        this.zzh = zzgahVar;
        this.zzi = zzdepVar;
        this.zzj = zzcgmVar;
        this.zzk = zzeawVar;
    }

    public final void finalize() throws Throwable {
        try {
            final zzcly zzclyVar = (zzcly) this.zzd.get();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhT)).booleanValue()) {
                if (!this.zzl && zzclyVar != null) {
                    zzcgv.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdnj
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

    /* JADX WARN: Code duplicated, block: B:14:0x007d  */
    /* JADX WARN: Code duplicated, block: B:16:0x0098 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:24:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:29:0x00dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00df  */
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
    public final boolean zza(boolean z, Activity activity) {
        Context context;
        zzflq zzflqVarZzC;
        zzdln zzdlnVar = this.zze;
        zzdlnVar.zza();
        com.google.android.gms.ads.internal.zzt.zzc();
        zzdoz zzdozVar = this.zzf;
        if (com.google.android.gms.ads.internal.util.zzs.zzR(zzdozVar.zzb())) {
            zzcly zzclyVar = (zzcly) this.zzd.get();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznM)).booleanValue()) {
                if (this.zzl) {
                    int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("The interstitial ad has been shown.");
                    this.zzi.zzc(zzfnl.zzd(10, null, null));
                }
                context = activity;
                if (!this.zzl) {
                    if (activity == null) {
                        context = this.zzc;
                    }
                    zzdozVar.zza(z, context, this.zzi);
                    zzdlnVar.zzb();
                    this.zzl = true;
                    return true;
                }
            } else {
                if (this.zzl) {
                    int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("The interstitial ad has been shown.");
                    this.zzi.zzc(zzfnl.zzd(10, null, null));
                }
                context = activity;
                if (!this.zzl) {
                    if (activity == null) {
                        context = this.zzc;
                    }
                    zzdozVar.zza(z, context, this.zzi);
                    zzdlnVar.zzb();
                    this.zzl = true;
                    return true;
                }
            }
        } else {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpF)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.zzc();
                com.google.android.gms.ads.internal.util.zzs.zzQ(this.zzc, this.zzb, this.zzk);
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbv)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.zzc();
                if (com.google.android.gms.ads.internal.util.zzs.zzJ(this.zzc)) {
                    int i4 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("Interstitials that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit  https://goo.gle/admob-interstitial-policies");
                    this.zzi.zze();
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbw)).booleanValue()) {
                        this.zzh.zza(this.zza.zzb.zzb.zzb);
                    }
                } else {
                    zzcly zzclyVar2 = (zzcly) this.zzd.get();
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznM)).booleanValue() || zzclyVar2 == null || (zzflqVarZzC = zzclyVar2.zzC()) == null || !zzflqVarZzC.zzar || zzflqVarZzC.zzas == this.zzj.zzj()) {
                        if (this.zzl) {
                            int i5 = com.google.android.gms.ads.internal.util.zze.zza;
                            com.google.android.gms.ads.internal.util.client.zzo.zzi("The interstitial ad has been shown.");
                            this.zzi.zzc(zzfnl.zzd(10, null, null));
                        }
                        context = activity;
                        if (!this.zzl) {
                            if (activity == null) {
                                context = this.zzc;
                            }
                            try {
                                zzdozVar.zza(z, context, this.zzi);
                                zzdlnVar.zzb();
                                this.zzl = true;
                                return true;
                            } catch (zzdoy e) {
                                this.zzi.zzd(e);
                            }
                        }
                    } else {
                        int i6 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzi("The interstitial consent form has been shown.");
                        this.zzi.zzc(zzfnl.zzd(12, "The consent form has already been shown.", null));
                    }
                }
            } else {
                zzcly zzclyVar3 = (zzcly) this.zzd.get();
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznM)).booleanValue()) {
                    if (this.zzl) {
                        int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzi("The interstitial ad has been shown.");
                        this.zzi.zzc(zzfnl.zzd(10, null, null));
                    }
                    context = activity;
                    if (!this.zzl) {
                        if (activity == null) {
                            context = this.zzc;
                        }
                        zzdozVar.zza(z, context, this.zzi);
                        zzdlnVar.zzb();
                        this.zzl = true;
                        return true;
                    }
                } else {
                    if (this.zzl) {
                        int i8 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzi("The interstitial ad has been shown.");
                        this.zzi.zzc(zzfnl.zzd(10, null, null));
                    }
                    context = activity;
                    if (!this.zzl) {
                        if (activity == null) {
                            context = this.zzc;
                        }
                        zzdozVar.zza(z, context, this.zzi);
                        zzdlnVar.zzb();
                        this.zzl = true;
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean zzb() {
        return this.zzg.zzl();
    }
}
