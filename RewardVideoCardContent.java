package com.newleaf.app.android.victor.player.ad;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003Jo\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0001J\u0014\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0083\u0004J\n\u0010&\u001a\u00020'HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006)"}, d2 = {"Lcom/newleaf/app/android/victor/player/ad/RewardVideoCardContent;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "background_img", "", "button_background_img", "button_text", "button_text_color", "title", "coinText", "subtitle", "taskCarousel", "", "Lcom/newleaf/app/android/victor/player/ad/RewardVideoCardData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getBackground_img", "()Ljava/lang/String;", "getButton_background_img", "getButton_text", "getButton_text_color", "getTitle", "getCoinText", "getSubtitle", "getTaskCarousel", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RewardVideoCardContent extends BaseBean {

    @Nullable
    private final String background_img;

    @Nullable
    private final String button_background_img;

    @Nullable
    private final String button_text;

    @Nullable
    private final String button_text_color;

    @Nullable
    private final String coinText;

    @Nullable
    private final String subtitle;

    @Nullable
    private final List<RewardVideoCardData> taskCarousel;

    @Nullable
    private final String title;

    public /* synthetic */ RewardVideoCardContent(String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6, (i2 & 64) != 0 ? null : str7, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RewardVideoCardContent copy$default(RewardVideoCardContent rewardVideoCardContent, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = rewardVideoCardContent.background_img;
        }
        if ((i2 & 2) != 0) {
            str2 = rewardVideoCardContent.button_background_img;
        }
        if ((i2 & 4) != 0) {
            str3 = rewardVideoCardContent.button_text;
        }
        if ((i2 & 8) != 0) {
            str4 = rewardVideoCardContent.button_text_color;
        }
        if ((i2 & 16) != 0) {
            str5 = rewardVideoCardContent.title;
        }
        if ((i2 & 32) != 0) {
            str6 = rewardVideoCardContent.coinText;
        }
        if ((i2 & 64) != 0) {
            str7 = rewardVideoCardContent.subtitle;
        }
        if ((i2 & 128) != 0) {
            list = rewardVideoCardContent.taskCarousel;
        }
        String str8 = str7;
        List list2 = list;
        String str9 = str5;
        String str10 = str6;
        return rewardVideoCardContent.copy(str, str2, str3, str4, str9, str10, str8, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBackground_img() {
        return this.background_img;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getButton_background_img() {
        return this.button_background_img;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getButton_text() {
        return this.button_text;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getButton_text_color() {
        return this.button_text_color;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCoinText() {
        return this.coinText;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final List<RewardVideoCardData> component8() {
        return this.taskCarousel;
    }

    @NotNull
    public final RewardVideoCardContent copy(@Nullable String background_img, @Nullable String button_background_img, @Nullable String button_text, @Nullable String button_text_color, @Nullable String title, @Nullable String coinText, @Nullable String subtitle, @Nullable List<RewardVideoCardData> taskCarousel) {
        return new RewardVideoCardContent(background_img, button_background_img, button_text, button_text_color, title, coinText, subtitle, taskCarousel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardVideoCardContent)) {
            return false;
        }
        RewardVideoCardContent rewardVideoCardContent = (RewardVideoCardContent) other;
        return Intrinsics.b(this.background_img, rewardVideoCardContent.background_img) && Intrinsics.b(this.button_background_img, rewardVideoCardContent.button_background_img) && Intrinsics.b(this.button_text, rewardVideoCardContent.button_text) && Intrinsics.b(this.button_text_color, rewardVideoCardContent.button_text_color) && Intrinsics.b(this.title, rewardVideoCardContent.title) && Intrinsics.b(this.coinText, rewardVideoCardContent.coinText) && Intrinsics.b(this.subtitle, rewardVideoCardContent.subtitle) && Intrinsics.b(this.taskCarousel, rewardVideoCardContent.taskCarousel);
    }

    @Nullable
    public final String getBackground_img() {
        return this.background_img;
    }

    @Nullable
    public final String getButton_background_img() {
        return this.button_background_img;
    }

    @Nullable
    public final String getButton_text() {
        return this.button_text;
    }

    @Nullable
    public final String getButton_text_color() {
        return this.button_text_color;
    }

    @Nullable
    public final String getCoinText() {
        return this.coinText;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final List<RewardVideoCardData> getTaskCarousel() {
        return this.taskCarousel;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.background_img;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.button_background_img;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.button_text;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.button_text_color;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.title;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.coinText;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.subtitle;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<RewardVideoCardData> list = this.taskCarousel;
        return iHashCode7 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.background_img;
        String str2 = this.button_background_img;
        String str3 = this.button_text;
        String str4 = this.button_text_color;
        String str5 = this.title;
        String str6 = this.coinText;
        String str7 = this.subtitle;
        List<RewardVideoCardData> list = this.taskCarousel;
        StringBuilder sbO = dv9.o("RewardVideoCardContent(background_img=", str, ", button_background_img=", str2, ", button_text=");
        dv9.x(sbO, str3, ", button_text_color=", str4, ", title=");
        dv9.x(sbO, str5, ", coinText=", str6, ", subtitle=");
        sbO.append(str7);
        sbO.append(", taskCarousel=");
        sbO.append(list);
        sbO.append(")");
        return sbO.toString();
    }

    public RewardVideoCardContent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable List<RewardVideoCardData> list) {
        this.background_img = str;
        this.button_background_img = str2;
        this.button_text = str3;
        this.button_text_color = str4;
        this.title = str5;
        this.coinText = str6;
        this.subtitle = str7;
        this.taskCarousel = list;
    }
}
