package com.aliyun.thumbnail;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class ThumbnailBitmapInfo {
    private long[] mPositionRange;
    private Bitmap mThumbnailBitmap;
    private String thumbnailUrl;

    public ThumbnailBitmapInfo(String str) {
        this.thumbnailUrl = str;
    }

    public long[] getPositionRange() {
        return this.mPositionRange;
    }

    public Bitmap getThumbnailBitmap() {
        return this.mThumbnailBitmap;
    }

    public String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public void setPositionRange(long[] jArr) {
        this.mPositionRange = jArr;
    }

    public void setThumbnailBitmap(Bitmap bitmap) {
        this.mThumbnailBitmap = bitmap;
    }

    public void setThumbnailUrl(String str) {
        this.thumbnailUrl = str;
    }

    public ThumbnailBitmapInfo() {
    }
}
