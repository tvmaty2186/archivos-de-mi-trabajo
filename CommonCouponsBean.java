package com.newleaf.app.android.victor.dialog.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.StartPlay;
import defpackage.do3;
import defpackage.ij6;
import defpackage.js1;
import defpackage.qub;
import defpackage.v10;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003JY\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u0005HÆ\u0001J\u0014\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0083\u0004J\n\u0010-\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010.\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lcom/newleaf/app/android/victor/dialog/bean/CommonCouponsBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "bookId", "", "bookType", "", "onlineAt", "", "bookPic", "bookTitle", "couponExpDays", "couponsValidCountdown", "earnCoupons", "<init>", "(Ljava/lang/String;IJLjava/lang/String;Ljava/lang/String;IJI)V", "getBookId", "()Ljava/lang/String;", "getBookType", "()I", "getOnlineAt", "()J", "getBookPic", "getBookTitle", "getCouponExpDays", "getCouponsValidCountdown", "getEarnCoupons", "start_play", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "getStart_play", "()Lcom/newleaf/app/android/victor/bean/StartPlay;", "setStart_play", "(Lcom/newleaf/app/android/victor/bean/StartPlay;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CommonCouponsBean extends BaseBean {

    @NotNull
    private final String bookId;

    @NotNull
    private final String bookPic;

    @NotNull
    private final String bookTitle;
    private final int bookType;
    private final int couponExpDays;
    private final long couponsValidCountdown;
    private final int earnCoupons;
    private final long onlineAt;

    @Nullable
    private StartPlay start_play;

    public CommonCouponsBean(@NotNull String str, int i2, long j, @NotNull String str2, @NotNull String str3, int i3, long j2, int i4) {
        qub.D(str, str2, str3);
        this.bookId = str;
        this.bookType = i2;
        this.onlineAt = j;
        this.bookPic = str2;
        this.bookTitle = str3;
        this.couponExpDays = i3;
        this.couponsValidCountdown = j2;
        this.earnCoupons = i4;
    }

    public static /* synthetic */ CommonCouponsBean copy$default(CommonCouponsBean commonCouponsBean, String str, int i2, long j, String str2, String str3, int i3, long j2, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = commonCouponsBean.bookId;
        }
        if ((i5 & 2) != 0) {
            i2 = commonCouponsBean.bookType;
        }
        if ((i5 & 4) != 0) {
            j = commonCouponsBean.onlineAt;
        }
        if ((i5 & 8) != 0) {
            str2 = commonCouponsBean.bookPic;
        }
        if ((i5 & 16) != 0) {
            str3 = commonCouponsBean.bookTitle;
        }
        if ((i5 & 32) != 0) {
            i3 = commonCouponsBean.couponExpDays;
        }
        if ((i5 & 64) != 0) {
            j2 = commonCouponsBean.couponsValidCountdown;
        }
        if ((i5 & 128) != 0) {
            i4 = commonCouponsBean.earnCoupons;
        }
        int i6 = i4;
        int i7 = i3;
        String str4 = str2;
        long j3 = j;
        return commonCouponsBean.copy(str, i2, j3, str4, str3, i7, j2, i6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBookId() {
        return this.bookId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBookType() {
        return this.bookType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getOnlineAt() {
        return this.onlineAt;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBookPic() {
        return this.bookPic;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBookTitle() {
        return this.bookTitle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getCouponExpDays() {
        return this.couponExpDays;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getCouponsValidCountdown() {
        return this.couponsValidCountdown;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getEarnCoupons() {
        return this.earnCoupons;
    }

    @NotNull
    public final CommonCouponsBean copy(@NotNull String bookId, int bookType, long onlineAt, @NotNull String bookPic, @NotNull String bookTitle, int couponExpDays, long couponsValidCountdown, int earnCoupons) {
        bookId.getClass();
        bookPic.getClass();
        bookTitle.getClass();
        return new CommonCouponsBean(bookId, bookType, onlineAt, bookPic, bookTitle, couponExpDays, couponsValidCountdown, earnCoupons);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommonCouponsBean)) {
            return false;
        }
        CommonCouponsBean commonCouponsBean = (CommonCouponsBean) other;
        return Intrinsics.b(this.bookId, commonCouponsBean.bookId) && this.bookType == commonCouponsBean.bookType && this.onlineAt == commonCouponsBean.onlineAt && Intrinsics.b(this.bookPic, commonCouponsBean.bookPic) && Intrinsics.b(this.bookTitle, commonCouponsBean.bookTitle) && this.couponExpDays == commonCouponsBean.couponExpDays && this.couponsValidCountdown == commonCouponsBean.couponsValidCountdown && this.earnCoupons == commonCouponsBean.earnCoupons;
    }

    @NotNull
    public final String getBookId() {
        return this.bookId;
    }

    @NotNull
    public final String getBookPic() {
        return this.bookPic;
    }

    @NotNull
    public final String getBookTitle() {
        return this.bookTitle;
    }

    public final int getBookType() {
        return this.bookType;
    }

    public final int getCouponExpDays() {
        return this.couponExpDays;
    }

    public final long getCouponsValidCountdown() {
        return this.couponsValidCountdown;
    }

    public final int getEarnCoupons() {
        return this.earnCoupons;
    }

    public final long getOnlineAt() {
        return this.onlineAt;
    }

    @Nullable
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    public int hashCode() {
        return Integer.hashCode(this.earnCoupons) + y02.c(ij6.d(this.couponExpDays, y02.d(y02.d(y02.c(ij6.d(this.bookType, this.bookId.hashCode() * 31, 31), 31, this.onlineAt), 31, this.bookPic), 31, this.bookTitle), 31), 31, this.couponsValidCountdown);
    }

    public final void setStart_play(@Nullable StartPlay startPlay) {
        this.start_play = startPlay;
    }

    @NotNull
    public String toString() {
        String str = this.bookId;
        int i2 = this.bookType;
        long j = this.onlineAt;
        String str2 = this.bookPic;
        String str3 = this.bookTitle;
        int i3 = this.couponExpDays;
        long j2 = this.couponsValidCountdown;
        int i4 = this.earnCoupons;
        StringBuilder sbL = v10.l(i2, "CommonCouponsBean(bookId=", str, ", bookType=", ", onlineAt=");
        qub.w(sbL, j, ", bookPic=", str2);
        do3.p(i3, ", bookTitle=", str3, ", couponExpDays=", sbL);
        ij6.y(sbL, j2, ", couponsValidCountdown=", ", earnCoupons=");
        return js1.k(sbL, ")", i4);
    }

    public /* synthetic */ CommonCouponsBean(String str, int i2, long j, String str2, String str3, int i3, long j2, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? "" : str, i2, j, (i5 & 8) != 0 ? "" : str2, (i5 & 16) != 0 ? "" : str3, i3, j2, i4);
    }
}
