package com.newleaf.app.android.victor.bean;

import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.newleaf.app.android.victor.base.BaseBean;
import com.tapjoy.TJKeyValueStorageKt;
import defpackage.dv9;
import defpackage.js1;
import defpackage.qub;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J?\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0014\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0011\"\u0004\b\u0014\u0010\u0013¨\u0006 "}, d2 = {"Lcom/newleaf/app/android/victor/bean/BillFilterOptionInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", TJKeyValueStorageKt.KEY, "", "name", "", RewardPlus.ICON, "isSelected", "", "isClicked", "<init>", "(ILjava/lang/String;Ljava/lang/String;ZZ)V", "getKey", "()I", "getName", "()Ljava/lang/String;", "getIcon", "()Z", "setSelected", "(Z)V", "setClicked", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BillFilterOptionInfo extends BaseBean {

    @Nullable
    private final String icon;
    private boolean isClicked;
    private boolean isSelected;
    private final int key;

    @Nullable
    private final String name;

    public /* synthetic */ BillFilterOptionInfo(int i2, String str, String str2, boolean z, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, str, str2, (i3 & 8) != 0 ? false : z, (i3 & 16) != 0 ? false : z2);
    }

    public static /* synthetic */ BillFilterOptionInfo copy$default(BillFilterOptionInfo billFilterOptionInfo, int i2, String str, String str2, boolean z, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = billFilterOptionInfo.key;
        }
        if ((i3 & 2) != 0) {
            str = billFilterOptionInfo.name;
        }
        if ((i3 & 4) != 0) {
            str2 = billFilterOptionInfo.icon;
        }
        if ((i3 & 8) != 0) {
            z = billFilterOptionInfo.isSelected;
        }
        if ((i3 & 16) != 0) {
            z2 = billFilterOptionInfo.isClicked;
        }
        boolean z3 = z2;
        String str3 = str2;
        return billFilterOptionInfo.copy(i2, str, str3, z, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getKey() {
        return this.key;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsClicked() {
        return this.isClicked;
    }

    @NotNull
    public final BillFilterOptionInfo copy(int key, @Nullable String name, @Nullable String icon, boolean isSelected, boolean isClicked) {
        return new BillFilterOptionInfo(key, name, icon, isSelected, isClicked);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillFilterOptionInfo)) {
            return false;
        }
        BillFilterOptionInfo billFilterOptionInfo = (BillFilterOptionInfo) other;
        return this.key == billFilterOptionInfo.key && Intrinsics.b(this.name, billFilterOptionInfo.name) && Intrinsics.b(this.icon, billFilterOptionInfo.icon) && this.isSelected == billFilterOptionInfo.isSelected && this.isClicked == billFilterOptionInfo.isClicked;
    }

    @Nullable
    public final String getIcon() {
        return this.icon;
    }

    public final int getKey() {
        return this.key;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.key) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.icon;
        return Boolean.hashCode(this.isClicked) + qub.a((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.isSelected);
    }

    public final boolean isClicked() {
        return this.isClicked;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setClicked(boolean z) {
        this.isClicked = z;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    @NotNull
    public String toString() {
        int i2 = this.key;
        String str = this.name;
        String str2 = this.icon;
        boolean z = this.isSelected;
        boolean z2 = this.isClicked;
        StringBuilder sbN = dv9.n(i2, "BillFilterOptionInfo(key=", ", name=", str, ", icon=");
        dv9.y(sbN, str2, ", isSelected=", z, ", isClicked=");
        return js1.l(sbN, z2, ")");
    }

    public BillFilterOptionInfo(int i2, @Nullable String str, @Nullable String str2, boolean z, boolean z2) {
        this.key = i2;
        this.name = str;
        this.icon = str2;
        this.isSelected = z;
        this.isClicked = z2;
    }
}
