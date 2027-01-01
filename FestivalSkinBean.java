package com.newleaf.app.android.victor.skin;

import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import com.opensource.svgaplayer.d;
import defpackage.do3;
import defpackage.dv9;
import defpackage.v10;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0017\u0018B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/newleaf/app/android/victor/skin/FestivalSkinBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "home_tabbar", "Lcom/newleaf/app/android/victor/skin/FestivalSkinBean$HomeTabbar;", "resources", "Lcom/newleaf/app/android/victor/skin/FestivalSkinBean$Resources;", "<init>", "(Lcom/newleaf/app/android/victor/skin/FestivalSkinBean$HomeTabbar;Lcom/newleaf/app/android/victor/skin/FestivalSkinBean$Resources;)V", "getHome_tabbar", "()Lcom/newleaf/app/android/victor/skin/FestivalSkinBean$HomeTabbar;", "getResources", "()Lcom/newleaf/app/android/victor/skin/FestivalSkinBean$Resources;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "HomeTabbar", "Resources", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FestivalSkinBean extends BaseBean {

    @NotNull
    private final HomeTabbar home_tabbar;

    @NotNull
    private final Resources resources;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b-\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003Jm\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0014\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103HÖ\u0083\u0004J\n\u00104\u001a\u000205HÖ\u0081\u0004J\n\u00106\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001e\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010\u0012R\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012¨\u00067"}, d2 = {"Lcom/newleaf/app/android/victor/skin/FestivalSkinBean$HomeTabbar;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "v_img_tabselect_home", "", "v_img_tabselect_foryou", "v_img_tabselect_library", "v_img_tabselect_rewards", "v_img_tabselect_profile", "v_img_tabunselect_home", "v_img_tabunselect_foryou", "v_img_tabunselect_library", "v_img_tabunselect_rewards", "v_img_tabunselect_profile", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getV_img_tabselect_home", "()Ljava/lang/String;", "setV_img_tabselect_home", "(Ljava/lang/String;)V", "getV_img_tabselect_foryou", "setV_img_tabselect_foryou", "getV_img_tabselect_library", "setV_img_tabselect_library", "getV_img_tabselect_rewards", "setV_img_tabselect_rewards", "getV_img_tabselect_profile", "setV_img_tabselect_profile", "getV_img_tabunselect_home", "setV_img_tabunselect_home", "getV_img_tabunselect_foryou", "setV_img_tabunselect_foryou", "getV_img_tabunselect_library", "setV_img_tabunselect_library", "getV_img_tabunselect_rewards", "setV_img_tabunselect_rewards", "getV_img_tabunselect_profile", "setV_img_tabunselect_profile", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class HomeTabbar extends BaseBean {

        @NotNull
        private String v_img_tabselect_foryou;

        @NotNull
        private String v_img_tabselect_home;

        @SerializedName("v_img_tabselect_mylist")
        @NotNull
        private String v_img_tabselect_library;

        @NotNull
        private String v_img_tabselect_profile;

        @NotNull
        private String v_img_tabselect_rewards;

        @NotNull
        private String v_img_tabunselect_foryou;

        @NotNull
        private String v_img_tabunselect_home;

        @SerializedName("v_img_tabunselect_mylist")
        @NotNull
        private String v_img_tabunselect_library;

        @NotNull
        private String v_img_tabunselect_profile;

        @NotNull
        private String v_img_tabunselect_rewards;

        public HomeTabbar(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10) {
            do3.r(str, str2, str3, str4, str5);
            do3.r(str6, str7, str8, str9, str10);
            this.v_img_tabselect_home = str;
            this.v_img_tabselect_foryou = str2;
            this.v_img_tabselect_library = str3;
            this.v_img_tabselect_rewards = str4;
            this.v_img_tabselect_profile = str5;
            this.v_img_tabunselect_home = str6;
            this.v_img_tabunselect_foryou = str7;
            this.v_img_tabunselect_library = str8;
            this.v_img_tabunselect_rewards = str9;
            this.v_img_tabunselect_profile = str10;
        }

        public static /* synthetic */ HomeTabbar copy$default(HomeTabbar homeTabbar, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = homeTabbar.v_img_tabselect_home;
            }
            if ((i2 & 2) != 0) {
                str2 = homeTabbar.v_img_tabselect_foryou;
            }
            if ((i2 & 4) != 0) {
                str3 = homeTabbar.v_img_tabselect_library;
            }
            if ((i2 & 8) != 0) {
                str4 = homeTabbar.v_img_tabselect_rewards;
            }
            if ((i2 & 16) != 0) {
                str5 = homeTabbar.v_img_tabselect_profile;
            }
            if ((i2 & 32) != 0) {
                str6 = homeTabbar.v_img_tabunselect_home;
            }
            if ((i2 & 64) != 0) {
                str7 = homeTabbar.v_img_tabunselect_foryou;
            }
            if ((i2 & 128) != 0) {
                str8 = homeTabbar.v_img_tabunselect_library;
            }
            if ((i2 & 256) != 0) {
                str9 = homeTabbar.v_img_tabunselect_rewards;
            }
            if ((i2 & 512) != 0) {
                str10 = homeTabbar.v_img_tabunselect_profile;
            }
            String str11 = str9;
            String str12 = str10;
            String str13 = str7;
            String str14 = str8;
            String str15 = str5;
            String str16 = str6;
            return homeTabbar.copy(str, str2, str3, str4, str15, str16, str13, str14, str11, str12);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getV_img_tabselect_home() {
            return this.v_img_tabselect_home;
        }

        @NotNull
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getV_img_tabunselect_profile() {
            return this.v_img_tabunselect_profile;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getV_img_tabselect_foryou() {
            return this.v_img_tabselect_foryou;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getV_img_tabselect_library() {
            return this.v_img_tabselect_library;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getV_img_tabselect_rewards() {
            return this.v_img_tabselect_rewards;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getV_img_tabselect_profile() {
            return this.v_img_tabselect_profile;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getV_img_tabunselect_home() {
            return this.v_img_tabunselect_home;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getV_img_tabunselect_foryou() {
            return this.v_img_tabunselect_foryou;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getV_img_tabunselect_library() {
            return this.v_img_tabunselect_library;
        }

        @NotNull
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getV_img_tabunselect_rewards() {
            return this.v_img_tabunselect_rewards;
        }

        @NotNull
        public final HomeTabbar copy(@NotNull String v_img_tabselect_home, @NotNull String v_img_tabselect_foryou, @NotNull String v_img_tabselect_library, @NotNull String v_img_tabselect_rewards, @NotNull String v_img_tabselect_profile, @NotNull String v_img_tabunselect_home, @NotNull String v_img_tabunselect_foryou, @NotNull String v_img_tabunselect_library, @NotNull String v_img_tabunselect_rewards, @NotNull String v_img_tabunselect_profile) {
            do3.r(v_img_tabselect_home, v_img_tabselect_foryou, v_img_tabselect_library, v_img_tabselect_rewards, v_img_tabselect_profile);
            v_img_tabunselect_home.getClass();
            v_img_tabunselect_foryou.getClass();
            v_img_tabunselect_library.getClass();
            v_img_tabunselect_rewards.getClass();
            v_img_tabunselect_profile.getClass();
            return new HomeTabbar(v_img_tabselect_home, v_img_tabselect_foryou, v_img_tabselect_library, v_img_tabselect_rewards, v_img_tabselect_profile, v_img_tabunselect_home, v_img_tabunselect_foryou, v_img_tabunselect_library, v_img_tabunselect_rewards, v_img_tabunselect_profile);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HomeTabbar)) {
                return false;
            }
            HomeTabbar homeTabbar = (HomeTabbar) other;
            return Intrinsics.b(this.v_img_tabselect_home, homeTabbar.v_img_tabselect_home) && Intrinsics.b(this.v_img_tabselect_foryou, homeTabbar.v_img_tabselect_foryou) && Intrinsics.b(this.v_img_tabselect_library, homeTabbar.v_img_tabselect_library) && Intrinsics.b(this.v_img_tabselect_rewards, homeTabbar.v_img_tabselect_rewards) && Intrinsics.b(this.v_img_tabselect_profile, homeTabbar.v_img_tabselect_profile) && Intrinsics.b(this.v_img_tabunselect_home, homeTabbar.v_img_tabunselect_home) && Intrinsics.b(this.v_img_tabunselect_foryou, homeTabbar.v_img_tabunselect_foryou) && Intrinsics.b(this.v_img_tabunselect_library, homeTabbar.v_img_tabunselect_library) && Intrinsics.b(this.v_img_tabunselect_rewards, homeTabbar.v_img_tabunselect_rewards) && Intrinsics.b(this.v_img_tabunselect_profile, homeTabbar.v_img_tabunselect_profile);
        }

        @NotNull
        public final String getV_img_tabselect_foryou() {
            return this.v_img_tabselect_foryou;
        }

        @NotNull
        public final String getV_img_tabselect_home() {
            return this.v_img_tabselect_home;
        }

        @NotNull
        public final String getV_img_tabselect_library() {
            return this.v_img_tabselect_library;
        }

        @NotNull
        public final String getV_img_tabselect_profile() {
            return this.v_img_tabselect_profile;
        }

        @NotNull
        public final String getV_img_tabselect_rewards() {
            return this.v_img_tabselect_rewards;
        }

        @NotNull
        public final String getV_img_tabunselect_foryou() {
            return this.v_img_tabunselect_foryou;
        }

        @NotNull
        public final String getV_img_tabunselect_home() {
            return this.v_img_tabunselect_home;
        }

        @NotNull
        public final String getV_img_tabunselect_library() {
            return this.v_img_tabunselect_library;
        }

        @NotNull
        public final String getV_img_tabunselect_profile() {
            return this.v_img_tabunselect_profile;
        }

        @NotNull
        public final String getV_img_tabunselect_rewards() {
            return this.v_img_tabunselect_rewards;
        }

        public int hashCode() {
            return this.v_img_tabunselect_profile.hashCode() + y02.d(y02.d(y02.d(y02.d(y02.d(y02.d(y02.d(y02.d(this.v_img_tabselect_home.hashCode() * 31, 31, this.v_img_tabselect_foryou), 31, this.v_img_tabselect_library), 31, this.v_img_tabselect_rewards), 31, this.v_img_tabselect_profile), 31, this.v_img_tabunselect_home), 31, this.v_img_tabunselect_foryou), 31, this.v_img_tabunselect_library), 31, this.v_img_tabunselect_rewards);
        }

        public final void setV_img_tabselect_foryou(@NotNull String str) {
            str.getClass();
            this.v_img_tabselect_foryou = str;
        }

        public final void setV_img_tabselect_home(@NotNull String str) {
            str.getClass();
            this.v_img_tabselect_home = str;
        }

        public final void setV_img_tabselect_library(@NotNull String str) {
            str.getClass();
            this.v_img_tabselect_library = str;
        }

        public final void setV_img_tabselect_profile(@NotNull String str) {
            str.getClass();
            this.v_img_tabselect_profile = str;
        }

        public final void setV_img_tabselect_rewards(@NotNull String str) {
            str.getClass();
            this.v_img_tabselect_rewards = str;
        }

        public final void setV_img_tabunselect_foryou(@NotNull String str) {
            str.getClass();
            this.v_img_tabunselect_foryou = str;
        }

        public final void setV_img_tabunselect_home(@NotNull String str) {
            str.getClass();
            this.v_img_tabunselect_home = str;
        }

        public final void setV_img_tabunselect_library(@NotNull String str) {
            str.getClass();
            this.v_img_tabunselect_library = str;
        }

        public final void setV_img_tabunselect_profile(@NotNull String str) {
            str.getClass();
            this.v_img_tabunselect_profile = str;
        }

        public final void setV_img_tabunselect_rewards(@NotNull String str) {
            str.getClass();
            this.v_img_tabunselect_rewards = str;
        }

        @NotNull
        public String toString() {
            String str = this.v_img_tabselect_home;
            String str2 = this.v_img_tabselect_foryou;
            String str3 = this.v_img_tabselect_library;
            String str4 = this.v_img_tabselect_rewards;
            String str5 = this.v_img_tabselect_profile;
            String str6 = this.v_img_tabunselect_home;
            String str7 = this.v_img_tabunselect_foryou;
            String str8 = this.v_img_tabunselect_library;
            String str9 = this.v_img_tabunselect_rewards;
            String str10 = this.v_img_tabunselect_profile;
            StringBuilder sbO = dv9.o("HomeTabbar(v_img_tabselect_home=", str, ", v_img_tabselect_foryou=", str2, ", v_img_tabselect_library=");
            dv9.x(sbO, str3, ", v_img_tabselect_rewards=", str4, ", v_img_tabselect_profile=");
            dv9.x(sbO, str5, ", v_img_tabunselect_home=", str6, ", v_img_tabunselect_foryou=");
            dv9.x(sbO, str7, ", v_img_tabunselect_library=", str8, ", v_img_tabunselect_rewards=");
            return v10.j(sbO, str9, ", v_img_tabunselect_profile=", str10, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\t\"\u0004\b\u0019\u0010\u001aR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/newleaf/app/android/victor/skin/FestivalSkinBean$Resources;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "", "resource_rewards_svg", "Lcom/opensource/svgaplayer/d;", "svgaVideoEntity", "<init>", "(Ljava/lang/String;Lcom/opensource/svgaplayer/d;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/opensource/svgaplayer/d;", "copy", "(Ljava/lang/String;Lcom/opensource/svgaplayer/d;)Lcom/newleaf/app/android/victor/skin/FestivalSkinBean$Resources;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getResource_rewards_svg", "setResource_rewards_svg", "(Ljava/lang/String;)V", "Lcom/opensource/svgaplayer/d;", "getSvgaVideoEntity", "setSvgaVideoEntity", "(Lcom/opensource/svgaplayer/d;)V", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Resources extends BaseBean {

        @NotNull
        private String resource_rewards_svg;

        @Nullable
        private transient d svgaVideoEntity;

        public Resources(@NotNull String str, @Nullable d dVar) {
            str.getClass();
            this.resource_rewards_svg = str;
            this.svgaVideoEntity = dVar;
        }

        public static /* synthetic */ Resources copy$default(Resources resources, String str, d dVar, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = resources.resource_rewards_svg;
            }
            if ((i2 & 2) != 0) {
                dVar = resources.svgaVideoEntity;
            }
            return resources.copy(str, dVar);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getResource_rewards_svg() {
            return this.resource_rewards_svg;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final d getSvgaVideoEntity() {
            return this.svgaVideoEntity;
        }

        @NotNull
        public final Resources copy(@NotNull String resource_rewards_svg, @Nullable d svgaVideoEntity) {
            resource_rewards_svg.getClass();
            return new Resources(resource_rewards_svg, svgaVideoEntity);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Resources)) {
                return false;
            }
            Resources resources = (Resources) other;
            return Intrinsics.b(this.resource_rewards_svg, resources.resource_rewards_svg) && Intrinsics.b(this.svgaVideoEntity, resources.svgaVideoEntity);
        }

        @NotNull
        public final String getResource_rewards_svg() {
            return this.resource_rewards_svg;
        }

        @Nullable
        public final d getSvgaVideoEntity() {
            return this.svgaVideoEntity;
        }

        public int hashCode() {
            int iHashCode = this.resource_rewards_svg.hashCode() * 31;
            d dVar = this.svgaVideoEntity;
            return iHashCode + (dVar == null ? 0 : dVar.hashCode());
        }

        public final void setResource_rewards_svg(@NotNull String str) {
            str.getClass();
            this.resource_rewards_svg = str;
        }

        public final void setSvgaVideoEntity(@Nullable d dVar) {
            this.svgaVideoEntity = dVar;
        }

        @NotNull
        public String toString() {
            return "Resources(resource_rewards_svg=" + this.resource_rewards_svg + ", svgaVideoEntity=" + this.svgaVideoEntity + ")";
        }
    }

    public FestivalSkinBean(@NotNull HomeTabbar homeTabbar, @NotNull Resources resources) {
        homeTabbar.getClass();
        resources.getClass();
        this.home_tabbar = homeTabbar;
        this.resources = resources;
    }

    public static /* synthetic */ FestivalSkinBean copy$default(FestivalSkinBean festivalSkinBean, HomeTabbar homeTabbar, Resources resources, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            homeTabbar = festivalSkinBean.home_tabbar;
        }
        if ((i2 & 2) != 0) {
            resources = festivalSkinBean.resources;
        }
        return festivalSkinBean.copy(homeTabbar, resources);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HomeTabbar getHome_tabbar() {
        return this.home_tabbar;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Resources getResources() {
        return this.resources;
    }

    @NotNull
    public final FestivalSkinBean copy(@NotNull HomeTabbar home_tabbar, @NotNull Resources resources) {
        home_tabbar.getClass();
        resources.getClass();
        return new FestivalSkinBean(home_tabbar, resources);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FestivalSkinBean)) {
            return false;
        }
        FestivalSkinBean festivalSkinBean = (FestivalSkinBean) other;
        return Intrinsics.b(this.home_tabbar, festivalSkinBean.home_tabbar) && Intrinsics.b(this.resources, festivalSkinBean.resources);
    }

    @NotNull
    public final HomeTabbar getHome_tabbar() {
        return this.home_tabbar;
    }

    @NotNull
    public final Resources getResources() {
        return this.resources;
    }

    public int hashCode() {
        return this.resources.hashCode() + (this.home_tabbar.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "FestivalSkinBean(home_tabbar=" + this.home_tabbar + ", resources=" + this.resources + ")";
    }
}
