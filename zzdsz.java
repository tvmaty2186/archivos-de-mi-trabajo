package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.tapjoy.TJAdUnitConstants;
import defpackage.qub;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdsz {
    private final zzdxt zza;
    private final zzdwi zzb;
    private ViewTreeObserver.OnScrollChangedListener zzc = null;

    public zzdsz(zzdxt zzdxtVar, zzdwi zzdwiVar) {
        this.zza = zzdxtVar;
        this.zzb = zzdwiVar;
    }

    private static final int zzf(Context context, String str, int i2) {
        try {
            i2 = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
        }
        com.google.android.gms.ads.internal.client.zzay.zza();
        return com.google.android.gms.ads.internal.util.client.zzf.zzE(context, i2);
    }

    public final View zza(@NonNull final View view, @NonNull final WindowManager windowManager) throws zzcmn {
        zzcly zzclyVarZza = this.zza.zza(com.google.android.gms.ads.internal.client.zzr.zzb(), null, null);
        zzclyVarZza.zzE().setVisibility(4);
        zzclyVarZza.zzE().setContentDescription("policy_validator");
        zzclyVarZza.zzab("/sendMessageToSdk", new zzbqs() { // from class: com.google.android.gms.internal.ads.zzdsy
            @Override // com.google.android.gms.internal.ads.zzbqs
            public final /* synthetic */ void zza(Object obj, Map map) {
                this.zza.zzb((zzcly) obj, map);
            }
        });
        zzclyVarZza.zzab("/hideValidatorOverlay", new zzbqs() { // from class: com.google.android.gms.internal.ads.zzdst
            @Override // com.google.android.gms.internal.ads.zzbqs
            public final /* synthetic */ void zza(Object obj, Map map) {
                this.zza.zzc(windowManager, view, (zzcly) obj, map);
            }
        });
        zzclyVarZza.zzab("/open", new zzbrg(null, null, null, null, null, null, null));
        WeakReference weakReference = new WeakReference(zzclyVarZza);
        zzbqs zzbqsVar = new zzbqs() { // from class: com.google.android.gms.internal.ads.zzdsu
            @Override // com.google.android.gms.internal.ads.zzbqs
            public final /* synthetic */ void zza(Object obj, Map map) {
                this.zza.zzd(view, windowManager, (zzcly) obj, map);
            }
        };
        zzdwi zzdwiVar = this.zzb;
        zzdwiVar.zzh(weakReference, "/loadNativeAdPolicyViolations", zzbqsVar);
        zzdwiVar.zzh(new WeakReference(zzclyVarZza), "/showValidatorOverlay", zzdsv.zza);
        return zzclyVarZza.zzE();
    }

    public final /* synthetic */ void zzb(zzcly zzclyVar, Map map) {
        this.zzb.zzf("sendMessageToNativeJs", map);
    }

    public final /* synthetic */ void zzc(WindowManager windowManager, View view, zzcly zzclyVar, Map map) {
        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzd("Hide native ad policy validator overlay.");
        zzclyVar.zzE().setVisibility(8);
        if (zzclyVar.zzE().getWindowToken() != null) {
            windowManager.removeView(zzclyVar.zzE());
        }
        zzclyVar.destroy();
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (this.zzc == null || viewTreeObserver == null || !viewTreeObserver.isAlive()) {
            return;
        }
        viewTreeObserver.removeOnScrollChangedListener(this.zzc);
    }

    public final /* synthetic */ void zzd(final View view, final WindowManager windowManager, zzcly zzclyVar, final Map map) {
        final zzcly zzclyVar2;
        zzclyVar.zzP().zzG(new zzcnv() { // from class: com.google.android.gms.internal.ads.zzdsx
            @Override // com.google.android.gms.internal.ads.zzcnv
            public final /* synthetic */ void zza(boolean z, int i2, String str, String str2) {
                this.zza.zze(map, z, i2, str, str2);
            }
        });
        if (map == null) {
            return;
        }
        Context context = view.getContext();
        int iZzf = zzf(context, (String) map.get("validator_width"), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjD)).intValue());
        int iZzf2 = zzf(context, (String) map.get("validator_height"), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjE)).intValue());
        int iZzf3 = zzf(context, (String) map.get("validator_x"), 0);
        int iZzf4 = zzf(context, (String) map.get("validator_y"), 0);
        zzclyVar.zzaf(zzcoj.zzc(iZzf, iZzf2));
        try {
            zzclyVar.zzD().getSettings().setUseWideViewPort(((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjF)).booleanValue());
            zzclyVar.zzD().getSettings().setLoadWithOverviewMode(((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjG)).booleanValue());
        } catch (NullPointerException unused) {
        }
        final WindowManager.LayoutParams layoutParamsZzk = com.google.android.gms.ads.internal.util.zzbs.zzk();
        layoutParamsZzk.x = iZzf3;
        layoutParamsZzk.y = iZzf4;
        windowManager.updateViewLayout(zzclyVar.zzE(), layoutParamsZzk);
        final String str = (String) map.get(TJAdUnitConstants.String.ORIENTATION);
        Rect rect = new Rect();
        if (view.getGlobalVisibleRect(rect)) {
            final int i2 = (("1".equals(str) || "2".equals(str)) ? rect.bottom : rect.top) - iZzf4;
            zzclyVar2 = zzclyVar;
            this.zzc = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.google.android.gms.internal.ads.zzdsw
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public final /* synthetic */ void onScrollChanged() {
                    Rect rect2 = new Rect();
                    if (view.getGlobalVisibleRect(rect2)) {
                        zzcly zzclyVar3 = zzclyVar2;
                        if (zzclyVar3.zzE().getWindowToken() == null) {
                            return;
                        }
                        int i3 = i2;
                        WindowManager.LayoutParams layoutParams = layoutParamsZzk;
                        String str2 = str;
                        if ("1".equals(str2) || "2".equals(str2)) {
                            layoutParams.y = rect2.bottom - i3;
                        } else {
                            layoutParams.y = rect2.top - i3;
                        }
                        windowManager.updateViewLayout(zzclyVar3.zzE(), layoutParams);
                    }
                }
            };
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                viewTreeObserver.addOnScrollChangedListener(this.zzc);
            }
        } else {
            zzclyVar2 = zzclyVar;
        }
        String str2 = (String) map.get("overlay_url");
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        zzclyVar2.loadUrl(str2);
    }

    public final /* synthetic */ void zze(Map map, boolean z, int i2, String str, String str2) {
        HashMap mapL = qub.l("messageType", "validatorHtmlLoaded");
        mapL.put("id", (String) map.get("id"));
        this.zzb.zzf("sendMessageToNativeJs", mapL);
    }
}
