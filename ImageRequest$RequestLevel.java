package com.facebook.imagepipeline.request;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public enum ImageRequest$RequestLevel {
    FULL_FETCH(1),
    DISK_CACHE(2),
    ENCODED_MEMORY_CACHE(3),
    BITMAP_MEMORY_CACHE(4);

    private int mValue;

    ImageRequest$RequestLevel(int i2) {
        this.mValue = i2;
    }

    public static ImageRequest$RequestLevel getMax(ImageRequest$RequestLevel imageRequest$RequestLevel, ImageRequest$RequestLevel imageRequest$RequestLevel2) {
        return imageRequest$RequestLevel.getValue() > imageRequest$RequestLevel2.getValue() ? imageRequest$RequestLevel : imageRequest$RequestLevel2;
    }

    public int getValue() {
        return this.mValue;
    }
}
