package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcwk extends zzcyy {

    @Nullable
    private final zzcly zzc;
    private final int zzd;
    private final Context zze;
    private final zzcvy zzf;
    private final zzdoz zzg;
    private final zzdln zzh;
    private final zzdep zzi;
    private final boolean zzj;
    private final zzcgm zzk;
    private final zzeaw zzl;
    private boolean zzm;

    public zzcwk(zzcyx zzcyxVar, Context context, @Nullable zzcly zzclyVar, int i2, zzcvy zzcvyVar, zzdoz zzdozVar, zzdln zzdlnVar, zzdep zzdepVar, zzcgm zzcgmVar, zzeaw zzeawVar) {
        super(zzcyxVar);
        this.zzm = false;
        this.zzc = zzclyVar;
        this.zze = context;
        this.zzd = i2;
        this.zzf = zzcvyVar;
        this.zzg = zzdozVar;
        this.zzh = zzdlnVar;
        this.zzi = zzdepVar;
        this.zzj = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgI)).booleanValue();
        this.zzk = zzcgmVar;
        this.zzl = zzeawVar;
    }

    public final void zza(zzbhe zzbheVar) {
        zzcly zzclyVar = this.zzc;
        if (zzclyVar != null) {
            zzclyVar.zzay(zzbheVar);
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
    public final void zzb(Activity activity, zzbhr zzbhrVar, boolean z) throws RemoteException {
        zzcly zzclyVar;
        zzflq zzflqVarZzC;
        Context context = activity;
        if (activity == null) {
            context = this.zze;
        }
        boolean z2 = this.zzj;
        if (z2) {
            this.zzh.zza();
        }
        com.google.android.gms.ads.internal.zzt.zzc();
        zzdoz zzdozVar = this.zzg;
        if (!com.google.android.gms.ads.internal.util.zzs.zzR(zzdozVar.zzb())) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpF)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.zzc();
                com.google.android.gms.ads.internal.util.zzs.zzQ(context, this.zzb, this.zzl);
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbv)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.zzc();
                if (com.google.android.gms.ads.internal.util.zzs.zzJ(context)) {
                    int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("Interstitials that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit https://goo.gle/admob-interstitial-policies");
                    this.zzi.zze();
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbw)).booleanValue()) {
                        new zzgah(context.getApplicationContext(), com.google.android.gms.ads.internal.zzt.zzs().zza()).zza(this.zza.zzb.zzb.zzb);
                        return;
                    }
                    return;
                }
            }
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznM)).booleanValue() && (zzclyVar = this.zzc) != null && (zzflqVarZzC = zzclyVar.zzC()) != null && zzflqVarZzC.zzar && zzflqVarZzC.zzas != this.zzk.zzj()) {
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("The app open consent form has been shown.");
            this.zzi.zzc(zzfnl.zzd(12, "The consent form has already been shown.", null));
            return;
        }
        if (this.zzm) {
            int i4 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("App open interstitial ad is already visible.");
            this.zzi.zzc(zzfnl.zzd(10, null, null));
        }
        if (this.zzm) {
            return;
        }
        try {
            zzdozVar.zza(z, context, this.zzi);
            if (z2) {
                this.zzh.zzb();
            }
            this.zzm = true;
        } catch (zzdoy e) {
            this.zzi.zzd(e);
        }
    }

    public final int zzc() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzcyy
    public final void zzd() {
        super.zzd();
        zzcly zzclyVar = this.zzc;
        if (zzclyVar != null) {
            zzclyVar.destroy();
        }
    }

    public final void zze(long j, int i2) {
        this.zzf.zza(j, i2);
    }
}
