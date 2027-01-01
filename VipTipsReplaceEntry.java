package com.newleaf.app.android.victor.vip;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.qub;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/vip/VipTipsReplaceEntry;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "replaceValue", "", "linkUrl", "replaceKey", "jumpType", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getReplaceValue", "()Ljava/lang/String;", "getLinkUrl", "getReplaceKey", "getJumpType", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VipTipsReplaceEntry extends BaseBean {
    private final int jumpType;

    @Nullable
    private final String linkUrl;

    @Nullable
    private final String replaceKey;

    @Nullable
    private final String replaceValue;

    public VipTipsReplaceEntry(@Nullable String str, @Nullable String str2, @Nullable String str3, int i2) {
        this.replaceValue = str;
        this.linkUrl = str2;
        this.replaceKey = str3;
        this.jumpType = i2;
    }

    public static /* synthetic */ VipTipsReplaceEntry copy$default(VipTipsReplaceEntry vipTipsReplaceEntry, String str, String str2, String str3, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = vipTipsReplaceEntry.replaceValue;
        }
        if ((i3 & 2) != 0) {
            str2 = vipTipsReplaceEntry.linkUrl;
        }
        if ((i3 & 4) != 0) {
            str3 = vipTipsReplaceEntry.replaceKey;
        }
        if ((i3 & 8) != 0) {
            i2 = vipTipsReplaceEntry.jumpType;
        }
        return vipTipsReplaceEntry.copy(str, str2, str3, i2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getReplaceValue() {
        return this.replaceValue;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLinkUrl() {
        return this.linkUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReplaceKey() {
        return this.replaceKey;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getJumpType() {
        return this.jumpType;
    }

    @NotNull
    public final VipTipsReplaceEntry copy(@Nullable String replaceValue, @Nullable String linkUrl, @Nullable String replaceKey, int jumpType) {
        return new VipTipsReplaceEntry(replaceValue, linkUrl, replaceKey, jumpType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VipTipsReplaceEntry)) {
            return false;
        }
        VipTipsReplaceEntry vipTipsReplaceEntry = (VipTipsReplaceEntry) other;
        return Intrinsics.b(this.replaceValue, vipTipsReplaceEntry.replaceValue) && Intrinsics.b(this.linkUrl, vipTipsReplaceEntry.linkUrl) && Intrinsics.b(this.replaceKey, vipTipsReplaceEntry.replaceKey) && this.jumpType == vipTipsReplaceEntry.jumpType;
    }

    public final int getJumpType() {
        return this.jumpType;
    }

    @Nullable
    public final String getLinkUrl() {
        return this.linkUrl;
    }

    @Nullable
    public final String getReplaceKey() {
        return this.replaceKey;
    }

    @Nullable
    public final String getReplaceValue() {
        return this.replaceValue;
    }

    public int hashCode() {
        String str = this.replaceValue;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.linkUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.replaceKey;
        return Integer.hashCode(this.jumpType) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        String str = this.replaceValue;
        String str2 = this.linkUrl;
        return qub.e(this.jumpType, this.replaceKey, ", jumpType=", ")", dv9.o("VipTipsReplaceEntry(replaceValue=", str, ", linkUrl=", str2, ", replaceKey="));
    }
}
