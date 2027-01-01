package com.newleaf.app.android.victor.player.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.v10;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J1\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006$"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/ActivityPop;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "svg", "", "jump_type", "", "app_page", "jump_param", "Lcom/newleaf/app/android/victor/player/bean/JumpParam;", "<init>", "(Ljava/lang/String;IILcom/newleaf/app/android/victor/player/bean/JumpParam;)V", "getSvg", "()Ljava/lang/String;", "setSvg", "(Ljava/lang/String;)V", "getJump_type", "()I", "setJump_type", "(I)V", "getApp_page", "setApp_page", "getJump_param", "()Lcom/newleaf/app/android/victor/player/bean/JumpParam;", "setJump_param", "(Lcom/newleaf/app/android/victor/player/bean/JumpParam;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ActivityPop extends BaseBean {
    private int app_page;

    @NotNull
    private JumpParam jump_param;
    private int jump_type;

    @NotNull
    private String svg;

    public ActivityPop(@NotNull String str, int i2, int i3, @NotNull JumpParam jumpParam) {
        str.getClass();
        jumpParam.getClass();
        this.svg = str;
        this.jump_type = i2;
        this.app_page = i3;
        this.jump_param = jumpParam;
    }

    public static /* synthetic */ ActivityPop copy$default(ActivityPop activityPop, String str, int i2, int i3, JumpParam jumpParam, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = activityPop.svg;
        }
        if ((i4 & 2) != 0) {
            i2 = activityPop.jump_type;
        }
        if ((i4 & 4) != 0) {
            i3 = activityPop.app_page;
        }
        if ((i4 & 8) != 0) {
            jumpParam = activityPop.jump_param;
        }
        return activityPop.copy(str, i2, i3, jumpParam);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSvg() {
        return this.svg;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getJump_type() {
        return this.jump_type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getApp_page() {
        return this.app_page;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final JumpParam getJump_param() {
        return this.jump_param;
    }

    @NotNull
    public final ActivityPop copy(@NotNull String svg, int jump_type, int app_page, @NotNull JumpParam jump_param) {
        svg.getClass();
        jump_param.getClass();
        return new ActivityPop(svg, jump_type, app_page, jump_param);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityPop)) {
            return false;
        }
        ActivityPop activityPop = (ActivityPop) other;
        return Intrinsics.b(this.svg, activityPop.svg) && this.jump_type == activityPop.jump_type && this.app_page == activityPop.app_page && Intrinsics.b(this.jump_param, activityPop.jump_param);
    }

    public final int getApp_page() {
        return this.app_page;
    }

    @NotNull
    public final JumpParam getJump_param() {
        return this.jump_param;
    }

    public final int getJump_type() {
        return this.jump_type;
    }

    @NotNull
    public final String getSvg() {
        return this.svg;
    }

    public int hashCode() {
        return this.jump_param.hashCode() + ij6.d(this.app_page, ij6.d(this.jump_type, this.svg.hashCode() * 31, 31), 31);
    }

    public final void setApp_page(int i2) {
        this.app_page = i2;
    }

    public final void setJump_param(@NotNull JumpParam jumpParam) {
        jumpParam.getClass();
        this.jump_param = jumpParam;
    }

    public final void setJump_type(int i2) {
        this.jump_type = i2;
    }

    public final void setSvg(@NotNull String str) {
        str.getClass();
        this.svg = str;
    }

    @NotNull
    public String toString() {
        String str = this.svg;
        int i2 = this.jump_type;
        int i3 = this.app_page;
        JumpParam jumpParam = this.jump_param;
        StringBuilder sbL = v10.l(i2, "ActivityPop(svg=", str, ", jump_type=", ", app_page=");
        sbL.append(i3);
        sbL.append(", jump_param=");
        sbL.append(jumpParam);
        sbL.append(")");
        return sbL.toString();
    }
}
