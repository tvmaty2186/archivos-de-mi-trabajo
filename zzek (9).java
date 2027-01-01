package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzek implements zzen {

    @Nullable
    private final String zza;
    private final Map zzb;

    public zzek(@Nullable String str) {
        this.zza = str;
        this.zzb = zzgc.zza(Uri.parse(str == null ? "" : str));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzen
    public final boolean zza(zzem zzemVar, Context context, boolean z, boolean z2) {
        String str;
        if (z || !z2 || (str = this.zza) == null || !str.contains("GOOGLE_INSTREAM_VIDEO_NONCE")) {
            return false;
        }
        zzpl zzplVar = zzemVar.zzc;
        if (!zzplVar.zza()) {
            return false;
        }
        List list = (List) zzplVar.zzb();
        String host = Uri.parse(str).getHost();
        if (host == null) {
            return true;
        }
        if (host.startsWith("www.")) {
            host = host.substring(4);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (host.equals((String) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzen
    public final boolean zzb() {
        return zzep.zzb(this.zzb);
    }
}
