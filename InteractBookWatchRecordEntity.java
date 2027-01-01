package com.newleaf.app.android.victor.database;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class InteractBookWatchRecordEntity {
    private String bookId;
    private String chapterId;
    private String clipId;

    @NonNull
    private String id;
    private String userId;
    private long validWatchTime;

    public InteractBookWatchRecordEntity(String str, String str2, String str3, String str4, String str5, long j) {
        this.id = str;
        this.userId = str2;
        this.bookId = str3;
        this.chapterId = str4;
        this.clipId = str5;
        this.validWatchTime = j;
    }

    public String getBookId() {
        return this.bookId;
    }

    public String getChapterId() {
        return this.chapterId;
    }

    public String getClipId() {
        return this.clipId;
    }

    public String getId() {
        return this.id;
    }

    public String getUserId() {
        return this.userId;
    }

    public long getValidWatchTime() {
        return this.validWatchTime;
    }

    public void setBookId(String str) {
        this.bookId = str;
    }

    public void setChapterId(String str) {
        this.chapterId = str;
    }

    public void setClipId(String str) {
        this.clipId = str;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public void setValidWatchTime(long j) {
        this.validWatchTime = j;
    }

    public InteractBookWatchRecordEntity() {
    }
}
