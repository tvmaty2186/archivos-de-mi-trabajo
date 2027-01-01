package com.google.ads.interactivemedia.v3.impl.data;

import defpackage.do3;
import defpackage.dv9;
import defpackage.j2b;
import defpackage.v10;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_IconData extends IconData {
    private final String alternateText;
    private final int duration;
    private final List<IconClickFallbackImageMsgData> fallbackImages;
    private final int height;
    private final int id;
    private final String imageUrl;
    private final int offset;
    private final double pixelRatio;
    private final int width;
    private final String xPosition;
    private final String yPosition;

    public AutoValue_IconData(int i2, int i3, int i4, double d, String str, String str2, int i5, int i6, String str3, String str4, List<IconClickFallbackImageMsgData> list) {
        this.id = i2;
        this.width = i3;
        this.height = i4;
        this.pixelRatio = d;
        if (str == null) {
            j2b.o("Null xPosition");
            throw null;
        }
        this.xPosition = str;
        if (str2 == null) {
            j2b.o("Null yPosition");
            throw null;
        }
        this.yPosition = str2;
        this.offset = i5;
        this.duration = i6;
        if (str3 == null) {
            j2b.o("Null imageUrl");
            throw null;
        }
        this.imageUrl = str3;
        if (str4 == null) {
            j2b.o("Null alternateText");
            throw null;
        }
        this.alternateText = str4;
        if (list != null) {
            this.fallbackImages = list;
        } else {
            j2b.o("Null fallbackImages");
            throw null;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.IconData
    public String alternateText() {
        return this.alternateText;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.IconData
    public int duration() {
        return this.duration;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof IconData) {
            IconData iconData = (IconData) obj;
            if (this.id == iconData.id() && this.width == iconData.width() && this.height == iconData.height() && Double.doubleToLongBits(this.pixelRatio) == Double.doubleToLongBits(iconData.pixelRatio()) && this.xPosition.equals(iconData.xPosition()) && this.yPosition.equals(iconData.yPosition()) && this.offset == iconData.offset() && this.duration == iconData.duration() && this.imageUrl.equals(iconData.imageUrl()) && this.alternateText.equals(iconData.alternateText()) && this.fallbackImages.equals(iconData.fallbackImages())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.IconData
    public List<IconClickFallbackImageMsgData> fallbackImages() {
        return this.fallbackImages;
    }

    public int hashCode() {
        long jDoubleToLongBits = (Double.doubleToLongBits(this.pixelRatio) >>> 32) ^ Double.doubleToLongBits(this.pixelRatio);
        int i2 = (int) jDoubleToLongBits;
        int iHashCode = ((((((((((((i2 ^ ((((((this.id ^ 1000003) * 1000003) ^ this.width) * 1000003) ^ this.height) * 1000003)) * 1000003) ^ this.xPosition.hashCode()) * 1000003) ^ this.yPosition.hashCode()) * 1000003) ^ this.offset) * 1000003) ^ this.duration) * 1000003) ^ this.imageUrl.hashCode()) * 1000003) ^ this.alternateText.hashCode();
        return this.fallbackImages.hashCode() ^ (iHashCode * 1000003);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.IconData
    public int height() {
        return this.height;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.IconData
    public int id() {
        return this.id;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.IconData
    public String imageUrl() {
        return this.imageUrl;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.IconData
    public int offset() {
        return this.offset;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.IconData
    public double pixelRatio() {
        return this.pixelRatio;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.fallbackImages);
        int i2 = this.id;
        int length = String.valueOf(i2).length();
        int i3 = this.width;
        int length2 = String.valueOf(i3).length();
        int i4 = this.height;
        int length3 = String.valueOf(i4).length();
        double d = this.pixelRatio;
        int length4 = String.valueOf(d).length();
        String str = this.xPosition;
        int length5 = String.valueOf(str).length();
        String str2 = this.yPosition;
        int length6 = String.valueOf(str2).length();
        int i5 = this.offset;
        int length7 = String.valueOf(i5).length();
        int i6 = this.duration;
        int length8 = String.valueOf(i6).length();
        String str3 = this.imageUrl;
        int length9 = String.valueOf(str3).length();
        String str4 = this.alternateText;
        StringBuilder sb = new StringBuilder(length + 20 + length2 + 9 + length3 + 13 + length4 + 12 + length5 + 12 + length6 + 9 + length7 + 11 + length8 + 11 + length9 + 16 + String.valueOf(str4).length() + 17 + strValueOf.length() + 1);
        v10.p(i2, i3, "IconData{id=", ", width=", sb);
        sb.append(", height=");
        sb.append(i4);
        sb.append(", pixelRatio=");
        sb.append(d);
        sb.append(", xPosition=");
        sb.append(str);
        do3.p(i5, ", yPosition=", str2, ", offset=", sb);
        v10.r(i6, ", duration=", ", imageUrl=", str3, sb);
        dv9.x(sb, ", alternateText=", str4, ", fallbackImages=", strValueOf);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.IconData
    public int width() {
        return this.width;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.IconData
    public String xPosition() {
        return this.xPosition;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.IconData
    public String yPosition() {
        return this.yPosition;
    }
}
