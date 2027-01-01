package com.newleaf.app.android.victor.database;

import androidx.annotation.NonNull;
import com.newleaf.app.android.victor.base.BaseBean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class NovelBookCacheEntity extends BaseBean {
    public String bookId;
    public String bookName;
    public String chapterId;
    public String chapterName;
    public byte[] curChapterContent;
    public int curChapterIndex;
    public int curChapterIndexOffset;
    public long readTime;

    @NonNull
    public String uniqueId;
    public long updateTime;
    public String userId;

    public NovelBookCacheEntity(String str, String str2, String str3, String str4, String str5, String str6, int i2, int i3, byte[] bArr, long j, long j2) {
        this.uniqueId = str;
        this.userId = str2;
        this.bookId = str3;
        this.bookName = str4;
        this.chapterId = str5;
        this.chapterName = str6;
        this.curChapterIndex = i2;
        this.curChapterIndexOffset = i3;
        this.curChapterContent = bArr;
        this.readTime = j;
        this.updateTime = j2;
    }

    public String getBookId() {
        return this.bookId;
    }

    public String getBookName() {
        return this.bookName;
    }

    public String getChapterId() {
        return this.chapterId;
    }

    public String getChapterName() {
        return this.chapterName;
    }

    public byte[] getCurChapterContent() {
        return this.curChapterContent;
    }

    public int getCurChapterIndex() {
        return this.curChapterIndex;
    }

    public int getCurChapterIndexOffset() {
        return this.curChapterIndexOffset;
    }

    public long getReadTime() {
        return this.readTime;
    }

    public String getUniqueId() {
        return this.uniqueId;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setBookId(String str) {
        this.bookId = str;
    }

    public void setBookName(String str) {
        this.bookName = str;
    }

    public void setChapterId(String str) {
        this.chapterId = str;
    }

    public void setChapterName(String str) {
        this.chapterName = str;
    }

    public void setCurChapterContent(byte[] bArr) {
        this.curChapterContent = bArr;
    }

    public void setCurChapterIndex(int i2) {
        this.curChapterIndex = i2;
    }

    public void setCurChapterIndexOffset(int i2) {
        this.curChapterIndexOffset = i2;
    }

    public void setReadTime(long j) {
        this.readTime = j;
    }

    public void setUniqueId(String str) {
        this.uniqueId = str;
    }

    public void setUpdateTime(long j) {
        this.updateTime = j;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public NovelBookCacheEntity() {
        this.curChapterIndex = 0;
        this.curChapterIndexOffset = 0;
        this.curChapterContent = null;
    }
}
