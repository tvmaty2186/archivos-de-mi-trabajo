package com.newleaf.app.android.victor.webReward;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.dv9;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u000b\"\u0004\b\r\u0010\u000eR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/FloatingBoxActionParams;", "Lcom/newleaf/app/android/victor/base/BaseBean;", HandleInvocationsFromAdViewer.KEY_ACTION, "", "id", "report", "", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getAction", "()Ljava/lang/String;", "getId", "setId", "(Ljava/lang/String;)V", "getReport", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FloatingBoxActionParams extends BaseBean {

    @NotNull
    private final String action;

    @Nullable
    private String id;

    @Nullable
    private final Map<String, Integer> report;

    public /* synthetic */ FloatingBoxActionParams(String str, String str2, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FloatingBoxActionParams copy$default(FloatingBoxActionParams floatingBoxActionParams, String str, String str2, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = floatingBoxActionParams.action;
        }
        if ((i2 & 2) != 0) {
            str2 = floatingBoxActionParams.id;
        }
        if ((i2 & 4) != 0) {
            map = floatingBoxActionParams.report;
        }
        return floatingBoxActionParams.copy(str, str2, map);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final Map<String, Integer> component3() {
        return this.report;
    }

    @NotNull
    public final FloatingBoxActionParams copy(@NotNull String action, @Nullable String id, @Nullable Map<String, Integer> report) {
        action.getClass();
        return new FloatingBoxActionParams(action, id, report);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FloatingBoxActionParams)) {
            return false;
        }
        FloatingBoxActionParams floatingBoxActionParams = (FloatingBoxActionParams) other;
        return Intrinsics.b(this.action, floatingBoxActionParams.action) && Intrinsics.b(this.id, floatingBoxActionParams.id) && Intrinsics.b(this.report, floatingBoxActionParams.report);
    }

    @NotNull
    public final String getAction() {
        return this.action;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final Map<String, Integer> getReport() {
        return this.report;
    }

    public int hashCode() {
        int iHashCode = this.action.hashCode() * 31;
        String str = this.id;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, Integer> map = this.report;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final void setId(@Nullable String str) {
        this.id = str;
    }

    @NotNull
    public String toString() {
        String str = this.action;
        String str2 = this.id;
        Map<String, Integer> map = this.report;
        StringBuilder sbO = dv9.o("FloatingBoxActionParams(action=", str, ", id=", str2, ", report=");
        sbO.append(map);
        sbO.append(")");
        return sbO.toString();
    }

    public FloatingBoxActionParams(@NotNull String str, @Nullable String str2, @Nullable Map<String, Integer> map) {
        str.getClass();
        this.action = str;
        this.id = str2;
        this.report = map;
    }
}
