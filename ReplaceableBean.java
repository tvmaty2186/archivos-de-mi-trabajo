package com.newleaf.app.android.victor.vip;

import com.google.gson.annotations.SerializedName;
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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/vip/ReplaceableBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "replaceableKey", "", "replaceableValue", "replaceableUrl", "jumpType", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getReplaceableKey", "()Ljava/lang/String;", "getReplaceableValue", "getReplaceableUrl", "getJumpType", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReplaceableBean extends BaseBean {

    @SerializedName("replaceable_type")
    private final int jumpType;

    @SerializedName("replaceable_key")
    @Nullable
    private final String replaceableKey;

    @SerializedName("replaceable_url")
    @Nullable
    private final String replaceableUrl;

    @SerializedName("replaceable_value")
    @Nullable
    private final String replaceableValue;

    public ReplaceableBean(@Nullable String str, @Nullable String str2, @Nullable String str3, int i2) {
        this.replaceableKey = str;
        this.replaceableValue = str2;
        this.replaceableUrl = str3;
        this.jumpType = i2;
    }

    public static /* synthetic */ ReplaceableBean copy$default(ReplaceableBean replaceableBean, String str, String str2, String str3, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = replaceableBean.replaceableKey;
        }
        if ((i3 & 2) != 0) {
            str2 = replaceableBean.replaceableValue;
        }
        if ((i3 & 4) != 0) {
            str3 = replaceableBean.replaceableUrl;
        }
        if ((i3 & 8) != 0) {
            i2 = replaceableBean.jumpType;
        }
        return replaceableBean.copy(str, str2, str3, i2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getReplaceableKey() {
        return this.replaceableKey;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReplaceableValue() {
        return this.replaceableValue;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReplaceableUrl() {
        return this.replaceableUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getJumpType() {
        return this.jumpType;
    }

    @NotNull
    public final ReplaceableBean copy(@Nullable String replaceableKey, @Nullable String replaceableValue, @Nullable String replaceableUrl, int jumpType) {
        return new ReplaceableBean(replaceableKey, replaceableValue, replaceableUrl, jumpType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReplaceableBean)) {
            return false;
        }
        ReplaceableBean replaceableBean = (ReplaceableBean) other;
        return Intrinsics.b(this.replaceableKey, replaceableBean.replaceableKey) && Intrinsics.b(this.replaceableValue, replaceableBean.replaceableValue) && Intrinsics.b(this.replaceableUrl, replaceableBean.replaceableUrl) && this.jumpType == replaceableBean.jumpType;
    }

    public final int getJumpType() {
        return this.jumpType;
    }

    @Nullable
    public final String getReplaceableKey() {
        return this.replaceableKey;
    }

    @Nullable
    public final String getReplaceableUrl() {
        return this.replaceableUrl;
    }

    @Nullable
    public final String getReplaceableValue() {
        return this.replaceableValue;
    }

    public int hashCode() {
        String str = this.replaceableKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.replaceableValue;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.replaceableUrl;
        return Integer.hashCode(this.jumpType) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        String str = this.replaceableKey;
        String str2 = this.replaceableValue;
        return qub.e(this.jumpType, this.replaceableUrl, ", jumpType=", ")", dv9.o("ReplaceableBean(replaceableKey=", str, ", replaceableValue=", str2, ", replaceableUrl="));
    }
}
