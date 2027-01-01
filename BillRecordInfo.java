package com.newleaf.app.android.victor.bean;

import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.qub;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003JC\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010#\u001a\u00020\u00172\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0083\u0004J\n\u0010&\u001a\u00020'HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u001a\u0010\u0012\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001a¨\u0006)"}, d2 = {"Lcom/newleaf/app/android/victor/bean/BillRecordInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "title", "", "subtitle", "num", "optime", "", RewardPlus.ICON, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getNum", "getOptime", "()J", "getIcon", "formatTime", "getFormatTime", "setFormatTime", "(Ljava/lang/String;)V", "isOnlyItem", "", "()Z", "setOnlyItem", "(Z)V", "isLastItem", "setLastItem", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BillRecordInfo extends BaseBean {

    @NotNull
    private String formatTime = "";

    @Nullable
    private final String icon;
    private boolean isLastItem;
    private boolean isOnlyItem;

    @Nullable
    private final String num;
    private final long optime;

    @Nullable
    private final String subtitle;

    @Nullable
    private final String title;

    public BillRecordInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, long j, @Nullable String str4) {
        this.title = str;
        this.subtitle = str2;
        this.num = str3;
        this.optime = j;
        this.icon = str4;
    }

    public static /* synthetic */ BillRecordInfo copy$default(BillRecordInfo billRecordInfo, String str, String str2, String str3, long j, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = billRecordInfo.title;
        }
        if ((i2 & 2) != 0) {
            str2 = billRecordInfo.subtitle;
        }
        if ((i2 & 4) != 0) {
            str3 = billRecordInfo.num;
        }
        if ((i2 & 8) != 0) {
            j = billRecordInfo.optime;
        }
        if ((i2 & 16) != 0) {
            str4 = billRecordInfo.icon;
        }
        String str5 = str4;
        String str6 = str3;
        return billRecordInfo.copy(str, str2, str6, j, str5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNum() {
        return this.num;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getOptime() {
        return this.optime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final BillRecordInfo copy(@Nullable String title, @Nullable String subtitle, @Nullable String num, long optime, @Nullable String icon) {
        return new BillRecordInfo(title, subtitle, num, optime, icon);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillRecordInfo)) {
            return false;
        }
        BillRecordInfo billRecordInfo = (BillRecordInfo) other;
        return Intrinsics.b(this.title, billRecordInfo.title) && Intrinsics.b(this.subtitle, billRecordInfo.subtitle) && Intrinsics.b(this.num, billRecordInfo.num) && this.optime == billRecordInfo.optime && Intrinsics.b(this.icon, billRecordInfo.icon);
    }

    @NotNull
    public final String getFormatTime() {
        return this.formatTime;
    }

    @Nullable
    public final String getIcon() {
        return this.icon;
    }

    @Nullable
    public final String getNum() {
        return this.num;
    }

    public final long getOptime() {
        return this.optime;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.num;
        int iC = y02.c((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.optime);
        String str4 = this.icon;
        return iC + (str4 != null ? str4.hashCode() : 0);
    }

    /* JADX INFO: renamed from: isLastItem, reason: from getter */
    public final boolean getIsLastItem() {
        return this.isLastItem;
    }

    /* JADX INFO: renamed from: isOnlyItem, reason: from getter */
    public final boolean getIsOnlyItem() {
        return this.isOnlyItem;
    }

    public final void setFormatTime(@NotNull String str) {
        str.getClass();
        this.formatTime = str;
    }

    public final void setLastItem(boolean z) {
        this.isLastItem = z;
    }

    public final void setOnlyItem(boolean z) {
        this.isOnlyItem = z;
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.num;
        long j = this.optime;
        String str4 = this.icon;
        StringBuilder sbO = dv9.o("BillRecordInfo(title=", str, ", subtitle=", str2, ", num=");
        qub.y(sbO, str3, ", optime=", j);
        return ij6.q(sbO, ", icon=", str4, ")");
    }
}
