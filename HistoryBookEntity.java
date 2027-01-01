package com.newleaf.app.android.victor.database;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.newleaf.app.android.victor.base.BaseBean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class HistoryBookEntity extends BaseBean {
    private String bookId;
    private String bookPic;
    private String bookTitle;
    private int bookType;
    private int chapterCount;
    private String chapterIndex;
    public boolean isCheck;
    private boolean isCollect;

    @NonNull
    private String key;
    private long lastRead;
    private int readProgress;
    private String readRecord;
    private String tBookId;
    private String userId;

    public HistoryBookEntity(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i2, int i3, long j, boolean z, int i4) {
        this.key = str;
        this.tBookId = str2;
        this.bookId = str3;
        this.userId = str4;
        this.bookTitle = str5;
        this.bookPic = str6;
        this.chapterIndex = str7;
        this.readRecord = str8;
        this.chapterCount = i2;
        this.readProgress = i3;
        this.lastRead = j;
        this.isCollect = z;
        this.bookType = i4;
    }

    public String getBookId() {
        return this.bookId;
    }

    public String getBookPic() {
        return this.bookPic;
    }

    public String getBookTitle() {
        return this.bookTitle;
    }

    public int getBookType() {
        return this.bookType;
    }

    public int getChapterCount() {
        return this.chapterCount;
    }

    public String getChapterIndex() {
        return this.chapterIndex;
    }

    public boolean getIsCollect() {
        return this.isCollect;
    }

    public String getKey() {
        return this.key;
    }

    public long getLastRead() {
        return this.lastRead;
    }

    public int getReadProgress() {
        return this.readProgress;
    }

    public String getReadRecord() {
        return this.readRecord;
    }

    public String getTBookId() {
        return TextUtils.isEmpty(this.tBookId) ? "" : this.tBookId;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setBookId(String str) {
        this.bookId = str;
    }

    public void setBookPic(String str) {
        this.bookPic = str;
    }

    public void setBookTitle(String str) {
        this.bookTitle = str;
    }

    public void setBookType(int i2) {
        this.bookType = i2;
    }

    public void setChapterCount(int i2) {
        this.chapterCount = i2;
    }

    public void setChapterIndex(String str) {
        this.chapterIndex = str;
    }

    public void setIsCollect(boolean z) {
        this.isCollect = z;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setLastRead(long j) {
        this.lastRead = j;
    }

    public void setReadProgress(int i2) {
        this.readProgress = i2;
    }

    public void setReadRecord(String str) {
        this.readRecord = str;
    }

    public void setTBookId(String str) {
        this.tBookId = str;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public HistoryBookEntity() {
        this.isCollect = true;
    }
}
