package com.google.ads.interactivemedia.v3.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Base64;
import android.webkit.WebView;
import com.google.ads.interactivemedia.v3.impl.data.AdViewData;
import com.google.ads.interactivemedia.v3.internal.zzgd;
import defpackage.ij6;
import defpackage.zg0;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ViewConstructor"})
public final class zzu extends WebView {
    private zzu(Context context) {
        super(context);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public static zzu zza(Context context, Function function, zzgd zzgdVar, AdViewData.Type type, String str) {
        zzu zzuVar = new zzu(context);
        zzuVar.getSettings().setJavaScriptEnabled(true);
        zzuVar.getSettings().setSupportMultipleWindows(true);
        zzuVar.setBackgroundColor(0);
        zzuVar.setWebChromeClient(new zzt(context, zzgdVar, function));
        AdViewData.Type type2 = AdViewData.Type.Html;
        int iOrdinal = type.ordinal();
        if (iOrdinal == 0) {
            zzuVar.loadData(Base64.encodeToString(str.getBytes(), 1), "text/html", "base64");
            return zzuVar;
        }
        if (iOrdinal == 2) {
            zzuVar.loadUrl(str);
            return zzuVar;
        }
        String strValueOf = String.valueOf(type);
        zg0.p(ij6.q(new StringBuilder(strValueOf.length() + 41), "AdView type ", strValueOf, " is not valid for a AdWebView"));
        return null;
    }
}
