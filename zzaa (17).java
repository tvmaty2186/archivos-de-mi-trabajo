package com.google.ads.interactivemedia.v3.impl;

import android.content.Context;
import android.webkit.WebView;
import com.google.ads.interactivemedia.v3.api.AdDisplayContainer;
import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdsRequest;
import com.google.ads.interactivemedia.v3.api.StreamDisplayContainer;
import com.google.ads.interactivemedia.v3.api.StreamRequest;
import com.google.ads.interactivemedia.v3.api.player.ContentProgressProvider;
import com.google.ads.interactivemedia.v3.api.player.PlaybackMeasurementCollector;
import com.google.ads.interactivemedia.v3.impl.data.JavaScriptMsgData;
import com.google.ads.interactivemedia.v3.internal.zzafv;
import com.google.ads.interactivemedia.v3.internal.zzafw;
import com.google.ads.interactivemedia.v3.internal.zzafx;
import com.google.ads.interactivemedia.v3.internal.zzet;
import com.google.ads.interactivemedia.v3.internal.zzeu;
import com.google.ads.interactivemedia.v3.internal.zzfc;
import com.google.ads.interactivemedia.v3.internal.zzpg;
import com.google.ads.interactivemedia.v3.internal.zzpl;
import com.google.ads.interactivemedia.v3.internal.zzts;
import com.google.ads.interactivemedia.v3.internal.zzub;
import defpackage.j2b;
import defpackage.zu5;
import java.util.List;
import java.util.Objects;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzaa implements zzby {
    final /* synthetic */ zzan zza;
    private final WebView zzb;

    public zzaa(zzan zzanVar, WebView webView) {
        Objects.requireNonNull(zzanVar);
        this.zza = zzanVar;
        this.zzb = webView;
    }

    private final Object zzb(String str) {
        zzan zzanVar = this.zza;
        if (zzanVar.zzo().get(str) != null) {
            return ((AdsRequest) zzanVar.zzo().get(str)).getUserRequestContext();
        }
        return zzanVar.zzp().get(str) != null ? ((StreamRequest) zzanVar.zzp().get(str)).getUserRequestContext() : new Object();
    }

    private final void zzc(final String str, zzbh zzbhVar) {
        zu5 zu5VarZzb;
        zzan zzanVar = this.zza;
        final zzafx zzafxVarZzc = zzanVar.zza.zzc(str);
        zzafv zzafvVar = (zzafv) zzafxVarZzc.zzk().zzay();
        zzafv zzafvVarZza = zzafw.zza();
        zzafvVarZza.zzb(System.currentTimeMillis());
        zzafvVar.zzam((zzafw) zzafvVarZza.zzal());
        zzafxVarZzc.zzl(zzafvVar);
        zzpl zzplVarZzm = zzbhVar.zzm();
        zzpl zzplVarZzl = zzbhVar.zzl();
        if (zzplVarZzm.zza() && zzplVarZzl.zza()) {
            PlaybackMeasurementCollector playbackMeasurementCollector = (PlaybackMeasurementCollector) zzplVarZzm.zzb();
            if (zzplVarZzl.zzb() != null) {
                j2b.c();
                return;
            }
            zu5VarZzb = zzts.zzg(playbackMeasurementCollector.zza(null), new zzpg() { // from class: com.google.ads.interactivemedia.v3.impl.zzy
                @Override // com.google.ads.interactivemedia.v3.internal.zzpg
                public final /* synthetic */ Object apply(Object obj) {
                    zzpl zzplVar = (zzpl) obj;
                    if (!zzplVar.zza()) {
                        return null;
                    }
                    zzafx zzafxVar = zzafxVarZzc;
                    com.google.ads.interactivemedia.v3.api.player.zzb zzbVar = (com.google.ads.interactivemedia.v3.api.player.zzb) zzplVar.zzb();
                    zzafv zzafvVarZza2 = zzafw.zza();
                    zzafvVarZza2.zza(zzbVar.zzb());
                    zzafvVarZza2.zzb(zzbVar.zzc());
                    zzafxVar.zzp((zzafw) zzafvVarZza2.zzal());
                    zzafxVar.zzo(zzbVar.zza());
                    return null;
                }
            }, zzanVar.zzs());
        } else {
            zu5VarZzb = zzts.zzb();
        }
        zu5VarZzb.addListener(new Runnable() { // from class: com.google.ads.interactivemedia.v3.impl.zzz
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zza.zza.zze(str);
            }
        }, zzanVar.zzs());
    }

    public final void zza(zzj zzjVar) {
        this.zza.zzn().zzd(zzjVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.ads.interactivemedia.v3.impl.zzby
    public final void zzd(JavaScriptMessage javaScriptMessage) {
        JavaScriptMsgData javaScriptMsgData;
        String strZzd = javaScriptMessage.zzd();
        JavaScriptMessage.MsgType msgTypeZzb = javaScriptMessage.zzb();
        JavaScriptMsgData javaScriptMsgData2 = (JavaScriptMsgData) javaScriptMessage.zzc();
        JavaScriptMessage.MsgType msgType = JavaScriptMessage.MsgType.activate;
        int iOrdinal = msgTypeZzb.ordinal();
        if (iOrdinal == 11) {
            if (javaScriptMsgData2 == null) {
                zza(new zzj(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INTERNAL_ERROR, "adsLoaded message did not contain cue points."), zzb(strZzd)));
                return;
            }
            List<Float> list = javaScriptMsgData2.adCuePoints;
            SortedSet<Float> sortedSet = javaScriptMsgData2.internalCuePoints;
            zzpl zzplVarZzh = zzpl.zzh(javaScriptMsgData2.monitorAppLifecycle);
            zzan zzanVar = this.zza;
            AdDisplayContainer adDisplayContainer = (AdDisplayContainer) zzanVar.zzr();
            AdsRequest adsRequest = (AdsRequest) zzanVar.zzo().get(strZzd);
            if (adsRequest == 0) {
                zzanVar.zzn().zzd(new zzj(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INTERNAL_ERROR, "Request not found for session id: ".concat(String.valueOf(strZzd))), new Object()));
                return;
            }
            ContentProgressProvider contentProgressProvider = adsRequest.getContentProgressProvider();
            AdError adError = null;
            zzbn zzbnVar = contentProgressProvider != null ? new zzbn(contentProgressProvider, 200L) : null;
            zzanVar.zzq().getClass();
            zzanVar.zzq().zzd(adsRequest.getContentUrl());
            if (sortedSet != null && !sortedSet.isEmpty() && zzbnVar == null) {
                adError = new AdError(AdError.AdErrorType.PLAY, AdError.AdErrorCode.PLAYLIST_NO_CONTENT_TRACKING, "Unable to handle cue points, no content progress provider configured.");
            }
            if (adError != null) {
                zzanVar.zzn().zzd(new zzj(adError, adsRequest.getUserRequestContext()));
                return;
            } else {
                zzanVar.zzk(new zzap(zzao.zza(strZzd, zzanVar.zzm(), new zzeu(this.zzb, adDisplayContainer.getAdContainer()), adDisplayContainer, zzbnVar, list, sortedSet, zzanVar.zzq(), new zzbq(zzanVar.zza), zzanVar.zzs(), zzanVar.zzl(), ((Boolean) zzplVarZzh.zzc(Boolean.FALSE)).booleanValue()), adsRequest.getUserRequestContext()));
                zzc(strZzd, (zzbh) adsRequest);
                return;
            }
        }
        if (iOrdinal == 34) {
            zza(new zzj(new AdError(AdError.AdErrorType.LOAD, ((Integer) zzpl.zzh(javaScriptMsgData2.errorCode).zzc(Integer.valueOf(AdError.AdErrorCode.UNKNOWN_ERROR.getErrorNumber()))).intValue(), zzj.zza(javaScriptMsgData2.errorMessage, javaScriptMsgData2.innerError)), zzb(strZzd)));
            return;
        }
        if (iOrdinal != 82) {
            return;
        }
        String str = javaScriptMsgData2.streamId;
        zzpl zzplVarZzh2 = zzpl.zzh(javaScriptMsgData2.monitorAppLifecycle);
        zzan zzanVar2 = this.zza;
        zzanVar2.zzq().getClass();
        StreamDisplayContainer streamDisplayContainer = (StreamDisplayContainer) zzanVar2.zzr();
        StreamRequest streamRequest = (StreamRequest) zzanVar2.zzp().get(strZzd);
        if (streamRequest == 0) {
            zzanVar2.zzn().zzd(new zzj(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INTERNAL_ERROR, "Request not found for session id: ".concat(String.valueOf(strZzd))), new Object()));
            javaScriptMsgData = javaScriptMsgData2;
        } else {
            zzanVar2.zzq().zzd(streamRequest.getContentUrl());
            zzanVar2.zzq().zze(true);
            zzbv zzbvVarZzm = zzanVar2.zzm();
            zzeu zzeuVar = new zzeu(this.zzb, streamDisplayContainer.getAdContainer());
            zzcu zzcuVarZzq = zzanVar2.zzq();
            zzet zzetVar = zzanVar2.zza;
            String manifestSuffix = streamRequest.getManifestSuffix();
            zzbq zzbqVar = new zzbq(zzetVar);
            zzub zzubVarZzs = zzanVar2.zzs();
            Context contextZzl = zzanVar2.zzl();
            zzanVar2.zzk(new zzap(new zzdl(strZzd, zzbvVarZzm, zzeuVar, streamDisplayContainer, new zzdo(strZzd, zzbvVarZzm, zzbqVar, streamDisplayContainer, manifestSuffix, contextZzl), new zzh(strZzd, zzbvVarZzm, streamDisplayContainer.getAdContainer(), zzubVarZzs), zzcuVarZzq, zzbqVar, zzubVarZzs, contextZzl, str, ((Boolean) zzplVarZzh2.zzc(Boolean.FALSE)).booleanValue()), streamRequest.getUserRequestContext()));
            zzc(strZzd, (zzbh) streamRequest);
            javaScriptMsgData = javaScriptMsgData2;
        }
        zzfc.zza("Stream initialized with streamId: ".concat(String.valueOf(javaScriptMsgData.streamId)));
    }
}
