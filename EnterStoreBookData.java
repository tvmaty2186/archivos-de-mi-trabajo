package com.newleaf.app.android.victor.profile.store;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.ReportBean;
import defpackage.dv9;
import defpackage.qub;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0010\u001a\u00020\u0011J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/newleaf/app/android/victor/profile/store/EnterStoreBookData;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "bookId", "", "tBookId", "chapterId", "serialNumber", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getBookId", "()Ljava/lang/String;", "getTBookId", "getChapterId", "getSerialNumber", "()I", "convertEntityToReportConfig", "Lcom/newleaf/app/android/victor/bean/ReportBean;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EnterStoreBookData extends BaseBean {

    @NotNull
    private final String bookId;

    @NotNull
    private final String chapterId;
    private final int serialNumber;

    @NotNull
    private final String tBookId;

    public EnterStoreBookData(@NotNull String str, @NotNull String str2, @NotNull String str3, int i2) {
        qub.D(str, str2, str3);
        this.bookId = str;
        this.tBookId = str2;
        this.chapterId = str3;
        this.serialNumber = i2;
    }

    public static /* synthetic */ EnterStoreBookData copy$default(EnterStoreBookData enterStoreBookData, String str, String str2, String str3, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = enterStoreBookData.bookId;
        }
        if ((i3 & 2) != 0) {
            str2 = enterStoreBookData.tBookId;
        }
        if ((i3 & 4) != 0) {
            str3 = enterStoreBookData.chapterId;
        }
        if ((i3 & 8) != 0) {
            i2 = enterStoreBookData.serialNumber;
        }
        return enterStoreBookData.copy(str, str2, str3, i2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBookId() {
        return this.bookId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTBookId() {
        return this.tBookId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getChapterId() {
        return this.chapterId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSerialNumber() {
        return this.serialNumber;
    }

    @NotNull
    public final ReportBean convertEntityToReportConfig() {
        ReportBean reportBean = new ReportBean();
        reportBean.setBookId(this.bookId);
        reportBean.setChapterId(this.chapterId);
        reportBean.setChapterOrderId(Integer.valueOf(this.serialNumber));
        reportBean.setTBookId(this.tBookId);
        return reportBean;
    }

    @NotNull
    public final EnterStoreBookData copy(@NotNull String bookId, @NotNull String tBookId, @NotNull String chapterId, int serialNumber) {
        bookId.getClass();
        tBookId.getClass();
        chapterId.getClass();
        return new EnterStoreBookData(bookId, tBookId, chapterId, serialNumber);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnterStoreBookData)) {
            return false;
        }
        EnterStoreBookData enterStoreBookData = (EnterStoreBookData) other;
        return Intrinsics.b(this.bookId, enterStoreBookData.bookId) && Intrinsics.b(this.tBookId, enterStoreBookData.tBookId) && Intrinsics.b(this.chapterId, enterStoreBookData.chapterId) && this.serialNumber == enterStoreBookData.serialNumber;
    }

    @NotNull
    public final String getBookId() {
        return this.bookId;
    }

    @NotNull
    public final String getChapterId() {
        return this.chapterId;
    }

    public final int getSerialNumber() {
        return this.serialNumber;
    }

    @NotNull
    public final String getTBookId() {
        return this.tBookId;
    }

    public int hashCode() {
        return Integer.hashCode(this.serialNumber) + y02.d(y02.d(this.bookId.hashCode() * 31, 31, this.tBookId), 31, this.chapterId);
    }

    @NotNull
    public String toString() {
        String str = this.bookId;
        String str2 = this.tBookId;
        return qub.e(this.serialNumber, this.chapterId, ", serialNumber=", ")", dv9.o("EnterStoreBookData(bookId=", str, ", tBookId=", str2, ", chapterId="));
    }
}
