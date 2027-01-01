package com.newleaf.app.android.victor.rewards.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.v10;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\bHÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bean/WatchAdTaskRule;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "list", "", "Lcom/newleaf/app/android/victor/rewards/bean/WatchAdTask;", "finished", "", "progressDesc", "", "descText", "<init>", "(Ljava/util/List;ILjava/lang/String;Ljava/lang/String;)V", "getList", "()Ljava/util/List;", "getFinished", "()I", "getProgressDesc", "()Ljava/lang/String;", "getDescText", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WatchAdTaskRule extends BaseBean {

    @SerializedName("desc_text")
    @Nullable
    private final String descText;
    private final int finished;

    @Nullable
    private final List<WatchAdTask> list;

    @SerializedName("progress_desc")
    @Nullable
    private final String progressDesc;

    public WatchAdTaskRule(@Nullable List<WatchAdTask> list, int i2, @Nullable String str, @Nullable String str2) {
        this.list = list;
        this.finished = i2;
        this.progressDesc = str;
        this.descText = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WatchAdTaskRule copy$default(WatchAdTaskRule watchAdTaskRule, List list, int i2, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = watchAdTaskRule.list;
        }
        if ((i3 & 2) != 0) {
            i2 = watchAdTaskRule.finished;
        }
        if ((i3 & 4) != 0) {
            str = watchAdTaskRule.progressDesc;
        }
        if ((i3 & 8) != 0) {
            str2 = watchAdTaskRule.descText;
        }
        return watchAdTaskRule.copy(list, i2, str, str2);
    }

    @Nullable
    public final List<WatchAdTask> component1() {
        return this.list;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getFinished() {
        return this.finished;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProgressDesc() {
        return this.progressDesc;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescText() {
        return this.descText;
    }

    @NotNull
    public final WatchAdTaskRule copy(@Nullable List<WatchAdTask> list, int finished, @Nullable String progressDesc, @Nullable String descText) {
        return new WatchAdTaskRule(list, finished, progressDesc, descText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchAdTaskRule)) {
            return false;
        }
        WatchAdTaskRule watchAdTaskRule = (WatchAdTaskRule) other;
        return Intrinsics.b(this.list, watchAdTaskRule.list) && this.finished == watchAdTaskRule.finished && Intrinsics.b(this.progressDesc, watchAdTaskRule.progressDesc) && Intrinsics.b(this.descText, watchAdTaskRule.descText);
    }

    @Nullable
    public final String getDescText() {
        return this.descText;
    }

    public final int getFinished() {
        return this.finished;
    }

    @Nullable
    public final List<WatchAdTask> getList() {
        return this.list;
    }

    @Nullable
    public final String getProgressDesc() {
        return this.progressDesc;
    }

    public int hashCode() {
        List<WatchAdTask> list = this.list;
        int iD = ij6.d(this.finished, (list == null ? 0 : list.hashCode()) * 31, 31);
        String str = this.progressDesc;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.descText;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        List<WatchAdTask> list = this.list;
        int i2 = this.finished;
        String str = this.progressDesc;
        String str2 = this.descText;
        StringBuilder sb = new StringBuilder("WatchAdTaskRule(list=");
        sb.append(list);
        sb.append(", finished=");
        sb.append(i2);
        sb.append(", progressDesc=");
        return v10.j(sb, str, ", descText=", str2, ")");
    }
}
