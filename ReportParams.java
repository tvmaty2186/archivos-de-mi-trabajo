package com.newleaf.app.android.victor.webReward;

import com.crazymaple.eventtracking.TrackingParamKeys;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.v10;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000e\u0010\u0011\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\rJ4\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0004HÖ\u0081\u0004R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0006\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/ReportParams;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/newleaf/app/android/victor/base/BaseBean;", "eventName", "", "childEventName", TrackingParamKeys.PROPERTIES, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "getEventName", "()Ljava/lang/String;", "getChildEventName", "getProperties", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lcom/newleaf/app/android/victor/webReward/ReportParams;", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReportParams<T> extends BaseBean {

    @Nullable
    private final String childEventName;

    @NotNull
    private final String eventName;
    private final T properties;

    public ReportParams(@NotNull String str, @Nullable String str2, T t) {
        str.getClass();
        this.eventName = str;
        this.childEventName = str2;
        this.properties = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReportParams copy$default(ReportParams reportParams, String str, String str2, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            str = reportParams.eventName;
        }
        if ((i2 & 2) != 0) {
            str2 = reportParams.childEventName;
        }
        if ((i2 & 4) != 0) {
            obj = reportParams.properties;
        }
        return reportParams.copy(str, str2, obj);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getChildEventName() {
        return this.childEventName;
    }

    public final T component3() {
        return this.properties;
    }

    @NotNull
    public final ReportParams<T> copy(@NotNull String eventName, @Nullable String childEventName, T properties) {
        eventName.getClass();
        return new ReportParams<>(eventName, childEventName, properties);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReportParams)) {
            return false;
        }
        ReportParams reportParams = (ReportParams) other;
        return Intrinsics.b(this.eventName, reportParams.eventName) && Intrinsics.b(this.childEventName, reportParams.childEventName) && Intrinsics.b(this.properties, reportParams.properties);
    }

    @Nullable
    public final String getChildEventName() {
        return this.childEventName;
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }

    public final T getProperties() {
        return this.properties;
    }

    public int hashCode() {
        int iHashCode = this.eventName.hashCode() * 31;
        String str = this.childEventName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        T t = this.properties;
        return iHashCode2 + (t != null ? t.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return v10.f(this.properties, ")", dv9.o("ReportParams(eventName=", this.eventName, ", childEventName=", this.childEventName, ", properties="));
    }
}
