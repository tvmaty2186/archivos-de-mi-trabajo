package com.newleaf.app.android.victor.webReward;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.y02;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\t\u0010*\u001a\u00020\u000fHÆ\u0003J\u0083\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0014\u0010,\u001a\u00020\u000f2\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0083\u0004J\n\u0010/\u001a\u00020\bHÖ\u0081\u0004J\n\u00100\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00061"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/SecondaryPageParams;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "pageName", "", "fromPage", "userScene", "searchKey", "checkBack", "", "myListTableName", "myCouponsTableName", "waitOnExit", "voteId", "voteTabType", "closeCurrentPage", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;IZ)V", "getPageName", "()Ljava/lang/String;", "getFromPage", "getUserScene", "getSearchKey", "getCheckBack", "()I", "getMyListTableName", "getMyCouponsTableName", "getWaitOnExit", "getVoteId", "getVoteTabType", "getCloseCurrentPage", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SecondaryPageParams extends BaseBean {
    private final int checkBack;
    private final boolean closeCurrentPage;

    @Nullable
    private final String fromPage;

    @Nullable
    private final String myCouponsTableName;

    @Nullable
    private final String myListTableName;

    @NotNull
    private final String pageName;

    @Nullable
    private final String searchKey;

    @Nullable
    private final String userScene;

    @Nullable
    private final String voteId;
    private final int voteTabType;
    private final int waitOnExit;

    public SecondaryPageParams(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i2, @Nullable String str5, @Nullable String str6, int i3, @Nullable String str7, int i4, boolean z) {
        str.getClass();
        this.pageName = str;
        this.fromPage = str2;
        this.userScene = str3;
        this.searchKey = str4;
        this.checkBack = i2;
        this.myListTableName = str5;
        this.myCouponsTableName = str6;
        this.waitOnExit = i3;
        this.voteId = str7;
        this.voteTabType = i4;
        this.closeCurrentPage = z;
    }

    public static /* synthetic */ SecondaryPageParams copy$default(SecondaryPageParams secondaryPageParams, String str, String str2, String str3, String str4, int i2, String str5, String str6, int i3, String str7, int i4, boolean z, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = secondaryPageParams.pageName;
        }
        if ((i5 & 2) != 0) {
            str2 = secondaryPageParams.fromPage;
        }
        if ((i5 & 4) != 0) {
            str3 = secondaryPageParams.userScene;
        }
        if ((i5 & 8) != 0) {
            str4 = secondaryPageParams.searchKey;
        }
        if ((i5 & 16) != 0) {
            i2 = secondaryPageParams.checkBack;
        }
        if ((i5 & 32) != 0) {
            str5 = secondaryPageParams.myListTableName;
        }
        if ((i5 & 64) != 0) {
            str6 = secondaryPageParams.myCouponsTableName;
        }
        if ((i5 & 128) != 0) {
            i3 = secondaryPageParams.waitOnExit;
        }
        if ((i5 & 256) != 0) {
            str7 = secondaryPageParams.voteId;
        }
        if ((i5 & 512) != 0) {
            i4 = secondaryPageParams.voteTabType;
        }
        if ((i5 & 1024) != 0) {
            z = secondaryPageParams.closeCurrentPage;
        }
        int i6 = i4;
        boolean z2 = z;
        int i7 = i3;
        String str8 = str7;
        String str9 = str5;
        String str10 = str6;
        int i8 = i2;
        String str11 = str3;
        return secondaryPageParams.copy(str, str2, str11, str4, i8, str9, str10, i7, str8, i6, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getVoteTabType() {
        return this.voteTabType;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getCloseCurrentPage() {
        return this.closeCurrentPage;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFromPage() {
        return this.fromPage;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUserScene() {
        return this.userScene;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSearchKey() {
        return this.searchKey;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getCheckBack() {
        return this.checkBack;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMyListTableName() {
        return this.myListTableName;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMyCouponsTableName() {
        return this.myCouponsTableName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getWaitOnExit() {
        return this.waitOnExit;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getVoteId() {
        return this.voteId;
    }

    @NotNull
    public final SecondaryPageParams copy(@NotNull String pageName, @Nullable String fromPage, @Nullable String userScene, @Nullable String searchKey, int checkBack, @Nullable String myListTableName, @Nullable String myCouponsTableName, int waitOnExit, @Nullable String voteId, int voteTabType, boolean closeCurrentPage) {
        pageName.getClass();
        return new SecondaryPageParams(pageName, fromPage, userScene, searchKey, checkBack, myListTableName, myCouponsTableName, waitOnExit, voteId, voteTabType, closeCurrentPage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SecondaryPageParams)) {
            return false;
        }
        SecondaryPageParams secondaryPageParams = (SecondaryPageParams) other;
        return Intrinsics.b(this.pageName, secondaryPageParams.pageName) && Intrinsics.b(this.fromPage, secondaryPageParams.fromPage) && Intrinsics.b(this.userScene, secondaryPageParams.userScene) && Intrinsics.b(this.searchKey, secondaryPageParams.searchKey) && this.checkBack == secondaryPageParams.checkBack && Intrinsics.b(this.myListTableName, secondaryPageParams.myListTableName) && Intrinsics.b(this.myCouponsTableName, secondaryPageParams.myCouponsTableName) && this.waitOnExit == secondaryPageParams.waitOnExit && Intrinsics.b(this.voteId, secondaryPageParams.voteId) && this.voteTabType == secondaryPageParams.voteTabType && this.closeCurrentPage == secondaryPageParams.closeCurrentPage;
    }

    public final int getCheckBack() {
        return this.checkBack;
    }

    public final boolean getCloseCurrentPage() {
        return this.closeCurrentPage;
    }

    @Nullable
    public final String getFromPage() {
        return this.fromPage;
    }

    @Nullable
    public final String getMyCouponsTableName() {
        return this.myCouponsTableName;
    }

    @Nullable
    public final String getMyListTableName() {
        return this.myListTableName;
    }

    @NotNull
    public final String getPageName() {
        return this.pageName;
    }

    @Nullable
    public final String getSearchKey() {
        return this.searchKey;
    }

    @Nullable
    public final String getUserScene() {
        return this.userScene;
    }

    @Nullable
    public final String getVoteId() {
        return this.voteId;
    }

    public final int getVoteTabType() {
        return this.voteTabType;
    }

    public final int getWaitOnExit() {
        return this.waitOnExit;
    }

    public int hashCode() {
        int iHashCode = this.pageName.hashCode() * 31;
        String str = this.fromPage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.userScene;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.searchKey;
        int iD = ij6.d(this.checkBack, (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        String str4 = this.myListTableName;
        int iHashCode4 = (iD + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.myCouponsTableName;
        int iD2 = ij6.d(this.waitOnExit, (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31, 31);
        String str6 = this.voteId;
        return Boolean.hashCode(this.closeCurrentPage) + ij6.d(this.voteTabType, (iD2 + (str6 != null ? str6.hashCode() : 0)) * 31, 31);
    }

    @NotNull
    public String toString() {
        String str = this.pageName;
        String str2 = this.fromPage;
        String str3 = this.userScene;
        String str4 = this.searchKey;
        int i2 = this.checkBack;
        String str5 = this.myListTableName;
        String str6 = this.myCouponsTableName;
        int i3 = this.waitOnExit;
        String str7 = this.voteId;
        int i4 = this.voteTabType;
        boolean z = this.closeCurrentPage;
        StringBuilder sbO = dv9.o("SecondaryPageParams(pageName=", str, ", fromPage=", str2, ", userScene=");
        dv9.x(sbO, str3, ", searchKey=", str4, ", checkBack=");
        y02.p(i2, ", myListTableName=", str5, ", myCouponsTableName=", sbO);
        yz0.l(i3, str6, ", waitOnExit=", ", voteId=", sbO);
        yz0.l(i4, str7, ", voteTabType=", ", closeCurrentPage=", sbO);
        return js1.l(sbO, z, ")");
    }

    public /* synthetic */ SecondaryPageParams(String str, String str2, String str3, String str4, int i2, String str5, String str6, int i3, String str7, int i4, boolean z, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i5 & 2) != 0 ? "" : str2, (i5 & 4) != 0 ? "" : str3, (i5 & 8) != 0 ? "" : str4, i2, str5, str6, i3, str7, i4, (i5 & 1024) != 0 ? false : z);
    }
}
