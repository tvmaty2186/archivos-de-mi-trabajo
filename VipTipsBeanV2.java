package com.newleaf.app.android.victor.vip;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/vip/VipTipsBeanV2;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "tips", "", "replaceList", "", "Lcom/newleaf/app/android/victor/vip/VipTipsReplaceEntry;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTips", "()Ljava/lang/String;", "getReplaceList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VipTipsBeanV2 extends BaseBean {

    @NotNull
    private final List<VipTipsReplaceEntry> replaceList;

    @NotNull
    private final String tips;

    public VipTipsBeanV2(@NotNull String str, @NotNull List<VipTipsReplaceEntry> list) {
        str.getClass();
        list.getClass();
        this.tips = str;
        this.replaceList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VipTipsBeanV2 copy$default(VipTipsBeanV2 vipTipsBeanV2, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = vipTipsBeanV2.tips;
        }
        if ((i2 & 2) != 0) {
            list = vipTipsBeanV2.replaceList;
        }
        return vipTipsBeanV2.copy(str, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTips() {
        return this.tips;
    }

    @NotNull
    public final List<VipTipsReplaceEntry> component2() {
        return this.replaceList;
    }

    @NotNull
    public final VipTipsBeanV2 copy(@NotNull String tips, @NotNull List<VipTipsReplaceEntry> replaceList) {
        tips.getClass();
        replaceList.getClass();
        return new VipTipsBeanV2(tips, replaceList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VipTipsBeanV2)) {
            return false;
        }
        VipTipsBeanV2 vipTipsBeanV2 = (VipTipsBeanV2) other;
        return Intrinsics.b(this.tips, vipTipsBeanV2.tips) && Intrinsics.b(this.replaceList, vipTipsBeanV2.replaceList);
    }

    @NotNull
    public final List<VipTipsReplaceEntry> getReplaceList() {
        return this.replaceList;
    }

    @NotNull
    public final String getTips() {
        return this.tips;
    }

    public int hashCode() {
        return this.replaceList.hashCode() + (this.tips.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "VipTipsBeanV2(tips=" + this.tips + ", replaceList=" + this.replaceList + ")";
    }
}
