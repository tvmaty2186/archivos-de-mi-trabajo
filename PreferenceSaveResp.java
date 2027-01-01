package com.newleaf.app.android.victor.profile.preference;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/newleaf/app/android/victor/profile/preference/PreferenceSaveResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "hasChanged", "", "<init>", "(Z)V", "getHasChanged", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PreferenceSaveResp extends BaseBean {

    @SerializedName("has_changed")
    private final boolean hasChanged;

    public PreferenceSaveResp(boolean z) {
        this.hasChanged = z;
    }

    public static /* synthetic */ PreferenceSaveResp copy$default(PreferenceSaveResp preferenceSaveResp, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = preferenceSaveResp.hasChanged;
        }
        return preferenceSaveResp.copy(z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getHasChanged() {
        return this.hasChanged;
    }

    @NotNull
    public final PreferenceSaveResp copy(boolean hasChanged) {
        return new PreferenceSaveResp(hasChanged);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PreferenceSaveResp) && this.hasChanged == ((PreferenceSaveResp) other).hasChanged;
    }

    public final boolean getHasChanged() {
        return this.hasChanged;
    }

    public int hashCode() {
        return Boolean.hashCode(this.hasChanged);
    }

    @NotNull
    public String toString() {
        return "PreferenceSaveResp(hasChanged=" + this.hasChanged + ")";
    }
}
