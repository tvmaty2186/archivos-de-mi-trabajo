package com.google.android.gms.ads.internal.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.telephony.TelephonyManager;
import android.webkit.CookieManager;
import android.webkit.WebResourceResponse;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzbiw;
import com.google.android.gms.internal.ads.zzcly;
import com.google.android.gms.internal.ads.zzcmj;
import com.google.android.gms.internal.ads.zzemc;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class zzz {
    public /* synthetic */ zzz(byte[] bArr) {
    }

    @Nullable
    public CookieManager zza(Context context) {
        throw null;
    }

    public zzcmj zzb(zzcly zzclyVar, zzbiq zzbiqVar, boolean z, @Nullable zzemc zzemcVar) {
        throw null;
    }

    public WebResourceResponse zzc(String str, String str2, int i2, String str3, Map map, InputStream inputStream) {
        throw null;
    }

    public zzbiw.zzq zzd(Context context, TelephonyManager telephonyManager) {
        return zzbiw.zzq.ENUM_UNKNOWN;
    }

    public boolean zzf(Context context, String str) {
        return false;
    }

    @Nullable
    public Intent zzg(Activity activity) {
        Intent intent = new Intent();
        intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
        intent.putExtra("app_package", activity.getPackageName());
        intent.putExtra("app_uid", activity.getApplicationInfo().uid);
        return intent;
    }

    public int zzi(AudioManager audioManager) {
        return 0;
    }

    public int zzk(Context context) {
        return ((TelephonyManager) context.getSystemService("phone")).getNetworkType();
    }

    public void zzh(Activity activity) {
    }

    public void zze(Context context, String str, String str2) {
    }
}
