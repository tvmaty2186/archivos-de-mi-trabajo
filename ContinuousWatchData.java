package com.newleaf.app.android.victor.hall.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/ContinuousWatchData;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "isShow", "", "continueBook", "Lcom/newleaf/app/android/victor/hall/bean/ContinueBook;", "<init>", "(ILcom/newleaf/app/android/victor/hall/bean/ContinueBook;)V", "()I", "getContinueBook", "()Lcom/newleaf/app/android/victor/hall/bean/ContinueBook;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ContinuousWatchData extends BaseBean {

    @Nullable
    private final ContinueBook continueBook;
    private final int isShow;

    public ContinuousWatchData(int i2, @Nullable ContinueBook continueBook) {
        this.isShow = i2;
        this.continueBook = continueBook;
    }

    public static /* synthetic */ ContinuousWatchData copy$default(ContinuousWatchData continuousWatchData, int i2, ContinueBook continueBook, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = continuousWatchData.isShow;
        }
        if ((i3 & 2) != 0) {
            continueBook = continuousWatchData.continueBook;
        }
        return continuousWatchData.copy(i2, continueBook);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIsShow() {
        return this.isShow;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContinueBook getContinueBook() {
        return this.continueBook;
    }

    @NotNull
    public final ContinuousWatchData copy(int isShow, @Nullable ContinueBook continueBook) {
        return new ContinuousWatchData(isShow, continueBook);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContinuousWatchData)) {
            return false;
        }
        ContinuousWatchData continuousWatchData = (ContinuousWatchData) other;
        return this.isShow == continuousWatchData.isShow && Intrinsics.b(this.continueBook, continuousWatchData.continueBook);
    }

    @Nullable
    public final ContinueBook getContinueBook() {
        return this.continueBook;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.isShow) * 31;
        ContinueBook continueBook = this.continueBook;
        return iHashCode + (continueBook == null ? 0 : continueBook.hashCode());
    }

    public final int isShow() {
        return this.isShow;
    }

    @NotNull
    public String toString() {
        return "ContinuousWatchData(isShow=" + this.isShow + ", continueBook=" + this.continueBook + ")";
    }
}
