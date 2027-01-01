package com.newleaf.app.android.victor.common.vote;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.StartPlay;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.v10;
import defpackage.y02;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\"\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u000eHÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\u0081\u0001\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u0005HÆ\u0001J\u0014\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103HÖ\u0083\u0004J\n\u00104\u001a\u00020\u0005HÖ\u0081\u0004J\n\u00105\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u001cR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016¨\u00066"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/PreviewBook;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "book_id", "", "book_type", "", "book_title", "book_pic", "online_status", "set_remind", "start_play", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "online_title", "online_at", "", "couponStatus", "can_set_remind", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IILcom/newleaf/app/android/victor/bean/StartPlay;Ljava/lang/String;JII)V", "getBook_id", "()Ljava/lang/String;", "getBook_type", "()I", "getBook_title", "getBook_pic", "getOnline_status", "getSet_remind", "setSet_remind", "(I)V", "getStart_play", "()Lcom/newleaf/app/android/victor/bean/StartPlay;", "getOnline_title", "getOnline_at", "()J", "getCouponStatus", "getCan_set_remind", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PreviewBook extends BaseBean {

    @Nullable
    private final String book_id;

    @Nullable
    private final String book_pic;

    @Nullable
    private final String book_title;
    private final int book_type;
    private final int can_set_remind;
    private final int couponStatus;
    private final long online_at;
    private final int online_status;

    @Nullable
    private final String online_title;
    private int set_remind;

    @Nullable
    private final StartPlay start_play;

    public PreviewBook(@Nullable String str, int i2, @Nullable String str2, @Nullable String str3, int i3, int i4, @Nullable StartPlay startPlay, @Nullable String str4, long j, int i5, int i6) {
        this.book_id = str;
        this.book_type = i2;
        this.book_title = str2;
        this.book_pic = str3;
        this.online_status = i3;
        this.set_remind = i4;
        this.start_play = startPlay;
        this.online_title = str4;
        this.online_at = j;
        this.couponStatus = i5;
        this.can_set_remind = i6;
    }

    public static /* synthetic */ PreviewBook copy$default(PreviewBook previewBook, String str, int i2, String str2, String str3, int i3, int i4, StartPlay startPlay, String str4, long j, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = previewBook.book_id;
        }
        if ((i7 & 2) != 0) {
            i2 = previewBook.book_type;
        }
        if ((i7 & 4) != 0) {
            str2 = previewBook.book_title;
        }
        if ((i7 & 8) != 0) {
            str3 = previewBook.book_pic;
        }
        if ((i7 & 16) != 0) {
            i3 = previewBook.online_status;
        }
        if ((i7 & 32) != 0) {
            i4 = previewBook.set_remind;
        }
        if ((i7 & 64) != 0) {
            startPlay = previewBook.start_play;
        }
        if ((i7 & 128) != 0) {
            str4 = previewBook.online_title;
        }
        if ((i7 & 256) != 0) {
            j = previewBook.online_at;
        }
        if ((i7 & 512) != 0) {
            i5 = previewBook.couponStatus;
        }
        if ((i7 & 1024) != 0) {
            i6 = previewBook.can_set_remind;
        }
        long j2 = j;
        StartPlay startPlay2 = startPlay;
        String str5 = str4;
        int i8 = i3;
        int i9 = i4;
        String str6 = str2;
        String str7 = str3;
        return previewBook.copy(str, i2, str6, str7, i8, i9, startPlay2, str5, j2, i5, i6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getCouponStatus() {
        return this.couponStatus;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getCan_set_remind() {
        return this.can_set_remind;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBook_type() {
        return this.book_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBook_title() {
        return this.book_title;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBook_pic() {
        return this.book_pic;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getOnline_status() {
        return this.online_status;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getSet_remind() {
        return this.set_remind;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getOnline_title() {
        return this.online_title;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getOnline_at() {
        return this.online_at;
    }

    @NotNull
    public final PreviewBook copy(@Nullable String book_id, int book_type, @Nullable String book_title, @Nullable String book_pic, int online_status, int set_remind, @Nullable StartPlay start_play, @Nullable String online_title, long online_at, int couponStatus, int can_set_remind) {
        return new PreviewBook(book_id, book_type, book_title, book_pic, online_status, set_remind, start_play, online_title, online_at, couponStatus, can_set_remind);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreviewBook)) {
            return false;
        }
        PreviewBook previewBook = (PreviewBook) other;
        return Intrinsics.b(this.book_id, previewBook.book_id) && this.book_type == previewBook.book_type && Intrinsics.b(this.book_title, previewBook.book_title) && Intrinsics.b(this.book_pic, previewBook.book_pic) && this.online_status == previewBook.online_status && this.set_remind == previewBook.set_remind && Intrinsics.b(this.start_play, previewBook.start_play) && Intrinsics.b(this.online_title, previewBook.online_title) && this.online_at == previewBook.online_at && this.couponStatus == previewBook.couponStatus && this.can_set_remind == previewBook.can_set_remind;
    }

    @Nullable
    public final String getBook_id() {
        return this.book_id;
    }

    @Nullable
    public final String getBook_pic() {
        return this.book_pic;
    }

    @Nullable
    public final String getBook_title() {
        return this.book_title;
    }

    public final int getBook_type() {
        return this.book_type;
    }

    public final int getCan_set_remind() {
        return this.can_set_remind;
    }

    public final int getCouponStatus() {
        return this.couponStatus;
    }

    public final long getOnline_at() {
        return this.online_at;
    }

    public final int getOnline_status() {
        return this.online_status;
    }

    @Nullable
    public final String getOnline_title() {
        return this.online_title;
    }

    public final int getSet_remind() {
        return this.set_remind;
    }

    @Nullable
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    public int hashCode() {
        String str = this.book_id;
        int iD = ij6.d(this.book_type, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.book_title;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.book_pic;
        int iD2 = ij6.d(this.set_remind, ij6.d(this.online_status, (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31, 31), 31);
        StartPlay startPlay = this.start_play;
        int iHashCode2 = (iD2 + (startPlay == null ? 0 : startPlay.hashCode())) * 31;
        String str4 = this.online_title;
        return Integer.hashCode(this.can_set_remind) + ij6.d(this.couponStatus, y02.c((iHashCode2 + (str4 != null ? str4.hashCode() : 0)) * 31, 31, this.online_at), 31);
    }

    public final void setSet_remind(int i2) {
        this.set_remind = i2;
    }

    @NotNull
    public String toString() {
        String str = this.book_id;
        int i2 = this.book_type;
        String str2 = this.book_title;
        String str3 = this.book_pic;
        int i3 = this.online_status;
        int i4 = this.set_remind;
        StartPlay startPlay = this.start_play;
        String str4 = this.online_title;
        long j = this.online_at;
        int i5 = this.couponStatus;
        int i6 = this.can_set_remind;
        StringBuilder sbL = v10.l(i2, "PreviewBook(book_id=", str, ", book_type=", ", book_title=");
        dv9.x(sbL, str2, ", book_pic=", str3, ", online_status=");
        dv9.r(i3, i4, ", set_remind=", ", start_play=", sbL);
        sbL.append(startPlay);
        sbL.append(", online_title=");
        sbL.append(str4);
        sbL.append(", online_at=");
        yz0.r(sbL, j, ", couponStatus=", i5);
        return v10.i(sbL, ", can_set_remind=", i6, ")");
    }
}
