package com.google.ads.interactivemedia.v3.impl;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.ext.SdkExtensions;
import androidx.annotation.Nullable;
import androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl;
import com.google.ads.interactivemedia.v3.api.Ad;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.ads.interactivemedia.v3.api.AdProgressInfo;
import com.google.ads.interactivemedia.v3.api.AdsRenderingSettings;
import com.google.ads.interactivemedia.v3.api.BaseDisplayContainer;
import com.google.ads.interactivemedia.v3.api.BaseManager;
import com.google.ads.interactivemedia.v3.api.customui.CustomUi;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.google.ads.interactivemedia.v3.impl.data.AdImpl;
import com.google.ads.interactivemedia.v3.impl.data.AdsRenderingSettingsImpl;
import com.google.ads.interactivemedia.v3.internal.zzdy;
import com.google.ads.interactivemedia.v3.internal.zzdz;
import com.google.ads.interactivemedia.v3.internal.zzea;
import com.google.ads.interactivemedia.v3.internal.zzfc;
import com.google.ads.interactivemedia.v3.internal.zzfd;
import com.google.ads.interactivemedia.v3.internal.zzgd;
import com.google.ads.interactivemedia.v3.internal.zzge;
import com.google.ads.interactivemedia.v3.internal.zzps;
import com.google.ads.interactivemedia.v3.internal.zzqx;
import defpackage.ra6;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
class zzbg implements BaseManager, zzdz {
    private final zzbv zza;
    private final String zzb;
    private final List zzc;
    private final zzbq zzd;
    private final Context zze;
    private final zzh zzf;

    @Nullable
    private final zzcu zzg;
    private final zzdp zzh;
    private final zzbl zzi;
    private final zzda zzj;
    private final zzas zzk;

    @Nullable
    private AdImpl zzl;

    @Nullable
    private com.google.ads.interactivemedia.v3.api.zza zzm;

    @Nullable
    private AdProgressInfo zzn;
    private AdsRenderingSettings zzo;
    private boolean zzp;
    private final zzgd zzq;

    @Nullable
    private zzea zzr;
    private zzge zzs;
    private boolean zzt;

    public zzbg(String str, zzbv zzbvVar, zzge zzgeVar, zzdp zzdpVar, BaseDisplayContainer baseDisplayContainer, zzh zzhVar, zzcu zzcuVar, zzbq zzbqVar, ExecutorService executorService, Context context, boolean z) {
        ArrayList arrayList = new ArrayList(1);
        this.zzc = arrayList;
        this.zzp = false;
        this.zzt = false;
        this.zzs = zzgeVar;
        this.zzb = str;
        this.zza = zzbvVar;
        this.zzh = zzdpVar;
        this.zze = context;
        this.zzd = zzbqVar;
        AdsRenderingSettingsImpl adsRenderingSettingsImpl = new AdsRenderingSettingsImpl();
        this.zzo = adsRenderingSettingsImpl;
        zzgd zzgdVar = new zzgd(context, adsRenderingSettingsImpl);
        this.zzq = zzgdVar;
        zzba zzbaVar = (zzba) baseDisplayContainer;
        this.zzi = new zzbl(context, executorService, str, zzbaVar, zzbqVar, zzgdVar, zzbvVar);
        this.zzj = new zzda(context, executorService, str, zzbaVar, zzbqVar, zzgdVar, zzbvVar);
        MeasurementManagerFutures$Api33Ext5JavaImpl measurementManagerFutures$Api33Ext5JavaImplA = null;
        if (Build.VERSION.SDK_INT >= 33 && SdkExtensions.getExtensionVersion(1000000) >= 5) {
            measurementManagerFutures$Api33Ext5JavaImplA = ra6.a(context);
        }
        this.zzk = new zzas(measurementManagerFutures$Api33Ext5JavaImplA, executorService);
        this.zzf = zzhVar;
        zzhVar.zza(z);
        this.zzg = zzcuVar;
        if (zzcuVar != null) {
            zzcuVar.zzf(str);
            arrayList.add(zzcuVar);
            zzbqVar.zza(zzcuVar);
        }
        zzbvVar.zzg(str, JavaScriptMessage.MsgChannel.adsManager, new zzbd(this));
        zzbvVar.zzg(str, JavaScriptMessage.MsgChannel.nativeUi, new zzbf(this));
        zzbvVar.zzg(str, JavaScriptMessage.MsgChannel.videoDisplay1, zzdpVar);
        zzbvVar.zzg(str, JavaScriptMessage.MsgChannel.videoDisplay2, zzdpVar);
        zzbvVar.zzg(str, JavaScriptMessage.MsgChannel.displayContainer, new zzbe(this));
        zzbvVar.zzg(str, JavaScriptMessage.MsgChannel.activityMonitor, zzhVar);
        zzbvVar.zzf(new zzbb(this, zzbvVar));
        Application applicationZzc = zzdy.zzc(context);
        if (applicationZzc != null) {
            zzea zzeaVar = new zzea(applicationZzc);
            this.zzr = zzeaVar;
            zzeaVar.zza(this);
        }
    }

    private final void zza(String str) {
        Context context = this.zze;
        zzbv zzbvVar = this.zza;
        if (zzdy.zza(context, zzbvVar.zza)) {
            this.zzs.zzc();
            zzbvVar.zzj(new JavaScriptMessage(JavaScriptMessage.MsgChannel.userInteraction, JavaScriptMessage.MsgType.focusUiElement, str, null, null));
        }
    }

    private final boolean zzw() {
        return this.zzo.getFocusSkipButtonWhenAvailable();
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public final void addAdErrorListener(AdErrorEvent.AdErrorListener adErrorListener) {
        this.zzd.zza(adErrorListener);
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public final void addAdEventListener(AdEvent.AdEventListener adEventListener) {
        this.zzc.add(adEventListener);
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public void destroy() {
        zzi(JavaScriptMessage.MsgType.destroy);
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public final void focus() {
        zza(this.zzb);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.AdProgressProvider
    public final VideoProgressUpdate getAdProgress() {
        return this.zzp ? VideoProgressUpdate.VIDEO_TIME_NOT_READY : this.zzh.getAdProgress();
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public final AdProgressInfo getAdProgressInfo() {
        return this.zzn;
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public final Ad getCurrentAd() {
        return this.zzl;
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public final void init(AdsRenderingSettings adsRenderingSettings) {
        if (adsRenderingSettings != null) {
            this.zzo = adsRenderingSettings;
            this.zzq.zzb(adsRenderingSettings);
        }
        Map mapZzb = zzb(this.zzo);
        this.zza.zzj(new JavaScriptMessage(JavaScriptMessage.MsgChannel.adsManager, JavaScriptMessage.MsgType.init, this.zzb, mapZzb, null));
        this.zzh.zza();
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public final void removeAdErrorListener(AdErrorEvent.AdErrorListener adErrorListener) {
        this.zzd.zzb(adErrorListener);
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public final void removeAdEventListener(AdEvent.AdEventListener adEventListener) {
        this.zzc.remove(adEventListener);
    }

    public Map zzb(AdsRenderingSettings adsRenderingSettings) {
        HashMap map = new HashMap();
        map.put("adsRenderingSettings", AdsRenderingSettingsImpl.AdsRenderingSettingsData.builder(adsRenderingSettings).build());
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0066  */
    public void zzc(zzbc zzbcVar) {
        AdEvent.AdEventType adEventType = AdEvent.AdEventType.ALL_ADS_COMPLETED;
        JavaScriptMessage.MsgType msgType = JavaScriptMessage.MsgType.activate;
        AdEvent.AdEventType adEventType2 = zzbcVar.zza;
        int iOrdinal = adEventType2.ordinal();
        AdImpl adImpl = zzbcVar.zzb;
        if (iOrdinal == 3) {
            this.zzn = null;
        } else if (iOrdinal == 18) {
            zzfc.zzb("Received unexpected ICON_TAPPED event.");
        } else if (iOrdinal == 25) {
            this.zzn = null;
        } else if (iOrdinal == 28) {
            if (adImpl != null) {
                zzk(adImpl);
            }
            if (zzw()) {
                zza(this.zzb);
            }
        } else if (iOrdinal == 5) {
            this.zzf.zzb();
        } else if (iOrdinal == 6) {
            this.zzf.zzc();
        } else if (iOrdinal == 21) {
            zzk(adImpl);
        } else if (iOrdinal != 22) {
            switch (iOrdinal) {
                case 14:
                    if (zzw()) {
                        zza(this.zzb);
                    }
                    break;
                case 15:
                    this.zzn = null;
                    break;
                case 16:
                    if (adImpl != null) {
                        zzk(adImpl);
                    }
                    if (zzw()) {
                        zza(this.zzb);
                    }
                    break;
            }
        } else {
            this.zzn = zzbcVar.zzf;
        }
        zzk zzkVar = new zzk(adEventType2, this.zzl, zzbcVar.zzc, zzbcVar.zzf, zzbcVar.zzg, (CustomUi) zzbcVar.zze.zzd());
        Iterator it = this.zzc.iterator();
        while (it.hasNext()) {
            ((AdEvent.AdEventListener) it.next()).onAdEvent(zzkVar);
        }
        if (adEventType2 == AdEvent.AdEventType.COMPLETED || adEventType2 == AdEvent.AdEventType.SKIPPED) {
            zzk(null);
        }
    }

    public final zzge zzd() {
        return this.zzs;
    }

    public final boolean zze() {
        return this.zzt;
    }

    public final void zzf(String str, String str2, zzgd zzgdVar) {
        if (!zzps.zzb(str) && !zzps.zzb(str2)) {
            str = this.zzk.zza(Uri.parse(str), Uri.parse(str2), this.zza.zzc().zza()).toString();
        }
        if (zzgdVar.zza(str)) {
            return;
        }
        zzj(JavaScriptMessage.MsgChannel.adsManager, JavaScriptMessage.MsgType.navigationRequestedFailed, zzqx.zzb("url", str));
    }

    public final void zzg(com.google.ads.interactivemedia.v3.api.zza zzaVar) {
        this.zzm = zzaVar;
        AdImpl adImpl = this.zzl;
        if (adImpl != null) {
            adImpl.setAdUi(zzaVar);
        }
    }

    public final zzdp zzh() {
        return this.zzh;
    }

    public final void zzi(JavaScriptMessage.MsgType msgType) {
        this.zza.zzj(new JavaScriptMessage(JavaScriptMessage.MsgChannel.adsManager, msgType, this.zzb, null, null));
    }

    public final void zzj(JavaScriptMessage.MsgChannel msgChannel, JavaScriptMessage.MsgType msgType, Object obj) {
        this.zza.zzj(new JavaScriptMessage(msgChannel, msgType, this.zzb, obj, null));
    }

    public final void zzk(AdImpl adImpl) {
        this.zzl = adImpl;
        if (adImpl != null) {
            adImpl.setAdUi(this.zzm);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzdz
    public final void zzl() {
        this.zza.zzj(new JavaScriptMessage(JavaScriptMessage.MsgChannel.adsManager, JavaScriptMessage.MsgType.appBackgrounding, this.zzb, null, null));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzdz
    public final void zzm() {
        this.zza.zzj(new JavaScriptMessage(JavaScriptMessage.MsgChannel.adsManager, JavaScriptMessage.MsgType.appForegrounding, this.zzb, null, null));
    }

    public final /* synthetic */ void zzn() {
        this.zzp = true;
        zzcu zzcuVar = this.zzg;
        if (zzcuVar != null) {
            zzcuVar.zzg();
        }
        this.zzf.zzc();
        zzea zzeaVar = this.zzr;
        if (zzeaVar != null) {
            zzeaVar.zzb();
        }
        this.zza.zzh(this.zzb);
        this.zzc.clear();
        this.zzd.zzc();
        this.zzh.zzb();
        this.zzs.zzb();
        this.zzs = new zzfd();
    }

    public final /* synthetic */ void zzo(zzj zzjVar) {
        this.zzn = null;
        this.zzd.zzd(zzjVar);
    }

    public final /* synthetic */ zzbv zzp() {
        return this.zza;
    }

    public final /* synthetic */ String zzq() {
        return this.zzb;
    }

    public final /* synthetic */ zzdp zzr() {
        return this.zzh;
    }

    public final /* synthetic */ zzbl zzs() {
        return this.zzi;
    }

    public final /* synthetic */ zzda zzt() {
        return this.zzj;
    }

    public final /* synthetic */ zzgd zzu() {
        return this.zzq;
    }

    public final /* synthetic */ void zzv(boolean z) {
        this.zzt = z;
    }

    @Override // com.google.ads.interactivemedia.v3.api.BaseManager
    public final void init() {
        this.zza.zzj(new JavaScriptMessage(JavaScriptMessage.MsgChannel.adsManager, JavaScriptMessage.MsgType.init, this.zzb, zzb(this.zzo), null));
        this.zzh.zza();
    }
}
