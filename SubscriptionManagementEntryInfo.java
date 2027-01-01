package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/newleaf/app/android/victor/bean/SubscriptionManagementEntryInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "switch", "", "url", "", "<init>", "(ZLjava/lang/String;)V", "getSwitch", "()Z", "setSwitch", "(Z)V", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SubscriptionManagementEntryInfo extends BaseBean {
    private boolean switch;

    @Nullable
    private String url;

    public /* synthetic */ SubscriptionManagementEntryInfo(boolean z, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i2 & 2) != 0 ? null : str);
    }

    public static /* synthetic */ SubscriptionManagementEntryInfo copy$default(SubscriptionManagementEntryInfo subscriptionManagementEntryInfo, boolean z, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = subscriptionManagementEntryInfo.switch;
        }
        if ((i2 & 2) != 0) {
            str = subscriptionManagementEntryInfo.url;
        }
        return subscriptionManagementEntryInfo.copy(z, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSwitch() {
        return this.switch;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final SubscriptionManagementEntryInfo copy(boolean z, @Nullable String url) {
        return new SubscriptionManagementEntryInfo(z, url);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriptionManagementEntryInfo)) {
            return false;
        }
        SubscriptionManagementEntryInfo subscriptionManagementEntryInfo = (SubscriptionManagementEntryInfo) other;
        return this.switch == subscriptionManagementEntryInfo.switch && Intrinsics.b(this.url, subscriptionManagementEntryInfo.url);
    }

    public final boolean getSwitch() {
        return this.switch;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.switch) * 31;
        String str = this.url;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final void setSwitch(boolean z) {
        this.switch = z;
    }

    public final void setUrl(@Nullable String str) {
        this.url = str;
    }

    @NotNull
    public String toString() {
        return "SubscriptionManagementEntryInfo(switch=" + this.switch + ", url=" + this.url + ")";
    }

    public SubscriptionManagementEntryInfo(boolean z, @Nullable String str) {
        this.switch = z;
        this.url = str;
    }
}
