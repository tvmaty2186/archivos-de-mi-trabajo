package com.newleaf.app.android.victor.library.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/newleaf/app/android/victor/library/bean/DelHistoryResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "historyCount", "", "<init>", "(I)V", "getHistoryCount", "()I", "setHistoryCount", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DelHistoryResp extends BaseBean {

    @SerializedName("history_count")
    private int historyCount;

    public /* synthetic */ DelHistoryResp(int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2);
    }

    public static /* synthetic */ DelHistoryResp copy$default(DelHistoryResp delHistoryResp, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = delHistoryResp.historyCount;
        }
        return delHistoryResp.copy(i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getHistoryCount() {
        return this.historyCount;
    }

    @NotNull
    public final DelHistoryResp copy(int historyCount) {
        return new DelHistoryResp(historyCount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DelHistoryResp) && this.historyCount == ((DelHistoryResp) other).historyCount;
    }

    public final int getHistoryCount() {
        return this.historyCount;
    }

    public int hashCode() {
        return Integer.hashCode(this.historyCount);
    }

    public final void setHistoryCount(int i2) {
        this.historyCount = i2;
    }

    @NotNull
    public String toString() {
        return ij6.k(this.historyCount, "DelHistoryResp(historyCount=", ")");
    }

    public DelHistoryResp(int i2) {
        this.historyCount = i2;
    }

    public DelHistoryResp() {
        this(0, 1, null);
    }
}
