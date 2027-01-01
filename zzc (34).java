package com.google.ads.interactivemedia.omid.library.adsession;

import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.internal.zzdd;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzc {
    private final zzl zza;
    private final WebView zzb;
    private final List zzc = new ArrayList();
    private final Map zzd = new HashMap();

    @Nullable
    private final String zze;

    @Nullable
    private final String zzf;
    private final zzd zzg;

    private zzc(zzl zzlVar, WebView webView, String str, List list, @Nullable String str2, @Nullable String str3, zzd zzdVar) {
        this.zza = zzlVar;
        this.zzb = webView;
        this.zzg = zzdVar;
        this.zzf = str2;
        this.zze = str3;
    }

    public static zzc zza(zzl zzlVar, WebView webView, @Nullable String str, @Nullable String str2) {
        zzdd.zzb(webView, "WebView is null");
        if (str2 == null || str2.length() <= 256) {
            return new zzc(zzlVar, webView, null, null, str, str2, zzd.JAVASCRIPT);
        }
        zg0.p("CustomReferenceData is greater than 256 characters");
        return null;
    }

    public final zzl zzb() {
        return this.zza;
    }

    public final List zzc() {
        return Collections.unmodifiableList(this.zzc);
    }

    public final Map zzd() {
        return Collections.unmodifiableMap(this.zzd);
    }

    public final WebView zze() {
        return this.zzb;
    }

    @Nullable
    public final String zzf() {
        return this.zzf;
    }

    @Nullable
    public final String zzg() {
        return this.zze;
    }

    public final zzd zzh() {
        return this.zzg;
    }
}
