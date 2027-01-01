package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ep4;
import defpackage.ij6;
import defpackage.js1;
import defpackage.y02;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002BA\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0012J\u000f\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0010J\u0010\u0010\u0018\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0010J\u0010\u0010\u0019\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0012J\u0010\u0010\u001a\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0012J\u0010\u0010\u001b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0010J\u0010\u0010\u001c\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0010J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0010JX\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\"\u0010\u0012J\u0010\u0010#\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b#\u0010\u0010J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b\u0004\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b+\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b,\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b-\u0010\u0010R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b.\u0010\u0010R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010/\u001a\u0004\b0\u0010\u001eR\u0017\u0010\f\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\b1\u0010\u0010¨\u00062"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/FestivalPopInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "Lep4;", "", "isShow", "", "image", "svg", "jumpType", "appPage", "Lcom/newleaf/app/android/victor/hall/bean/AdJumpParam;", "jumpParam", "interval", "<init>", "(ILjava/lang/String;Ljava/lang/String;IILcom/newleaf/app/android/victor/hall/bean/AdJumpParam;I)V", "actionType", "()I", "bookId", "()Ljava/lang/String;", "tBookId", "reportInfo", "url", "title", "bookType", "component1", "component2", "component3", "component4", "component5", "component6", "()Lcom/newleaf/app/android/victor/hall/bean/AdJumpParam;", "component7", "copy", "(ILjava/lang/String;Ljava/lang/String;IILcom/newleaf/app/android/victor/hall/bean/AdJumpParam;I)Lcom/newleaf/app/android/victor/hall/bean/FestivalPopInfo;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "Ljava/lang/String;", "getImage", "getSvg", "getJumpType", "getAppPage", "Lcom/newleaf/app/android/victor/hall/bean/AdJumpParam;", "getJumpParam", "getInterval", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FestivalPopInfo extends BaseBean implements ep4 {

    @SerializedName("app_page")
    private final int appPage;

    @NotNull
    private final String image;
    private final int interval;
    private final int isShow;

    @SerializedName("jump_param")
    @Nullable
    private final AdJumpParam jumpParam;

    @SerializedName("jump_type")
    private final int jumpType;

    @NotNull
    private final String svg;

    public FestivalPopInfo(int i2, @NotNull String str, @NotNull String str2, int i3, int i4, @Nullable AdJumpParam adJumpParam, int i5) {
        str.getClass();
        str2.getClass();
        this.isShow = i2;
        this.image = str;
        this.svg = str2;
        this.jumpType = i3;
        this.appPage = i4;
        this.jumpParam = adJumpParam;
        this.interval = i5;
    }

    public static /* synthetic */ FestivalPopInfo copy$default(FestivalPopInfo festivalPopInfo, int i2, String str, String str2, int i3, int i4, AdJumpParam adJumpParam, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i2 = festivalPopInfo.isShow;
        }
        if ((i6 & 2) != 0) {
            str = festivalPopInfo.image;
        }
        if ((i6 & 4) != 0) {
            str2 = festivalPopInfo.svg;
        }
        if ((i6 & 8) != 0) {
            i3 = festivalPopInfo.jumpType;
        }
        if ((i6 & 16) != 0) {
            i4 = festivalPopInfo.appPage;
        }
        if ((i6 & 32) != 0) {
            adJumpParam = festivalPopInfo.jumpParam;
        }
        if ((i6 & 64) != 0) {
            i5 = festivalPopInfo.interval;
        }
        AdJumpParam adJumpParam2 = adJumpParam;
        int i7 = i5;
        int i8 = i4;
        String str3 = str2;
        return festivalPopInfo.copy(i2, str, str3, i3, i8, adJumpParam2, i7);
    }

    @Override // defpackage.ep4
    /* JADX INFO: renamed from: actionType, reason: from getter */
    public int getJump_type() {
        return this.jumpType;
    }

    @Override // defpackage.ep4
    @Nullable
    public /* bridge */ String activityId() {
        return null;
    }

    @Override // defpackage.ep4
    @Nullable
    public /* bridge */ String activityUrl() {
        return null;
    }

    @Override // defpackage.ep4
    @Nullable
    public /* bridge */ String activityVersion() {
        return null;
    }

    @Override // defpackage.ep4
    /* JADX INFO: renamed from: appPage, reason: from getter */
    public int getApp_page() {
        return this.appPage;
    }

    @Override // defpackage.ep4
    @Nullable
    /* JADX INFO: renamed from: bookId */
    public String getBook_id() {
        return null;
    }

    @Override // defpackage.ep4
    /* JADX INFO: renamed from: bookType */
    public int getBook_type() {
        return 0;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIsShow() {
        return this.isShow;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSvg() {
        return this.svg;
    }

    public final int component4() {
        return this.jumpType;
    }

    public final int component5() {
        return this.appPage;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AdJumpParam getJumpParam() {
        return this.jumpParam;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getInterval() {
        return this.interval;
    }

    @NotNull
    public final FestivalPopInfo copy(int isShow, @NotNull String image, @NotNull String svg, int jumpType, int appPage, @Nullable AdJumpParam jumpParam, int interval) {
        image.getClass();
        svg.getClass();
        return new FestivalPopInfo(isShow, image, svg, jumpType, appPage, jumpParam, interval);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FestivalPopInfo)) {
            return false;
        }
        FestivalPopInfo festivalPopInfo = (FestivalPopInfo) other;
        return this.isShow == festivalPopInfo.isShow && Intrinsics.b(this.image, festivalPopInfo.image) && Intrinsics.b(this.svg, festivalPopInfo.svg) && this.jumpType == festivalPopInfo.jumpType && this.appPage == festivalPopInfo.appPage && Intrinsics.b(this.jumpParam, festivalPopInfo.jumpParam) && this.interval == festivalPopInfo.interval;
    }

    @Override // defpackage.ep4
    @Nullable
    public /* bridge */ String getActorId() {
        return null;
    }

    public final int getAppPage() {
        return this.appPage;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    public final int getInterval() {
        return this.interval;
    }

    @Nullable
    public final AdJumpParam getJumpParam() {
        return this.jumpParam;
    }

    public final int getJumpType() {
        return this.jumpType;
    }

    @Override // defpackage.ep4
    public /* bridge */ int getMsgType() {
        return 0;
    }

    @Override // defpackage.ep4
    @Nullable
    public /* bridge */ String getPlayListId() {
        return null;
    }

    @NotNull
    public final String getSvg() {
        return this.svg;
    }

    @Override // defpackage.ep4
    @Nullable
    public /* bridge */ String getVoteId() {
        return null;
    }

    public int hashCode() {
        int iD = ij6.d(this.appPage, ij6.d(this.jumpType, y02.d(y02.d(Integer.hashCode(this.isShow) * 31, 31, this.image), 31, this.svg), 31), 31);
        AdJumpParam adJumpParam = this.jumpParam;
        return Integer.hashCode(this.interval) + ((iD + (adJumpParam == null ? 0 : adJumpParam.hashCode())) * 31);
    }

    @Override // defpackage.ep4
    public /* bridge */ boolean isDirectShowBookDetailDialog() {
        return false;
    }

    public final int isShow() {
        return this.isShow;
    }

    @Override // defpackage.ep4
    @NotNull
    public String reportInfo() {
        return " ";
    }

    @Override // defpackage.ep4
    @Nullable
    public String tBookId() {
        return "";
    }

    @Override // defpackage.ep4
    @Nullable
    public String title() {
        AdJumpParam adJumpParam = this.jumpParam;
        if (adJumpParam != null) {
            return adJumpParam.getApp_title();
        }
        return null;
    }

    @NotNull
    public String toString() {
        int i2 = this.isShow;
        String str = this.image;
        String str2 = this.svg;
        int i3 = this.jumpType;
        int i4 = this.appPage;
        AdJumpParam adJumpParam = this.jumpParam;
        int i5 = this.interval;
        StringBuilder sbN = dv9.n(i2, "FestivalPopInfo(isShow=", ", image=", str, ", svg=");
        yz0.l(i3, str2, ", jumpType=", ", appPage=", sbN);
        sbN.append(i4);
        sbN.append(", jumpParam=");
        sbN.append(adJumpParam);
        sbN.append(", interval=");
        return js1.k(sbN, ")", i5);
    }

    @Override // defpackage.ep4
    @Nullable
    public String url() {
        AdJumpParam adJumpParam = this.jumpParam;
        if (adJumpParam != null) {
            return adJumpParam.getUrl();
        }
        return null;
    }
}
