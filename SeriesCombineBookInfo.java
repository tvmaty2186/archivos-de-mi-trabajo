package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.config.ModuleConfig;
import defpackage.ij6;
import defpackage.js1;
import defpackage.v10;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J?\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0083\u0004J\n\u0010#\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\rR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\rR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\r¨\u0006%"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/SeriesCombineBookInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "bookId", "", "sort", "", "isPlaying", "bookInfo", "Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;", "bookStatus", "<init>", "(Ljava/lang/String;IILcom/newleaf/app/android/victor/hall/bean/HallBookBean;I)V", "getBookId", "()Ljava/lang/String;", "getSort", "()I", "getBookInfo", "()Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;", "getBookStatus", "resolvedBookId", "getResolvedBookId", "bookTitle", "getBookTitle", "bookPic", "getBookPic", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SeriesCombineBookInfo extends BaseBean {

    @SerializedName("book_id")
    @Nullable
    private final String bookId;

    @SerializedName(ModuleConfig.BOOK_INFO)
    @Nullable
    private final HallBookBean bookInfo;

    @SerializedName("book_status")
    private final int bookStatus;

    @SerializedName("is_playing")
    private final int isPlaying;
    private final int sort;

    public /* synthetic */ SeriesCombineBookInfo(String str, int i2, int i3, HallBookBean hallBookBean, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? null : str, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? null : hallBookBean, (i5 & 16) != 0 ? 0 : i4);
    }

    public static /* synthetic */ SeriesCombineBookInfo copy$default(SeriesCombineBookInfo seriesCombineBookInfo, String str, int i2, int i3, HallBookBean hallBookBean, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = seriesCombineBookInfo.bookId;
        }
        if ((i5 & 2) != 0) {
            i2 = seriesCombineBookInfo.sort;
        }
        if ((i5 & 4) != 0) {
            i3 = seriesCombineBookInfo.isPlaying;
        }
        if ((i5 & 8) != 0) {
            hallBookBean = seriesCombineBookInfo.bookInfo;
        }
        if ((i5 & 16) != 0) {
            i4 = seriesCombineBookInfo.bookStatus;
        }
        int i6 = i4;
        int i7 = i3;
        return seriesCombineBookInfo.copy(str, i2, i7, hallBookBean, i6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBookId() {
        return this.bookId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSort() {
        return this.sort;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getIsPlaying() {
        return this.isPlaying;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final HallBookBean getBookInfo() {
        return this.bookInfo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getBookStatus() {
        return this.bookStatus;
    }

    @NotNull
    public final SeriesCombineBookInfo copy(@Nullable String bookId, int sort, int isPlaying, @Nullable HallBookBean bookInfo, int bookStatus) {
        return new SeriesCombineBookInfo(bookId, sort, isPlaying, bookInfo, bookStatus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeriesCombineBookInfo)) {
            return false;
        }
        SeriesCombineBookInfo seriesCombineBookInfo = (SeriesCombineBookInfo) other;
        return Intrinsics.b(this.bookId, seriesCombineBookInfo.bookId) && this.sort == seriesCombineBookInfo.sort && this.isPlaying == seriesCombineBookInfo.isPlaying && Intrinsics.b(this.bookInfo, seriesCombineBookInfo.bookInfo) && this.bookStatus == seriesCombineBookInfo.bookStatus;
    }

    @Nullable
    public final String getBookId() {
        return this.bookId;
    }

    @Nullable
    public final HallBookBean getBookInfo() {
        return this.bookInfo;
    }

    @Nullable
    public final String getBookPic() {
        HallBookBean hallBookBean = this.bookInfo;
        if (hallBookBean != null) {
            return hallBookBean.getBook_pic();
        }
        return null;
    }

    public final int getBookStatus() {
        return this.bookStatus;
    }

    @Nullable
    public final String getBookTitle() {
        HallBookBean hallBookBean = this.bookInfo;
        if (hallBookBean != null) {
            return hallBookBean.getBook_title();
        }
        return null;
    }

    @Nullable
    public final String getResolvedBookId() {
        String str = this.bookId;
        if (str != null) {
            if (StringsKt.V(str)) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        HallBookBean hallBookBean = this.bookInfo;
        if (hallBookBean != null) {
            return hallBookBean.getBook_id();
        }
        return null;
    }

    public final int getSort() {
        return this.sort;
    }

    public int hashCode() {
        String str = this.bookId;
        int iD = ij6.d(this.isPlaying, ij6.d(this.sort, (str == null ? 0 : str.hashCode()) * 31, 31), 31);
        HallBookBean hallBookBean = this.bookInfo;
        return Integer.hashCode(this.bookStatus) + ((iD + (hallBookBean != null ? hallBookBean.hashCode() : 0)) * 31);
    }

    public final int isPlaying() {
        return this.isPlaying;
    }

    @NotNull
    public String toString() {
        String str = this.bookId;
        int i2 = this.sort;
        int i3 = this.isPlaying;
        HallBookBean hallBookBean = this.bookInfo;
        int i4 = this.bookStatus;
        StringBuilder sbL = v10.l(i2, "SeriesCombineBookInfo(bookId=", str, ", sort=", ", isPlaying=");
        sbL.append(i3);
        sbL.append(", bookInfo=");
        sbL.append(hallBookBean);
        sbL.append(", bookStatus=");
        return js1.k(sbL, ")", i4);
    }

    public SeriesCombineBookInfo(@Nullable String str, int i2, int i3, @Nullable HallBookBean hallBookBean, int i4) {
        this.bookId = str;
        this.sort = i2;
        this.isPlaying = i3;
        this.bookInfo = hallBookBean;
        this.bookStatus = i4;
    }

    public SeriesCombineBookInfo() {
        this(null, 0, 0, null, 0, 31, null);
    }
}
