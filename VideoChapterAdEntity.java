package com.newleaf.app.android.victor.database;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class VideoChapterAdEntity {
    private String chapterId;

    @NonNull
    private String key;
    private long showTime;

    public VideoChapterAdEntity(String str, String str2, long j) {
        this.key = str;
        this.chapterId = str2;
        this.showTime = j;
    }

    public String getChapterId() {
        return this.chapterId;
    }

    public String getKey() {
        return this.key;
    }

    public long getShowTime() {
        return this.showTime;
    }

    public void setChapterId(String str) {
        this.chapterId = str;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setShowTime(long j) {
        this.showTime = j;
    }

    public VideoChapterAdEntity() {
    }
}
