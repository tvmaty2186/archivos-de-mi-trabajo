package com.newleaf.app.android.victor.webReward;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.k5c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/LastBookHistoryData;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "book_id", "", "book_type", "", "<init>", "(Ljava/lang/String;I)V", "getBook_id", "()Ljava/lang/String;", "getBook_type", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LastBookHistoryData extends BaseBean {

    @NotNull
    private final String book_id;
    private final int book_type;

    public LastBookHistoryData(@NotNull String str, int i2) {
        str.getClass();
        this.book_id = str;
        this.book_type = i2;
    }

    public static /* synthetic */ LastBookHistoryData copy$default(LastBookHistoryData lastBookHistoryData, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = lastBookHistoryData.book_id;
        }
        if ((i3 & 2) != 0) {
            i2 = lastBookHistoryData.book_type;
        }
        return lastBookHistoryData.copy(str, i2);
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
    public final LastBookHistoryData copy(@NotNull String book_id, int book_type) {
        book_id.getClass();
        return new LastBookHistoryData(book_id, book_type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LastBookHistoryData)) {
            return false;
        }
        LastBookHistoryData lastBookHistoryData = (LastBookHistoryData) other;
        return Intrinsics.b(this.book_id, lastBookHistoryData.book_id) && this.book_type == lastBookHistoryData.book_type;
    }

    @NotNull
    public final String getBook_id() {
        return this.book_id;
    }

    public final int getBook_type() {
        return this.book_type;
    }

    public int hashCode() {
        return Integer.hashCode(this.book_type) + (this.book_id.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return k5c.h(this.book_type, "LastBookHistoryData(book_id=", this.book_id, ", book_type=", ")");
    }
}
