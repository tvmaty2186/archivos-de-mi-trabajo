package com.google.ads.interactivemedia.v3.impl;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdSlot;
import com.google.ads.interactivemedia.v3.impl.data.AdViewData;
import com.google.ads.interactivemedia.v3.impl.data.ImageSize;
import com.google.ads.interactivemedia.v3.impl.data.JavaScriptMsgData;
import com.google.ads.interactivemedia.v3.impl.data.PauseAdData;
import com.google.ads.interactivemedia.v3.internal.zzes;
import com.google.ads.interactivemedia.v3.internal.zzfc;
import com.google.ads.interactivemedia.v3.internal.zzgd;
import com.google.ads.interactivemedia.v3.internal.zzqx;
import java.util.concurrent.ExecutorService;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzda {
    private final zzgd zza;
    private final zzbz zzb;
    private final String zzc;
    private final zzba zzd;
    private final zzbq zze;
    private final ExecutorService zzf;
    private final DisplayMetrics zzg;

    public zzda(Context context, ExecutorService executorService, String str, zzba zzbaVar, zzbq zzbqVar, zzgd zzgdVar, zzbz zzbzVar) {
        this.zzf = executorService;
        this.zzc = str;
        this.zzd = zzbaVar;
        this.zze = zzbqVar;
        this.zza = zzgdVar;
        this.zzb = zzbzVar;
        this.zzg = context.getResources().getDisplayMetrics();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzg, reason: merged with bridge method [inline-methods] */
    public final void zze(String str, JavaScriptMessage.MsgType msgType) {
        this.zzb.zzj(new JavaScriptMessage(JavaScriptMessage.MsgChannel.displayContainer, msgType, this.zzc, zzqx.zzb("pauseAdId", str), null));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0092  */
    public final void zza(@Nullable JavaScriptMsgData javaScriptMsgData) {
        int iZzc;
        int iZzb;
        AdSlot pauseAdSlot = this.zzd.getPauseAdSlot();
        if (pauseAdSlot == null) {
            this.zze.zzd(new zzj(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INTERNAL_ERROR, "No pause ad slot in display container.")));
            return;
        }
        if (javaScriptMsgData == null || javaScriptMsgData.pauseAdData == null) {
            this.zze.zzd(new zzj(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INTERNAL_ERROR, "No data in pause ad message.")));
            return;
        }
        ViewGroup container = pauseAdSlot.getContainer();
        final PauseAdData pauseAdData = javaScriptMsgData.pauseAdData;
        zzr zzrVar = (zzr) pauseAdSlot;
        AdViewData.Type type = pauseAdData.type();
        if (type == null) {
            this.zze.zzd(new zzj(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INTERNAL_ERROR, "No resource type in pause ad message.")));
            return;
        }
        int iOrdinal = type.ordinal();
        if (iOrdinal == 0) {
            zzu zzuVarZza = zzu.zza(container.getContext(), new Function() { // from class: com.google.ads.interactivemedia.v3.impl.zzcz
                @Override // java.util.function.Function
                public final /* synthetic */ Object apply(Object obj) {
                    this.zza.zzc(pauseAdData, (Void) obj);
                    return null;
                }
            }, this.zza, pauseAdData.type(), pauseAdData.src());
            double dScaleTolerance = pauseAdData.scaleTolerance();
            String str = this.zzc;
            zzuVarZza.setTag(str);
            zzrVar.zzg(str);
            DisplayMetrics displayMetrics = this.zzg;
            zzrVar.zzh(displayMetrics.density);
            iZzc = zzrVar.zzc(dScaleTolerance);
            int iZzf = zzrVar.zzf(dScaleTolerance);
            iZzb = zzrVar.zzb();
            int iZze = zzrVar.zze();
            if ((iZzc <= iZzb || iZzf > iZze) && iZzb != -2 && iZze != -2) {
                zzfc.zzd("Slot size is too large for pause ad container.");
            } else if (iZzc > displayMetrics.widthPixels || iZzf > displayMetrics.heightPixels) {
                zzfc.zzd("Slot size is too large for device container.");
            } else {
                FrameLayout frameLayout = new FrameLayout(container.getContext());
                frameLayout.addView(zzuVarZza, new FrameLayout.LayoutParams(iZzc, iZzf, 17));
                container.addView(frameLayout);
            }
        } else if (iOrdinal == 1) {
            zzm zzmVarZza = zzm.zza(container.getContext(), new zzes(this.zzf, this.zzg.density).zza(pauseAdData.src(), ImageSize.create(pauseAdData.width(), pauseAdData.height())), new Function() { // from class: com.google.ads.interactivemedia.v3.impl.zzcx
                @Override // java.util.function.Function
                public final /* synthetic */ Object apply(Object obj) {
                    this.zza.zzd(pauseAdData, (Void) obj);
                    return null;
                }
            }, zzcy.zza);
            String str2 = this.zzc;
            zzmVarZza.setTag(str2);
            zzrVar.zzg(str2);
            container.addView(zzmVarZza);
        } else if (iOrdinal == 2) {
            zzu zzuVarZza2 = zzu.zza(container.getContext(), new Function() { // from class: com.google.ads.interactivemedia.v3.impl.zzcz
                @Override // java.util.function.Function
                public final /* synthetic */ Object apply(Object obj) {
                    this.zza.zzc(pauseAdData, (Void) obj);
                    return null;
                }
            }, this.zza, pauseAdData.type(), pauseAdData.src());
            double dScaleTolerance2 = pauseAdData.scaleTolerance();
            String str3 = this.zzc;
            zzuVarZza2.setTag(str3);
            zzrVar.zzg(str3);
            DisplayMetrics displayMetrics2 = this.zzg;
            zzrVar.zzh(displayMetrics2.density);
            iZzc = zzrVar.zzc(dScaleTolerance2);
            int iZzf2 = zzrVar.zzf(dScaleTolerance2);
            iZzb = zzrVar.zzb();
            int iZze2 = zzrVar.zze();
            if (iZzc <= iZzb) {
                zzfc.zzd("Slot size is too large for pause ad container.");
            } else {
                zzfc.zzd("Slot size is too large for pause ad container.");
            }
        }
        double dFadeDuration = pauseAdData.fadeDuration();
        container.setAlpha(0.0f);
        container.setVisibility(0);
        container.setBackgroundColor(0);
        container.setBackgroundColor(0);
        if (dFadeDuration > 0.0d) {
            container.animate().alpha(1.0f).setDuration((int) dFadeDuration).setListener(new zzcv(this));
        } else {
            container.setAlpha(1.0f);
            zze(this.zzc, JavaScriptMessage.MsgType.pauseAdView);
        }
    }

    public final void zzb(@Nullable JavaScriptMsgData javaScriptMsgData) {
        zzba zzbaVar = this.zzd;
        if (zzbaVar.getPauseAdSlot() == null) {
            return;
        }
        if (javaScriptMsgData == null || javaScriptMsgData.pauseAdHideData == null) {
            this.zze.zzd(new zzj(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INTERNAL_ERROR, "No data in pause ad hide message.")));
            return;
        }
        ViewGroup container = zzbaVar.getPauseAdSlot().getContainer();
        double dFadeDuration = javaScriptMsgData.pauseAdHideData.fadeDuration();
        if (dFadeDuration > 0.0d) {
            container.animate().alpha(0.0f).setDuration((int) dFadeDuration).setInterpolator(new AccelerateInterpolator()).setListener(new zzcw(this, container)).start();
        } else {
            container.setVisibility(8);
            container.removeAllViews();
        }
    }

    public final /* synthetic */ Void zzc(PauseAdData pauseAdData, Void r2) {
        zze(pauseAdData.pauseAdId(), JavaScriptMessage.MsgType.click);
        return null;
    }

    public final /* synthetic */ Void zzd(PauseAdData pauseAdData, Void r2) {
        zze(pauseAdData.pauseAdId(), JavaScriptMessage.MsgType.click);
        return null;
    }

    public final /* synthetic */ String zzf() {
        return this.zzc;
    }
}
