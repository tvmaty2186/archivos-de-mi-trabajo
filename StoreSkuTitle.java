package com.newleaf.app.android.victor.profile.store;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ji1;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/newleaf/app/android/victor/profile/store/StoreSkuTitle;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "title", "", "<init>", "(Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StoreSkuTitle extends BaseBean {

    @NotNull
    private String title;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StoreSkuTitle(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 1) != 0) {
            str = ji1.o(R.string.top_up);
            str.getClass();
        }
        this(str);
    }

    public static /* synthetic */ StoreSkuTitle copy$default(StoreSkuTitle storeSkuTitle, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = storeSkuTitle.title;
        }
        return storeSkuTitle.copy(str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final StoreSkuTitle copy(@NotNull String title) {
        title.getClass();
        return new StoreSkuTitle(title);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof StoreSkuTitle) && Intrinsics.b(this.title, ((StoreSkuTitle) other).title);
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.title.hashCode();
    }

    public final void setTitle(@NotNull String str) {
        str.getClass();
        this.title = str;
    }

    @NotNull
    public String toString() {
        return yz0.h("StoreSkuTitle(title=", this.title, ")");
    }

    public StoreSkuTitle(@NotNull String str) {
        str.getClass();
        this.title = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StoreSkuTitle() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
