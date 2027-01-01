package com.newleaf.app.android.victor.rewards.bean;

import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.Account;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.js1;
import defpackage.v10;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0001)BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010\"\u001a\u00020\rHÆ\u0003JW\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0014\u0010$\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0083\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bean/WatchAdsEndResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", NotificationCompat.CATEGORY_STATUS, "", "condition", "name", "", "ruleExplain", "videoAd", "Lcom/newleaf/app/android/victor/rewards/bean/WatchAdsEndResp$VideoAd;", "account", "Lcom/newleaf/app/android/victor/bean/Account;", "hasRedPoint", "", "<init>", "(IILjava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/rewards/bean/WatchAdsEndResp$VideoAd;Lcom/newleaf/app/android/victor/bean/Account;Z)V", "getStatus", "()I", "getCondition", "getName", "()Ljava/lang/String;", "getRuleExplain", "getVideoAd", "()Lcom/newleaf/app/android/victor/rewards/bean/WatchAdsEndResp$VideoAd;", "getAccount", "()Lcom/newleaf/app/android/victor/bean/Account;", "getHasRedPoint", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "toString", "VideoAd", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WatchAdsEndResp extends BaseBean {

    @Nullable
    private final Account account;
    private final int condition;
    private final boolean hasRedPoint;

    @Nullable
    private final String name;

    @SerializedName("rule_explain")
    @Nullable
    private final String ruleExplain;
    private final int status;

    @Nullable
    private final VideoAd videoAd;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bean/WatchAdsEndResp$VideoAd;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "finished", "", "list", "", "Lcom/newleaf/app/android/victor/rewards/bean/WatchAdTask;", "descText", "", "progressDesc", "<init>", "(ILjava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getFinished", "()I", "getList", "()Ljava/util/List;", "getDescText", "()Ljava/lang/String;", "getProgressDesc", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class VideoAd extends BaseBean {

        @SerializedName("desc_text")
        @Nullable
        private final String descText;
        private final int finished;

        @Nullable
        private final List<WatchAdTask> list;

        @SerializedName("progress_desc")
        @Nullable
        private final String progressDesc;

        public VideoAd(int i2, @Nullable List<WatchAdTask> list, @Nullable String str, @Nullable String str2) {
            this.finished = i2;
            this.list = list;
            this.descText = str;
            this.progressDesc = str2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ VideoAd copy$default(VideoAd videoAd, int i2, List list, String str, String str2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = videoAd.finished;
            }
            if ((i3 & 2) != 0) {
                list = videoAd.list;
            }
            if ((i3 & 4) != 0) {
                str = videoAd.descText;
            }
            if ((i3 & 8) != 0) {
                str2 = videoAd.progressDesc;
            }
            return videoAd.copy(i2, list, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getFinished() {
            return this.finished;
        }

        @Nullable
        public final List<WatchAdTask> component2() {
            return this.list;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescText() {
            return this.descText;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getProgressDesc() {
            return this.progressDesc;
        }

        @NotNull
        public final VideoAd copy(int finished, @Nullable List<WatchAdTask> list, @Nullable String descText, @Nullable String progressDesc) {
            return new VideoAd(finished, list, descText, progressDesc);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VideoAd)) {
                return false;
            }
            VideoAd videoAd = (VideoAd) other;
            return this.finished == videoAd.finished && Intrinsics.b(this.list, videoAd.list) && Intrinsics.b(this.descText, videoAd.descText) && Intrinsics.b(this.progressDesc, videoAd.progressDesc);
        }

        @Nullable
        public final String getDescText() {
            return this.descText;
        }

        public final int getFinished() {
            return this.finished;
        }

        @Nullable
        public final List<WatchAdTask> getList() {
            return this.list;
        }

        @Nullable
        public final String getProgressDesc() {
            return this.progressDesc;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.finished) * 31;
            List<WatchAdTask> list = this.list;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            String str = this.descText;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.progressDesc;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            int i2 = this.finished;
            List<WatchAdTask> list = this.list;
            String str = this.descText;
            String str2 = this.progressDesc;
            StringBuilder sb = new StringBuilder("VideoAd(finished=");
            sb.append(i2);
            sb.append(", list=");
            sb.append(list);
            sb.append(", descText=");
            return v10.j(sb, str, ", progressDesc=", str2, ")");
        }
    }

    public WatchAdsEndResp(int i2, int i3, @Nullable String str, @Nullable String str2, @Nullable VideoAd videoAd, @Nullable Account account, boolean z) {
        this.status = i2;
        this.condition = i3;
        this.name = str;
        this.ruleExplain = str2;
        this.videoAd = videoAd;
        this.account = account;
        this.hasRedPoint = z;
    }

    public static /* synthetic */ WatchAdsEndResp copy$default(WatchAdsEndResp watchAdsEndResp, int i2, int i3, String str, String str2, VideoAd videoAd, Account account, boolean z, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = watchAdsEndResp.status;
        }
        if ((i4 & 2) != 0) {
            i3 = watchAdsEndResp.condition;
        }
        if ((i4 & 4) != 0) {
            str = watchAdsEndResp.name;
        }
        if ((i4 & 8) != 0) {
            str2 = watchAdsEndResp.ruleExplain;
        }
        if ((i4 & 16) != 0) {
            videoAd = watchAdsEndResp.videoAd;
        }
        if ((i4 & 32) != 0) {
            account = watchAdsEndResp.account;
        }
        if ((i4 & 64) != 0) {
            z = watchAdsEndResp.hasRedPoint;
        }
        Account account2 = account;
        boolean z2 = z;
        VideoAd videoAd2 = videoAd;
        String str3 = str;
        return watchAdsEndResp.copy(i2, i3, str3, str2, videoAd2, account2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCondition() {
        return this.condition;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRuleExplain() {
        return this.ruleExplain;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final VideoAd getVideoAd() {
        return this.videoAd;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getHasRedPoint() {
        return this.hasRedPoint;
    }

    @NotNull
    public final WatchAdsEndResp copy(int status, int condition, @Nullable String name, @Nullable String ruleExplain, @Nullable VideoAd videoAd, @Nullable Account account, boolean hasRedPoint) {
        return new WatchAdsEndResp(status, condition, name, ruleExplain, videoAd, account, hasRedPoint);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchAdsEndResp)) {
            return false;
        }
        WatchAdsEndResp watchAdsEndResp = (WatchAdsEndResp) other;
        return this.status == watchAdsEndResp.status && this.condition == watchAdsEndResp.condition && Intrinsics.b(this.name, watchAdsEndResp.name) && Intrinsics.b(this.ruleExplain, watchAdsEndResp.ruleExplain) && Intrinsics.b(this.videoAd, watchAdsEndResp.videoAd) && Intrinsics.b(this.account, watchAdsEndResp.account) && this.hasRedPoint == watchAdsEndResp.hasRedPoint;
    }

    @Nullable
    public final Account getAccount() {
        return this.account;
    }

    public final int getCondition() {
        return this.condition;
    }

    public final boolean getHasRedPoint() {
        return this.hasRedPoint;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getRuleExplain() {
        return this.ruleExplain;
    }

    public final int getStatus() {
        return this.status;
    }

    @Nullable
    public final VideoAd getVideoAd() {
        return this.videoAd;
    }

    public int hashCode() {
        int iD = ij6.d(this.condition, Integer.hashCode(this.status) * 31, 31);
        String str = this.name;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ruleExplain;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        VideoAd videoAd = this.videoAd;
        int iHashCode3 = (iHashCode2 + (videoAd == null ? 0 : videoAd.hashCode())) * 31;
        Account account = this.account;
        return Boolean.hashCode(this.hasRedPoint) + ((iHashCode3 + (account != null ? account.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        int i2 = this.status;
        int i3 = this.condition;
        String str = this.name;
        String str2 = this.ruleExplain;
        VideoAd videoAd = this.videoAd;
        Account account = this.account;
        boolean z = this.hasRedPoint;
        StringBuilder sbM = jl5.m(i2, i3, "WatchAdsEndResp(status=", ", condition=", ", name=");
        dv9.x(sbM, str, ", ruleExplain=", str2, ", videoAd=");
        sbM.append(videoAd);
        sbM.append(", account=");
        sbM.append(account);
        sbM.append(", hasRedPoint=");
        return js1.l(sbM, z, ")");
    }
}
