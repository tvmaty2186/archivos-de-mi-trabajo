package com.newleaf.app.android.victor.vip;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.v10;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/newleaf/app/android/victor/vip/BookshelfInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "title", "", "shelfId", "", "style", "data", "Lcom/newleaf/app/android/victor/vip/BookshelfData;", "<init>", "(Ljava/lang/String;IILcom/newleaf/app/android/victor/vip/BookshelfData;)V", "getTitle", "()Ljava/lang/String;", "getShelfId", "()I", "getStyle", "getData", "()Lcom/newleaf/app/android/victor/vip/BookshelfData;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BookshelfInfo extends BaseBean {

    @Nullable
    private final BookshelfData data;

    @SerializedName("bookshelf_id")
    private final int shelfId;
    private final int style;

    @Nullable
    private final String title;

    public BookshelfInfo(@Nullable String str, int i2, int i3, @Nullable BookshelfData bookshelfData) {
        this.title = str;
        this.shelfId = i2;
        this.style = i3;
        this.data = bookshelfData;
    }

    public static /* synthetic */ BookshelfInfo copy$default(BookshelfInfo bookshelfInfo, String str, int i2, int i3, BookshelfData bookshelfData, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = bookshelfInfo.title;
        }
        if ((i4 & 2) != 0) {
            i2 = bookshelfInfo.shelfId;
        }
        if ((i4 & 4) != 0) {
            i3 = bookshelfInfo.style;
        }
        if ((i4 & 8) != 0) {
            bookshelfData = bookshelfInfo.data;
        }
        return bookshelfInfo.copy(str, i2, i3, bookshelfData);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getShelfId() {
        return this.shelfId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getStyle() {
        return this.style;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final BookshelfData getData() {
        return this.data;
    }

    @NotNull
    public final BookshelfInfo copy(@Nullable String title, int shelfId, int style, @Nullable BookshelfData data) {
        return new BookshelfInfo(title, shelfId, style, data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookshelfInfo)) {
            return false;
        }
        BookshelfInfo bookshelfInfo = (BookshelfInfo) other;
        return Intrinsics.b(this.title, bookshelfInfo.title) && this.shelfId == bookshelfInfo.shelfId && this.style == bookshelfInfo.style && Intrinsics.b(this.data, bookshelfInfo.data);
    }

    @Nullable
    public final BookshelfData getData() {
        return this.data;
    }

    public final int getShelfId() {
        return this.shelfId;
    }

    public final int getStyle() {
        return this.style;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iD = ij6.d(this.style, ij6.d(this.shelfId, (str == null ? 0 : str.hashCode()) * 31, 31), 31);
        BookshelfData bookshelfData = this.data;
        return iD + (bookshelfData != null ? bookshelfData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        int i2 = this.shelfId;
        int i3 = this.style;
        BookshelfData bookshelfData = this.data;
        StringBuilder sbL = v10.l(i2, "BookshelfInfo(title=", str, ", shelfId=", ", style=");
        sbL.append(i3);
        sbL.append(", data=");
        sbL.append(bookshelfData);
        sbL.append(")");
        return sbL.toString();
    }
}
