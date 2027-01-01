package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import defpackage.lp4;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfln extends zzccv {
    private final zzfld zza;
    private final zzfku zzb;
    private final zzfmc zzc;

    @Nullable
    private zzdwx zzd;
    private boolean zze = false;

    public zzfln(zzfld zzfldVar, zzfku zzfkuVar, zzfmc zzfmcVar) {
        this.zza = zzfldVar;
        this.zzb = zzfkuVar;
        this.zzc = zzfmcVar;
    }

    private final synchronized boolean zzx() {
        zzdwx zzdwxVar = this.zzd;
        return (zzdwxVar == null || zzdwxVar.zze()) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0042, code lost:
    
        if (((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(com.google.android.gms.internal.ads.zzbjr.zzgL)).booleanValue() == false) goto L18;
     */
    @Override // com.google.android.gms.internal.ads.zzccw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void zza(com.google.android.gms.internal.ads.zzcda r5) throws android.os.RemoteException {
        /*
            r4 = this;
            monitor-enter(r4)
            java.lang.String r0 = "loadAd must be called on the main UI thread."
            com.google.android.gms.common.internal.Preconditions.checkMainThread(r0)     // Catch: java.lang.Throwable -> L20
            java.lang.String r0 = r5.zzb     // Catch: java.lang.Throwable -> L20
            com.google.android.gms.internal.ads.zzbji r1 = com.google.android.gms.internal.ads.zzbjr.zzgJ     // Catch: java.lang.Throwable -> L20
            com.google.android.gms.internal.ads.zzbjp r2 = com.google.android.gms.ads.internal.client.zzba.zzc()     // Catch: java.lang.Throwable -> L20
            java.lang.Object r1 = r2.zzd(r1)     // Catch: java.lang.Throwable -> L20
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L2c
            if (r0 != 0) goto L19
            goto L2c
        L19:
            boolean r0 = java.util.regex.Pattern.matches(r1, r0)     // Catch: java.lang.Throwable -> L20 java.lang.RuntimeException -> L22
            if (r0 == 0) goto L2c
            goto L44
        L20:
            r5 = move-exception
            goto L62
        L22:
            r0 = move-exception
            java.lang.String r1 = "NonagonUtil.isPatternMatched"
            com.google.android.gms.internal.ads.zzcgh r2 = com.google.android.gms.ads.internal.zzt.zzh()     // Catch: java.lang.Throwable -> L20
            r2.zzh(r0, r1)     // Catch: java.lang.Throwable -> L20
        L2c:
            boolean r0 = r4.zzx()     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L46
            com.google.android.gms.internal.ads.zzbji r0 = com.google.android.gms.internal.ads.zzbjr.zzgL     // Catch: java.lang.Throwable -> L20
            com.google.android.gms.internal.ads.zzbjp r1 = com.google.android.gms.ads.internal.client.zzba.zzc()     // Catch: java.lang.Throwable -> L20
            java.lang.Object r0 = r1.zzd(r0)     // Catch: java.lang.Throwable -> L20
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L20
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L20
            if (r0 != 0) goto L46
        L44:
            monitor-exit(r4)
            return
        L46:
            com.google.android.gms.internal.ads.zzfkw r0 = new com.google.android.gms.internal.ads.zzfkw     // Catch: java.lang.Throwable -> L20
            r1 = 0
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L20
            r4.zzd = r1     // Catch: java.lang.Throwable -> L20
            com.google.android.gms.internal.ads.zzfld r1 = r4.zza     // Catch: java.lang.Throwable -> L20
            r2 = 1
            r1.zzj(r2)     // Catch: java.lang.Throwable -> L20
            com.google.android.gms.ads.internal.client.zzm r2 = r5.zza     // Catch: java.lang.Throwable -> L20
            java.lang.String r5 = r5.zzb     // Catch: java.lang.Throwable -> L20
            com.google.android.gms.internal.ads.zzfll r3 = new com.google.android.gms.internal.ads.zzfll     // Catch: java.lang.Throwable -> L20
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L20
            r1.zza(r2, r5, r0, r3)     // Catch: java.lang.Throwable -> L20
            monitor-exit(r4)
            return
        L62:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L20
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfln.zza(com.google.android.gms.internal.ads.zzcda):void");
    }

    @Override // com.google.android.gms.internal.ads.zzccw
    public final synchronized void zzb() throws RemoteException {
        zzo(null);
    }

    @Override // com.google.android.gms.internal.ads.zzccw
    public final void zzc(zzccz zzcczVar) throws RemoteException {
        Preconditions.checkMainThread("setRewardedVideoAdListener can only be called from the UI thread.");
        this.zzb.zzn(zzcczVar);
    }

    @Override // com.google.android.gms.internal.ads.zzccw
    public final boolean zzd() throws RemoteException {
        Preconditions.checkMainThread("isLoaded must be called on the main UI thread.");
        return zzx();
    }

    @Override // com.google.android.gms.internal.ads.zzccw
    public final void zze() {
        zzh(null);
    }

    @Override // com.google.android.gms.internal.ads.zzccw
    public final void zzf() {
        zzi(null);
    }

    @Override // com.google.android.gms.internal.ads.zzccw
    public final void zzg() throws RemoteException {
        zzj(null);
    }

    @Override // com.google.android.gms.internal.ads.zzccw
    public final synchronized void zzh(lp4 lp4Var) {
        Preconditions.checkMainThread("pause must be called on the main UI thread.");
        if (this.zzd != null) {
            this.zzd.zzl().zza(lp4Var == null ? null : (Context) vb7.G(lp4Var));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzccw
    public final synchronized void zzi(lp4 lp4Var) {
        Preconditions.checkMainThread("resume must be called on the main UI thread.");
        if (this.zzd != null) {
            this.zzd.zzl().zzb(lp4Var == null ? null : (Context) vb7.G(lp4Var));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzccw
    public final synchronized void zzj(lp4 lp4Var) {
        Preconditions.checkMainThread("destroy must be called on the main UI thread.");
        Context context = null;
        this.zzb.zzk(null);
        if (this.zzd != null) {
            if (lp4Var != null) {
                context = (Context) vb7.G(lp4Var);
            }
            this.zzd.zzl().zzc(context);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzccw
    @Nullable
    public final synchronized String zzk() throws RemoteException {
        zzdwx zzdwxVar = this.zzd;
        if (zzdwxVar == null || zzdwxVar.zzn() == null) {
            return null;
        }
        return zzdwxVar.zzn().zze();
    }

    @Override // com.google.android.gms.internal.ads.zzccw
    public final synchronized void zzl(String str) throws RemoteException {
        Preconditions.checkMainThread("setUserId must be called on the main UI thread.");
        this.zzc.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzccw
    public final void zzm(com.google.android.gms.ads.internal.client.zzby zzbyVar) {
        Preconditions.checkMainThread("setAdMetadataListener can only be called from the UI thread.");
        zzfku zzfkuVar = this.zzb;
        if (zzbyVar == null) {
            zzfkuVar.zzk(null);
        } else {
            zzfkuVar.zzk(new zzflm(this, zzbyVar));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzccw
    public final Bundle zzn() {
        Preconditions.checkMainThread("getAdMetadata can only be called from the UI thread.");
        zzdwx zzdwxVar = this.zzd;
        return zzdwxVar != null ? zzdwxVar.zzg() : new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.zzccw
    public final synchronized void zzo(@Nullable lp4 lp4Var) throws RemoteException {
        try {
            Preconditions.checkMainThread("showAd must be called on the main UI thread.");
            if (this.zzd != null) {
                Activity activity = null;
                if (lp4Var != null) {
                    Object objG = vb7.G(lp4Var);
                    if (objG instanceof Activity) {
                        activity = (Activity) objG;
                    }
                }
                this.zzd.zza(this.zze, activity);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzccw
    public final synchronized void zzp(String str) throws RemoteException {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.: setCustomData");
        this.zzc.zzb = str;
    }

    @Override // com.google.android.gms.internal.ads.zzccw
    public final synchronized void zzq(boolean z) {
        Preconditions.checkMainThread("setImmersiveMode must be called on the main UI thread.");
        this.zze = z;
    }

    @Override // com.google.android.gms.internal.ads.zzccw
    public final boolean zzr() {
        zzdwx zzdwxVar = this.zzd;
        return zzdwxVar != null && zzdwxVar.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzccw
    @Nullable
    public final synchronized com.google.android.gms.ads.internal.client.zzdx zzs() throws RemoteException {
        zzdwx zzdwxVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhV)).booleanValue() && (zzdwxVar = this.zzd) != null) {
            return zzdwxVar.zzn();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzccw
    public final void zzt(zzccu zzccuVar) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.: setRewardedAdSkuListener");
        this.zzb.zzq(zzccuVar);
    }

    public final /* synthetic */ zzfmc zzu() {
        return this.zzc;
    }

    public final /* synthetic */ zzdwx zzv() {
        return this.zzd;
    }

    public final /* synthetic */ void zzw(zzdwx zzdwxVar) {
        this.zzd = zzdwxVar;
    }
}
