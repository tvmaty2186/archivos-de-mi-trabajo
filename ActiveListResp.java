package com.newleaf.app.android.victor.upload;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.qub;
import defpackage.y02;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0013B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/newleaf/app/android/victor/upload/ActiveListResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "activityTagLists", "", "Lcom/newleaf/app/android/victor/upload/ActiveListResp$ActiveBean;", "<init>", "(Ljava/util/List;)V", "getActivityTagLists", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ActiveBean", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ActiveListResp extends BaseBean {

    @NotNull
    private final List<ActiveBean> activityTagLists;

    public ActiveListResp(@NotNull List<ActiveBean> list) {
        list.getClass();
        this.activityTagLists = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ActiveListResp copy$default(ActiveListResp activeListResp, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = activeListResp.activityTagLists;
        }
        return activeListResp.copy(list);
    }

    @NotNull
    public final List<ActiveBean> component1() {
        return this.activityTagLists;
    }

    @NotNull
    public final ActiveListResp copy(@NotNull List<ActiveBean> activityTagLists) {
        activityTagLists.getClass();
        return new ActiveListResp(activityTagLists);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ActiveListResp) && Intrinsics.b(this.activityTagLists, ((ActiveListResp) other).activityTagLists);
    }

    @NotNull
    public final List<ActiveBean> getActivityTagLists() {
        return this.activityTagLists;
    }

    public int hashCode() {
        return this.activityTagLists.hashCode();
    }

    @NotNull
    public String toString() {
        return qub.g("ActiveListResp(activityTagLists=", ")", this.activityTagLists);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/newleaf/app/android/victor/upload/ActiveListResp$ActiveBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "id", "", "name", "", "relation", "isSelected", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Z)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getRelation", "()Z", "setSelected", "(Z)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ActiveBean extends BaseBean {
        private final int id;
        private boolean isSelected;

        @NotNull
        private final String name;

        @NotNull
        private final String relation;

        public ActiveBean(int i2, @NotNull String str, @NotNull String str2, boolean z) {
            str.getClass();
            str2.getClass();
            this.id = i2;
            this.name = str;
            this.relation = str2;
            this.isSelected = z;
        }

        public static /* synthetic */ ActiveBean copy$default(ActiveBean activeBean, int i2, String str, String str2, boolean z, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = activeBean.id;
            }
            if ((i3 & 2) != 0) {
                str = activeBean.name;
            }
            if ((i3 & 4) != 0) {
                str2 = activeBean.relation;
            }
            if ((i3 & 8) != 0) {
                z = activeBean.isSelected;
            }
            return activeBean.copy(i2, str, str2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getRelation() {
            return this.relation;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsSelected() {
            return this.isSelected;
        }

        @NotNull
        public final ActiveBean copy(int id, @NotNull String name, @NotNull String relation, boolean isSelected) {
            name.getClass();
            relation.getClass();
            return new ActiveBean(id, name, relation, isSelected);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActiveBean)) {
                return false;
            }
            ActiveBean activeBean = (ActiveBean) other;
            return this.id == activeBean.id && Intrinsics.b(this.name, activeBean.name) && Intrinsics.b(this.relation, activeBean.relation) && this.isSelected == activeBean.isSelected;
        }

        public final int getId() {
            return this.id;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final String getRelation() {
            return this.relation;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isSelected) + y02.d(y02.d(Integer.hashCode(this.id) * 31, 31, this.name), 31, this.relation);
        }

        public final boolean isSelected() {
            return this.isSelected;
        }

        public final void setSelected(boolean z) {
            this.isSelected = z;
        }

        @NotNull
        public String toString() {
            int i2 = this.id;
            String str = this.name;
            String str2 = this.relation;
            boolean z = this.isSelected;
            StringBuilder sbN = dv9.n(i2, "ActiveBean(id=", ", name=", str, ", relation=");
            sbN.append(str2);
            sbN.append(", isSelected=");
            sbN.append(z);
            sbN.append(")");
            return sbN.toString();
        }

        public /* synthetic */ ActiveBean(int i2, String str, String str2, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2, str, str2, (i3 & 8) != 0 ? false : z);
        }
    }
}
