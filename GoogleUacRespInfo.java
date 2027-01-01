package com.newleaf.app.android.victor.bean;

import com.google.gson.JsonObject;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.v10;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003JK\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0083\u0004J\n\u0010*\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010+\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014¨\u0006,"}, d2 = {"Lcom/newleaf/app/android/victor/bean/GoogleUacRespInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "book_id", "", "book_type", "", "chapter_id", "pushType", "row_json_info", "Lcom/google/gson/JsonObject;", CampaignEx.JSON_KEY_LANDING_TYPE, "<init>", "(Ljava/lang/String;ILjava/lang/String;ILcom/google/gson/JsonObject;I)V", "getBook_id", "()Ljava/lang/String;", "setBook_id", "(Ljava/lang/String;)V", "getBook_type", "()I", "setBook_type", "(I)V", "getChapter_id", "setChapter_id", "getPushType", "setPushType", "getRow_json_info", "()Lcom/google/gson/JsonObject;", "setRow_json_info", "(Lcom/google/gson/JsonObject;)V", "getLanding_type", "setLanding_type", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GoogleUacRespInfo extends BaseBean {

    @Nullable
    private String book_id;
    private int book_type;

    @Nullable
    private String chapter_id;
    private int landing_type;
    private int pushType;

    @Nullable
    private JsonObject row_json_info;

    public /* synthetic */ GoogleUacRespInfo(String str, int i2, String str2, int i3, JsonObject jsonObject, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? null : str, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? null : str2, (i5 & 8) != 0 ? 0 : i3, (i5 & 16) != 0 ? null : jsonObject, (i5 & 32) != 0 ? 1 : i4);
    }

    public static /* synthetic */ GoogleUacRespInfo copy$default(GoogleUacRespInfo googleUacRespInfo, String str, int i2, String str2, int i3, JsonObject jsonObject, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = googleUacRespInfo.book_id;
        }
        if ((i5 & 2) != 0) {
            i2 = googleUacRespInfo.book_type;
        }
        if ((i5 & 4) != 0) {
            str2 = googleUacRespInfo.chapter_id;
        }
        if ((i5 & 8) != 0) {
            i3 = googleUacRespInfo.pushType;
        }
        if ((i5 & 16) != 0) {
            jsonObject = googleUacRespInfo.row_json_info;
        }
        if ((i5 & 32) != 0) {
            i4 = googleUacRespInfo.landing_type;
        }
        JsonObject jsonObject2 = jsonObject;
        int i6 = i4;
        return googleUacRespInfo.copy(str, i2, str2, i3, jsonObject2, i6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBook_type() {
        return this.book_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getChapter_id() {
        return this.chapter_id;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPushType() {
        return this.pushType;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final JsonObject getRow_json_info() {
        return this.row_json_info;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getLanding_type() {
        return this.landing_type;
    }

    @NotNull
    public final GoogleUacRespInfo copy(@Nullable String book_id, int book_type, @Nullable String chapter_id, int pushType, @Nullable JsonObject row_json_info, int landing_type) {
        return new GoogleUacRespInfo(book_id, book_type, chapter_id, pushType, row_json_info, landing_type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GoogleUacRespInfo)) {
            return false;
        }
        GoogleUacRespInfo googleUacRespInfo = (GoogleUacRespInfo) other;
        return Intrinsics.b(this.book_id, googleUacRespInfo.book_id) && this.book_type == googleUacRespInfo.book_type && Intrinsics.b(this.chapter_id, googleUacRespInfo.chapter_id) && this.pushType == googleUacRespInfo.pushType && Intrinsics.b(this.row_json_info, googleUacRespInfo.row_json_info) && this.landing_type == googleUacRespInfo.landing_type;
    }

    @Nullable
    public final String getBook_id() {
        return this.book_id;
    }

    public final int getBook_type() {
        return this.book_type;
    }

    @Nullable
    public final String getChapter_id() {
        return this.chapter_id;
    }

    public final int getLanding_type() {
        return this.landing_type;
    }

    public final int getPushType() {
        return this.pushType;
    }

    @Nullable
    public final JsonObject getRow_json_info() {
        return this.row_json_info;
    }

    public int hashCode() {
        String str = this.book_id;
        int iD = ij6.d(this.book_type, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.chapter_id;
        int iD2 = ij6.d(this.pushType, (iD + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        JsonObject jsonObject = this.row_json_info;
        return Integer.hashCode(this.landing_type) + ((iD2 + (jsonObject != null ? jsonObject.hashCode() : 0)) * 31);
    }

    public final void setBook_id(@Nullable String str) {
        this.book_id = str;
    }

    public final void setBook_type(int i2) {
        this.book_type = i2;
    }

    public final void setChapter_id(@Nullable String str) {
        this.chapter_id = str;
    }

    public final void setLanding_type(int i2) {
        this.landing_type = i2;
    }

    public final void setPushType(int i2) {
        this.pushType = i2;
    }

    public final void setRow_json_info(@Nullable JsonObject jsonObject) {
        this.row_json_info = jsonObject;
    }

    @NotNull
    public String toString() {
        String str = this.book_id;
        int i2 = this.book_type;
        String str2 = this.chapter_id;
        int i3 = this.pushType;
        JsonObject jsonObject = this.row_json_info;
        int i4 = this.landing_type;
        StringBuilder sbL = v10.l(i2, "GoogleUacRespInfo(book_id=", str, ", book_type=", ", chapter_id=");
        yz0.l(i3, str2, ", pushType=", ", row_json_info=", sbL);
        sbL.append(jsonObject);
        sbL.append(", landing_type=");
        sbL.append(i4);
        sbL.append(")");
        return sbL.toString();
    }

    public GoogleUacRespInfo(@Nullable String str, int i2, @Nullable String str2, int i3, @Nullable JsonObject jsonObject, int i4) {
        this.book_id = str;
        this.book_type = i2;
        this.chapter_id = str2;
        this.pushType = i3;
        this.row_json_info = jsonObject;
        this.landing_type = i4;
    }

    public GoogleUacRespInfo() {
        this(null, 0, null, 0, null, 0, 63, null);
    }
}
