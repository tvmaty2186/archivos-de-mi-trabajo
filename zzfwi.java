package com.google.android.gms.internal.ads;

import android.webkit.WebView;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfwi {
    private final zzfww zza;
    private final WebView zzb;
    private final List zzc = new ArrayList();
    private final Map zzd = new HashMap();

    @Nullable
    private final String zze;

    @Nullable
    private final String zzf;
    private final zzfwj zzg;

    private zzfwi(zzfww zzfwwVar, WebView webView, String str, List list, @Nullable String str2, @Nullable String str3, zzfwj zzfwjVar, @Nullable zzfwx zzfwxVar) {
        this.zza = zzfwwVar;
        this.zzb = webView;
        this.zzg = zzfwjVar;
        this.zzf = str2;
        this.zze = str3;
    }

    public static zzfwi zza(zzfww zzfwwVar, WebView webView, @Nullable String str, @Nullable String str2) {
        if (str2 != null) {
            zzfyx.zzd(str2, 256, "CustomReferenceData is greater than 256 characters");
        }
        return new zzfwi(zzfwwVar, webView, null, null, str, str2, zzfwj.HTML, null);
    }

    public static zzfwi zzb(zzfww zzfwwVar, WebView webView, @Nullable String str, @Nullable String str2) {
        zzfyx.zzd("", 256, "CustomReferenceData is greater than 256 characters");
        return new zzfwi(zzfwwVar, webView, null, null, str, "", zzfwj.JAVASCRIPT, null);
    }

    public final zzfww zzc() {
        return this.zza;
    }

    public final List zzd() {
        return Collections.unmodifiableList(this.zzc);
    }

    public final Map zze() {
        return Collections.unmodifiableMap(this.zzd);
    }

    public final WebView zzf() {
        return this.zzb;
    }

    @Nullable
    public final String zzg() {
        return this.zzf;
    }

    @Nullable
    public final String zzh() {
        return this.zze;
    }

    public final zzfwj zzi() {
        return this.zzg;
    }
}
