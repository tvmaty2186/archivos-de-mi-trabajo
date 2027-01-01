package com.newleaf.app.android.victor.database;

import androidx.annotation.NonNull;
import com.newleaf.app.android.victor.base.BaseBean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class PushIndexEntity extends BaseBean {
    public int cacheExpireDays;
    public byte[] content;
    public long createTime;
    public int curRetryCount;
    public String messageHash;

    @NonNull
    public String pushId;
    public int retryTimes;
    public String userId;

    public PushIndexEntity(String str, String str2, long j, int i2, int i3, int i4, String str3, byte[] bArr) {
        this.pushId = str;
        this.userId = str2;
        this.createTime = j;
        this.cacheExpireDays = i2;
        this.retryTimes = i3;
        this.curRetryCount = i4;
        this.messageHash = str3;
        this.content = bArr;
    }

    public int getCacheExpireDays() {
        return this.cacheExpireDays;
    }

    public byte[] getContent() {
        return this.content;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public int getCurRetryCount() {
        return this.curRetryCount;
    }

    public String getMessageHash() {
        return this.messageHash;
    }

    public String getPushId() {
        return this.pushId;
    }

    public int getRetryTimes() {
        return this.retryTimes;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setCacheExpireDays(int i2) {
        this.cacheExpireDays = i2;
    }

    public void setContent(byte[] bArr) {
        this.content = bArr;
    }

    public void setCreateTime(long j) {
        this.createTime = j;
    }

    public void setCurRetryCount(int i2) {
        this.curRetryCount = i2;
    }

    public void setMessageHash(String str) {
        this.messageHash = str;
    }

    public void setPushId(String str) {
        this.pushId = str;
    }

    public void setRetryTimes(int i2) {
        this.retryTimes = i2;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public PushIndexEntity() {
        this.createTime = 0L;
        this.cacheExpireDays = 0;
        this.retryTimes = 0;
        this.curRetryCount = 0;
        this.messageHash = null;
        this.content = null;
    }
}
