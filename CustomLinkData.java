package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/newleaf/app/android/victor/bean/CustomLinkData;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "afEnable", "", "ap_link", "Lcom/newleaf/app/android/victor/bean/AppLinkInfo;", "<init>", "(ILcom/newleaf/app/android/victor/bean/AppLinkInfo;)V", "getAfEnable", "()I", "setAfEnable", "(I)V", "getAp_link", "()Lcom/newleaf/app/android/victor/bean/AppLinkInfo;", "setAp_link", "(Lcom/newleaf/app/android/victor/bean/AppLinkInfo;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CustomLinkData extends BaseBean {
    private int afEnable;

    @Nullable
    private AppLinkInfo ap_link;

    public CustomLinkData(int i2, @Nullable AppLinkInfo appLinkInfo) {
        this.afEnable = i2;
        this.ap_link = appLinkInfo;
    }

    public static /* synthetic */ CustomLinkData copy$default(CustomLinkData customLinkData, int i2, AppLinkInfo appLinkInfo, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = customLinkData.afEnable;
        }
        if ((i3 & 2) != 0) {
            appLinkInfo = customLinkData.ap_link;
        }
        return customLinkData.copy(i2, appLinkInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAfEnable() {
        return this.afEnable;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AppLinkInfo getAp_link() {
        return this.ap_link;
    }

    @NotNull
    public final CustomLinkData copy(int afEnable, @Nullable AppLinkInfo ap_link) {
        return new CustomLinkData(afEnable, ap_link);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomLinkData)) {
            return false;
        }
        CustomLinkData customLinkData = (CustomLinkData) other;
        return this.afEnable == customLinkData.afEnable && Intrinsics.b(this.ap_link, customLinkData.ap_link);
    }

    public final int getAfEnable() {
        return this.afEnable;
    }

    @Nullable
    public final AppLinkInfo getAp_link() {
        return this.ap_link;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.afEnable) * 31;
        AppLinkInfo appLinkInfo = this.ap_link;
        return iHashCode + (appLinkInfo == null ? 0 : appLinkInfo.hashCode());
    }

    public final void setAfEnable(int i2) {
        this.afEnable = i2;
    }

    public final void setAp_link(@Nullable AppLinkInfo appLinkInfo) {
        this.ap_link = appLinkInfo;
    }

    @NotNull
    public String toString() {
        return "CustomLinkData(afEnable=" + this.afEnable + ", ap_link=" + this.ap_link + ")";
    }
}
