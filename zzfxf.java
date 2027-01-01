package com.google.android.gms.internal.ads;

import android.webkit.WebView;
import androidx.annotation.NonNull;
import defpackage.bxb;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfxf {
    public static boolean zza(@NonNull WebView webView) {
        try {
            if (!bxb.F("WEB_MESSAGE_LISTENER") || !zzfxb.zza(zzfxw.zza().zzb()).zzb()) {
                return false;
            }
            zzfxe.zza(webView);
            return true;
        } catch (Exception e) {
            zzfyu.zza("Error during initialization of AttestationMessageListener", e);
            return false;
        } catch (NoClassDefFoundError unused) {
            zzfwc.zza.getClass();
            return false;
        }
    }
}
