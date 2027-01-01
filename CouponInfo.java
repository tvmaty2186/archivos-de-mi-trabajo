package com.newleaf.app.android.victor.hall.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.StartPlay;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.v10;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003JO\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0083\u0004J\n\u0010&\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/CouponInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "book_id", "", "book_type", "", "book_pic", "book_title", "couponExpDays", "preDayCoupons", "start_play", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IILcom/newleaf/app/android/victor/bean/StartPlay;)V", "getBook_id", "()Ljava/lang/String;", "getBook_type", "()I", "getBook_pic", "getBook_title", "getCouponExpDays", "getPreDayCoupons", "getStart_play", "()Lcom/newleaf/app/android/victor/bean/StartPlay;", "setStart_play", "(Lcom/newleaf/app/android/victor/bean/StartPlay;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CouponInfo extends BaseBean {

    @NotNull
    private final String book_id;

    @NotNull
    private final String book_pic;

    @NotNull
    private final String book_title;
    private final int book_type;
    private final int couponExpDays;
    private final int preDayCoupons;

    @NotNull
    private StartPlay start_play;

    public CouponInfo(@NotNull String str, int i2, @NotNull String str2, @NotNull String str3, int i3, int i4, @NotNull StartPlay startPlay) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        startPlay.getClass();
        this.book_id = str;
        this.book_type = i2;
        this.book_pic = str2;
        this.book_title = str3;
        this.couponExpDays = i3;
        this.preDayCoupons = i4;
        this.start_play = startPlay;
    }

    public static /* synthetic */ CouponInfo copy$default(CouponInfo couponInfo, String str, int i2, String str2, String str3, int i3, int i4, StartPlay startPlay, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = couponInfo.book_id;
        }
        if ((i5 & 2) != 0) {
            i2 = couponInfo.book_type;
        }
        if ((i5 & 4) != 0) {
            str2 = couponInfo.book_pic;
        }
        if ((i5 & 8) != 0) {
            str3 = couponInfo.book_title;
        }
        if ((i5 & 16) != 0) {
            i3 = couponInfo.couponExpDays;
        }
        if ((i5 & 32) != 0) {
            i4 = couponInfo.preDayCoupons;
        }
        if ((i5 & 64) != 0) {
            startPlay = couponInfo.start_play;
        }
        int i6 = i4;
        StartPlay startPlay2 = startPlay;
        int i7 = i3;
        String str4 = str2;
        return couponInfo.copy(str, i2, str4, str3, i7, i6, startPlay2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBook_type() {
        return this.book_type;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBook_pic() {
        return this.book_pic;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBook_title() {
        return this.book_title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getCouponExpDays() {
        return this.couponExpDays;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getPreDayCoupons() {
        return this.preDayCoupons;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    @NotNull
    public final CouponInfo copy(@NotNull String book_id, int book_type, @NotNull String book_pic, @NotNull String book_title, int couponExpDays, int preDayCoupons, @NotNull StartPlay start_play) {
        book_id.getClass();
        book_pic.getClass();
        book_title.getClass();
        start_play.getClass();
        return new CouponInfo(book_id, book_type, book_pic, book_title, couponExpDays, preDayCoupons, start_play);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CouponInfo)) {
            return false;
        }
        CouponInfo couponInfo = (CouponInfo) other;
        return Intrinsics.b(this.book_id, couponInfo.book_id) && this.book_type == couponInfo.book_type && Intrinsics.b(this.book_pic, couponInfo.book_pic) && Intrinsics.b(this.book_title, couponInfo.book_title) && this.couponExpDays == couponInfo.couponExpDays && this.preDayCoupons == couponInfo.preDayCoupons && Intrinsics.b(this.start_play, couponInfo.start_play);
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

    public final int getCouponExpDays() {
        return this.couponExpDays;
    }

    public final int getPreDayCoupons() {
        return this.preDayCoupons;
    }

    @NotNull
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    public int hashCode() {
        return this.start_play.hashCode() + ij6.d(this.preDayCoupons, ij6.d(this.couponExpDays, y02.d(y02.d(ij6.d(this.book_type, this.book_id.hashCode() * 31, 31), 31, this.book_pic), 31, this.book_title), 31), 31);
    }

    public final void setStart_play(@NotNull StartPlay startPlay) {
        startPlay.getClass();
        this.start_play = startPlay;
    }

    @NotNull
    public String toString() {
        String str = this.book_id;
        int i2 = this.book_type;
        String str2 = this.book_pic;
        String str3 = this.book_title;
        int i3 = this.couponExpDays;
        int i4 = this.preDayCoupons;
        StartPlay startPlay = this.start_play;
        StringBuilder sbL = v10.l(i2, "CouponInfo(book_id=", str, ", book_type=", ", book_pic=");
        dv9.x(sbL, str2, ", book_title=", str3, ", couponExpDays=");
        dv9.r(i3, i4, ", preDayCoupons=", ", start_play=", sbL);
        sbL.append(startPlay);
        sbL.append(")");
        return sbL.toString();
    }
}
