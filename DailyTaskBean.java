package com.newleaf.app.android.victor.rewards.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.do3;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.qub;
import defpackage.v10;
import defpackage.y02;
import defpackage.zz1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0086\b\u0018\u0000 32\u00020\u0001:\u00014Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015J\u0010\u0010\u001a\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0015J\u0010\u0010\u001b\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J\u0010\u0010\u001c\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0015J\u0010\u0010\u001d\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0015Jt\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b \u0010\u0015J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u0012J\u001a\u0010$\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b(\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b*\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b+\u0010\u0015R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b-\u0010\u0018R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b.\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b/\u0010\u0015R\u0017\u0010\f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\f\u0010,\u001a\u0004\b0\u0010\u0018R\u0017\u0010\r\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010)\u001a\u0004\b1\u0010\u0015R\u0017\u0010\u000e\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010)\u001a\u0004\b2\u0010\u0015¨\u00065"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bean/DailyTaskBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "", "type", "taskIcon", "", "taskName", "coinCount", "", "hasEmailSend", "email", "url", "available", "whatsappPhone", "whatsappMsg", "<init>", "(IILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "component1", "()I", "component2", "component3", "()Ljava/lang/String;", "component4", "component5", "()Z", "component6", "component7", "component8", "component9", "component10", "copy", "(IILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Lcom/newleaf/app/android/victor/rewards/bean/DailyTaskBean;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getType", "getTaskIcon", "Ljava/lang/String;", "getTaskName", "getCoinCount", "Z", "getHasEmailSend", "getEmail", "getUrl", "getAvailable", "getWhatsappPhone", "getWhatsappMsg", "Companion", "zz1", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DailyTaskBean extends BaseBean {
    public static final int BIND_EMAIL_TASK = 2;
    public static final int BIND_WHATAPP_TASK = 4;

    @NotNull
    public static final zz1 Companion = new zz1();
    public static final int KISS_GUIDE_TASK = 3;
    public static final int LOGIN_TASK = 1;
    public static final int TAPJOY_TASK = 5;
    private final boolean available;

    @NotNull
    private final String coinCount;

    @NotNull
    private final String email;
    private final boolean hasEmailSend;
    private final int taskIcon;

    @NotNull
    private final String taskName;
    private final int type;

    @NotNull
    private final String url;

    @NotNull
    private final String whatsappMsg;

    @NotNull
    private final String whatsappPhone;

    public /* synthetic */ DailyTaskBean(int i2, int i3, String str, String str2, boolean z, String str3, String str4, boolean z2, String str5, String str6, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, i3, str, str2, (i4 & 16) != 0 ? false : z, (i4 & 32) != 0 ? "" : str3, (i4 & 64) != 0 ? "" : str4, (i4 & 128) != 0 ? false : z2, (i4 & 256) != 0 ? "" : str5, (i4 & 512) != 0 ? "" : str6);
    }

    public static /* synthetic */ DailyTaskBean copy$default(DailyTaskBean dailyTaskBean, int i2, int i3, String str, String str2, boolean z, String str3, String str4, boolean z2, String str5, String str6, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = dailyTaskBean.type;
        }
        if ((i4 & 2) != 0) {
            i3 = dailyTaskBean.taskIcon;
        }
        if ((i4 & 4) != 0) {
            str = dailyTaskBean.taskName;
        }
        if ((i4 & 8) != 0) {
            str2 = dailyTaskBean.coinCount;
        }
        if ((i4 & 16) != 0) {
            z = dailyTaskBean.hasEmailSend;
        }
        if ((i4 & 32) != 0) {
            str3 = dailyTaskBean.email;
        }
        if ((i4 & 64) != 0) {
            str4 = dailyTaskBean.url;
        }
        if ((i4 & 128) != 0) {
            z2 = dailyTaskBean.available;
        }
        if ((i4 & 256) != 0) {
            str5 = dailyTaskBean.whatsappPhone;
        }
        if ((i4 & 512) != 0) {
            str6 = dailyTaskBean.whatsappMsg;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        boolean z3 = z2;
        boolean z4 = z;
        String str10 = str3;
        return dailyTaskBean.copy(i2, i3, str, str2, z4, str10, str9, z3, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getWhatsappMsg() {
        return this.whatsappMsg;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTaskIcon() {
        return this.taskIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTaskName() {
        return this.taskName;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCoinCount() {
        return this.coinCount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getHasEmailSend() {
        return this.hasEmailSend;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getWhatsappPhone() {
        return this.whatsappPhone;
    }

    @NotNull
    public final DailyTaskBean copy(int type, int taskIcon, @NotNull String taskName, @NotNull String coinCount, boolean hasEmailSend, @NotNull String email, @NotNull String url, boolean available, @NotNull String whatsappPhone, @NotNull String whatsappMsg) {
        do3.r(taskName, coinCount, email, url, whatsappPhone);
        whatsappMsg.getClass();
        return new DailyTaskBean(type, taskIcon, taskName, coinCount, hasEmailSend, email, url, available, whatsappPhone, whatsappMsg);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyTaskBean)) {
            return false;
        }
        DailyTaskBean dailyTaskBean = (DailyTaskBean) other;
        return this.type == dailyTaskBean.type && this.taskIcon == dailyTaskBean.taskIcon && Intrinsics.b(this.taskName, dailyTaskBean.taskName) && Intrinsics.b(this.coinCount, dailyTaskBean.coinCount) && this.hasEmailSend == dailyTaskBean.hasEmailSend && Intrinsics.b(this.email, dailyTaskBean.email) && Intrinsics.b(this.url, dailyTaskBean.url) && this.available == dailyTaskBean.available && Intrinsics.b(this.whatsappPhone, dailyTaskBean.whatsappPhone) && Intrinsics.b(this.whatsappMsg, dailyTaskBean.whatsappMsg);
    }

    public final boolean getAvailable() {
        return this.available;
    }

    @NotNull
    public final String getCoinCount() {
        return this.coinCount;
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    public final boolean getHasEmailSend() {
        return this.hasEmailSend;
    }

    public final int getTaskIcon() {
        return this.taskIcon;
    }

    @NotNull
    public final String getTaskName() {
        return this.taskName;
    }

    public final int getType() {
        return this.type;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final String getWhatsappMsg() {
        return this.whatsappMsg;
    }

    @NotNull
    public final String getWhatsappPhone() {
        return this.whatsappPhone;
    }

    public int hashCode() {
        return this.whatsappMsg.hashCode() + y02.d(qub.a(y02.d(y02.d(qub.a(y02.d(y02.d(ij6.d(this.taskIcon, Integer.hashCode(this.type) * 31, 31), 31, this.taskName), 31, this.coinCount), 31, this.hasEmailSend), 31, this.email), 31, this.url), 31, this.available), 31, this.whatsappPhone);
    }

    @NotNull
    public String toString() {
        int i2 = this.type;
        int i3 = this.taskIcon;
        String str = this.taskName;
        String str2 = this.coinCount;
        boolean z = this.hasEmailSend;
        String str3 = this.email;
        String str4 = this.url;
        boolean z2 = this.available;
        String str5 = this.whatsappPhone;
        String str6 = this.whatsappMsg;
        StringBuilder sbM = jl5.m(i2, i3, "DailyTaskBean(type=", ", taskIcon=", ", taskName=");
        dv9.x(sbM, str, ", coinCount=", str2, ", hasEmailSend=");
        sbM.append(z);
        sbM.append(", email=");
        sbM.append(str3);
        sbM.append(", url=");
        dv9.y(sbM, str4, ", available=", z2, ", whatsappPhone=");
        return v10.j(sbM, str5, ", whatsappMsg=", str6, ")");
    }

    public DailyTaskBean(int i2, int i3, @NotNull String str, @NotNull String str2, boolean z, @NotNull String str3, @NotNull String str4, boolean z2, @NotNull String str5, @NotNull String str6) {
        do3.r(str, str2, str3, str4, str5);
        str6.getClass();
        this.type = i2;
        this.taskIcon = i3;
        this.taskName = str;
        this.coinCount = str2;
        this.hasEmailSend = z;
        this.email = str3;
        this.url = str4;
        this.available = z2;
        this.whatsappPhone = str5;
        this.whatsappMsg = str6;
    }
}
