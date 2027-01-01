package com.newleaf.app.android.victor.rewards.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bean/ModuleItem;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "moduleType", "", "moduleName", "", "countdown", "taskList", "", "Lcom/newleaf/app/android/victor/rewards/bean/TaskItem;", "<init>", "(ILjava/lang/String;ILjava/util/List;)V", "getModuleType", "()I", "getModuleName", "()Ljava/lang/String;", "getCountdown", "getTaskList", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ModuleItem extends BaseBean {
    private final int countdown;

    @Nullable
    private final String moduleName;
    private final int moduleType;

    @Nullable
    private final List<TaskItem> taskList;

    public ModuleItem(int i2, @Nullable String str, int i3, @Nullable List<TaskItem> list) {
        this.moduleType = i2;
        this.moduleName = str;
        this.countdown = i3;
        this.taskList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModuleItem copy$default(ModuleItem moduleItem, int i2, String str, int i3, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = moduleItem.moduleType;
        }
        if ((i4 & 2) != 0) {
            str = moduleItem.moduleName;
        }
        if ((i4 & 4) != 0) {
            i3 = moduleItem.countdown;
        }
        if ((i4 & 8) != 0) {
            list = moduleItem.taskList;
        }
        return moduleItem.copy(i2, str, i3, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getModuleType() {
        return this.moduleType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModuleName() {
        return this.moduleName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCountdown() {
        return this.countdown;
    }

    @Nullable
    public final List<TaskItem> component4() {
        return this.taskList;
    }

    @NotNull
    public final ModuleItem copy(int moduleType, @Nullable String moduleName, int countdown, @Nullable List<TaskItem> taskList) {
        return new ModuleItem(moduleType, moduleName, countdown, taskList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModuleItem)) {
            return false;
        }
        ModuleItem moduleItem = (ModuleItem) other;
        return this.moduleType == moduleItem.moduleType && Intrinsics.b(this.moduleName, moduleItem.moduleName) && this.countdown == moduleItem.countdown && Intrinsics.b(this.taskList, moduleItem.taskList);
    }

    public final int getCountdown() {
        return this.countdown;
    }

    @Nullable
    public final String getModuleName() {
        return this.moduleName;
    }

    public final int getModuleType() {
        return this.moduleType;
    }

    @Nullable
    public final List<TaskItem> getTaskList() {
        return this.taskList;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.moduleType) * 31;
        String str = this.moduleName;
        int iD = ij6.d(this.countdown, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        List<TaskItem> list = this.taskList;
        return iD + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        int i2 = this.moduleType;
        String str = this.moduleName;
        int i3 = this.countdown;
        List<TaskItem> list = this.taskList;
        StringBuilder sbN = dv9.n(i2, "ModuleItem(moduleType=", ", moduleName=", str, ", countdown=");
        sbN.append(i3);
        sbN.append(", taskList=");
        sbN.append(list);
        sbN.append(")");
        return sbN.toString();
    }
}
