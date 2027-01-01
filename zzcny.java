package com.google.android.gms.internal.ads;

import android.webkit.WebView;
import androidx.annotation.Nullable;
import androidx.webkit.ProfileStore;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.core.fid.Constants;
import defpackage.bxb;
import defpackage.h88;
import defpackage.mqb;
import defpackage.pqb;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcny {

    @Nullable
    private h88 zza = null;

    public final void zza(WebView webView) {
        if (this.zza != null) {
            try {
                boolean z = mqb.a;
                if (!pqb.j.b()) {
                    throw pqb.a();
                }
                mqb.d(webView).a.setProfile("GMA_WEBVIEW_PROFILE");
                com.google.android.gms.ads.internal.util.zze.zza("WebViewCompat Profile is defined");
            } catch (IllegalStateException e) {
                String strConcat = "WebViewCompat error: ".concat(e.toString());
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi(strConcat);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqb)).booleanValue()) {
                    com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "WebViewCompat.setProfile");
                }
            }
        }
    }

    public final void zzb(zzcoc zzcocVar) {
        ProfileStore profileStore;
        if (!bxb.F("MULTI_PROFILE")) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzd("WebViewFeature.MULTI_PROFILE is not supported");
            return;
        }
        try {
            profileStore = (ProfileStore) zzgdk.zza("androidx.webkit.ProfileStore", Constants.GET_INSTANCE, new zzgdj[0]);
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | IllegalStateException | NoSuchMethodException | InvocationTargetException e) {
            String strValueOf = String.valueOf(e.getMessage());
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzd("Unable to get ProfileStore instance: ".concat(strValueOf));
            try {
                profileStore = (ProfileStore) zzgdk.zza("androidx.webkit.ProfileStore$-CC", Constants.GET_INSTANCE, new zzgdj[0]);
            } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | IllegalStateException | NoSuchMethodException | InvocationTargetException e2) {
                com.google.android.gms.ads.internal.util.client.zzo.zzd("Unable to get ProfileStore instance: ".concat(String.valueOf(e2.getMessage())));
                profileStore = null;
            }
        }
        if (profileStore != null) {
            this.zza = profileStore.getOrCreateProfile("GMA_WEBVIEW_PROFILE");
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqa)).booleanValue()) {
                long jElapsedRealtime = com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - zzcocVar.zza;
                zzeav zzeavVarZza = zzcocVar.zzb.zzd().zza();
                zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, "webview_p_l");
                zzeavVarZza.zzc("webview_p_l", Long.toString(jElapsedRealtime));
                zzeavVarZza.zzd();
                return;
            }
            return;
        }
        int i4 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("WebViewCompat failure: No instance");
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqa)).booleanValue()) {
            zzeav zzeavVarZza2 = zzcocVar.zzb.zzd().zza();
            zzeavVarZza2.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, "webview_p_f");
            zzeavVarZza2.zzc("webview_p_f", "No instance");
            zzeavVarZza2.zzd();
        }
    }
}
