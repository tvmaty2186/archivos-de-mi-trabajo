package com.newleaf.app.android.victor.config;

import com.unity3d.services.core.fid.Constants;
import defpackage.v10;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÆ\u0003J+\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/newleaf/app/android/victor/config/WebLoadStatus;", "", "statusType", "", "param", "instance", "<init>", "(ILjava/lang/Object;Ljava/lang/Object;)V", "getStatusType", "()I", "setStatusType", "(I)V", "getParam", "()Ljava/lang/Object;", "setParam", "(Ljava/lang/Object;)V", Constants.GET_INSTANCE, "setInstance", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WebLoadStatus {

    @Nullable
    private Object instance;

    @Nullable
    private Object param;
    private int statusType;

    public /* synthetic */ WebLoadStatus(int i2, Object obj, Object obj2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i3 & 2) != 0 ? null : obj, (i3 & 4) != 0 ? null : obj2);
    }

    public static /* synthetic */ WebLoadStatus copy$default(WebLoadStatus webLoadStatus, int i2, Object obj, Object obj2, int i3, Object obj3) {
        if ((i3 & 1) != 0) {
            i2 = webLoadStatus.statusType;
        }
        if ((i3 & 2) != 0) {
            obj = webLoadStatus.param;
        }
        if ((i3 & 4) != 0) {
            obj2 = webLoadStatus.instance;
        }
        return webLoadStatus.copy(i2, obj, obj2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatusType() {
        return this.statusType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getParam() {
        return this.param;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Object getInstance() {
        return this.instance;
    }

    @NotNull
    public final WebLoadStatus copy(int statusType, @Nullable Object param, @Nullable Object instance) {
        return new WebLoadStatus(statusType, param, instance);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebLoadStatus)) {
            return false;
        }
        WebLoadStatus webLoadStatus = (WebLoadStatus) other;
        return this.statusType == webLoadStatus.statusType && Intrinsics.b(this.param, webLoadStatus.param) && Intrinsics.b(this.instance, webLoadStatus.instance);
    }

    @Nullable
    public final Object getInstance() {
        return this.instance;
    }

    @Nullable
    public final Object getParam() {
        return this.param;
    }

    public final int getStatusType() {
        return this.statusType;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.statusType) * 31;
        Object obj = this.param;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.instance;
        return iHashCode2 + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final void setInstance(@Nullable Object obj) {
        this.instance = obj;
    }

    public final void setParam(@Nullable Object obj) {
        this.param = obj;
    }

    public final void setStatusType(int i2) {
        this.statusType = i2;
    }

    @NotNull
    public String toString() {
        int i2 = this.statusType;
        Object obj = this.param;
        Object obj2 = this.instance;
        StringBuilder sb = new StringBuilder("WebLoadStatus(statusType=");
        sb.append(i2);
        sb.append(", param=");
        sb.append(obj);
        sb.append(", instance=");
        return v10.f(obj2, ")", sb);
    }

    public WebLoadStatus(int i2, @Nullable Object obj, @Nullable Object obj2) {
        this.statusType = i2;
        this.param = obj;
        this.instance = obj2;
    }
}
