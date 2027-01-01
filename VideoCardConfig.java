package com.newleaf.app.android.victor.player.ad;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.v10;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/newleaf/app/android/victor/player/ad/VideoCardConfig;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "config_id", "", "trigger_type", "", "card_list", "", "Lcom/newleaf/app/android/victor/player/ad/VideoCardConfigItem;", "delivery_rules", "Lcom/newleaf/app/android/victor/player/ad/VideoCardDeliveryRules;", "<init>", "(Ljava/lang/String;ILjava/util/List;Lcom/newleaf/app/android/victor/player/ad/VideoCardDeliveryRules;)V", "getConfig_id", "()Ljava/lang/String;", "getTrigger_type", "()I", "getCard_list", "()Ljava/util/List;", "getDelivery_rules", "()Lcom/newleaf/app/android/victor/player/ad/VideoCardDeliveryRules;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VideoCardConfig extends BaseBean {

    @Nullable
    private final List<VideoCardConfigItem> card_list;

    @Nullable
    private final String config_id;

    @Nullable
    private final VideoCardDeliveryRules delivery_rules;
    private final int trigger_type;

    public /* synthetic */ VideoCardConfig(String str, int i2, List list, VideoCardDeliveryRules videoCardDeliveryRules, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? null : list, (i3 & 8) != 0 ? null : videoCardDeliveryRules);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VideoCardConfig copy$default(VideoCardConfig videoCardConfig, String str, int i2, List list, VideoCardDeliveryRules videoCardDeliveryRules, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = videoCardConfig.config_id;
        }
        if ((i3 & 2) != 0) {
            i2 = videoCardConfig.trigger_type;
        }
        if ((i3 & 4) != 0) {
            list = videoCardConfig.card_list;
        }
        if ((i3 & 8) != 0) {
            videoCardDeliveryRules = videoCardConfig.delivery_rules;
        }
        return videoCardConfig.copy(str, i2, list, videoCardDeliveryRules);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConfig_id() {
        return this.config_id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTrigger_type() {
        return this.trigger_type;
    }

    @Nullable
    public final List<VideoCardConfigItem> component3() {
        return this.card_list;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final VideoCardDeliveryRules getDelivery_rules() {
        return this.delivery_rules;
    }

    @NotNull
    public final VideoCardConfig copy(@Nullable String config_id, int trigger_type, @Nullable List<VideoCardConfigItem> card_list, @Nullable VideoCardDeliveryRules delivery_rules) {
        return new VideoCardConfig(config_id, trigger_type, card_list, delivery_rules);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoCardConfig)) {
            return false;
        }
        VideoCardConfig videoCardConfig = (VideoCardConfig) other;
        return Intrinsics.b(this.config_id, videoCardConfig.config_id) && this.trigger_type == videoCardConfig.trigger_type && Intrinsics.b(this.card_list, videoCardConfig.card_list) && Intrinsics.b(this.delivery_rules, videoCardConfig.delivery_rules);
    }

    @Nullable
    public final List<VideoCardConfigItem> getCard_list() {
        return this.card_list;
    }

    @Nullable
    public final String getConfig_id() {
        return this.config_id;
    }

    @Nullable
    public final VideoCardDeliveryRules getDelivery_rules() {
        return this.delivery_rules;
    }

    public final int getTrigger_type() {
        return this.trigger_type;
    }

    public int hashCode() {
        String str = this.config_id;
        int iD = ij6.d(this.trigger_type, (str == null ? 0 : str.hashCode()) * 31, 31);
        List<VideoCardConfigItem> list = this.card_list;
        int iHashCode = (iD + (list == null ? 0 : list.hashCode())) * 31;
        VideoCardDeliveryRules videoCardDeliveryRules = this.delivery_rules;
        return iHashCode + (videoCardDeliveryRules != null ? videoCardDeliveryRules.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.config_id;
        int i2 = this.trigger_type;
        List<VideoCardConfigItem> list = this.card_list;
        VideoCardDeliveryRules videoCardDeliveryRules = this.delivery_rules;
        StringBuilder sbL = v10.l(i2, "VideoCardConfig(config_id=", str, ", trigger_type=", ", card_list=");
        sbL.append(list);
        sbL.append(", delivery_rules=");
        sbL.append(videoCardDeliveryRules);
        sbL.append(")");
        return sbL.toString();
    }

    public VideoCardConfig(@Nullable String str, int i2, @Nullable List<VideoCardConfigItem> list, @Nullable VideoCardDeliveryRules videoCardDeliveryRules) {
        this.config_id = str;
        this.trigger_type = i2;
        this.card_list = list;
        this.delivery_rules = videoCardDeliveryRules;
    }

    public VideoCardConfig() {
        this(null, 0, null, null, 15, null);
    }
}
