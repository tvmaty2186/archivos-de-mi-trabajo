package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/AiContentTag;", "Lcom/newleaf/app/android/victor/base/BaseBean;", TJAdUnitConstants.String.ENABLED, "", "displayDuration", "", "<init>", "(ZI)V", "getEnabled", "()Z", "getDisplayDuration", "()I", "component1", "component2", "copy", "equals", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AiContentTag extends BaseBean {

    @SerializedName("display_duration")
    private final int displayDuration;
    private final boolean enabled;

    public AiContentTag(boolean z, int i2) {
        this.enabled = z;
        this.displayDuration = i2;
    }

    public static /* synthetic */ AiContentTag copy$default(AiContentTag aiContentTag, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = aiContentTag.enabled;
        }
        if ((i3 & 2) != 0) {
            i2 = aiContentTag.displayDuration;
        }
        return aiContentTag.copy(z, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDisplayDuration() {
        return this.displayDuration;
    }

    @NotNull
    public final AiContentTag copy(boolean enabled, int displayDuration) {
        return new AiContentTag(enabled, displayDuration);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiContentTag)) {
            return false;
        }
        AiContentTag aiContentTag = (AiContentTag) other;
        return this.enabled == aiContentTag.enabled && this.displayDuration == aiContentTag.displayDuration;
    }

    public final int getDisplayDuration() {
        return this.displayDuration;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public int hashCode() {
        return Integer.hashCode(this.displayDuration) + (Boolean.hashCode(this.enabled) * 31);
    }

    @NotNull
    public String toString() {
        return "AiContentTag(enabled=" + this.enabled + ", displayDuration=" + this.displayDuration + ")";
    }
}
