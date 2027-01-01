package com.newleaf.app.android.victor.notification;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/newleaf/app/android/victor/notification/CachePushIndexItem;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "id", "", "message_hash", "client_data", "Lcom/newleaf/app/android/victor/notification/CachePushIndexClientData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/notification/CachePushIndexClientData;)V", "getId", "()Ljava/lang/String;", "getMessage_hash", "getClient_data", "()Lcom/newleaf/app/android/victor/notification/CachePushIndexClientData;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CachePushIndexItem extends BaseBean {

    @Nullable
    private final CachePushIndexClientData client_data;

    @Nullable
    private final String id;

    @Nullable
    private final String message_hash;

    public CachePushIndexItem(@Nullable String str, @Nullable String str2, @Nullable CachePushIndexClientData cachePushIndexClientData) {
        this.id = str;
        this.message_hash = str2;
        this.client_data = cachePushIndexClientData;
    }

    public static /* synthetic */ CachePushIndexItem copy$default(CachePushIndexItem cachePushIndexItem, String str, String str2, CachePushIndexClientData cachePushIndexClientData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cachePushIndexItem.id;
        }
        if ((i2 & 2) != 0) {
            str2 = cachePushIndexItem.message_hash;
        }
        if ((i2 & 4) != 0) {
            cachePushIndexClientData = cachePushIndexItem.client_data;
        }
        return cachePushIndexItem.copy(str, str2, cachePushIndexClientData);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage_hash() {
        return this.message_hash;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CachePushIndexClientData getClient_data() {
        return this.client_data;
    }

    @NotNull
    public final CachePushIndexItem copy(@Nullable String id, @Nullable String message_hash, @Nullable CachePushIndexClientData client_data) {
        return new CachePushIndexItem(id, message_hash, client_data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CachePushIndexItem)) {
            return false;
        }
        CachePushIndexItem cachePushIndexItem = (CachePushIndexItem) other;
        return Intrinsics.b(this.id, cachePushIndexItem.id) && Intrinsics.b(this.message_hash, cachePushIndexItem.message_hash) && Intrinsics.b(this.client_data, cachePushIndexItem.client_data);
    }

    @Nullable
    public final CachePushIndexClientData getClient_data() {
        return this.client_data;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getMessage_hash() {
        return this.message_hash;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.message_hash;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        CachePushIndexClientData cachePushIndexClientData = this.client_data;
        return iHashCode2 + (cachePushIndexClientData != null ? cachePushIndexClientData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.id;
        String str2 = this.message_hash;
        CachePushIndexClientData cachePushIndexClientData = this.client_data;
        StringBuilder sbO = dv9.o("CachePushIndexItem(id=", str, ", message_hash=", str2, ", client_data=");
        sbO.append(cachePushIndexClientData);
        sbO.append(")");
        return sbO.toString();
    }
}
