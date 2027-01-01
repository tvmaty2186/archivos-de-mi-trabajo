package com.google.ads.interactivemedia.v3.impl.data;

import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_ImageSize extends ImageSize {
    private final int height;
    private final int width;

    public AutoValue_ImageSize(int i2, int i3) {
        this.width = i2;
        this.height = i3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ImageSize) {
            ImageSize imageSize = (ImageSize) obj;
            if (this.width == imageSize.width() && this.height == imageSize.height()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.height ^ ((this.width ^ 1000003) * 1000003);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.ImageSize
    public int height() {
        return this.height;
    }

    public String toString() {
        int i2 = this.width;
        int length = String.valueOf(i2).length();
        int i3 = this.height;
        StringBuilder sb = new StringBuilder(length + 25 + String.valueOf(i3).length() + 1);
        v10.p(i2, i3, "ImageSize{width=", ", height=", sb);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.ImageSize
    public int width() {
        return this.width;
    }
}
