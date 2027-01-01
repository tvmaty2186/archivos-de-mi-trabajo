package com.newleaf.app.android.victor.hall.bean;

import androidx.core.app.NotificationCompat;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.do3;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.qub;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/PlayCompletedFeedbackCouponsBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", NotificationCompat.CATEGORY_STATUS, "", "couponInfo", "Lcom/newleaf/app/android/victor/hall/bean/PlayCompletedFeedbackCouponsBean$CouponInfo;", "<init>", "(ILcom/newleaf/app/android/victor/hall/bean/PlayCompletedFeedbackCouponsBean$CouponInfo;)V", "getStatus", "()I", "getCouponInfo", "()Lcom/newleaf/app/android/victor/hall/bean/PlayCompletedFeedbackCouponsBean$CouponInfo;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "CouponInfo", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlayCompletedFeedbackCouponsBean extends BaseBean {

    @Nullable
    private final CouponInfo couponInfo;
    private final int status;

    public PlayCompletedFeedbackCouponsBean(int i2, @Nullable CouponInfo couponInfo) {
        this.status = i2;
        this.couponInfo = couponInfo;
    }

    public static /* synthetic */ PlayCompletedFeedbackCouponsBean copy$default(PlayCompletedFeedbackCouponsBean playCompletedFeedbackCouponsBean, int i2, CouponInfo couponInfo, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = playCompletedFeedbackCouponsBean.status;
        }
        if ((i3 & 2) != 0) {
            couponInfo = playCompletedFeedbackCouponsBean.couponInfo;
        }
        return playCompletedFeedbackCouponsBean.copy(i2, couponInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CouponInfo getCouponInfo() {
        return this.couponInfo;
    }

    @NotNull
    public final PlayCompletedFeedbackCouponsBean copy(int status, @Nullable CouponInfo couponInfo) {
        return new PlayCompletedFeedbackCouponsBean(status, couponInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayCompletedFeedbackCouponsBean)) {
            return false;
        }
        PlayCompletedFeedbackCouponsBean playCompletedFeedbackCouponsBean = (PlayCompletedFeedbackCouponsBean) other;
        return this.status == playCompletedFeedbackCouponsBean.status && Intrinsics.b(this.couponInfo, playCompletedFeedbackCouponsBean.couponInfo);
    }

    @Nullable
    public final CouponInfo getCouponInfo() {
        return this.couponInfo;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.status) * 31;
        CouponInfo couponInfo = this.couponInfo;
        return iHashCode + (couponInfo == null ? 0 : couponInfo.hashCode());
    }

    @NotNull
    public String toString() {
        return "PlayCompletedFeedbackCouponsBean(status=" + this.status + ", couponInfo=" + this.couponInfo + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u000bHÆ\u0003J\t\u0010,\u001a\u00020\u000bHÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u000fHÆ\u0003J\t\u0010/\u001a\u00020\u000bHÆ\u0003J\t\u00100\u001a\u00020\u000bHÆ\u0003J\u0081\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u000bHÆ\u0001J\u0014\u00102\u001a\u00020\u000f2\b\u00103\u001a\u0004\u0018\u000104HÖ\u0083\u0004J\n\u00105\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00106\u001a\u00020\u0005HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0015R\u0016\u0010\u000e\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001e\u0010\u0010\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010#R\u0016\u0010\u0011\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001d¨\u00067"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/PlayCompletedFeedbackCouponsBean$CouponInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "bookType", "", "bookId", "", "tBookId", "bookTitle", "bookPic", "couponNum", "couponExpireTime", "", "disValidCountdownTime", "isPreview", "haveTrailer", "", "onlineAt", "validCountdownTime", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJIZJJ)V", "getBookType", "()I", "getBookId", "()Ljava/lang/String;", "getTBookId", "getBookTitle", "getBookPic", "getCouponNum", "getCouponExpireTime", "()J", "getDisValidCountdownTime", "getHaveTrailer", "()Z", "getOnlineAt", "setOnlineAt", "(J)V", "getValidCountdownTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CouponInfo extends BaseBean {

        @SerializedName("book_id")
        @NotNull
        private final String bookId;

        @SerializedName("book_pic")
        @NotNull
        private final String bookPic;

        @SerializedName("book_title")
        @NotNull
        private final String bookTitle;

        @SerializedName("book_type")
        private final int bookType;

        @SerializedName("coupon_expire_time")
        private final long couponExpireTime;

        @SerializedName("coupon_num")
        @NotNull
        private final String couponNum;

        @SerializedName("coupon_expire_count_down")
        private final long disValidCountdownTime;

        @SerializedName("have_trailer")
        private final boolean haveTrailer;

        @SerializedName("is_preview")
        private final int isPreview;

        @SerializedName("online_at")
        private long onlineAt;

        @SerializedName("t_book_id")
        @NotNull
        private final String tBookId;

        @SerializedName("coupon_start_count_down")
        private final long validCountdownTime;

        public /* synthetic */ CouponInfo(int i2, String str, String str2, String str3, String str4, String str5, long j, long j2, int i3, boolean z, long j3, long j4, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? 0 : i2, str, str2, str3, str4, str5, j, (i4 & 128) != 0 ? 0L : j2, (i4 & 256) != 0 ? 0 : i3, (i4 & 512) != 0 ? false : z, (i4 & 1024) != 0 ? 0L : j3, (i4 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? 0L : j4);
        }

        public static /* synthetic */ CouponInfo copy$default(CouponInfo couponInfo, int i2, String str, String str2, String str3, String str4, String str5, long j, long j2, int i3, boolean z, long j3, long j4, int i4, Object obj) {
            long j5;
            int i5;
            int i6 = (i4 & 1) != 0 ? couponInfo.bookType : i2;
            String str6 = (i4 & 2) != 0 ? couponInfo.bookId : str;
            String str7 = (i4 & 4) != 0 ? couponInfo.tBookId : str2;
            String str8 = (i4 & 8) != 0 ? couponInfo.bookTitle : str3;
            String str9 = (i4 & 16) != 0 ? couponInfo.bookPic : str4;
            String str10 = (i4 & 32) != 0 ? couponInfo.couponNum : str5;
            long j6 = (i4 & 64) != 0 ? couponInfo.couponExpireTime : j;
            long j7 = (i4 & 128) != 0 ? couponInfo.disValidCountdownTime : j2;
            int i7 = (i4 & 256) != 0 ? couponInfo.isPreview : i3;
            boolean z2 = (i4 & 512) != 0 ? couponInfo.haveTrailer : z;
            long j8 = (i4 & 1024) != 0 ? couponInfo.onlineAt : j3;
            if ((i4 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0) {
                i5 = i6;
                j5 = couponInfo.validCountdownTime;
            } else {
                j5 = j4;
                i5 = i6;
            }
            return couponInfo.copy(i5, str6, str7, str8, str9, str10, j6, j7, i7, z2, j8, j5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getBookType() {
            return this.bookType;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final boolean getHaveTrailer() {
            return this.haveTrailer;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final long getOnlineAt() {
            return this.onlineAt;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final long getValidCountdownTime() {
            return this.validCountdownTime;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBookId() {
            return this.bookId;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTBookId() {
            return this.tBookId;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getBookTitle() {
            return this.bookTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getBookPic() {
            return this.bookPic;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getCouponNum() {
            return this.couponNum;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final long getCouponExpireTime() {
            return this.couponExpireTime;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final long getDisValidCountdownTime() {
            return this.disValidCountdownTime;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final int getIsPreview() {
            return this.isPreview;
        }

        @NotNull
        public final CouponInfo copy(int bookType, @NotNull String bookId, @NotNull String tBookId, @NotNull String bookTitle, @NotNull String bookPic, @NotNull String couponNum, long couponExpireTime, long disValidCountdownTime, int isPreview, boolean haveTrailer, long onlineAt, long validCountdownTime) {
            bookId.getClass();
            tBookId.getClass();
            bookTitle.getClass();
            bookPic.getClass();
            couponNum.getClass();
            return new CouponInfo(bookType, bookId, tBookId, bookTitle, bookPic, couponNum, couponExpireTime, disValidCountdownTime, isPreview, haveTrailer, onlineAt, validCountdownTime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CouponInfo)) {
                return false;
            }
            CouponInfo couponInfo = (CouponInfo) other;
            return this.bookType == couponInfo.bookType && Intrinsics.b(this.bookId, couponInfo.bookId) && Intrinsics.b(this.tBookId, couponInfo.tBookId) && Intrinsics.b(this.bookTitle, couponInfo.bookTitle) && Intrinsics.b(this.bookPic, couponInfo.bookPic) && Intrinsics.b(this.couponNum, couponInfo.couponNum) && this.couponExpireTime == couponInfo.couponExpireTime && this.disValidCountdownTime == couponInfo.disValidCountdownTime && this.isPreview == couponInfo.isPreview && this.haveTrailer == couponInfo.haveTrailer && this.onlineAt == couponInfo.onlineAt && this.validCountdownTime == couponInfo.validCountdownTime;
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

        public final long getCouponExpireTime() {
            return this.couponExpireTime;
        }

        @NotNull
        public final String getCouponNum() {
            return this.couponNum;
        }

        public final long getDisValidCountdownTime() {
            return this.disValidCountdownTime;
        }

        public final boolean getHaveTrailer() {
            return this.haveTrailer;
        }

        public final long getOnlineAt() {
            return this.onlineAt;
        }

        @NotNull
        public final String getTBookId() {
            return this.tBookId;
        }

        public final long getValidCountdownTime() {
            return this.validCountdownTime;
        }

        public int hashCode() {
            return Long.hashCode(this.validCountdownTime) + y02.c(qub.a(ij6.d(this.isPreview, y02.c(y02.c(y02.d(y02.d(y02.d(y02.d(y02.d(Integer.hashCode(this.bookType) * 31, 31, this.bookId), 31, this.tBookId), 31, this.bookTitle), 31, this.bookPic), 31, this.couponNum), 31, this.couponExpireTime), 31, this.disValidCountdownTime), 31), 31, this.haveTrailer), 31, this.onlineAt);
        }

        public final int isPreview() {
            return this.isPreview;
        }

        public final void setOnlineAt(long j) {
            this.onlineAt = j;
        }

        @NotNull
        public String toString() {
            int i2 = this.bookType;
            String str = this.bookId;
            String str2 = this.tBookId;
            String str3 = this.bookTitle;
            String str4 = this.bookPic;
            String str5 = this.couponNum;
            long j = this.couponExpireTime;
            long j2 = this.disValidCountdownTime;
            int i3 = this.isPreview;
            boolean z = this.haveTrailer;
            long j3 = this.onlineAt;
            long j4 = this.validCountdownTime;
            StringBuilder sbN = dv9.n(i2, "CouponInfo(bookType=", ", bookId=", str, ", tBookId=");
            dv9.x(sbN, str2, ", bookTitle=", str3, ", bookPic=");
            dv9.x(sbN, str4, ", couponNum=", str5, ", couponExpireTime=");
            sbN.append(j);
            ij6.y(sbN, j2, ", disValidCountdownTime=", ", isPreview=");
            sbN.append(i3);
            sbN.append(", haveTrailer=");
            sbN.append(z);
            sbN.append(", onlineAt=");
            sbN.append(j3);
            return do3.l(sbN, j4, ", validCountdownTime=", ")");
        }

        public CouponInfo(int i2, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, long j, long j2, int i3, boolean z, long j3, long j4) {
            do3.r(str, str2, str3, str4, str5);
            this.bookType = i2;
            this.bookId = str;
            this.tBookId = str2;
            this.bookTitle = str3;
            this.bookPic = str4;
            this.couponNum = str5;
            this.couponExpireTime = j;
            this.disValidCountdownTime = j2;
            this.isPreview = i3;
            this.haveTrailer = z;
            this.onlineAt = j3;
            this.validCountdownTime = j4;
        }
    }
}
