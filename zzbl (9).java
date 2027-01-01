package com.google.ads.interactivemedia.v3.impl;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.CompanionAdSlot;
import com.google.ads.interactivemedia.v3.impl.data.AdViewData;
import com.google.ads.interactivemedia.v3.impl.data.CompanionData;
import com.google.ads.interactivemedia.v3.impl.data.ImageSize;
import com.google.ads.interactivemedia.v3.impl.data.JavaScriptMsgData;
import com.google.ads.interactivemedia.v3.internal.zzes;
import com.google.ads.interactivemedia.v3.internal.zzfc;
import com.google.ads.interactivemedia.v3.internal.zzgd;
import com.google.ads.interactivemedia.v3.internal.zzpl;
import com.google.ads.interactivemedia.v3.internal.zzqx;
import com.google.ads.interactivemedia.v3.internal.zzrh;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzbl {
    final zzes zza;
    private final zzba zzb;
    private final zzbq zzc;
    private final zzbz zzd;
    private final String zze;
    private final zzgd zzf;
    private final DisplayMetrics zzg;

    public zzbl(Context context, ExecutorService executorService, String str, zzba zzbaVar, zzbq zzbqVar, zzgd zzgdVar, zzbz zzbzVar) {
        this.zzf = zzgdVar;
        this.zzc = zzbqVar;
        this.zzb = zzbaVar;
        this.zzd = zzbzVar;
        this.zze = str;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.zzg = displayMetrics;
        this.zza = new zzes(executorService, displayMetrics.density);
    }

    private final void zzd() {
        this.zzc.zzd(new zzj(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INTERNAL_ERROR, "Unable to parse companion information.")));
    }

    public final void zza(@Nullable JavaScriptMsgData javaScriptMsgData) {
        Map<String, CompanionData> map;
        zzpl zzplVarZzg;
        if (javaScriptMsgData == null || (map = javaScriptMsgData.companions) == null) {
            zzd();
            return;
        }
        zzba zzbaVar = this.zzb;
        Set<String> setKeySet = map.keySet();
        HashMap mapZza = zzrh.zza(setKeySet.size());
        for (String str : setKeySet) {
            CompanionAdSlot companionAdSlot = (CompanionAdSlot) zzbaVar.zza().get(str);
            ViewGroup container = companionAdSlot != null ? companionAdSlot.getContainer() : null;
            if (container != null) {
                mapZza.put(str, container);
            } else {
                zzd();
            }
        }
        for (String str2 : mapZza.keySet()) {
            ViewGroup viewGroup = (ViewGroup) mapZza.get(str2);
            final CompanionData companionData = map.get(str2);
            CompanionAdSlot companionAdSlot2 = (CompanionAdSlot) zzbaVar.zza().get(str2);
            viewGroup.removeAllViews();
            zzbi zzbiVar = (zzbi) companionAdSlot2;
            final List listZzk = zzbiVar.zzk();
            AdViewData.Type type = AdViewData.Type.Html;
            int iOrdinal = companionData.type().ordinal();
            if (iOrdinal != 0) {
                final boolean z = true;
                if (iOrdinal == 1) {
                    Context context = viewGroup.getContext();
                    zzes zzesVar = this.zza;
                    String strSrc = companionData.src();
                    ImageSize imageSize = (ImageSize) ImageSize.createFromVastSizeString(companionData.size()).zzd();
                    if (imageSize == null) {
                        this.zzc.zzd(new zzj(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INTERNAL_ERROR, "Unable to parse companion size.")));
                        zzplVarZzg = zzpl.zzf();
                    } else {
                        Task taskZza = zzesVar.zza(strSrc, imageSize);
                        Function function = new Function() { // from class: com.google.ads.interactivemedia.v3.impl.zzbk
                            @Override // java.util.function.Function
                            public final /* synthetic */ Object apply(Object obj) {
                                this.zza.zzb(z, companionData, listZzk, (Void) obj);
                                return null;
                            }
                        };
                        final String strCompanionId = companionData.companionId();
                        zzplVarZzg = zzpl.zzg(zzm.zza(context, taskZza, function, new Function() { // from class: com.google.ads.interactivemedia.v3.impl.zzbj
                            @Override // java.util.function.Function
                            public final /* synthetic */ Object apply(Object obj) {
                                this.zza.zzc(strCompanionId, (Void) obj);
                                return null;
                            }
                        }));
                    }
                    View view = (View) zzplVarZzg.zzd();
                    if (view != null) {
                        String str3 = this.zze;
                        view.setTag(str3);
                        zzbiVar.zzg(str3);
                        viewGroup.addView(view);
                    }
                } else if (iOrdinal != 2) {
                }
            }
            final boolean z2 = false;
            zzu zzuVarZza = zzu.zza(viewGroup.getContext(), new Function() { // from class: com.google.ads.interactivemedia.v3.impl.zzbk
                @Override // java.util.function.Function
                public final /* synthetic */ Object apply(Object obj) {
                    this.zza.zzb(z2, companionData, listZzk, (Void) obj);
                    return null;
                }
            }, this.zzf, companionData.type(), companionData.src());
            double dCompanionScaleTolerance = companionData.companionScaleTolerance();
            String str4 = this.zze;
            zzuVarZza.setTag(str4);
            zzbiVar.zzg(str4);
            DisplayMetrics displayMetrics = this.zzg;
            zzbiVar.zzh(displayMetrics.density);
            if (zzbiVar.zza == -2 && zzbiVar.zzb == -2) {
                viewGroup.addView(zzuVarZza);
            } else {
                int iZzc = zzbiVar.zzc(dCompanionScaleTolerance);
                int iZzf = zzbiVar.zzf(dCompanionScaleTolerance);
                int iZzb = zzbiVar.zzb();
                int iZze = zzbiVar.zze();
                if ((iZzc > iZzb || iZzf > iZze) && iZzb != -2 && iZze != -2) {
                    zzfc.zzd("Slot size is too large for companion container.");
                } else if (iZzc > displayMetrics.widthPixels || iZzf > displayMetrics.heightPixels) {
                    zzfc.zzd("Slot size is too large for device container.");
                } else {
                    FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
                    frameLayout.addView(zzuVarZza, new FrameLayout.LayoutParams(iZzc, iZzf, 17));
                    viewGroup.addView(frameLayout);
                }
            }
        }
    }

    public final /* synthetic */ Void zzb(boolean z, CompanionData companionData, List list, Void r4) {
        if (z && !this.zzf.zza(companionData.clickThroughUrl())) {
            zzfc.zzd("The click was ignored because no browser was available.");
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((CompanionAdSlot.ClickListener) it.next()).onCompanionAdClick();
        }
        return null;
    }

    public final /* synthetic */ Void zzc(String str, Void r8) {
        this.zzd.zzj(new JavaScriptMessage(JavaScriptMessage.MsgChannel.displayContainer, JavaScriptMessage.MsgType.companionView, this.zze, zzqx.zzb("companionId", str), null));
        return null;
    }
}
