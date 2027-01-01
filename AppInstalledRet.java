package com.newleaf.app.android.victor.webReward;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/AppInstalledRet;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "isInstalled", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AppInstalledRet extends BaseBean {
    private final boolean isInstalled;

    public AppInstalledRet(boolean z) {
        this.isInstalled = z;
    }

    public static /* synthetic */ AppInstalledRet copy$default(AppInstalledRet appInstalledRet, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = appInstalledRet.isInstalled;
        }
        return appInstalledRet.copy(z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsInstalled() {
        return this.isInstalled;
    }

    @NotNull
    public final AppInstalledRet copy(boolean isInstalled) {
        return new AppInstalledRet(isInstalled);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AppInstalledRet) && this.isInstalled == ((AppInstalledRet) other).isInstalled;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isInstalled);
    }

    public final boolean isInstalled() {
        return this.isInstalled;
    }

    @NotNull
    public String toString() {
        return "AppInstalledRet(isInstalled=" + this.isInstalled + ")";
    }
}
