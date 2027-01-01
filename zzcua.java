package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import androidx.annotation.Nullable;
import defpackage.l2c;
import defpackage.v10;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcua implements zzcsy {

    @Nullable
    private final CookieManager zza;

    public zzcua(Context context) {
        this.zza = com.google.android.gms.ads.internal.zzt.zzf().zza(context);
    }

    @Override // com.google.android.gms.internal.ads.zzcsy
    public final void zza(Map map) {
        CookieManager cookieManager = this.zza;
        if (cookieManager == null) {
            return;
        }
        if (((String) map.get("clear")) == null) {
            String str = (String) map.get("cookie");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            cookieManager.setCookie((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbH), str);
            return;
        }
        String str2 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbH);
        String cookie = cookieManager.getCookie(str2);
        if (cookie != null) {
            List listZzg = zzgwo.zza(zzgvn.zzd(';')).zzg(cookie);
            for (int i2 = 0; i2 < listZzg.size(); i2++) {
                Iterator it = zzgwo.zza(zzgvn.zzd('=')).zzf((String) listZzg.get(i2)).iterator();
                it.getClass();
                if (!it.hasNext()) {
                    l2c.i(v10.i(new StringBuilder(String.valueOf(0).length() + 70), "position (0) must be less than the number of elements that remained (", 0, ")"));
                    return;
                }
                cookieManager.setCookie(str2, String.valueOf((String) it.next()).concat(String.valueOf((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbr))));
            }
        }
    }
}
