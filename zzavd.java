package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.UnsupportedEncodingException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class zzavd extends zzaua {
    private final Object zza;

    @Nullable
    private final zzauf zzb;

    public zzavd(int i2, String str, zzauf zzaufVar, @Nullable zzaue zzaueVar) {
        super(i2, str, zzaueVar);
        this.zza = new Object();
        this.zzb = zzaufVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaua
    public final zzaug zzr(zzatw zzatwVar) {
        String str;
        String str2;
        try {
            byte[] bArr = zzatwVar.zzb;
            Map map = zzatwVar.zzc;
            String str3 = "ISO-8859-1";
            if (map != null && (str2 = (String) map.get("Content-Type")) != null) {
                String[] strArrSplit = str2.split(";", 0);
                for (int i2 = 1; i2 < strArrSplit.length; i2++) {
                    String[] strArrSplit2 = strArrSplit[i2].trim().split("=", 0);
                    if (strArrSplit2.length == 2 && strArrSplit2[0].equals("charset")) {
                        str3 = strArrSplit2[1];
                        break;
                    }
                }
            }
            str = new String(bArr, str3);
        } catch (UnsupportedEncodingException unused) {
            str = new String(zzatwVar.zzb);
        }
        return zzaug.zza(str, zzaux.zza(zzatwVar));
    }

    @Override // com.google.android.gms.internal.ads.zzaua
    /* JADX INFO: renamed from: zzz, reason: merged with bridge method [inline-methods] */
    public void zzs(String str) {
        zzauf zzaufVar;
        synchronized (this.zza) {
            zzaufVar = this.zzb;
        }
        zzaufVar.zza(str);
    }
}
