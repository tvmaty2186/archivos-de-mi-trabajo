package com.newleaf.app.android.victor.player.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/HdExperience;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "experience_end", "", "code", "<init>", "(II)V", "getExperience_end", "()I", "setExperience_end", "(I)V", "getCode", "setCode", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HdExperience extends BaseBean {
    private int code;
    private int experience_end;

    public HdExperience(int i2, int i3) {
        this.experience_end = i2;
        this.code = i3;
    }

    public static /* synthetic */ HdExperience copy$default(HdExperience hdExperience, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = hdExperience.experience_end;
        }
        if ((i4 & 2) != 0) {
            i3 = hdExperience.code;
        }
        return hdExperience.copy(i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getExperience_end() {
        return this.experience_end;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    @NotNull
    public final HdExperience copy(int experience_end, int code) {
        return new HdExperience(experience_end, code);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HdExperience)) {
            return false;
        }
        HdExperience hdExperience = (HdExperience) other;
        return this.experience_end == hdExperience.experience_end && this.code == hdExperience.code;
    }

    public final int getCode() {
        return this.code;
    }

    public final int getExperience_end() {
        return this.experience_end;
    }

    public int hashCode() {
        return Integer.hashCode(this.code) + (Integer.hashCode(this.experience_end) * 31);
    }

    public final void setCode(int i2) {
        this.code = i2;
    }

    public final void setExperience_end(int i2) {
        this.experience_end = i2;
    }

    @NotNull
    public String toString() {
        return ij6.j(this.experience_end, this.code, "HdExperience(experience_end=", ", code=", ")");
    }
}
