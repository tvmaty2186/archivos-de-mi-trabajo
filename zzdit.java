package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.admanager.AppEventListener;
import com.google.android.gms.ads.rewarded.OnAdMetadataChangedListener;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdit implements AppEventListener, OnAdMetadataChangedListener, zzdec, com.google.android.gms.ads.internal.client.zza, zzdgt, zzdew, zzdgb, com.google.android.gms.ads.internal.overlay.zzr, zzdes, zzdmj {
    private final zzdhs zza = new zzdhs(this, null);
    private zzeun zzb;
    private zzeur zzc;
    private zzfhp zzd;
    private zzfku zze;

    private static void zzs(Object obj, zzdis zzdisVar) {
        if (obj != null) {
            zzdisVar.zza(obj);
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        zzs(this.zzb, zzdhx.zza);
        zzs(this.zzc, zzdik.zza);
    }

    @Override // com.google.android.gms.ads.rewarded.OnAdMetadataChangedListener
    public final void onAdMetadataChanged() {
        zzs(this.zze, zzdiq.zza);
    }

    @Override // com.google.android.gms.ads.admanager.AppEventListener
    public final void onAppEvent(final String str, final String str2) {
        zzs(this.zzb, new zzdis() { // from class: com.google.android.gms.internal.ads.zzdhk
            @Override // com.google.android.gms.internal.ads.zzdis
            public final /* synthetic */ void zza(Object obj) {
                ((zzeun) obj).onAppEvent(str, str2);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zzd(final zzcct zzcctVar, final String str, final String str2) {
        zzs(this.zzb, new zzdis(zzcctVar, str, str2) { // from class: com.google.android.gms.internal.ads.zzdhr
            @Override // com.google.android.gms.internal.ads.zzdis
            public final /* synthetic */ void zza(Object obj) {
            }
        });
        zzs(this.zze, new zzdis() { // from class: com.google.android.gms.internal.ads.zzdhj
            @Override // com.google.android.gms.internal.ads.zzdis
            public final /* synthetic */ void zza(Object obj) {
                ((zzfku) obj).zzd(zzcctVar, str, str2);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zzdL() {
        zzs(this.zzb, zzdhu.zza);
        zzs(this.zze, zzdim.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzdmj
    public final void zzdU() {
        zzs(this.zzb, zzdhy.zza);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdW() {
        zzs(this.zzd, zzdie.zza);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdX(final int i2) {
        zzs(this.zzd, new zzdis() { // from class: com.google.android.gms.internal.ads.zzdhq
            @Override // com.google.android.gms.internal.ads.zzdis
            public final /* synthetic */ void zza(Object obj) {
                ((zzfhp) obj).zzdX(i2);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdew
    public final void zzds() {
        zzs(this.zzb, zzdia.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zzdt() {
        zzs(this.zzb, zzdht.zza);
        zzs(this.zze, zzdil.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zzdu() {
        zzs(this.zzb, zzdib.zza);
        zzs(this.zze, zzdir.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzdmj
    public final void zzdv() {
        zzs(this.zzb, zzdhz.zza);
        zzs(this.zzc, zzdij.zza);
        zzs(this.zze, zzdip.zza);
        zzs(this.zzd, zzdii.zza);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdw() {
        zzs(this.zzd, zzdif.zza);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdx() {
        zzs(this.zzd, zzdig.zza);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdy() {
        zzs(this.zzd, zzdih.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zze() {
        zzs(this.zzb, zzdhv.zza);
        zzs(this.zze, zzdin.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zzf() {
        zzs(this.zzb, zzdhw.zza);
        zzs(this.zze, zzdio.zza);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzh() {
        zzs(this.zzd, zzdid.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzdes
    public final void zzj(final com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzs(this.zze, new zzdis() { // from class: com.google.android.gms.internal.ads.zzdho
            @Override // com.google.android.gms.internal.ads.zzdis
            public final /* synthetic */ void zza(Object obj) {
                ((zzfku) obj).zzj(zzeVar);
            }
        });
        zzs(this.zzb, new zzdis() { // from class: com.google.android.gms.internal.ads.zzdhp
            @Override // com.google.android.gms.internal.ads.zzdis
            public final /* synthetic */ void zza(Object obj) {
                ((zzeun) obj).zzj(zzeVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdgb
    public final void zzl() {
        zzs(this.zzd, zzdic.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzdgt
    public final void zzm(final com.google.android.gms.ads.internal.client.zzt zztVar) {
        zzs(this.zzb, new zzdis() { // from class: com.google.android.gms.internal.ads.zzdhl
            @Override // com.google.android.gms.internal.ads.zzdis
            public final /* synthetic */ void zza(Object obj) {
                ((zzeun) obj).zzm(zztVar);
            }
        });
        zzs(this.zze, new zzdis() { // from class: com.google.android.gms.internal.ads.zzdhm
            @Override // com.google.android.gms.internal.ads.zzdis
            public final /* synthetic */ void zza(Object obj) {
                ((zzfku) obj).zzm(zztVar);
            }
        });
        zzs(this.zzd, new zzdis() { // from class: com.google.android.gms.internal.ads.zzdhn
            @Override // com.google.android.gms.internal.ads.zzdis
            public final /* synthetic */ void zza(Object obj) {
                ((zzfhp) obj).zzm(zztVar);
            }
        });
    }

    public final zzdhs zzn() {
        return this.zza;
    }

    public final /* synthetic */ void zzo(zzeun zzeunVar) {
        this.zzb = zzeunVar;
    }

    public final /* synthetic */ void zzp(zzeur zzeurVar) {
        this.zzc = zzeurVar;
    }

    public final /* synthetic */ void zzq(zzfhp zzfhpVar) {
        this.zzd = zzfhpVar;
    }

    public final /* synthetic */ void zzr(zzfku zzfkuVar) {
        this.zze = zzfkuVar;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdA() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdp() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdq() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdr() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdz() {
    }
}
