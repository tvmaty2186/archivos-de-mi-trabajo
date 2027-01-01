package com.google.android.gms.internal.ads;

import android.util.Base64;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaic {
    public static final /* synthetic */ int zza = 0;
    private static final zzhcn zzb = zzhcn.zzb(0, 2, 1);
    private static final zzhcn zzc = zzhcn.zzc(0, 2, 1, 3, 4);
    private static final zzhcn zzd = zzhcn.zzd(0, 2, 1, 5, 3, 4);
    private static final zzhcn zze = zzhcn.zze(0, 2, 1, 6, 5, 3, 4);
    private static final zzhcn zzf = zzhcn.zze(0, 2, 1, 7, 5, 6, 3, 4);

    @Nullable
    public static zzhcn zza(int i2) {
        if (i2 == 3) {
            return zzb;
        }
        if (i2 == 5) {
            return zzc;
        }
        if (i2 == 6) {
            return zzd;
        }
        if (i2 == 7) {
            return zze;
        }
        if (i2 != 8) {
            return null;
        }
        return zzf;
    }

    @Nullable
    public static zzap zzb(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            String str = (String) list.get(i2);
            String str2 = zzfq.zza;
            String[] strArrSplit = str.split("=", 2);
            if (strArrSplit.length != 2) {
                zzeh.zzc("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (strArrSplit[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(zzaju.zzb(new zzey(Base64.decode(strArrSplit[1], 0))));
                } catch (RuntimeException e) {
                    zzeh.zzd("VorbisUtil", "Failed to parse vorbis picture", e);
                }
            } else {
                arrayList.add(new zzakq(strArrSplit[0], strArrSplit[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new zzap(arrayList);
    }
}
