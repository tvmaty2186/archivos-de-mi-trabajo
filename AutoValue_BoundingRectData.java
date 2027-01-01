package com.google.ads.interactivemedia.v3.impl.data;

import defpackage.j2b;
import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_BoundingRectData extends BoundingRectData {
    private final int height;
    private final int left;
    private final int top;
    private final int width;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends BoundingRectData.Builder {
        private int height;
        private int left;
        private byte set$0;
        private int top;
        private int width;

        @Override // com.google.ads.interactivemedia.v3.impl.data.BoundingRectData.Builder
        public BoundingRectData build() {
            if (this.set$0 == 15) {
                return new AutoValue_BoundingRectData(this.left, this.top, this.height, this.width, null);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.set$0 & 1) == 0) {
                sb.append(" left");
            }
            if ((this.set$0 & 2) == 0) {
                sb.append(" top");
            }
            if ((this.set$0 & 4) == 0) {
                sb.append(" height");
            }
            if ((this.set$0 & 8) == 0) {
                sb.append(" width");
            }
            j2b.h("Missing required properties:".concat(sb.toString()));
            return null;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.BoundingRectData.Builder
        public BoundingRectData.Builder height(int i2) {
            this.height = i2;
            this.set$0 = (byte) (this.set$0 | 4);
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.BoundingRectData.Builder
        public BoundingRectData.Builder left(int i2) {
            this.left = i2;
            this.set$0 = (byte) (this.set$0 | 1);
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.BoundingRectData.Builder
        public BoundingRectData.Builder top(int i2) {
            this.top = i2;
            this.set$0 = (byte) (this.set$0 | 2);
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.BoundingRectData.Builder
        public BoundingRectData.Builder width(int i2) {
            this.width = i2;
            this.set$0 = (byte) (this.set$0 | 8);
            return this;
        }
    }

    private AutoValue_BoundingRectData(int i2, int i3, int i4, int i5) {
        this.left = i2;
        this.top = i3;
        this.height = i4;
        this.width = i5;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BoundingRectData) {
            BoundingRectData boundingRectData = (BoundingRectData) obj;
            if (this.left == boundingRectData.left() && this.top == boundingRectData.top() && this.height == boundingRectData.height() && this.width == boundingRectData.width()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.width ^ ((((((this.left ^ 1000003) * 1000003) ^ this.top) * 1000003) ^ this.height) * 1000003);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.BoundingRectData
    public int height() {
        return this.height;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.BoundingRectData
    public int left() {
        return this.left;
    }

    public String toString() {
        int i2 = this.left;
        int length = String.valueOf(i2).length();
        int i3 = this.top;
        int length2 = String.valueOf(i3).length();
        int i4 = this.height;
        int length3 = String.valueOf(i4).length();
        int i5 = this.width;
        StringBuilder sb = new StringBuilder(length + 28 + length2 + 9 + length3 + 8 + String.valueOf(i5).length() + 1);
        v10.p(i2, i3, "BoundingRectData{left=", ", top=", sb);
        v10.p(i4, i5, ", height=", ", width=", sb);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.BoundingRectData
    public int top() {
        return this.top;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.BoundingRectData
    public int width() {
        return this.width;
    }

    public /* synthetic */ AutoValue_BoundingRectData(int i2, int i3, int i4, int i5, byte[] bArr) {
        this(i2, i3, i4, i5);
    }
}
