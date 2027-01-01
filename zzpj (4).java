package com.google.ads.interactivemedia.v3.internal;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzpj {
    private final String zza;
    private final zzpi zzb;
    private zzpi zzc;

    public /* synthetic */ zzpj(String str, byte[] bArr) {
        zzpi zzpiVar = new zzpi();
        this.zzb = zzpiVar;
        this.zzc = zzpiVar;
        str.getClass();
        this.zza = str;
    }

    private final zzpi zzc() {
        zzpi zzpiVar = new zzpi();
        this.zzc.zzc = zzpiVar;
        this.zzc = zzpiVar;
        return zzpiVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.zza);
        sb.append('{');
        zzpi zzpiVar = this.zzb.zzc;
        String str = "";
        while (zzpiVar != null) {
            Object obj = zzpiVar.zzb;
            sb.append(str);
            String str2 = zzpiVar.zza;
            if (str2 != null) {
                sb.append(str2);
                sb.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            zzpiVar = zzpiVar.zzc;
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }

    public final zzpj zza(String str, Object obj) {
        zzpi zzpiVarZzc = zzc();
        zzpiVarZzc.zzb = obj;
        zzpiVarZzc.zza = "consentKeyTypes";
        return this;
    }

    public final zzpj zzb(Object obj) {
        zzc().zzb = obj;
        return this;
    }
}
