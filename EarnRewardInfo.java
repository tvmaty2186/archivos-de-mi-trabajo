package com.newleaf.app.android.victor.rewards;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.js1;
import defpackage.qub;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b!\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003JO\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\bHÆ\u0001J\u0014\u0010'\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010\u0006HÖ\u0083\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010*\u001a\u00020\nHÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001a¨\u0006+"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/EarnRewardInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "type", "", "showMenu", "cfg", "", "unverified", "", "email", "", "url", "available", "<init>", "(IILjava/lang/Object;ZLjava/lang/String;Ljava/lang/String;Z)V", "getType", "()I", "setType", "(I)V", "getShowMenu", "setShowMenu", "getCfg", "()Ljava/lang/Object;", "setCfg", "(Ljava/lang/Object;)V", "getUnverified", "()Z", "getEmail", "()Ljava/lang/String;", "getUrl", "getAvailable", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EarnRewardInfo extends BaseBean {
    private final boolean available;

    @NotNull
    private Object cfg;

    @NotNull
    private final String email;
    private int showMenu;
    private int type;
    private final boolean unverified;

    @NotNull
    private final String url;

    public EarnRewardInfo(int i2, int i3, @NotNull Object obj, boolean z, @NotNull String str, @NotNull String str2, boolean z2) {
        obj.getClass();
        str.getClass();
        str2.getClass();
        this.type = i2;
        this.showMenu = i3;
        this.cfg = obj;
        this.unverified = z;
        this.email = str;
        this.url = str2;
        this.available = z2;
    }

    public static /* synthetic */ EarnRewardInfo copy$default(EarnRewardInfo earnRewardInfo, int i2, int i3, Object obj, boolean z, String str, String str2, boolean z2, int i4, Object obj2) {
        if ((i4 & 1) != 0) {
            i2 = earnRewardInfo.type;
        }
        if ((i4 & 2) != 0) {
            i3 = earnRewardInfo.showMenu;
        }
        if ((i4 & 4) != 0) {
            obj = earnRewardInfo.cfg;
        }
        if ((i4 & 8) != 0) {
            z = earnRewardInfo.unverified;
        }
        if ((i4 & 16) != 0) {
            str = earnRewardInfo.email;
        }
        if ((i4 & 32) != 0) {
            str2 = earnRewardInfo.url;
        }
        if ((i4 & 64) != 0) {
            z2 = earnRewardInfo.available;
        }
        String str3 = str2;
        boolean z3 = z2;
        String str4 = str;
        Object obj3 = obj;
        return earnRewardInfo.copy(i2, i3, obj3, z, str4, str3, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getShowMenu() {
        return this.showMenu;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Object getCfg() {
        return this.cfg;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getUnverified() {
        return this.unverified;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    @NotNull
    public final EarnRewardInfo copy(int type, int showMenu, @NotNull Object cfg, boolean unverified, @NotNull String email, @NotNull String url, boolean available) {
        cfg.getClass();
        email.getClass();
        url.getClass();
        return new EarnRewardInfo(type, showMenu, cfg, unverified, email, url, available);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EarnRewardInfo)) {
            return false;
        }
        EarnRewardInfo earnRewardInfo = (EarnRewardInfo) other;
        return this.type == earnRewardInfo.type && this.showMenu == earnRewardInfo.showMenu && Intrinsics.b(this.cfg, earnRewardInfo.cfg) && this.unverified == earnRewardInfo.unverified && Intrinsics.b(this.email, earnRewardInfo.email) && Intrinsics.b(this.url, earnRewardInfo.url) && this.available == earnRewardInfo.available;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    @NotNull
    public final Object getCfg() {
        return this.cfg;
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    public final int getShowMenu() {
        return this.showMenu;
    }

    public final int getType() {
        return this.type;
    }

    public final boolean getUnverified() {
        return this.unverified;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Boolean.hashCode(this.available) + y02.d(y02.d(qub.a((this.cfg.hashCode() + ij6.d(this.showMenu, Integer.hashCode(this.type) * 31, 31)) * 31, 31, this.unverified), 31, this.email), 31, this.url);
    }

    public final void setCfg(@NotNull Object obj) {
        obj.getClass();
        this.cfg = obj;
    }

    public final void setShowMenu(int i2) {
        this.showMenu = i2;
    }

    public final void setType(int i2) {
        this.type = i2;
    }

    @NotNull
    public String toString() {
        int i2 = this.type;
        int i3 = this.showMenu;
        Object obj = this.cfg;
        boolean z = this.unverified;
        String str = this.email;
        String str2 = this.url;
        boolean z2 = this.available;
        StringBuilder sbM = jl5.m(i2, i3, "EarnRewardInfo(type=", ", showMenu=", ", cfg=");
        sbM.append(obj);
        sbM.append(", unverified=");
        sbM.append(z);
        sbM.append(", email=");
        dv9.x(sbM, str, ", url=", str2, ", available=");
        return js1.l(sbM, z2, ")");
    }
}
