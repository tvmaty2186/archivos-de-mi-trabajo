package com.newleaf.app.android.victor.library.bean;

import com.google.gson.annotations.SerializedName;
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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/newleaf/app/android/victor/library/bean/NewMyListTabInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "tabKey", "", "title", "defaultSelected", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getTabKey", "()Ljava/lang/String;", "getTitle", "getDefaultSelected", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NewMyListTabInfo extends BaseBean {

    @SerializedName("default_selected")
    private final int defaultSelected;

    @SerializedName("tab_key")
    @Nullable
    private final String tabKey;

    @Nullable
    private final String title;

    public /* synthetic */ NewMyListTabInfo(String str, String str2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? 0 : i2);
    }

    public static /* synthetic */ NewMyListTabInfo copy$default(NewMyListTabInfo newMyListTabInfo, String str, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = newMyListTabInfo.tabKey;
        }
        if ((i3 & 2) != 0) {
            str2 = newMyListTabInfo.title;
        }
        if ((i3 & 4) != 0) {
            i2 = newMyListTabInfo.defaultSelected;
        }
        return newMyListTabInfo.copy(str, str2, i2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTabKey() {
        return this.tabKey;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDefaultSelected() {
        return this.defaultSelected;
    }

    @NotNull
    public final NewMyListTabInfo copy(@Nullable String tabKey, @Nullable String title, int defaultSelected) {
        return new NewMyListTabInfo(tabKey, title, defaultSelected);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewMyListTabInfo)) {
            return false;
        }
        NewMyListTabInfo newMyListTabInfo = (NewMyListTabInfo) other;
        return Intrinsics.b(this.tabKey, newMyListTabInfo.tabKey) && Intrinsics.b(this.title, newMyListTabInfo.title) && this.defaultSelected == newMyListTabInfo.defaultSelected;
    }

    public final int getDefaultSelected() {
        return this.defaultSelected;
    }

    @Nullable
    public final String getTabKey() {
        return this.tabKey;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.tabKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        return Integer.hashCode(this.defaultSelected) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        String str = this.tabKey;
        String str2 = this.title;
        return js1.k(dv9.o("NewMyListTabInfo(tabKey=", str, ", title=", str2, ", defaultSelected="), ")", this.defaultSelected);
    }

    public NewMyListTabInfo(@Nullable String str, @Nullable String str2, int i2) {
        this.tabKey = str;
        this.title = str2;
        this.defaultSelected = i2;
    }

    public NewMyListTabInfo() {
        this(null, null, 0, 7, null);
    }
}
