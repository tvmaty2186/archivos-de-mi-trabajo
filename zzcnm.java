package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class zzcnm extends zzcmj {
    public zzcnm(zzcly zzclyVar, zzbiq zzbiqVar, boolean z, @Nullable zzemc zzemcVar) {
        super(zzclyVar, zzbiqVar, z, new zzbzj(zzclyVar, zzclyVar.zzK(), new zzbiy(zzclyVar.getContext())), null, zzemcVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final WebResourceResponse zzac(WebView webView, String str, @Nullable Map map) {
        String str2;
        if (!(webView instanceof zzcly)) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Tried to intercept request from a WebView that wasn't an AdWebView.");
            return null;
        }
        zzcly zzclyVar = (zzcly) webView;
        zzcer zzcerVar = this.zzb;
        if (zzcerVar != null) {
            zzcerVar.zze(str, map, 1);
        }
        zzgcc.zza();
        zzgch zzgchVar = zzgch.zza;
        if (!"mraid.js".equalsIgnoreCase(Uri.parse(str).getLastPathSegment())) {
            if (map == null) {
                map = Collections.EMPTY_MAP;
            }
            return zzL(str, map);
        }
        if (zzclyVar.zzP() != null) {
            zzclyVar.zzP().zzN();
        }
        if (zzclyVar.zzN().zzg()) {
            str2 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzaI);
        } else if (zzclyVar.zzW()) {
            str2 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzaH);
        } else {
            str2 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzaG);
        }
        com.google.android.gms.ads.internal.zzt.zzc();
        return com.google.android.gms.ads.internal.util.zzs.zzz(zzclyVar.getContext(), zzclyVar.zzs().afmaVersion, str2);
    }
}
