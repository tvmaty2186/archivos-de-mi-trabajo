package com.google.ads.interactivemedia.v3.impl.data;

import androidx.annotation.NonNull;
import com.google.ads.interactivemedia.v3.internal.zzpa;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@zzpa(zza = AutoValue_IconClickFallbackImageMsgData.class)
public abstract class IconClickFallbackImageMsgData {
    @NonNull
    public static IconClickFallbackImageMsgData create(int i2, int i3, @NonNull String str, @NonNull String str2, @NonNull String str3) {
        return new AutoValue_IconClickFallbackImageMsgData(i2, i3, str, str2, str3);
    }

    @NonNull
    public abstract String alternateText();

    @NonNull
    public abstract String creativeType();

    @NonNull
    public String getAlternateText() {
        return alternateText();
    }

    @NonNull
    public String getCreativeType() {
        return creativeType();
    }

    public int getHeight() {
        return height();
    }

    @NonNull
    public String getResourceUri() {
        return imageUrl();
    }

    public int getWidth() {
        return width();
    }

    public abstract int height();

    @NonNull
    public abstract String imageUrl();

    @NonNull
    public final String toString() {
        int iWidth = width();
        int iHeight = height();
        String strImageUrl = imageUrl();
        String strAlternateText = alternateText();
        String strCreativeType = creativeType();
        int length = String.valueOf(iWidth).length();
        int length2 = String.valueOf(iHeight).length();
        int length3 = String.valueOf(strImageUrl).length();
        StringBuilder sb = new StringBuilder(length + 46 + length2 + 11 + length3 + 16 + String.valueOf(strAlternateText).length() + 15 + String.valueOf(strCreativeType).length() + 1);
        v10.p(iWidth, iHeight, "IconClickFallbackImageMsgData [width=", ", height=", sb);
        dv9.x(sb, ", imageUrl=", strImageUrl, ", alternateText=", strAlternateText);
        return ij6.q(sb, ", creativeType=", strCreativeType, "]");
    }

    public abstract int width();
}
