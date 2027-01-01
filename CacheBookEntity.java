package com.newleaf.app.android.victor.database;

import androidx.annotation.NonNull;
import com.newleaf.app.android.victor.base.BaseBean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class CacheBookEntity extends BaseBean {
    public String chapterId;
    public boolean isCompleted;
    public int isLock;
    public int lockCoin;
    public long playedTime;
    public String playletId;
    public String subtitleLang;

    @NonNull
    public String uniqueId;
    public long updateTime;
    public String userId;

    public CacheBookEntity(String str, String str2, String str3, String str4, int i2, int i3, long j, boolean z, String str5, long j2) {
        this.uniqueId = str;
        this.userId = str2;
        this.playletId = str3;
        this.chapterId = str4;
        this.isLock = i2;
        this.lockCoin = i3;
        this.playedTime = j;
        this.isCompleted = z;
        this.subtitleLang = str5;
        this.updateTime = j2;
    }

    public String getChapterId() {
        return this.chapterId;
    }

    public boolean getIsCompleted() {
        return this.isCompleted;
    }

    public int getIsLock() {
        return this.isLock;
    }

    public int getLockCoin() {
        return this.lockCoin;
    }

    public long getPlayedTime() {
        return this.playedTime;
    }

    public String getPlayletId() {
        return this.playletId;
    }

    public String getSubtitleLang() {
        return this.subtitleLang;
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

    public void setChapterId(String str) {
        this.chapterId = str;
    }

    public void setIsCompleted(boolean z) {
        this.isCompleted = z;
    }

    public void setIsLock(int i2) {
        this.isLock = i2;
    }

    public void setLockCoin(int i2) {
        this.lockCoin = i2;
    }

    public void setPlayedTime(long j) {
        this.playedTime = j;
    }

    public void setPlayletId(String str) {
        this.playletId = str;
    }

    public void setSubtitleLang(String str) {
        this.subtitleLang = str;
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

    public CacheBookEntity() {
    }
}
