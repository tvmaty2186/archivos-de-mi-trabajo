package com.newleaf.app.android.victor.bean;

import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/newleaf/app/android/victor/bean/WebRewardUpdateWatchTask;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "multiVideoTask", "", "Lcom/newleaf/app/android/victor/bean/WatchVideoTask;", "isTotalUpdate", "", "<init>", "(Ljava/util/List;Z)V", "getMultiVideoTask", "()Ljava/util/List;", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WebRewardUpdateWatchTask extends BaseBean {

    @SerializedName("__is_total__")
    private final boolean isTotalUpdate;

    @SerializedName("__total_data__")
    @Nullable
    private final List<WatchVideoTask> multiVideoTask;

    public /* synthetic */ WebRewardUpdateWatchTask(List list, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : list, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WebRewardUpdateWatchTask copy$default(WebRewardUpdateWatchTask webRewardUpdateWatchTask, List list, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = webRewardUpdateWatchTask.multiVideoTask;
        }
        if ((i2 & 2) != 0) {
            z = webRewardUpdateWatchTask.isTotalUpdate;
        }
        return webRewardUpdateWatchTask.copy(list, z);
    }

    @Nullable
    public final List<WatchVideoTask> component1() {
        return this.multiVideoTask;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsTotalUpdate() {
        return this.isTotalUpdate;
    }

    @NotNull
    public final WebRewardUpdateWatchTask copy(@Nullable List<WatchVideoTask> multiVideoTask, boolean isTotalUpdate) {
        return new WebRewardUpdateWatchTask(multiVideoTask, isTotalUpdate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebRewardUpdateWatchTask)) {
            return false;
        }
        WebRewardUpdateWatchTask webRewardUpdateWatchTask = (WebRewardUpdateWatchTask) other;
        return Intrinsics.b(this.multiVideoTask, webRewardUpdateWatchTask.multiVideoTask) && this.isTotalUpdate == webRewardUpdateWatchTask.isTotalUpdate;
    }

    @Nullable
    public final List<WatchVideoTask> getMultiVideoTask() {
        return this.multiVideoTask;
    }

    public int hashCode() {
        List<WatchVideoTask> list = this.multiVideoTask;
        return Boolean.hashCode(this.isTotalUpdate) + ((list == null ? 0 : list.hashCode()) * 31);
    }

    public final boolean isTotalUpdate() {
        return this.isTotalUpdate;
    }

    @NotNull
    public String toString() {
        return "WebRewardUpdateWatchTask(multiVideoTask=" + this.multiVideoTask + ", isTotalUpdate=" + this.isTotalUpdate + ")";
    }

    public WebRewardUpdateWatchTask(@Nullable List<WatchVideoTask> list, boolean z) {
        this.multiVideoTask = list;
        this.isTotalUpdate = z;
    }
}
