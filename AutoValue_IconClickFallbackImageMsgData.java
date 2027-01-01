package com.google.ads.interactivemedia.v3.impl.data;

import defpackage.j2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_IconClickFallbackImageMsgData extends IconClickFallbackImageMsgData {
    private final String alternateText;
    private final String creativeType;
    private final int height;
    private final String imageUrl;
    private final int width;

    public AutoValue_IconClickFallbackImageMsgData(int i2, int i3, String str, String str2, String str3) {
        this.width = i2;
        this.height = i3;
        if (str == null) {
            j2b.o("Null imageUrl");
            throw null;
        }
        this.imageUrl = str;
        if (str2 == null) {
            j2b.o("Null alternateText");
            throw null;
        }
        this.alternateText = str2;
        if (str3 != null) {
            this.creativeType = str3;
        } else {
            j2b.o("Null creativeType");
            throw null;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.IconClickFallbackImageMsgData
    public String alternateText() {
        return this.alternateText;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.IconClickFallbackImageMsgData
    public String creativeType() {
        return this.creativeType;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof IconClickFallbackImageMsgData) {
            IconClickFallbackImageMsgData iconClickFallbackImageMsgData = (IconClickFallbackImageMsgData) obj;
            if (this.width == iconClickFallbackImageMsgData.width() && this.height == iconClickFallbackImageMsgData.height() && this.imageUrl.equals(iconClickFallbackImageMsgData.imageUrl()) && this.alternateText.equals(iconClickFallbackImageMsgData.alternateText()) && this.creativeType.equals(iconClickFallbackImageMsgData.creativeType())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((((((this.width ^ 1000003) * 1000003) ^ this.height) * 1000003) ^ this.imageUrl.hashCode()) * 1000003) ^ this.alternateText.hashCode();
        return this.creativeType.hashCode() ^ (iHashCode * 1000003);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.IconClickFallbackImageMsgData
    public int height() {
        return this.height;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.IconClickFallbackImageMsgData
    public String imageUrl() {
        return this.imageUrl;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.IconClickFallbackImageMsgData
    public int width() {
        return this.width;
    }
}
