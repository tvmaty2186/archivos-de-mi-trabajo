package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public interface zzemt {
    boolean zza(Context context);

    @Nullable
    String zzb(Context context);

    @Nullable
    zzemy zzc(String str, WebView webView, String str2, String str3, @Nullable String str4, String str5, zzemv zzemvVar, zzemu zzemuVar, @Nullable String str6);

    void zzd(zzfwg zzfwgVar);

    void zze(zzfwg zzfwgVar);

    void zzf(zzfwg zzfwgVar, View view);

    void zzg(zzfwg zzfwgVar, View view);

    @Nullable
    zzfwu zzh(VersionInfoParcel versionInfoParcel, WebView webView, boolean z);

    void zzi(zzfwu zzfwuVar, zzfwt zzfwtVar);

    void zzj(zzfwu zzfwuVar, View view);
}
