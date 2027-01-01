package com.google.android.gms.internal.ads;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzahh {
    private static final Pattern zzc = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public int zza = -1;
    public int zzb = -1;

    private final boolean zzc(String str) {
        Matcher matcher = zzc.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String strGroup = matcher.group(1);
            String str2 = zzfq.zza;
            int i2 = Integer.parseInt(strGroup, 16);
            int i3 = Integer.parseInt(matcher.group(2), 16);
            if (i2 <= 0 && i3 <= 0) {
                return false;
            }
            this.zza = i2;
            this.zzb = i3;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public final boolean zza(zzap zzapVar) {
        zzgzb zzgzbVarZze = zzapVar.zze(zzaka.class, zzahg.zza);
        int size = zzgzbVarZze.size();
        int i2 = 0;
        while (i2 < size) {
            boolean zZzc = zzc(((zzaka) zzgzbVarZze.get(i2)).zzc);
            i2++;
            if (zZzc) {
                return true;
            }
        }
        zzgzb zzgzbVarZze2 = zzapVar.zze(zzaki.class, zzahf.zza);
        int size2 = zzgzbVarZze2.size();
        int i3 = 0;
        while (i3 < size2) {
            boolean zZzc2 = zzc(((zzaki) zzgzbVarZze2.get(i3)).zzc);
            i3++;
            if (zZzc2) {
                return true;
            }
        }
        return false;
    }

    public final boolean zzb() {
        return (this.zza == -1 || this.zzb == -1) ? false : true;
    }
}
