package com.newleaf.app.android.victor.library.bean;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.StartPlay;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.qub;
import defpackage.y02;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\fHÆ\u0003J\t\u0010.\u001a\u00020\u000eHÆ\u0003J\t\u0010/\u001a\u00020\u000eHÆ\u0003J\t\u00100\u001a\u00020\fHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0083\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0014\u00103\u001a\u00020\f2\b\u00104\u001a\u0004\u0018\u000105HÖ\u0083\u0004J\n\u00106\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00107\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0011\u0010\u0010\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u00068"}, d2 = {"Lcom/newleaf/app/android/victor/library/bean/CouponBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "bookRange", "", "book_id", "", "book_type", "book_pic", "book_title", "expiredAt", "remain", "aboutToExpire", "", "startAt", "", "online_count_down", "have_trailer", "start_play", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;IIZJJZLcom/newleaf/app/android/victor/bean/StartPlay;)V", "getBookRange", "()I", "getBook_id", "()Ljava/lang/String;", "getBook_type", "getBook_pic", "getBook_title", "getExpiredAt", "getRemain", "getAboutToExpire", "()Z", "getStartAt", "()J", "getOnline_count_down", "getHave_trailer", "getStart_play", "()Lcom/newleaf/app/android/victor/bean/StartPlay;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CouponBean extends BaseBean {
    private final boolean aboutToExpire;
    private final int bookRange;

    @NotNull
    private final String book_id;

    @NotNull
    private final String book_pic;

    @NotNull
    private final String book_title;
    private final int book_type;
    private final int expiredAt;
    private final boolean have_trailer;
    private final long online_count_down;
    private final int remain;
    private final long startAt;

    @Nullable
    private final StartPlay start_play;

    public /* synthetic */ CouponBean(int i2, String str, int i3, String str2, String str3, int i4, int i5, boolean z, long j, long j2, boolean z2, StartPlay startPlay, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, str, i3, str2, str3, i4, i5, z, (i6 & 256) != 0 ? 0L : j, (i6 & 512) != 0 ? 0L : j2, (i6 & 1024) != 0 ? false : z2, (i6 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? null : startPlay);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getBookRange() {
        return this.bookRange;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getOnline_count_down() {
        return this.online_count_down;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getHave_trailer() {
        return this.have_trailer;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getBook_type() {
        return this.book_type;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBook_pic() {
        return this.book_pic;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBook_title() {
        return this.book_title;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getExpiredAt() {
        return this.expiredAt;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getRemain() {
        return this.remain;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getAboutToExpire() {
        return this.aboutToExpire;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getStartAt() {
        return this.startAt;
    }

    @NotNull
    public final CouponBean copy(int bookRange, @NotNull String book_id, int book_type, @NotNull String book_pic, @NotNull String book_title, int expiredAt, int remain, boolean aboutToExpire, long startAt, long online_count_down, boolean have_trailer, @Nullable StartPlay start_play) {
        book_id.getClass();
        book_pic.getClass();
        book_title.getClass();
        return new CouponBean(bookRange, book_id, book_type, book_pic, book_title, expiredAt, remain, aboutToExpire, startAt, online_count_down, have_trailer, start_play);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CouponBean)) {
            return false;
        }
        CouponBean couponBean = (CouponBean) other;
        return this.bookRange == couponBean.bookRange && Intrinsics.b(this.book_id, couponBean.book_id) && this.book_type == couponBean.book_type && Intrinsics.b(this.book_pic, couponBean.book_pic) && Intrinsics.b(this.book_title, couponBean.book_title) && this.expiredAt == couponBean.expiredAt && this.remain == couponBean.remain && this.aboutToExpire == couponBean.aboutToExpire && this.startAt == couponBean.startAt && this.online_count_down == couponBean.online_count_down && this.have_trailer == couponBean.have_trailer && Intrinsics.b(this.start_play, couponBean.start_play);
    }

    public final boolean getAboutToExpire() {
        return this.aboutToExpire;
    }

    public final int getBookRange() {
        return this.bookRange;
    }

    @NotNull
    public final String getBook_id() {
        return this.book_id;
    }

    @NotNull
    public final String getBook_pic() {
        return this.book_pic;
    }

    @NotNull
    public final String getBook_title() {
        return this.book_title;
    }

    public final int getBook_type() {
        return this.book_type;
    }

    public final int getExpiredAt() {
        return this.expiredAt;
    }

    public final boolean getHave_trailer() {
        return this.have_trailer;
    }

    public final long getOnline_count_down() {
        return this.online_count_down;
    }

    public final int getRemain() {
        return this.remain;
    }

    public final long getStartAt() {
        return this.startAt;
    }

    @Nullable
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    public int hashCode() {
        int iA = qub.a(y02.c(y02.c(qub.a(ij6.d(this.remain, ij6.d(this.expiredAt, y02.d(y02.d(ij6.d(this.book_type, y02.d(Integer.hashCode(this.bookRange) * 31, 31, this.book_id), 31), 31, this.book_pic), 31, this.book_title), 31), 31), 31, this.aboutToExpire), 31, this.startAt), 31, this.online_count_down), 31, this.have_trailer);
        StartPlay startPlay = this.start_play;
        return iA + (startPlay == null ? 0 : startPlay.hashCode());
    }

    @NotNull
    public String toString() {
        int i2 = this.bookRange;
        String str = this.book_id;
        int i3 = this.book_type;
        String str2 = this.book_pic;
        String str3 = this.book_title;
        int i4 = this.expiredAt;
        int i5 = this.remain;
        boolean z = this.aboutToExpire;
        long j = this.startAt;
        long j2 = this.online_count_down;
        boolean z2 = this.have_trailer;
        StartPlay startPlay = this.start_play;
        StringBuilder sbN = dv9.n(i2, "CouponBean(bookRange=", ", book_id=", str, ", book_type=");
        y02.p(i3, ", book_pic=", str2, ", book_title=", sbN);
        yz0.l(i4, str3, ", expiredAt=", ", remain=", sbN);
        sbN.append(i5);
        sbN.append(", aboutToExpire=");
        sbN.append(z);
        sbN.append(", startAt=");
        sbN.append(j);
        ij6.y(sbN, j2, ", online_count_down=", ", have_trailer=");
        sbN.append(z2);
        sbN.append(", start_play=");
        sbN.append(startPlay);
        sbN.append(")");
        return sbN.toString();
    }

    public CouponBean(int i2, @NotNull String str, int i3, @NotNull String str2, @NotNull String str3, int i4, int i5, boolean z, long j, long j2, boolean z2, @Nullable StartPlay startPlay) {
        qub.D(str, str2, str3);
        this.bookRange = i2;
        this.book_id = str;
        this.book_type = i3;
        this.book_pic = str2;
        this.book_title = str3;
        this.expiredAt = i4;
        this.remain = i5;
        this.aboutToExpire = z;
        this.startAt = j;
        this.online_count_down = j2;
        this.have_trailer = z2;
        this.start_play = startPlay;
    }
}
