package com.newleaf.app.android.victor.database;

import androidx.annotation.NonNull;
import com.newleaf.app.android.victor.base.BaseBean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class NoticeSubscribeEntity extends BaseBean {
    private String bookId;
    private String bookName;
    private String bookPic;
    private String bookTitle;
    private int bookType;
    private Long calendarEventId;
    private int couponStatus;
    private int couponsCount;
    private long couponsValidCountdown;

    @NonNull
    private String key;
    private String noticeType;
    private Long onlineTimestamp;
    private int remindStatus;
    private String userId;

    public NoticeSubscribeEntity(String str, String str2, String str3, String str4, String str5, Long l, String str6, Long l2, int i2) {
        this.key = str;
        this.bookName = str2;
        this.bookId = str3;
        this.userId = str4;
        this.bookTitle = str5;
        this.calendarEventId = l;
        this.noticeType = str6;
        this.onlineTimestamp = l2;
        this.couponStatus = i2;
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

    public String getBookTitle() {
        return this.bookTitle;
    }

    public int getBookType() {
        return this.bookType;
    }

    public Long getCalendarEventId() {
        return this.calendarEventId;
    }

    public int getCouponStatus() {
        return this.couponStatus;
    }

    public int getCouponsCount() {
        return this.couponsCount;
    }

    public long getCouponsValidCountdown() {
        return this.couponsValidCountdown;
    }

    public String getKey() {
        return this.key;
    }

    public String getNoticeType() {
        return this.noticeType;
    }

    public Long getOnlineTimestamp() {
        return this.onlineTimestamp;
    }

    public int getRemindStatus() {
        return this.remindStatus;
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

    public void setBookTitle(String str) {
        this.bookTitle = str;
    }

    public void setBookType(int i2) {
        this.bookType = i2;
    }

    public void setCalendarEventId(Long l) {
        this.calendarEventId = l;
    }

    public void setCouponStatus(int i2) {
        this.couponStatus = i2;
    }

    public void setCouponsCount(int i2) {
        this.couponsCount = i2;
    }

    public void setCouponsValidCountdown(long j) {
        this.couponsValidCountdown = j;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setNoticeType(String str) {
        this.noticeType = str;
    }

    public void setOnlineTimestamp(Long l) {
        this.onlineTimestamp = l;
    }

    public void setRemindStatus(int i2) {
        this.remindStatus = i2;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public NoticeSubscribeEntity() {
    }
}
