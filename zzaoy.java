package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzaoy {
    public final int zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final int zzi;
    public final int zzj;
    public final int zzk;

    private zzaoy(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        this.zza = i2;
        this.zzb = i3;
        this.zzc = i4;
        this.zzd = i5;
        this.zze = i6;
        this.zzf = i7;
        this.zzg = i8;
        this.zzh = i9;
        this.zzi = i10;
        this.zzj = i11;
        this.zzk = i12;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    public static zzaoy zza(String str) {
        int length;
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i2 = 0;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        int i9 = -1;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        while (true) {
            length = strArrSplit.length;
            if (i2 >= length) {
                break;
            }
            String strZza = zzgvh.zza(strArrSplit[i2].trim());
            switch (strZza.hashCode()) {
                case -1178781136:
                    if (strZza.equals(TtmlNode.ITALIC)) {
                        i9 = i2;
                    }
                    break;
                case -1026963764:
                    if (strZza.equals(TtmlNode.UNDERLINE)) {
                        i10 = i2;
                    }
                    break;
                case -192095652:
                    if (strZza.equals("strikeout")) {
                        i11 = i2;
                    }
                    break;
                case -70925746:
                    if (strZza.equals("primarycolour")) {
                        i5 = i2;
                    }
                    break;
                case 3029637:
                    if (strZza.equals(TtmlNode.BOLD)) {
                        i8 = i2;
                    }
                    break;
                case 3373707:
                    if (strZza.equals("name")) {
                        i3 = i2;
                    }
                    break;
                case 366554320:
                    if (strZza.equals("fontsize")) {
                        i7 = i2;
                    }
                    break;
                case 767321349:
                    if (strZza.equals("borderstyle")) {
                        i12 = i2;
                    }
                    break;
                case 1767875043:
                    if (strZza.equals("alignment")) {
                        i4 = i2;
                    }
                    break;
                case 1988365454:
                    if (strZza.equals("outlinecolour")) {
                        i6 = i2;
                    }
                    break;
            }
            i2++;
        }
        if (i3 != -1) {
            return new zzaoy(i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, length);
        }
        return null;
    }
}
