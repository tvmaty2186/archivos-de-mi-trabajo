package com.google.ads.interactivemedia.v3.impl.data;

import androidx.annotation.NonNull;
import com.google.ads.interactivemedia.v3.internal.zzpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ImageSize {
    @NonNull
    public static ImageSize create(int i2, int i3) {
        return new AutoValue_ImageSize(i2, i3);
    }

    public static zzpl<ImageSize> createFromVastSizeString(String str) {
        if (str == null) {
            return zzpl.zzf();
        }
        String[] strArrSplit = str.split("x", -1);
        if (strArrSplit.length != 2) {
            return zzpl.zzg(create(0, 0));
        }
        try {
            return zzpl.zzg(create(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1])));
        } catch (NumberFormatException unused) {
            return zzpl.zzg(create(0, 0));
        }
    }

    public abstract int height();

    public abstract int width();
}
