package com.newleaf.app.android.victor.database;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.newleaf.app.android.victor.base.BaseBean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class ForyouCacheEntity extends BaseBean {
    public long showTime;

    @NonNull
    public String videoId;

    public ForyouCacheEntity(String str, long j) {
        this.videoId = str;
        this.showTime = j;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof ForyouCacheEntity) && ((ForyouCacheEntity) obj).videoId == this.videoId;
    }

    public long getShowTime() {
        return this.showTime;
    }

    public String getVideoId() {
        return this.videoId;
    }

    public void setShowTime(long j) {
        this.showTime = j;
    }

    public void setVideoId(String str) {
        this.videoId = str;
    }

    public ForyouCacheEntity() {
    }
}
