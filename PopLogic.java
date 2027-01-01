package com.newleaf.app.android.victor.dialog.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003JA\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/newleaf/app/android/victor/dialog/bean/PopLogic;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "activityId", "", "url", "version", "type", "", "actionType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "getActivityId", "()Ljava/lang/String;", "getUrl", "getVersion", "getType", "()I", "getActionType", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PopLogic extends BaseBean {
    private final int actionType;

    @SerializedName("activity_id")
    @Nullable
    private final String activityId;
    private final int type;

    @Nullable
    private final String url;

    @Nullable
    private final String version;

    public PopLogic(@Nullable String str, @Nullable String str2, @Nullable String str3, int i2, int i3) {
        this.activityId = str;
        this.url = str2;
        this.version = str3;
        this.type = i2;
        this.actionType = i3;
    }

    public static /* synthetic */ PopLogic copy$default(PopLogic popLogic, String str, String str2, String str3, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = popLogic.activityId;
        }
        if ((i4 & 2) != 0) {
            str2 = popLogic.url;
        }
        if ((i4 & 4) != 0) {
            str3 = popLogic.version;
        }
        if ((i4 & 8) != 0) {
            i2 = popLogic.type;
        }
        if ((i4 & 16) != 0) {
            i3 = popLogic.actionType;
        }
        int i5 = i3;
        String str4 = str3;
        return popLogic.copy(str, str2, str4, i2, i5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getActivityId() {
        return this.activityId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getActionType() {
        return this.actionType;
    }

    @NotNull
    public final PopLogic copy(@Nullable String activityId, @Nullable String url, @Nullable String version, int type, int actionType) {
        return new PopLogic(activityId, url, version, type, actionType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PopLogic)) {
            return false;
        }
        PopLogic popLogic = (PopLogic) other;
        return Intrinsics.b(this.activityId, popLogic.activityId) && Intrinsics.b(this.url, popLogic.url) && Intrinsics.b(this.version, popLogic.version) && this.type == popLogic.type && this.actionType == popLogic.actionType;
    }

    public final int getActionType() {
        return this.actionType;
    }

    @Nullable
    public final String getActivityId() {
        return this.activityId;
    }

    public final int getType() {
        return this.type;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        String str = this.activityId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.url;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.version;
        return Integer.hashCode(this.actionType) + ij6.d(this.type, (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31);
    }

    @NotNull
    public String toString() {
        String str = this.activityId;
        String str2 = this.url;
        String str3 = this.version;
        int i2 = this.type;
        int i3 = this.actionType;
        StringBuilder sbO = dv9.o("PopLogic(activityId=", str, ", url=", str2, ", version=");
        yz0.l(i2, str3, ", type=", ", actionType=", sbO);
        return js1.k(sbO, ")", i3);
    }
}
