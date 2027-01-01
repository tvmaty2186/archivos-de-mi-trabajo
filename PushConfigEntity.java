package com.newleaf.app.android.victor.database;

import com.newleaf.app.android.victor.base.BaseBean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class PushConfigEntity extends BaseBean {
    public byte[] content;
    public int currentCount;
    public String endTime;
    public String groupId;
    public Long id;
    public int interval;
    public Long lastPushTime;
    public int maxCount;
    public String messageHash;
    public String pushId;
    public Long pushIndex;
    public int pushTimeType;
    public String startTime;
    public String userId;
    public int version;

    public PushConfigEntity(Long l, String str, String str2, String str3, String str4, int i2, int i3, int i4, Long l2, Long l3, int i5, int i6, String str5, String str6, byte[] bArr) {
        this.pushTimeType = 2;
        this.maxCount = 0;
        this.currentCount = 0;
        this.pushIndex = 0L;
        this.id = l;
        this.pushId = str;
        this.userId = str2;
        this.startTime = str3;
        this.endTime = str4;
        this.pushTimeType = i2;
        this.maxCount = i3;
        this.currentCount = i4;
        this.pushIndex = l2;
        this.lastPushTime = l3;
        this.interval = i5;
        this.version = i6;
        this.groupId = str5;
        this.messageHash = str6;
        this.content = bArr;
    }

    public byte[] getContent() {
        return this.content;
    }

    public int getCurrentCount() {
        return this.currentCount;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public Long getId() {
        return this.id;
    }

    public int getInterval() {
        return this.interval;
    }

    public Long getLastPushTime() {
        return this.lastPushTime;
    }

    public int getMaxCount() {
        return this.maxCount;
    }

    public String getMessageHash() {
        return this.messageHash;
    }

    public String getPushId() {
        return this.pushId;
    }

    public Long getPushIndex() {
        return this.pushIndex;
    }

    public int getPushTimeType() {
        return this.pushTimeType;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public String getUserId() {
        return this.userId;
    }

    public int getVersion() {
        return this.version;
    }

    public void setContent(byte[] bArr) {
        this.content = bArr;
    }

    public void setCurrentCount(int i2) {
        this.currentCount = i2;
    }

    public void setEndTime(String str) {
        this.endTime = str;
    }

    public void setGroupId(String str) {
        this.groupId = str;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setInterval(int i2) {
        this.interval = i2;
    }

    public void setLastPushTime(Long l) {
        this.lastPushTime = l;
    }

    public void setMaxCount(int i2) {
        this.maxCount = i2;
    }

    public void setMessageHash(String str) {
        this.messageHash = str;
    }

    public void setPushId(String str) {
        this.pushId = str;
    }

    public void setPushIndex(Long l) {
        this.pushIndex = l;
    }

    public void setPushTimeType(int i2) {
        this.pushTimeType = i2;
    }

    public void setStartTime(String str) {
        this.startTime = str;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public void setVersion(int i2) {
        this.version = i2;
    }

    public PushConfigEntity() {
        this.pushTimeType = 2;
        this.maxCount = 0;
        this.currentCount = 0;
        this.pushIndex = 0L;
        this.lastPushTime = 0L;
        this.interval = 0;
        this.version = 0;
        this.groupId = null;
        this.messageHash = null;
        this.content = null;
    }
}
