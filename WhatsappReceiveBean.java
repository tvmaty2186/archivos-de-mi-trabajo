package com.newleaf.app.android.victor.rewards.bean;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.js1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bean/WhatsappReceiveBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", NotificationCompat.CATEGORY_STATUS, "", "coins", "bonus", "received_bonus", "hasRedPoint", "", "<init>", "(IIIIZ)V", "getStatus", "()I", "getCoins", "getBonus", "getReceived_bonus", "getHasRedPoint", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WhatsappReceiveBean extends BaseBean {
    private final int bonus;
    private final int coins;
    private final boolean hasRedPoint;
    private final int received_bonus;
    private final int status;

    public /* synthetic */ WhatsappReceiveBean(int i2, int i3, int i4, int i5, boolean z, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 0 : i2, (i6 & 2) != 0 ? 0 : i3, (i6 & 4) != 0 ? 0 : i4, (i6 & 8) != 0 ? 0 : i5, (i6 & 16) != 0 ? false : z);
    }

    public static /* synthetic */ WhatsappReceiveBean copy$default(WhatsappReceiveBean whatsappReceiveBean, int i2, int i3, int i4, int i5, boolean z, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i2 = whatsappReceiveBean.status;
        }
        if ((i6 & 2) != 0) {
            i3 = whatsappReceiveBean.coins;
        }
        if ((i6 & 4) != 0) {
            i4 = whatsappReceiveBean.bonus;
        }
        if ((i6 & 8) != 0) {
            i5 = whatsappReceiveBean.received_bonus;
        }
        if ((i6 & 16) != 0) {
            z = whatsappReceiveBean.hasRedPoint;
        }
        boolean z2 = z;
        int i7 = i4;
        return whatsappReceiveBean.copy(i2, i3, i7, i5, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCoins() {
        return this.coins;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getBonus() {
        return this.bonus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getReceived_bonus() {
        return this.received_bonus;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getHasRedPoint() {
        return this.hasRedPoint;
    }

    @NotNull
    public final WhatsappReceiveBean copy(int status, int coins, int bonus, int received_bonus, boolean hasRedPoint) {
        return new WhatsappReceiveBean(status, coins, bonus, received_bonus, hasRedPoint);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WhatsappReceiveBean)) {
            return false;
        }
        WhatsappReceiveBean whatsappReceiveBean = (WhatsappReceiveBean) other;
        return this.status == whatsappReceiveBean.status && this.coins == whatsappReceiveBean.coins && this.bonus == whatsappReceiveBean.bonus && this.received_bonus == whatsappReceiveBean.received_bonus && this.hasRedPoint == whatsappReceiveBean.hasRedPoint;
    }

    public final int getBonus() {
        return this.bonus;
    }

    public final int getCoins() {
        return this.coins;
    }

    public final boolean getHasRedPoint() {
        return this.hasRedPoint;
    }

    public final int getReceived_bonus() {
        return this.received_bonus;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        return Boolean.hashCode(this.hasRedPoint) + ij6.d(this.received_bonus, ij6.d(this.bonus, ij6.d(this.coins, Integer.hashCode(this.status) * 31, 31), 31), 31);
    }

    @NotNull
    public String toString() {
        int i2 = this.status;
        int i3 = this.coins;
        int i4 = this.bonus;
        int i5 = this.received_bonus;
        boolean z = this.hasRedPoint;
        StringBuilder sbM = jl5.m(i2, i3, "WhatsappReceiveBean(status=", ", coins=", ", bonus=");
        dv9.r(i4, i5, ", received_bonus=", ", hasRedPoint=", sbM);
        return js1.l(sbM, z, ")");
    }

    public WhatsappReceiveBean(int i2, int i3, int i4, int i5, boolean z) {
        this.status = i2;
        this.coins = i3;
        this.bonus = i4;
        this.received_bonus = i5;
        this.hasRedPoint = z;
    }

    public WhatsappReceiveBean() {
        this(0, 0, 0, 0, false, 31, null);
    }
}
