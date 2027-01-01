package com.google.android.gms.internal.ads;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.google.android.gms.ads.mediation.MediationExtrasReceiver;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import com.google.android.gms.ads.mediation.rtb.RtbSignalData;
import defpackage.lp4;
import defpackage.vb7;
import defpackage.x7c;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbys extends zzbye {
    private final RtbAdapter zza;
    private MediationInterstitialAd zzb;
    private MediationRewardedAd zzc;
    private MediationAppOpenAd zzd;
    private String zze = "";

    public zzbys(RtbAdapter rtbAdapter) {
        this.zza = rtbAdapter;
    }

    private final Bundle zzu(com.google.android.gms.ads.internal.client.zzm zzmVar) {
        Bundle bundle;
        Bundle bundle2 = zzmVar.zzm;
        return (bundle2 == null || (bundle = bundle2.getBundle(this.zza.getClass().getName())) == null) ? new Bundle() : bundle;
    }

    private static final Bundle zzv(String str) throws RemoteException {
        com.google.android.gms.ads.internal.util.client.zzo.zzi("Server parameters: ".concat(String.valueOf(str)));
        try {
            Bundle bundle = new Bundle();
            if (str == null) {
                return bundle;
            }
            JSONObject jSONObject = new JSONObject(str);
            Bundle bundle2 = new Bundle();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                bundle2.putString(next, jSONObject.getString(next));
            }
            return bundle2;
        } catch (JSONException e) {
            com.google.android.gms.ads.internal.util.client.zzo.zzg("", e);
            x7c.u();
            return null;
        }
    }

    private static final boolean zzw(com.google.android.gms.ads.internal.client.zzm zzmVar) {
        if (zzmVar.zzf) {
            return true;
        }
        com.google.android.gms.ads.internal.client.zzay.zza();
        return com.google.android.gms.ads.internal.util.client.zzf.zzy();
    }

    @Nullable
    private static final String zzx(String str, com.google.android.gms.ads.internal.client.zzm zzmVar) {
        try {
            return new JSONObject(str).getString("max_ad_content_rating");
        } catch (JSONException unused) {
            return zzmVar.zzu;
        }
    }

    public final /* synthetic */ void zzb(MediationInterstitialAd mediationInterstitialAd) {
        this.zzb = mediationInterstitialAd;
    }

    public final /* synthetic */ void zzc(MediationRewardedAd mediationRewardedAd) {
        this.zzc = mediationRewardedAd;
    }

    public final /* synthetic */ void zzd(MediationAppOpenAd mediationAppOpenAd) {
        this.zzd = mediationAppOpenAd;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zze(lp4 lp4Var, String str, Bundle bundle, Bundle bundle2, com.google.android.gms.ads.internal.client.zzr zzrVar, zzbyi zzbyiVar) throws RemoteException {
        AdFormat adFormat;
        try {
            zzbyq zzbyqVar = new zzbyq(this, zzbyiVar);
            RtbAdapter rtbAdapter = this.zza;
            switch (str.hashCode()) {
                case -1396342996:
                    if (str.equals("banner")) {
                        adFormat = AdFormat.BANNER;
                        MediationConfiguration mediationConfiguration = new MediationConfiguration(adFormat, bundle2);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(mediationConfiguration);
                        rtbAdapter.collectSignals(new RtbSignalData((Context) vb7.G(lp4Var), arrayList, bundle, com.google.android.gms.ads.zzc.zza(zzrVar.zze, zzrVar.zzb, zzrVar.zza)), zzbyqVar);
                        return;
                    }
                    throw new IllegalArgumentException("Internal Error");
                case -1052618729:
                    if (str.equals("native")) {
                        adFormat = AdFormat.NATIVE;
                        MediationConfiguration mediationConfiguration2 = new MediationConfiguration(adFormat, bundle2);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(mediationConfiguration2);
                        rtbAdapter.collectSignals(new RtbSignalData((Context) vb7.G(lp4Var), arrayList2, bundle, com.google.android.gms.ads.zzc.zza(zzrVar.zze, zzrVar.zzb, zzrVar.zza)), zzbyqVar);
                        return;
                    }
                    throw new IllegalArgumentException("Internal Error");
                case -239580146:
                    if (str.equals("rewarded")) {
                        adFormat = AdFormat.REWARDED;
                        MediationConfiguration mediationConfiguration3 = new MediationConfiguration(adFormat, bundle2);
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(mediationConfiguration3);
                        rtbAdapter.collectSignals(new RtbSignalData((Context) vb7.G(lp4Var), arrayList3, bundle, com.google.android.gms.ads.zzc.zza(zzrVar.zze, zzrVar.zzb, zzrVar.zza)), zzbyqVar);
                        return;
                    }
                    throw new IllegalArgumentException("Internal Error");
                case 604727084:
                    if (str.equals("interstitial")) {
                        adFormat = AdFormat.INTERSTITIAL;
                        MediationConfiguration mediationConfiguration4 = new MediationConfiguration(adFormat, bundle2);
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(mediationConfiguration4);
                        rtbAdapter.collectSignals(new RtbSignalData((Context) vb7.G(lp4Var), arrayList4, bundle, com.google.android.gms.ads.zzc.zza(zzrVar.zze, zzrVar.zzb, zzrVar.zza)), zzbyqVar);
                        return;
                    }
                    throw new IllegalArgumentException("Internal Error");
                case 1167692200:
                    if (str.equals("app_open")) {
                        adFormat = AdFormat.APP_OPEN_AD;
                        MediationConfiguration mediationConfiguration5 = new MediationConfiguration(adFormat, bundle2);
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(mediationConfiguration5);
                        rtbAdapter.collectSignals(new RtbSignalData((Context) vb7.G(lp4Var), arrayList5, bundle, com.google.android.gms.ads.zzc.zza(zzrVar.zze, zzrVar.zzb, zzrVar.zza)), zzbyqVar);
                        return;
                    }
                    throw new IllegalArgumentException("Internal Error");
                case 1778294298:
                    if (str.equals("app_open_ad")) {
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznJ)).booleanValue()) {
                            adFormat = AdFormat.APP_OPEN_AD;
                            MediationConfiguration mediationConfiguration6 = new MediationConfiguration(adFormat, bundle2);
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(mediationConfiguration6);
                            rtbAdapter.collectSignals(new RtbSignalData((Context) vb7.G(lp4Var), arrayList6, bundle, com.google.android.gms.ads.zzc.zza(zzrVar.zze, zzrVar.zzb, zzrVar.zza)), zzbyqVar);
                            return;
                        }
                    }
                    throw new IllegalArgumentException("Internal Error");
                case 1911491517:
                    if (str.equals("rewarded_interstitial")) {
                        adFormat = AdFormat.REWARDED_INTERSTITIAL;
                        MediationConfiguration mediationConfiguration7 = new MediationConfiguration(adFormat, bundle2);
                        ArrayList arrayList7 = new ArrayList();
                        arrayList7.add(mediationConfiguration7);
                        rtbAdapter.collectSignals(new RtbSignalData((Context) vb7.G(lp4Var), arrayList7, bundle, com.google.android.gms.ads.zzc.zza(zzrVar.zze, zzrVar.zzb, zzrVar.zza)), zzbyqVar);
                        return;
                    }
                    throw new IllegalArgumentException("Internal Error");
                default:
                    throw new IllegalArgumentException("Internal Error");
            }
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Error generating signals for RTB", th);
            zzbwd.zza(lp4Var, th, "adapter.collectSignals");
            x7c.u();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final zzbyu zzf() throws RemoteException {
        return zzbyu.zza(this.zza.getVersionInfo());
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final zzbyu zzg() throws RemoteException {
        return zzbyu.zza(this.zza.getSDKVersionInfo());
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    @Nullable
    public final com.google.android.gms.ads.internal.client.zzea zzh() {
        MediationExtrasReceiver mediationExtrasReceiver = this.zza;
        if (mediationExtrasReceiver instanceof com.google.android.gms.ads.mediation.zza) {
            try {
                return ((com.google.android.gms.ads.mediation.zza) mediationExtrasReceiver).getVideoController();
            } catch (Throwable th) {
                com.google.android.gms.ads.internal.util.client.zzo.zzg("", th);
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zzi(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, lp4 lp4Var, zzbxt zzbxtVar, zzbwm zzbwmVar, com.google.android.gms.ads.internal.client.zzr zzrVar) throws RemoteException {
        try {
            this.zza.loadRtbBannerAd(new MediationBannerAdConfiguration((Context) vb7.G(lp4Var), str, zzv(str2), zzu(zzmVar), zzw(zzmVar), zzmVar.zzk, zzmVar.zzg, zzmVar.zzt, zzx(str2, zzmVar), com.google.android.gms.ads.zzc.zza(zzrVar.zze, zzrVar.zzb, zzrVar.zza), this.zze), new zzbyk(this, zzbxtVar, zzbwmVar));
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Adapter failed to render banner ad.", th);
            zzbwd.zza(lp4Var, th, "adapter.loadRtbBannerAd");
            x7c.u();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zzj(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, lp4 lp4Var, zzbxw zzbxwVar, zzbwm zzbwmVar) throws RemoteException {
        try {
            this.zza.loadRtbInterstitialAd(new MediationInterstitialAdConfiguration((Context) vb7.G(lp4Var), str, zzv(str2), zzu(zzmVar), zzw(zzmVar), zzmVar.zzk, zzmVar.zzg, zzmVar.zzt, zzx(str2, zzmVar), this.zze), new zzbym(this, zzbxwVar, zzbwmVar));
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Adapter failed to render interstitial ad.", th);
            zzbwd.zza(lp4Var, th, "adapter.loadRtbInterstitialAd");
            x7c.u();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final boolean zzk(lp4 lp4Var) throws RemoteException {
        MediationInterstitialAd mediationInterstitialAd = this.zzb;
        if (mediationInterstitialAd == null) {
            return false;
        }
        try {
            mediationInterstitialAd.showAd((Context) vb7.G(lp4Var));
            return true;
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.util.client.zzo.zzg("", th);
            zzbwd.zza(lp4Var, th, "adapter.showRtbInterstitialAd");
            return true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zzl(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, lp4 lp4Var, zzbyc zzbycVar, zzbwm zzbwmVar) throws RemoteException {
        try {
            this.zza.loadRtbRewardedAd(new MediationRewardedAdConfiguration((Context) vb7.G(lp4Var), str, zzv(str2), zzu(zzmVar), zzw(zzmVar), zzmVar.zzk, zzmVar.zzg, zzmVar.zzt, zzx(str2, zzmVar), this.zze), new zzbyr(this, zzbycVar, zzbwmVar));
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Adapter failed to render rewarded ad.", th);
            zzbwd.zza(lp4Var, th, "adapter.loadRtbRewardedAd");
            x7c.u();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final boolean zzm(lp4 lp4Var) throws RemoteException {
        MediationRewardedAd mediationRewardedAd = this.zzc;
        if (mediationRewardedAd == null) {
            return false;
        }
        try {
            mediationRewardedAd.showAd((Context) vb7.G(lp4Var));
            return true;
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.util.client.zzo.zzg("", th);
            zzbwd.zza(lp4Var, th, "adapter.showRtbRewardedAd");
            return true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zzn(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, lp4 lp4Var, zzbxz zzbxzVar, zzbwm zzbwmVar) throws RemoteException {
        zzr(str, str2, zzmVar, lp4Var, zzbxzVar, zzbwmVar, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zzo(String str) {
        this.zze = str;
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zzp(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, lp4 lp4Var, zzbyc zzbycVar, zzbwm zzbwmVar) throws RemoteException {
        try {
            this.zza.loadRtbRewardedInterstitialAd(new MediationRewardedAdConfiguration((Context) vb7.G(lp4Var), str, zzv(str2), zzu(zzmVar), zzw(zzmVar), zzmVar.zzk, zzmVar.zzg, zzmVar.zzt, zzx(str2, zzmVar), this.zze), new zzbyr(this, zzbycVar, zzbwmVar));
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Adapter failed to render rewarded interstitial ad.", th);
            zzbwd.zza(lp4Var, th, "adapter.loadRtbRewardedInterstitialAd");
            x7c.u();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zzq(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, lp4 lp4Var, zzbxt zzbxtVar, zzbwm zzbwmVar, com.google.android.gms.ads.internal.client.zzr zzrVar) throws RemoteException {
        try {
            zzbyl zzbylVar = new zzbyl(this, zzbxtVar, zzbwmVar);
            RtbAdapter rtbAdapter = this.zza;
            zzv(str2);
            zzu(zzmVar);
            zzw(zzmVar);
            Location location = zzmVar.zzk;
            zzx(str2, zzmVar);
            com.google.android.gms.ads.zzc.zza(zzrVar.zze, zzrVar.zzb, zzrVar.zza);
            zzbylVar.onFailure(new AdError(7, rtbAdapter.getClass().getSimpleName().concat(" does not support interscroller ads."), MobileAds.ERROR_DOMAIN));
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Adapter failed to render interscroller ad.", th);
            zzbwd.zza(lp4Var, th, "adapter.loadRtbInterscrollerAd");
            x7c.u();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zzr(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, lp4 lp4Var, zzbxz zzbxzVar, zzbwm zzbwmVar, zzbmv zzbmvVar) throws RemoteException {
        try {
            this.zza.loadRtbNativeAdMapper(new MediationNativeAdConfiguration((Context) vb7.G(lp4Var), str, zzv(str2), zzu(zzmVar), zzw(zzmVar), zzmVar.zzk, zzmVar.zzg, zzmVar.zzt, zzx(str2, zzmVar), this.zze, zzbmvVar), new zzbyn(this, zzbxzVar, zzbwmVar));
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Adapter failed to render native ad.", th);
            zzbwd.zza(lp4Var, th, "adapter.loadRtbNativeAdMapper");
            String message = th.getMessage();
            if (TextUtils.isEmpty(message) || !message.equals("Method is not found")) {
                x7c.u();
                return;
            }
            try {
                this.zza.loadRtbNativeAd(new MediationNativeAdConfiguration((Context) vb7.G(lp4Var), str, zzv(str2), zzu(zzmVar), zzw(zzmVar), zzmVar.zzk, zzmVar.zzg, zzmVar.zzt, zzx(str2, zzmVar), this.zze, zzbmvVar), new zzbyo(this, zzbxzVar, zzbwmVar));
            } catch (Throwable th2) {
                com.google.android.gms.ads.internal.util.client.zzo.zzg("Adapter failed to render native ad.", th2);
                zzbwd.zza(lp4Var, th2, "adapter.loadRtbNativeAd");
                x7c.u();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final void zzs(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, lp4 lp4Var, zzbxq zzbxqVar, zzbwm zzbwmVar) throws RemoteException {
        try {
            this.zza.loadRtbAppOpenAd(new MediationAppOpenAdConfiguration((Context) vb7.G(lp4Var), str, zzv(str2), zzu(zzmVar), zzw(zzmVar), zzmVar.zzk, zzmVar.zzg, zzmVar.zzt, zzx(str2, zzmVar), this.zze), new zzbyp(this, zzbxqVar, zzbwmVar));
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Adapter failed to render app open ad.", th);
            zzbwd.zza(lp4Var, th, "adapter.loadRtbAppOpenAd");
            x7c.u();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbyf
    public final boolean zzt(lp4 lp4Var) throws RemoteException {
        MediationAppOpenAd mediationAppOpenAd = this.zzd;
        if (mediationAppOpenAd == null) {
            return false;
        }
        try {
            mediationAppOpenAd.showAd((Context) vb7.G(lp4Var));
            return true;
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.util.client.zzo.zzg("", th);
            zzbwd.zza(lp4Var, th, "adapter.showRtbAppOpenAd");
            return true;
        }
    }
}
