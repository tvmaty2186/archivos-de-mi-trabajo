package com.newleaf.app.android.victor.appchannel;

import androidx.core.app.NotificationCompat;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.js1;
import defpackage.v10;
import defpackage.y02;
import defpackage.yz0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b.\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0002JKB»\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\n\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00000\n\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u00100\u001a\u00020\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\u000f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00130\nHÆ\u0003J\u000f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00000\nHÆ\u0003J\t\u0010?\u001a\u00020\u0016HÆ\u0003J\t\u0010@\u001a\u00020\u0016HÆ\u0003J\t\u0010A\u001a\u00020\u0016HÆ\u0003J\t\u0010B\u001a\u00020\u0016HÆ\u0003Já\u0001\u0010C\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00000\n2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u0016HÆ\u0001J\u0014\u0010D\u001a\u00020E2\b\u0010F\u001a\u0004\u0018\u00010GHÖ\u0083\u0004J\n\u0010H\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010I\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001dR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b(\u0010$R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001dR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\n¢\u0006\b\n\u0000\u001a\u0004\b,\u0010$R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00000\n¢\u0006\b\n\u0000\u001a\u0004\b-\u0010$R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0017\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010/R\u0011\u0010\u0018\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010/R\u0011\u0010\u0019\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010/¨\u0006L"}, d2 = {"Lcom/newleaf/app/android/victor/appchannel/AppInfoBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", MBridgeConstans.APP_ID, "", "app_link", "Lcom/newleaf/app/android/victor/appchannel/AppInfoBean$AppLinkBean;", "app_name", "app_logo", "app_bg", "app_image", "", "app_desc", "app_cate", "app_rating", "app_lang", CampaignEx.JSON_KEY_APP_SIZE, "app_net", "app_seller", "task_list", "Lcom/newleaf/app/android/victor/appchannel/AppInfoBean$TaskDetailBean;", "app_list", "total_bonus", "", "is_open_task", "is_show_reward", "is_hide_reward_list", "<init>", "(Ljava/lang/String;Lcom/newleaf/app/android/victor/appchannel/AppInfoBean$AppLinkBean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;IIII)V", "getApp_id", "()Ljava/lang/String;", "getApp_link", "()Lcom/newleaf/app/android/victor/appchannel/AppInfoBean$AppLinkBean;", "getApp_name", "getApp_logo", "getApp_bg", "getApp_image", "()Ljava/util/List;", "getApp_desc", "getApp_cate", "getApp_rating", "getApp_lang", "getApp_size", "getApp_net", "getApp_seller", "getTask_list", "getApp_list", "getTotal_bonus", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "equals", "", "other", "", "hashCode", "toString", "AppLinkBean", "TaskDetailBean", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AppInfoBean extends BaseBean {

    @NotNull
    private final String app_bg;

    @NotNull
    private final String app_cate;

    @NotNull
    private final String app_desc;

    @NotNull
    private final String app_id;

    @NotNull
    private final List<String> app_image;

    @NotNull
    private final List<String> app_lang;

    @Nullable
    private final AppLinkBean app_link;

    @NotNull
    private final List<AppInfoBean> app_list;

    @NotNull
    private final String app_logo;

    @NotNull
    private final String app_name;

    @NotNull
    private final String app_net;

    @NotNull
    private final String app_rating;

    @NotNull
    private final String app_seller;

    @NotNull
    private final String app_size;
    private final int is_hide_reward_list;
    private final int is_open_task;
    private final int is_show_reward;

    @NotNull
    private final List<TaskDetailBean> task_list;
    private final int total_bonus;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/newleaf/app/android/victor/appchannel/AppInfoBean$AppLinkBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "android", "Lcom/newleaf/app/android/victor/appchannel/AppInfoBean$AppLinkBean$AndroidBean;", "<init>", "(Lcom/newleaf/app/android/victor/appchannel/AppInfoBean$AppLinkBean$AndroidBean;)V", "getAndroid", "()Lcom/newleaf/app/android/victor/appchannel/AppInfoBean$AppLinkBean$AndroidBean;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AndroidBean", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AppLinkBean extends BaseBean {

        @NotNull
        private final AndroidBean android;

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/newleaf/app/android/victor/appchannel/AppInfoBean$AppLinkBean$AndroidBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "download", "", "open", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDownload", "()Ljava/lang/String;", "getOpen", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class AndroidBean extends BaseBean {

            @NotNull
            private final String download;

            @NotNull
            private final String open;

            public AndroidBean(@NotNull String str, @NotNull String str2) {
                str.getClass();
                str2.getClass();
                this.download = str;
                this.open = str2;
            }

            public static /* synthetic */ AndroidBean copy$default(AndroidBean androidBean, String str, String str2, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = androidBean.download;
                }
                if ((i2 & 2) != 0) {
                    str2 = androidBean.open;
                }
                return androidBean.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getDownload() {
                return this.download;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getOpen() {
                return this.open;
            }

            @NotNull
            public final AndroidBean copy(@NotNull String download, @NotNull String open) {
                download.getClass();
                open.getClass();
                return new AndroidBean(download, open);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AndroidBean)) {
                    return false;
                }
                AndroidBean androidBean = (AndroidBean) other;
                return Intrinsics.b(this.download, androidBean.download) && Intrinsics.b(this.open, androidBean.open);
            }

            @NotNull
            public final String getDownload() {
                return this.download;
            }

            @NotNull
            public final String getOpen() {
                return this.open;
            }

            public int hashCode() {
                return this.open.hashCode() + (this.download.hashCode() * 31);
            }

            @NotNull
            public String toString() {
                return jl5.i("AndroidBean(download=", this.download, ", open=", this.open, ")");
            }
        }

        public AppLinkBean(@NotNull AndroidBean androidBean) {
            androidBean.getClass();
            this.android = androidBean;
        }

        public static /* synthetic */ AppLinkBean copy$default(AppLinkBean appLinkBean, AndroidBean androidBean, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                androidBean = appLinkBean.android;
            }
            return appLinkBean.copy(androidBean);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AndroidBean getAndroid() {
            return this.android;
        }

        @NotNull
        public final AppLinkBean copy(@NotNull AndroidBean android2) {
            android2.getClass();
            return new AppLinkBean(android2);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AppLinkBean) && Intrinsics.b(this.android, ((AppLinkBean) other).android);
        }

        @NotNull
        public final AndroidBean getAndroid() {
            return this.android;
        }

        public int hashCode() {
            return this.android.hashCode();
        }

        @NotNull
        public String toString() {
            return "AppLinkBean(android=" + this.android + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0001*BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J_\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0083\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006+"}, d2 = {"Lcom/newleaf/app/android/victor/appchannel/AppInfoBean$TaskDetailBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "task_id", "", "task_name", "", "task_desc", "reading_minute", "day", "total_bonus", "button_status", "reward_list", "", "Lcom/newleaf/app/android/victor/appchannel/AppInfoBean$TaskDetailBean$RewardBean;", "<init>", "(ILjava/lang/String;Ljava/lang/String;IIIILjava/util/List;)V", "getTask_id", "()I", "getTask_name", "()Ljava/lang/String;", "getTask_desc", "getReading_minute", "getDay", "getTotal_bonus", "getButton_status", "getReward_list", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "toString", "RewardBean", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class TaskDetailBean extends BaseBean {
        private final int button_status;
        private final int day;
        private final int reading_minute;

        @NotNull
        private final List<RewardBean> reward_list;

        @NotNull
        private final String task_desc;
        private final int task_id;

        @NotNull
        private final String task_name;
        private final int total_bonus;

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/newleaf/app/android/victor/appchannel/AppInfoBean$TaskDetailBean$RewardBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "reward_type", "", "reward_num", "", NotificationCompat.CATEGORY_STATUS, "<init>", "(Ljava/lang/String;II)V", "getReward_type", "()Ljava/lang/String;", "getReward_num", "()I", "getStatus", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class RewardBean extends BaseBean {
            private final int reward_num;

            @NotNull
            private final String reward_type;
            private final int status;

            public RewardBean(@NotNull String str, int i2, int i3) {
                str.getClass();
                this.reward_type = str;
                this.reward_num = i2;
                this.status = i3;
            }

            public static /* synthetic */ RewardBean copy$default(RewardBean rewardBean, String str, int i2, int i3, int i4, Object obj) {
                if ((i4 & 1) != 0) {
                    str = rewardBean.reward_type;
                }
                if ((i4 & 2) != 0) {
                    i2 = rewardBean.reward_num;
                }
                if ((i4 & 4) != 0) {
                    i3 = rewardBean.status;
                }
                return rewardBean.copy(str, i2, i3);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getReward_type() {
                return this.reward_type;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getReward_num() {
                return this.reward_num;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final int getStatus() {
                return this.status;
            }

            @NotNull
            public final RewardBean copy(@NotNull String reward_type, int reward_num, int status) {
                reward_type.getClass();
                return new RewardBean(reward_type, reward_num, status);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof RewardBean)) {
                    return false;
                }
                RewardBean rewardBean = (RewardBean) other;
                return Intrinsics.b(this.reward_type, rewardBean.reward_type) && this.reward_num == rewardBean.reward_num && this.status == rewardBean.status;
            }

            public final int getReward_num() {
                return this.reward_num;
            }

            @NotNull
            public final String getReward_type() {
                return this.reward_type;
            }

            public final int getStatus() {
                return this.status;
            }

            public int hashCode() {
                return Integer.hashCode(this.status) + ij6.d(this.reward_num, this.reward_type.hashCode() * 31, 31);
            }

            @NotNull
            public String toString() {
                String str = this.reward_type;
                int i2 = this.reward_num;
                return js1.k(v10.l(i2, "RewardBean(reward_type=", str, ", reward_num=", ", status="), ")", this.status);
            }
        }

        public TaskDetailBean(int i2, @NotNull String str, @NotNull String str2, int i3, int i4, int i5, int i6, @NotNull List<RewardBean> list) {
            str.getClass();
            str2.getClass();
            list.getClass();
            this.task_id = i2;
            this.task_name = str;
            this.task_desc = str2;
            this.reading_minute = i3;
            this.day = i4;
            this.total_bonus = i5;
            this.button_status = i6;
            this.reward_list = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TaskDetailBean copy$default(TaskDetailBean taskDetailBean, int i2, String str, String str2, int i3, int i4, int i5, int i6, List list, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                i2 = taskDetailBean.task_id;
            }
            if ((i7 & 2) != 0) {
                str = taskDetailBean.task_name;
            }
            if ((i7 & 4) != 0) {
                str2 = taskDetailBean.task_desc;
            }
            if ((i7 & 8) != 0) {
                i3 = taskDetailBean.reading_minute;
            }
            if ((i7 & 16) != 0) {
                i4 = taskDetailBean.day;
            }
            if ((i7 & 32) != 0) {
                i5 = taskDetailBean.total_bonus;
            }
            if ((i7 & 64) != 0) {
                i6 = taskDetailBean.button_status;
            }
            if ((i7 & 128) != 0) {
                list = taskDetailBean.reward_list;
            }
            int i8 = i6;
            List list2 = list;
            int i9 = i4;
            int i10 = i5;
            return taskDetailBean.copy(i2, str, str2, i3, i9, i10, i8, list2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTask_id() {
            return this.task_id;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTask_name() {
            return this.task_name;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTask_desc() {
            return this.task_desc;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getReading_minute() {
            return this.reading_minute;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getDay() {
            return this.day;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getTotal_bonus() {
            return this.total_bonus;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getButton_status() {
            return this.button_status;
        }

        @NotNull
        public final List<RewardBean> component8() {
            return this.reward_list;
        }

        @NotNull
        public final TaskDetailBean copy(int task_id, @NotNull String task_name, @NotNull String task_desc, int reading_minute, int day, int total_bonus, int button_status, @NotNull List<RewardBean> reward_list) {
            task_name.getClass();
            task_desc.getClass();
            reward_list.getClass();
            return new TaskDetailBean(task_id, task_name, task_desc, reading_minute, day, total_bonus, button_status, reward_list);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TaskDetailBean)) {
                return false;
            }
            TaskDetailBean taskDetailBean = (TaskDetailBean) other;
            return this.task_id == taskDetailBean.task_id && Intrinsics.b(this.task_name, taskDetailBean.task_name) && Intrinsics.b(this.task_desc, taskDetailBean.task_desc) && this.reading_minute == taskDetailBean.reading_minute && this.day == taskDetailBean.day && this.total_bonus == taskDetailBean.total_bonus && this.button_status == taskDetailBean.button_status && Intrinsics.b(this.reward_list, taskDetailBean.reward_list);
        }

        public final int getButton_status() {
            return this.button_status;
        }

        public final int getDay() {
            return this.day;
        }

        public final int getReading_minute() {
            return this.reading_minute;
        }

        @NotNull
        public final List<RewardBean> getReward_list() {
            return this.reward_list;
        }

        @NotNull
        public final String getTask_desc() {
            return this.task_desc;
        }

        public final int getTask_id() {
            return this.task_id;
        }

        @NotNull
        public final String getTask_name() {
            return this.task_name;
        }

        public final int getTotal_bonus() {
            return this.total_bonus;
        }

        public int hashCode() {
            return this.reward_list.hashCode() + ij6.d(this.button_status, ij6.d(this.total_bonus, ij6.d(this.day, ij6.d(this.reading_minute, y02.d(y02.d(Integer.hashCode(this.task_id) * 31, 31, this.task_name), 31, this.task_desc), 31), 31), 31), 31);
        }

        @NotNull
        public String toString() {
            int i2 = this.task_id;
            String str = this.task_name;
            String str2 = this.task_desc;
            int i3 = this.reading_minute;
            int i4 = this.day;
            int i5 = this.total_bonus;
            int i6 = this.button_status;
            List<RewardBean> list = this.reward_list;
            StringBuilder sbN = dv9.n(i2, "TaskDetailBean(task_id=", ", task_name=", str, ", task_desc=");
            yz0.l(i3, str2, ", reading_minute=", ", day=", sbN);
            dv9.r(i4, i5, ", total_bonus=", ", button_status=", sbN);
            sbN.append(i6);
            sbN.append(", reward_list=");
            sbN.append(list);
            sbN.append(")");
            return sbN.toString();
        }
    }

    public AppInfoBean(@NotNull String str, @Nullable AppLinkBean appLinkBean, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull List<String> list, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull List<String> list2, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull List<TaskDetailBean> list3, @NotNull List<AppInfoBean> list4, int i2, int i3, int i4, int i5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        list.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        list2.getClass();
        str8.getClass();
        str9.getClass();
        str10.getClass();
        list3.getClass();
        list4.getClass();
        this.app_id = str;
        this.app_link = appLinkBean;
        this.app_name = str2;
        this.app_logo = str3;
        this.app_bg = str4;
        this.app_image = list;
        this.app_desc = str5;
        this.app_cate = str6;
        this.app_rating = str7;
        this.app_lang = list2;
        this.app_size = str8;
        this.app_net = str9;
        this.app_seller = str10;
        this.task_list = list3;
        this.app_list = list4;
        this.total_bonus = i2;
        this.is_open_task = i3;
        this.is_show_reward = i4;
        this.is_hide_reward_list = i5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AppInfoBean copy$default(AppInfoBean appInfoBean, String str, AppLinkBean appLinkBean, String str2, String str3, String str4, List list, String str5, String str6, String str7, List list2, String str8, String str9, String str10, List list3, List list4, int i2, int i3, int i4, int i5, int i6, Object obj) {
        int i7;
        int i8;
        String str11 = (i6 & 1) != 0 ? appInfoBean.app_id : str;
        AppLinkBean appLinkBean2 = (i6 & 2) != 0 ? appInfoBean.app_link : appLinkBean;
        String str12 = (i6 & 4) != 0 ? appInfoBean.app_name : str2;
        String str13 = (i6 & 8) != 0 ? appInfoBean.app_logo : str3;
        String str14 = (i6 & 16) != 0 ? appInfoBean.app_bg : str4;
        List list5 = (i6 & 32) != 0 ? appInfoBean.app_image : list;
        String str15 = (i6 & 64) != 0 ? appInfoBean.app_desc : str5;
        String str16 = (i6 & 128) != 0 ? appInfoBean.app_cate : str6;
        String str17 = (i6 & 256) != 0 ? appInfoBean.app_rating : str7;
        List list6 = (i6 & 512) != 0 ? appInfoBean.app_lang : list2;
        String str18 = (i6 & 1024) != 0 ? appInfoBean.app_size : str8;
        String str19 = (i6 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? appInfoBean.app_net : str9;
        String str20 = (i6 & 4096) != 0 ? appInfoBean.app_seller : str10;
        List list7 = (i6 & 8192) != 0 ? appInfoBean.task_list : list3;
        String str21 = str11;
        List list8 = (i6 & 16384) != 0 ? appInfoBean.app_list : list4;
        int i9 = (i6 & 32768) != 0 ? appInfoBean.total_bonus : i2;
        int i10 = (i6 & 65536) != 0 ? appInfoBean.is_open_task : i3;
        int i11 = (i6 & 131072) != 0 ? appInfoBean.is_show_reward : i4;
        if ((i6 & 262144) != 0) {
            i8 = i11;
            i7 = appInfoBean.is_hide_reward_list;
        } else {
            i7 = i5;
            i8 = i11;
        }
        return appInfoBean.copy(str21, appLinkBean2, str12, str13, str14, list5, str15, str16, str17, list6, str18, str19, str20, list7, list8, i9, i10, i8, i7);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getApp_id() {
        return this.app_id;
    }

    @NotNull
    public final List<String> component10() {
        return this.app_lang;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getApp_size() {
        return this.app_size;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getApp_net() {
        return this.app_net;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getApp_seller() {
        return this.app_seller;
    }

    @NotNull
    public final List<TaskDetailBean> component14() {
        return this.task_list;
    }

    @NotNull
    public final List<AppInfoBean> component15() {
        return this.app_list;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getTotal_bonus() {
        return this.total_bonus;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getIs_open_task() {
        return this.is_open_task;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final int getIs_show_reward() {
        return this.is_show_reward;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final int getIs_hide_reward_list() {
        return this.is_hide_reward_list;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AppLinkBean getApp_link() {
        return this.app_link;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getApp_name() {
        return this.app_name;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getApp_logo() {
        return this.app_logo;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getApp_bg() {
        return this.app_bg;
    }

    @NotNull
    public final List<String> component6() {
        return this.app_image;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getApp_desc() {
        return this.app_desc;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getApp_cate() {
        return this.app_cate;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getApp_rating() {
        return this.app_rating;
    }

    @NotNull
    public final AppInfoBean copy(@NotNull String app_id, @Nullable AppLinkBean app_link, @NotNull String app_name, @NotNull String app_logo, @NotNull String app_bg, @NotNull List<String> app_image, @NotNull String app_desc, @NotNull String app_cate, @NotNull String app_rating, @NotNull List<String> app_lang, @NotNull String app_size, @NotNull String app_net, @NotNull String app_seller, @NotNull List<TaskDetailBean> task_list, @NotNull List<AppInfoBean> app_list, int total_bonus, int is_open_task, int is_show_reward, int is_hide_reward_list) {
        app_id.getClass();
        app_name.getClass();
        app_logo.getClass();
        app_bg.getClass();
        app_image.getClass();
        app_desc.getClass();
        app_cate.getClass();
        app_rating.getClass();
        app_lang.getClass();
        app_size.getClass();
        app_net.getClass();
        app_seller.getClass();
        task_list.getClass();
        app_list.getClass();
        return new AppInfoBean(app_id, app_link, app_name, app_logo, app_bg, app_image, app_desc, app_cate, app_rating, app_lang, app_size, app_net, app_seller, task_list, app_list, total_bonus, is_open_task, is_show_reward, is_hide_reward_list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppInfoBean)) {
            return false;
        }
        AppInfoBean appInfoBean = (AppInfoBean) other;
        return Intrinsics.b(this.app_id, appInfoBean.app_id) && Intrinsics.b(this.app_link, appInfoBean.app_link) && Intrinsics.b(this.app_name, appInfoBean.app_name) && Intrinsics.b(this.app_logo, appInfoBean.app_logo) && Intrinsics.b(this.app_bg, appInfoBean.app_bg) && Intrinsics.b(this.app_image, appInfoBean.app_image) && Intrinsics.b(this.app_desc, appInfoBean.app_desc) && Intrinsics.b(this.app_cate, appInfoBean.app_cate) && Intrinsics.b(this.app_rating, appInfoBean.app_rating) && Intrinsics.b(this.app_lang, appInfoBean.app_lang) && Intrinsics.b(this.app_size, appInfoBean.app_size) && Intrinsics.b(this.app_net, appInfoBean.app_net) && Intrinsics.b(this.app_seller, appInfoBean.app_seller) && Intrinsics.b(this.task_list, appInfoBean.task_list) && Intrinsics.b(this.app_list, appInfoBean.app_list) && this.total_bonus == appInfoBean.total_bonus && this.is_open_task == appInfoBean.is_open_task && this.is_show_reward == appInfoBean.is_show_reward && this.is_hide_reward_list == appInfoBean.is_hide_reward_list;
    }

    @NotNull
    public final String getApp_bg() {
        return this.app_bg;
    }

    @NotNull
    public final String getApp_cate() {
        return this.app_cate;
    }

    @NotNull
    public final String getApp_desc() {
        return this.app_desc;
    }

    @NotNull
    public final String getApp_id() {
        return this.app_id;
    }

    @NotNull
    public final List<String> getApp_image() {
        return this.app_image;
    }

    @NotNull
    public final List<String> getApp_lang() {
        return this.app_lang;
    }

    @Nullable
    public final AppLinkBean getApp_link() {
        return this.app_link;
    }

    @NotNull
    public final List<AppInfoBean> getApp_list() {
        return this.app_list;
    }

    @NotNull
    public final String getApp_logo() {
        return this.app_logo;
    }

    @NotNull
    public final String getApp_name() {
        return this.app_name;
    }

    @NotNull
    public final String getApp_net() {
        return this.app_net;
    }

    @NotNull
    public final String getApp_rating() {
        return this.app_rating;
    }

    @NotNull
    public final String getApp_seller() {
        return this.app_seller;
    }

    @NotNull
    public final String getApp_size() {
        return this.app_size;
    }

    @NotNull
    public final List<TaskDetailBean> getTask_list() {
        return this.task_list;
    }

    public final int getTotal_bonus() {
        return this.total_bonus;
    }

    public int hashCode() {
        int iHashCode = this.app_id.hashCode() * 31;
        AppLinkBean appLinkBean = this.app_link;
        return Integer.hashCode(this.is_hide_reward_list) + ij6.d(this.is_show_reward, ij6.d(this.is_open_task, ij6.d(this.total_bonus, dv9.a(dv9.a(y02.d(y02.d(y02.d(dv9.a(y02.d(y02.d(y02.d(dv9.a(y02.d(y02.d(y02.d((iHashCode + (appLinkBean == null ? 0 : appLinkBean.hashCode())) * 31, 31, this.app_name), 31, this.app_logo), 31, this.app_bg), 31, this.app_image), 31, this.app_desc), 31, this.app_cate), 31, this.app_rating), 31, this.app_lang), 31, this.app_size), 31, this.app_net), 31, this.app_seller), 31, this.task_list), 31, this.app_list), 31), 31), 31);
    }

    public final int is_hide_reward_list() {
        return this.is_hide_reward_list;
    }

    public final int is_open_task() {
        return this.is_open_task;
    }

    public final int is_show_reward() {
        return this.is_show_reward;
    }

    @NotNull
    public String toString() {
        String str = this.app_id;
        AppLinkBean appLinkBean = this.app_link;
        String str2 = this.app_name;
        String str3 = this.app_logo;
        String str4 = this.app_bg;
        List<String> list = this.app_image;
        String str5 = this.app_desc;
        String str6 = this.app_cate;
        String str7 = this.app_rating;
        List<String> list2 = this.app_lang;
        String str8 = this.app_size;
        String str9 = this.app_net;
        String str10 = this.app_seller;
        List<TaskDetailBean> list3 = this.task_list;
        List<AppInfoBean> list4 = this.app_list;
        int i2 = this.total_bonus;
        int i3 = this.is_open_task;
        int i4 = this.is_show_reward;
        int i5 = this.is_hide_reward_list;
        StringBuilder sb = new StringBuilder("AppInfoBean(app_id=");
        sb.append(str);
        sb.append(", app_link=");
        sb.append(appLinkBean);
        sb.append(", app_name=");
        dv9.x(sb, str2, ", app_logo=", str3, ", app_bg=");
        js1.t(sb, str4, ", app_image=", list, ", app_desc=");
        dv9.x(sb, str5, ", app_cate=", str6, ", app_rating=");
        js1.t(sb, str7, ", app_lang=", list2, ", app_size=");
        dv9.x(sb, str8, ", app_net=", str9, ", app_seller=");
        js1.t(sb, str10, ", task_list=", list3, ", app_list=");
        sb.append(list4);
        sb.append(", total_bonus=");
        sb.append(i2);
        sb.append(", is_open_task=");
        dv9.r(i3, i4, ", is_show_reward=", ", is_hide_reward_list=", sb);
        return js1.k(sb, ")", i5);
    }

    public /* synthetic */ AppInfoBean(String str, AppLinkBean appLinkBean, String str2, String str3, String str4, List list, String str5, String str6, String str7, List list2, String str8, String str9, String str10, List list3, List list4, int i2, int i3, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, appLinkBean, str2, str3, str4, list, str5, str6, str7, list2, str8, str9, str10, list3, list4, i2, i3, i4, (i6 & 262144) != 0 ? 0 : i5);
    }
}
