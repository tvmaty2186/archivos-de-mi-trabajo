package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tiktok.util.TTConst;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzapd {
    private static final Pattern zzd = Pattern.compile("\\s+");
    private static final zzgzl zze = zzgzl.zzj(TTConst.TRACK_TYPE_AUTO, "none");
    private static final zzgzl zzf = zzgzl.zzk("dot", "sesame", "circle");
    private static final zzgzl zzg = zzgzl.zzj("filled", "open");
    private static final zzgzl zzh = zzgzl.zzk("after", "before", "outside");
    public final int zza;
    public final int zzb;
    public final int zzc;

    private zzapd(int i2, int i3, int i4) {
        this.zza = i2;
        this.zzb = i3;
        this.zzc = i4;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004d  */
    /* JADX WARN: Code duplicated, block: B:26:0x007b  */
    @Nullable
    public static zzapd zza(@Nullable String str) {
        int i2;
        if (str == null) {
            return null;
        }
        String strZza = zzgvh.zza(str.trim());
        if (strZza.isEmpty()) {
            return null;
        }
        zzgzl zzgzlVarZzq = zzgzl.zzq(TextUtils.split(strZza, zzd));
        String str2 = (String) zzgzp.zzb(zzhbl.zza(zzh, zzgzlVarZzq), "outside");
        int iHashCode = str2.hashCode();
        int i3 = 1;
        if (iHashCode != -1106037339) {
            if (iHashCode == 92734940 && str2.equals("after")) {
                i2 = 2;
            } else {
                i2 = 1;
            }
        } else if (str2.equals("outside")) {
            i2 = -2;
        } else {
            i2 = 1;
        }
        zzhbk zzhbkVarZza = zzhbl.zza(zze, zzgzlVarZzq);
        int i4 = 0;
        if (zzhbkVarZza.isEmpty()) {
            zzhbk zzhbkVarZza2 = zzhbl.zza(zzg, zzgzlVarZzq);
            zzhbk zzhbkVarZza3 = zzhbl.zza(zzf, zzgzlVarZzq);
            if (zzhbkVarZza2.isEmpty() && zzhbkVarZza3.isEmpty()) {
                i3 = -1;
            } else {
                String str3 = (String) zzgzp.zzb(zzhbkVarZza2, "filled");
                i4 = (str3.hashCode() == 3417674 && str3.equals("open")) ? 2 : 1;
                String str4 = (String) zzgzp.zzb(zzhbkVarZza3, "circle");
                int iHashCode2 = str4.hashCode();
                if (iHashCode2 != -905816648) {
                    if (iHashCode2 == 99657 && str4.equals("dot")) {
                        i3 = 2;
                    }
                } else if (str4.equals("sesame")) {
                    i3 = 3;
                }
            }
        } else {
            String str5 = (String) zzhbkVarZza.iterator().next();
            if (str5.hashCode() == 3387192 && str5.equals("none")) {
                i3 = 0;
            } else {
                i3 = -1;
            }
        }
        return new zzapd(i3, i4, i2);
    }
}
