package com.newleaf.app.android.victor.bean;

import androidx.core.app.NotificationCompat;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.y02;
import defpackage.yz0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/newleaf/app/android/victor/bean/CoupRecsInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", NotificationCompat.CATEGORY_MESSAGE, "", "couponList", "", "Lcom/newleaf/app/android/victor/bean/CoupRecsInfo$CouponInfo;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getMsg", "()Ljava/lang/String;", "getCouponList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "CouponInfo", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CoupRecsInfo extends BaseBean {

    @Nullable
    private final List<CouponInfo> couponList;

    @NotNull
    private final String msg;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003Ja\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0083\u0004J\n\u0010%\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013¨\u0006'"}, d2 = {"Lcom/newleaf/app/android/victor/bean/CoupRecsInfo$CouponInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "cfgId", "", "notice_id", "from", "count", "", "bookRange", "book_id", "expiredAt", "startAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;II)V", "getCfgId", "()Ljava/lang/String;", "getNotice_id", "getFrom", "getCount", "()I", "getBookRange", "getBook_id", "getExpiredAt", "getStartAt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CouponInfo extends BaseBean {
        private final int bookRange;

        @Nullable
        private final String book_id;

        @Nullable
        private final String cfgId;
        private final int count;
        private final int expiredAt;

        @Nullable
        private final String from;

        @Nullable
        private final String notice_id;
        private final int startAt;

        public CouponInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, int i2, int i3, @Nullable String str4, int i4, int i5) {
            this.cfgId = str;
            this.notice_id = str2;
            this.from = str3;
            this.count = i2;
            this.bookRange = i3;
            this.book_id = str4;
            this.expiredAt = i4;
            this.startAt = i5;
        }

        public static /* synthetic */ CouponInfo copy$default(CouponInfo couponInfo, String str, String str2, String str3, int i2, int i3, String str4, int i4, int i5, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                str = couponInfo.cfgId;
            }
            if ((i6 & 2) != 0) {
                str2 = couponInfo.notice_id;
            }
            if ((i6 & 4) != 0) {
                str3 = couponInfo.from;
            }
            if ((i6 & 8) != 0) {
                i2 = couponInfo.count;
            }
            if ((i6 & 16) != 0) {
                i3 = couponInfo.bookRange;
            }
            if ((i6 & 32) != 0) {
                str4 = couponInfo.book_id;
            }
            if ((i6 & 64) != 0) {
                i4 = couponInfo.expiredAt;
            }
            if ((i6 & 128) != 0) {
                i5 = couponInfo.startAt;
            }
            int i7 = i4;
            int i8 = i5;
            int i9 = i3;
            String str5 = str4;
            return couponInfo.copy(str, str2, str3, i2, i9, str5, i7, i8);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCfgId() {
            return this.cfgId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getNotice_id() {
            return this.notice_id;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFrom() {
            return this.from;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getBookRange() {
            return this.bookRange;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getBook_id() {
            return this.book_id;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getExpiredAt() {
            return this.expiredAt;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final int getStartAt() {
            return this.startAt;
        }

        @NotNull
        public final CouponInfo copy(@Nullable String cfgId, @Nullable String notice_id, @Nullable String from, int count, int bookRange, @Nullable String book_id, int expiredAt, int startAt) {
            return new CouponInfo(cfgId, notice_id, from, count, bookRange, book_id, expiredAt, startAt);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CouponInfo)) {
                return false;
            }
            CouponInfo couponInfo = (CouponInfo) other;
            return Intrinsics.b(this.cfgId, couponInfo.cfgId) && Intrinsics.b(this.notice_id, couponInfo.notice_id) && Intrinsics.b(this.from, couponInfo.from) && this.count == couponInfo.count && this.bookRange == couponInfo.bookRange && Intrinsics.b(this.book_id, couponInfo.book_id) && this.expiredAt == couponInfo.expiredAt && this.startAt == couponInfo.startAt;
        }

        public final int getBookRange() {
            return this.bookRange;
        }

        @Nullable
        public final String getBook_id() {
            return this.book_id;
        }

        @Nullable
        public final String getCfgId() {
            return this.cfgId;
        }

        public final int getCount() {
            return this.count;
        }

        public final int getExpiredAt() {
            return this.expiredAt;
        }

        @Nullable
        public final String getFrom() {
            return this.from;
        }

        @Nullable
        public final String getNotice_id() {
            return this.notice_id;
        }

        public final int getStartAt() {
            return this.startAt;
        }

        public int hashCode() {
            String str = this.cfgId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.notice_id;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.from;
            int iD = ij6.d(this.bookRange, ij6.d(this.count, (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31), 31);
            String str4 = this.book_id;
            return Integer.hashCode(this.startAt) + ij6.d(this.expiredAt, (iD + (str4 != null ? str4.hashCode() : 0)) * 31, 31);
        }

        @NotNull
        public String toString() {
            String str = this.cfgId;
            String str2 = this.notice_id;
            String str3 = this.from;
            int i2 = this.count;
            int i3 = this.bookRange;
            String str4 = this.book_id;
            int i4 = this.expiredAt;
            int i5 = this.startAt;
            StringBuilder sbO = dv9.o("CouponInfo(cfgId=", str, ", notice_id=", str2, ", from=");
            yz0.l(i2, str3, ", count=", ", bookRange=", sbO);
            y02.p(i3, ", book_id=", str4, ", expiredAt=", sbO);
            return js1.h(i4, i5, ", startAt=", ")", sbO);
        }
    }

    public CoupRecsInfo(@NotNull String str, @Nullable List<CouponInfo> list) {
        str.getClass();
        this.msg = str;
        this.couponList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CoupRecsInfo copy$default(CoupRecsInfo coupRecsInfo, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = coupRecsInfo.msg;
        }
        if ((i2 & 2) != 0) {
            list = coupRecsInfo.couponList;
        }
        return coupRecsInfo.copy(str, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    @Nullable
    public final List<CouponInfo> component2() {
        return this.couponList;
    }

    @NotNull
    public final CoupRecsInfo copy(@NotNull String msg, @Nullable List<CouponInfo> couponList) {
        msg.getClass();
        return new CoupRecsInfo(msg, couponList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CoupRecsInfo)) {
            return false;
        }
        CoupRecsInfo coupRecsInfo = (CoupRecsInfo) other;
        return Intrinsics.b(this.msg, coupRecsInfo.msg) && Intrinsics.b(this.couponList, coupRecsInfo.couponList);
    }

    @Nullable
    public final List<CouponInfo> getCouponList() {
        return this.couponList;
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }

    public int hashCode() {
        int iHashCode = this.msg.hashCode() * 31;
        List<CouponInfo> list = this.couponList;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "CoupRecsInfo(msg=" + this.msg + ", couponList=" + this.couponList + ")";
    }
}
