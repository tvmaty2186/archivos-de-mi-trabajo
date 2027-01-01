package com.newleaf.app.android.victor.hall.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.js1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J)\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0005HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/PostFilterInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "opt", "", "tabName", "", "shelfId", "<init>", "(ILjava/lang/String;I)V", "getOpt", "()I", "setOpt", "(I)V", "getTabName", "()Ljava/lang/String;", "setTabName", "(Ljava/lang/String;)V", "getShelfId", "setShelfId", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PostFilterInfo extends BaseBean {
    private int opt;
    private int shelfId;

    @Nullable
    private String tabName;

    public /* synthetic */ PostFilterInfo(int i2, String str, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? "" : str, (i4 & 4) != 0 ? 0 : i3);
    }

    public static /* synthetic */ PostFilterInfo copy$default(PostFilterInfo postFilterInfo, int i2, String str, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = postFilterInfo.opt;
        }
        if ((i4 & 2) != 0) {
            str = postFilterInfo.tabName;
        }
        if ((i4 & 4) != 0) {
            i3 = postFilterInfo.shelfId;
        }
        return postFilterInfo.copy(i2, str, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getOpt() {
        return this.opt;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTabName() {
        return this.tabName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getShelfId() {
        return this.shelfId;
    }

    @NotNull
    public final PostFilterInfo copy(int opt, @Nullable String tabName, int shelfId) {
        return new PostFilterInfo(opt, tabName, shelfId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostFilterInfo)) {
            return false;
        }
        PostFilterInfo postFilterInfo = (PostFilterInfo) other;
        return this.opt == postFilterInfo.opt && Intrinsics.b(this.tabName, postFilterInfo.tabName) && this.shelfId == postFilterInfo.shelfId;
    }

    public final int getOpt() {
        return this.opt;
    }

    public final int getShelfId() {
        return this.shelfId;
    }

    @Nullable
    public final String getTabName() {
        return this.tabName;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.opt) * 31;
        String str = this.tabName;
        return Integer.hashCode(this.shelfId) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final void setOpt(int i2) {
        this.opt = i2;
    }

    public final void setShelfId(int i2) {
        this.shelfId = i2;
    }

    public final void setTabName(@Nullable String str) {
        this.tabName = str;
    }

    @NotNull
    public String toString() {
        int i2 = this.opt;
        String str = this.tabName;
        return js1.k(dv9.n(i2, "PostFilterInfo(opt=", ", tabName=", str, ", shelfId="), ")", this.shelfId);
    }

    public PostFilterInfo(int i2, @Nullable String str, int i3) {
        this.opt = i2;
        this.tabName = str;
        this.shelfId = i3;
    }

    public PostFilterInfo() {
        this(0, null, 0, 7, null);
    }
}
