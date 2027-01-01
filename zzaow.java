package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzaow {
    public final int zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;

    private zzaow(int i2, int i3, int i4, int i5, int i6, int i7) {
        this.zza = i2;
        this.zzb = i3;
        this.zzc = i4;
        this.zzd = i5;
        this.zze = i6;
        this.zzf = i7;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    public static zzaow zza(String str) {
        int length;
        zzgvz.zza(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i2 = 0;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        while (true) {
            length = strArrSplit.length;
            if (i2 >= length) {
                break;
            }
            String strZza = zzgvh.zza(strArrSplit[i2].trim());
            switch (strZza.hashCode()) {
                case 100571:
                    if (strZza.equals(TtmlNode.END)) {
                        i5 = i2;
                    }
                    break;
                case 3556653:
                    if (strZza.equals("text")) {
                        i7 = i2;
                    }
                    break;
                case 102749521:
                    if (strZza.equals("layer")) {
                        i3 = i2;
                    }
                    break;
                case 109757538:
                    if (strZza.equals("start")) {
                        i4 = i2;
                    }
                    break;
                case 109780401:
                    if (strZza.equals("style")) {
                        i6 = i2;
                    }
                    break;
            }
            i2++;
        }
        if (i4 == -1 || i5 == -1 || i7 == -1) {
            return null;
        }
        return new zzaow(i3, i4, i5, i6, i7, length);
    }
}
