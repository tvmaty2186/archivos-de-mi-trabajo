package com.newleaf.app.android.victor.player.ad;

import com.google.gson.annotations.Expose;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.o3b;
import defpackage.qub;
import defpackage.v10;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u0000 %2\u00020\u0001:\u0001&B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ:\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001d\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001e\u0010\rR\"\u0010\u001f\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/newleaf/app/android/victor/player/ad/VideoCardConfigItem;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "", "card_id", "", "card_type", "card_type_name", "component_type", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "copy", "(Ljava/lang/String;ILjava/lang/String;I)Lcom/newleaf/app/android/victor/player/ad/VideoCardConfigItem;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCard_id", "I", "getCard_type", "getCard_type_name", "getComponent_type", "hasInsert", "Z", "getHasInsert", "()Z", "setHasInsert", "(Z)V", "Companion", "o3b", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VideoCardConfigItem extends BaseBean {

    @NotNull
    public static final o3b Companion = new o3b();
    public static final int TYPE_COMMON = 1;
    public static final int TYPE_IAP = 3;
    public static final int TYPE_RECOMMEND = 5;
    public static final int TYPE_REWARD = 4;
    public static final int TYPE_SUB = 2;

    @NotNull
    private final String card_id;
    private final int card_type;

    @Nullable
    private final String card_type_name;
    private final int component_type;

    @Expose(deserialize = false, serialize = false)
    private boolean hasInsert;

    public /* synthetic */ VideoCardConfigItem(String str, int i2, String str2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? null : str2, (i4 & 8) != 0 ? 0 : i3);
    }

    public static /* synthetic */ VideoCardConfigItem copy$default(VideoCardConfigItem videoCardConfigItem, String str, int i2, String str2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = videoCardConfigItem.card_id;
        }
        if ((i4 & 2) != 0) {
            i2 = videoCardConfigItem.card_type;
        }
        if ((i4 & 4) != 0) {
            str2 = videoCardConfigItem.card_type_name;
        }
        if ((i4 & 8) != 0) {
            i3 = videoCardConfigItem.component_type;
        }
        return videoCardConfigItem.copy(str, i2, str2, i3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCard_id() {
        return this.card_id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCard_type() {
        return this.card_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCard_type_name() {
        return this.card_type_name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getComponent_type() {
        return this.component_type;
    }

    @NotNull
    public final VideoCardConfigItem copy(@NotNull String card_id, int card_type, @Nullable String card_type_name, int component_type) {
        card_id.getClass();
        return new VideoCardConfigItem(card_id, card_type, card_type_name, component_type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoCardConfigItem)) {
            return false;
        }
        VideoCardConfigItem videoCardConfigItem = (VideoCardConfigItem) other;
        return Intrinsics.b(this.card_id, videoCardConfigItem.card_id) && this.card_type == videoCardConfigItem.card_type && Intrinsics.b(this.card_type_name, videoCardConfigItem.card_type_name) && this.component_type == videoCardConfigItem.component_type;
    }

    @NotNull
    public final String getCard_id() {
        return this.card_id;
    }

    public final int getCard_type() {
        return this.card_type;
    }

    @Nullable
    public final String getCard_type_name() {
        return this.card_type_name;
    }

    public final int getComponent_type() {
        return this.component_type;
    }

    public final boolean getHasInsert() {
        return this.hasInsert;
    }

    public int hashCode() {
        int iD = ij6.d(this.card_type, this.card_id.hashCode() * 31, 31);
        String str = this.card_type_name;
        return Integer.hashCode(this.component_type) + ((iD + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final void setHasInsert(boolean z) {
        this.hasInsert = z;
    }

    @NotNull
    public String toString() {
        String str = this.card_id;
        int i2 = this.card_type;
        return qub.e(this.component_type, this.card_type_name, ", component_type=", ")", v10.l(i2, "VideoCardConfigItem(card_id=", str, ", card_type=", ", card_type_name="));
    }

    public VideoCardConfigItem(@NotNull String str, int i2, @Nullable String str2, int i3) {
        str.getClass();
        this.card_id = str;
        this.card_type = i2;
        this.card_type_name = str2;
        this.component_type = i3;
    }

    public VideoCardConfigItem() {
        this(null, 0, null, 0, 15, null);
    }
}
