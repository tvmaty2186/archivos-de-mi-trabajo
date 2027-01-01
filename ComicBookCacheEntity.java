package com.newleaf.app.android.victor.database;

import androidx.annotation.NonNull;
import com.newleaf.app.android.victor.base.BaseBean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class ComicBookCacheEntity extends BaseBean {

    @NonNull
    public String bookId;

    @NonNull
    public String bookName;

    @NonNull
    public String bookPic;
    public byte[] curChapterContent;

    @NonNull
    public String curChapterId;
    public int curChapterIndex;
    public int curChapterIndexOffset;

    @NonNull
    public String curVolumeId;

    @NonNull
    public String uniqueId;

    @NonNull
    public String userId;

    public ComicBookCacheEntity(String str, @NonNull String str2, @NonNull String str3, @NonNull String str4, @NonNull String str5, @NonNull String str6, @NonNull String str7, int i2, int i3, byte[] bArr) {
        this.uniqueId = str;
        this.userId = str2;
        this.bookId = str3;
        this.bookName = str4;
        this.bookPic = str5;
        this.curChapterId = str6;
        this.curVolumeId = str7;
        this.curChapterIndex = i2;
        this.curChapterIndexOffset = i3;
        this.curChapterContent = bArr;
    }

    public String getBookId() {
        return this.bookId;
    }

    public String getBookName() {
        return this.bookName;
    }

    public String getBookPic() {
        return this.bookPic;
    }

    public byte[] getCurChapterContent() {
        return this.curChapterContent;
    }

    public String getCurChapterId() {
        return this.curChapterId;
    }

    public int getCurChapterIndex() {
        return this.curChapterIndex;
    }

    public int getCurChapterIndexOffset() {
        return this.curChapterIndexOffset;
    }

    public String getCurVolumeId() {
        return this.curVolumeId;
    }

    public String getUniqueId() {
        return this.uniqueId;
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

    public void setBookPic(String str) {
        this.bookPic = str;
    }

    public void setCurChapterContent(byte[] bArr) {
        this.curChapterContent = bArr;
    }

    public void setCurChapterId(String str) {
        this.curChapterId = str;
    }

    public void setCurChapterIndex(int i2) {
        this.curChapterIndex = i2;
    }

    public void setCurChapterIndexOffset(int i2) {
        this.curChapterIndexOffset = i2;
    }

    public void setCurVolumeId(String str) {
        this.curVolumeId = str;
    }

    public void setUniqueId(String str) {
        this.uniqueId = str;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public ComicBookCacheEntity() {
        this.curChapterIndex = 0;
        this.curChapterIndexOffset = 0;
        this.curChapterContent = null;
    }
}
