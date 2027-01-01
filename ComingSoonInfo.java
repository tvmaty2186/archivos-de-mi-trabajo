package com.newleaf.app.android.victor.vip;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import defpackage.js1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\bHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006!"}, d2 = {"Lcom/newleaf/app/android/victor/vip/ComingSoonInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "title", "", "list", "", "Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;", "shelfId", "", "<init>", "(Ljava/lang/String;Ljava/util/List;I)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getList", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "getShelfId", "()I", "setShelfId", "(I)V", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ComingSoonInfo extends BaseBean {

    @Nullable
    private List<HallBookBean> list;
    private int shelfId;

    @Nullable
    private String title;

    public /* synthetic */ ComingSoonInfo(String str, List list, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? null : list, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ComingSoonInfo copy$default(ComingSoonInfo comingSoonInfo, String str, List list, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = comingSoonInfo.title;
        }
        if ((i3 & 2) != 0) {
            list = comingSoonInfo.list;
        }
        if ((i3 & 4) != 0) {
            i2 = comingSoonInfo.shelfId;
        }
        return comingSoonInfo.copy(str, list, i2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final List<HallBookBean> component2() {
        return this.list;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getShelfId() {
        return this.shelfId;
    }

    @NotNull
    public final ComingSoonInfo copy(@Nullable String title, @Nullable List<HallBookBean> list, int shelfId) {
        return new ComingSoonInfo(title, list, shelfId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComingSoonInfo)) {
            return false;
        }
        ComingSoonInfo comingSoonInfo = (ComingSoonInfo) other;
        return Intrinsics.b(this.title, comingSoonInfo.title) && Intrinsics.b(this.list, comingSoonInfo.list) && this.shelfId == comingSoonInfo.shelfId;
    }

    @Nullable
    public final List<HallBookBean> getList() {
        return this.list;
    }

    public final int getShelfId() {
        return this.shelfId;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<HallBookBean> list = this.list;
        return Integer.hashCode(this.shelfId) + ((iHashCode + (list != null ? list.hashCode() : 0)) * 31);
    }

    public final void setList(@Nullable List<HallBookBean> list) {
        this.list = list;
    }

    public final void setShelfId(int i2) {
        this.shelfId = i2;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    @NotNull
    public String toString() {
        String str = this.title;
        List<HallBookBean> list = this.list;
        int i2 = this.shelfId;
        StringBuilder sb = new StringBuilder("ComingSoonInfo(title=");
        sb.append(str);
        sb.append(", list=");
        sb.append(list);
        sb.append(", shelfId=");
        return js1.k(sb, ")", i2);
    }

    public ComingSoonInfo(@Nullable String str, @Nullable List<HallBookBean> list, int i2) {
        this.title = str;
        this.list = list;
        this.shelfId = i2;
    }

    public ComingSoonInfo() {
        this(null, null, 0, 7, null);
    }
}
