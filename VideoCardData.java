package com.newleaf.app.android.victor.player.ad;

import com.google.gson.JsonObject;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.v10;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\fHÆ\u0003Jc\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0014\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0083\u0004J\n\u0010'\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006)"}, d2 = {"Lcom/newleaf/app/android/victor/player/ad/VideoCardData;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "card_id", "", "card_type", "", "component_type", "card_type_name", "request_delay_seconds", "request_delay_text", "swipe_hint_text", "card_data", "Lcom/google/gson/JsonObject;", "<init>", "(Ljava/lang/String;IILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonObject;)V", "getCard_id", "()Ljava/lang/String;", "getCard_type", "()I", "getComponent_type", "getCard_type_name", "getRequest_delay_seconds", "getRequest_delay_text", "getSwipe_hint_text", "getCard_data", "()Lcom/google/gson/JsonObject;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VideoCardData extends BaseBean {

    @Nullable
    private final JsonObject card_data;

    @Nullable
    private final String card_id;
    private final int card_type;

    @Nullable
    private final String card_type_name;
    private final int component_type;
    private final int request_delay_seconds;

    @Nullable
    private final String request_delay_text;

    @Nullable
    private final String swipe_hint_text;

    public /* synthetic */ VideoCardData(String str, int i2, int i3, String str2, int i4, String str3, String str4, JsonObject jsonObject, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? null : str, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? null : str2, (i5 & 16) != 0 ? 0 : i4, (i5 & 32) != 0 ? null : str3, (i5 & 64) != 0 ? null : str4, (i5 & 128) != 0 ? null : jsonObject);
    }

    public static /* synthetic */ VideoCardData copy$default(VideoCardData videoCardData, String str, int i2, int i3, String str2, int i4, String str3, String str4, JsonObject jsonObject, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = videoCardData.card_id;
        }
        if ((i5 & 2) != 0) {
            i2 = videoCardData.card_type;
        }
        if ((i5 & 4) != 0) {
            i3 = videoCardData.component_type;
        }
        if ((i5 & 8) != 0) {
            str2 = videoCardData.card_type_name;
        }
        if ((i5 & 16) != 0) {
            i4 = videoCardData.request_delay_seconds;
        }
        if ((i5 & 32) != 0) {
            str3 = videoCardData.request_delay_text;
        }
        if ((i5 & 64) != 0) {
            str4 = videoCardData.swipe_hint_text;
        }
        if ((i5 & 128) != 0) {
            jsonObject = videoCardData.card_data;
        }
        String str5 = str4;
        JsonObject jsonObject2 = jsonObject;
        int i6 = i4;
        String str6 = str3;
        return videoCardData.copy(str, i2, i3, str2, i6, str6, str5, jsonObject2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCard_id() {
        return this.card_id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCard_type() {
        return this.card_type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getComponent_type() {
        return this.component_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCard_type_name() {
        return this.card_type_name;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getRequest_delay_seconds() {
        return this.request_delay_seconds;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRequest_delay_text() {
        return this.request_delay_text;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSwipe_hint_text() {
        return this.swipe_hint_text;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final JsonObject getCard_data() {
        return this.card_data;
    }

    @NotNull
    public final VideoCardData copy(@Nullable String card_id, int card_type, int component_type, @Nullable String card_type_name, int request_delay_seconds, @Nullable String request_delay_text, @Nullable String swipe_hint_text, @Nullable JsonObject card_data) {
        return new VideoCardData(card_id, card_type, component_type, card_type_name, request_delay_seconds, request_delay_text, swipe_hint_text, card_data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoCardData)) {
            return false;
        }
        VideoCardData videoCardData = (VideoCardData) other;
        return Intrinsics.b(this.card_id, videoCardData.card_id) && this.card_type == videoCardData.card_type && this.component_type == videoCardData.component_type && Intrinsics.b(this.card_type_name, videoCardData.card_type_name) && this.request_delay_seconds == videoCardData.request_delay_seconds && Intrinsics.b(this.request_delay_text, videoCardData.request_delay_text) && Intrinsics.b(this.swipe_hint_text, videoCardData.swipe_hint_text) && Intrinsics.b(this.card_data, videoCardData.card_data);
    }

    @Nullable
    public final JsonObject getCard_data() {
        return this.card_data;
    }

    @Nullable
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

    public final int getRequest_delay_seconds() {
        return this.request_delay_seconds;
    }

    @Nullable
    public final String getRequest_delay_text() {
        return this.request_delay_text;
    }

    @Nullable
    public final String getSwipe_hint_text() {
        return this.swipe_hint_text;
    }

    public int hashCode() {
        String str = this.card_id;
        int iD = ij6.d(this.component_type, ij6.d(this.card_type, (str == null ? 0 : str.hashCode()) * 31, 31), 31);
        String str2 = this.card_type_name;
        int iD2 = ij6.d(this.request_delay_seconds, (iD + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.request_delay_text;
        int iHashCode = (iD2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.swipe_hint_text;
        int iHashCode2 = (iHashCode + (str4 == null ? 0 : str4.hashCode())) * 31;
        JsonObject jsonObject = this.card_data;
        return iHashCode2 + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.card_id;
        int i2 = this.card_type;
        int i3 = this.component_type;
        String str2 = this.card_type_name;
        int i4 = this.request_delay_seconds;
        String str3 = this.request_delay_text;
        String str4 = this.swipe_hint_text;
        JsonObject jsonObject = this.card_data;
        StringBuilder sbL = v10.l(i2, "VideoCardData(card_id=", str, ", card_type=", ", component_type=");
        y02.p(i3, ", card_type_name=", str2, ", request_delay_seconds=", sbL);
        y02.p(i4, ", request_delay_text=", str3, ", swipe_hint_text=", sbL);
        sbL.append(str4);
        sbL.append(", card_data=");
        sbL.append(jsonObject);
        sbL.append(")");
        return sbL.toString();
    }

    public VideoCardData(@Nullable String str, int i2, int i3, @Nullable String str2, int i4, @Nullable String str3, @Nullable String str4, @Nullable JsonObject jsonObject) {
        this.card_id = str;
        this.card_type = i2;
        this.component_type = i3;
        this.card_type_name = str2;
        this.request_delay_seconds = i4;
        this.request_delay_text = str3;
        this.swipe_hint_text = str4;
        this.card_data = jsonObject;
    }

    public VideoCardData() {
        this(null, 0, 0, null, 0, null, null, null, 255, null);
    }
}
