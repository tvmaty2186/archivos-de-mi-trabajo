package com.newleaf.app.android.victor.vip;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.js1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003JA\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/newleaf/app/android/victor/vip/VipTipsBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "tips", "", "replaceValue", "linkUrl", "replaceKey", "jumpType", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getTips", "()Ljava/lang/String;", "getReplaceValue", "getLinkUrl", "getReplaceKey", "getJumpType", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VipTipsBean extends BaseBean {
    private final int jumpType;

    @Nullable
    private final String linkUrl;

    @Nullable
    private final String replaceKey;

    @Nullable
    private final String replaceValue;

    @NotNull
    private final String tips;

    public VipTipsBean(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i2) {
        str.getClass();
        this.tips = str;
        this.replaceValue = str2;
        this.linkUrl = str3;
        this.replaceKey = str4;
        this.jumpType = i2;
    }

    public static /* synthetic */ VipTipsBean copy$default(VipTipsBean vipTipsBean, String str, String str2, String str3, String str4, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = vipTipsBean.tips;
        }
        if ((i3 & 2) != 0) {
            str2 = vipTipsBean.replaceValue;
        }
        if ((i3 & 4) != 0) {
            str3 = vipTipsBean.linkUrl;
        }
        if ((i3 & 8) != 0) {
            str4 = vipTipsBean.replaceKey;
        }
        if ((i3 & 16) != 0) {
            i2 = vipTipsBean.jumpType;
        }
        int i4 = i2;
        String str5 = str3;
        return vipTipsBean.copy(str, str2, str5, str4, i4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTips() {
        return this.tips;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReplaceValue() {
        return this.replaceValue;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLinkUrl() {
        return this.linkUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getReplaceKey() {
        return this.replaceKey;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getJumpType() {
        return this.jumpType;
    }

    @NotNull
    public final VipTipsBean copy(@NotNull String tips, @Nullable String replaceValue, @Nullable String linkUrl, @Nullable String replaceKey, int jumpType) {
        tips.getClass();
        return new VipTipsBean(tips, replaceValue, linkUrl, replaceKey, jumpType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VipTipsBean)) {
            return false;
        }
        VipTipsBean vipTipsBean = (VipTipsBean) other;
        return Intrinsics.b(this.tips, vipTipsBean.tips) && Intrinsics.b(this.replaceValue, vipTipsBean.replaceValue) && Intrinsics.b(this.linkUrl, vipTipsBean.linkUrl) && Intrinsics.b(this.replaceKey, vipTipsBean.replaceKey) && this.jumpType == vipTipsBean.jumpType;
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

    @NotNull
    public final String getTips() {
        return this.tips;
    }

    public int hashCode() {
        int iHashCode = this.tips.hashCode() * 31;
        String str = this.replaceValue;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.linkUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.replaceKey;
        return Integer.hashCode(this.jumpType) + ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        String str = this.tips;
        String str2 = this.replaceValue;
        String str3 = this.linkUrl;
        String str4 = this.replaceKey;
        int i2 = this.jumpType;
        StringBuilder sbO = dv9.o("VipTipsBean(tips=", str, ", replaceValue=", str2, ", linkUrl=");
        dv9.x(sbO, str3, ", replaceKey=", str4, ", jumpType=");
        return js1.k(sbO, ")", i2);
    }
}
