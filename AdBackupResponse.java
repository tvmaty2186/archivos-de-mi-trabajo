package com.newleaf.app.android.victor.ad.backup;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/newleaf/app/android/victor/ad/backup/AdBackupResponse;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "lists", "", "Lcom/newleaf/app/android/victor/ad/backup/AdBackupBean;", "waitTimeS", "", "<init>", "(Ljava/util/List;J)V", "getLists", "()Ljava/util/List;", "getWaitTimeS", "()J", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AdBackupResponse extends BaseBean {

    @Nullable
    private final List<AdBackupBean> lists;
    private final long waitTimeS;

    public /* synthetic */ AdBackupResponse(List list, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i2 & 2) != 0 ? 5L : j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdBackupResponse copy$default(AdBackupResponse adBackupResponse, List list, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = adBackupResponse.lists;
        }
        if ((i2 & 2) != 0) {
            j = adBackupResponse.waitTimeS;
        }
        return adBackupResponse.copy(list, j);
    }

    @Nullable
    public final List<AdBackupBean> component1() {
        return this.lists;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getWaitTimeS() {
        return this.waitTimeS;
    }

    @NotNull
    public final AdBackupResponse copy(@Nullable List<AdBackupBean> lists, long waitTimeS) {
        return new AdBackupResponse(lists, waitTimeS);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdBackupResponse)) {
            return false;
        }
        AdBackupResponse adBackupResponse = (AdBackupResponse) other;
        return Intrinsics.b(this.lists, adBackupResponse.lists) && this.waitTimeS == adBackupResponse.waitTimeS;
    }

    @Nullable
    public final List<AdBackupBean> getLists() {
        return this.lists;
    }

    public final long getWaitTimeS() {
        return this.waitTimeS;
    }

    public int hashCode() {
        List<AdBackupBean> list = this.lists;
        return Long.hashCode(this.waitTimeS) + ((list == null ? 0 : list.hashCode()) * 31);
    }

    @NotNull
    public String toString() {
        return "AdBackupResponse(lists=" + this.lists + ", waitTimeS=" + this.waitTimeS + ")";
    }

    public AdBackupResponse(@Nullable List<AdBackupBean> list, long j) {
        this.lists = list;
        this.waitTimeS = j;
    }
}
