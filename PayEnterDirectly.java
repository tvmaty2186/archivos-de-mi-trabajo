package com.newleaf.app.android.victor.bean;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.js1;
import defpackage.yz0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u001f\u001a\u00020\u0004J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010#\u001a\u00020\u0004HÆ\u0003J\t\u0010$\u001a\u00020\u0004HÆ\u0003JG\u0010%\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004HÆ\u0001J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0083\u0004J\n\u0010*\u001a\u00020\u0004HÖ\u0081\u0004J\n\u0010+\u001a\u00020\bHÖ\u0081\u0004R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\n\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001c¨\u0006,"}, d2 = {"Lcom/newleaf/app/android/victor/bean/PayEnterDirectly;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "applicable_scenes", "", "", "direct_channels", "Lcom/google/gson/JsonElement;", "jump_url", "", "payType", "type", "<init>", "(Ljava/util/List;Lcom/google/gson/JsonElement;Ljava/lang/String;II)V", "getApplicable_scenes", "()Ljava/util/List;", "setApplicable_scenes", "(Ljava/util/List;)V", "getDirect_channels", "()Lcom/google/gson/JsonElement;", "setDirect_channels", "(Lcom/google/gson/JsonElement;)V", "getJump_url", "()Ljava/lang/String;", "setJump_url", "(Ljava/lang/String;)V", "getPayType", "()I", "setPayType", "(I)V", "getType", "setType", "getDirectChannel", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PayEnterDirectly extends BaseBean {

    @Nullable
    private List<Integer> applicable_scenes;

    @Nullable
    private JsonElement direct_channels;

    @Nullable
    private String jump_url;
    private int payType;
    private int type;

    public /* synthetic */ PayEnterDirectly(List list, JsonElement jsonElement, String str, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? null : list, (i4 & 2) != 0 ? null : jsonElement, (i4 & 4) != 0 ? "" : str, (i4 & 8) != 0 ? 0 : i2, (i4 & 16) != 0 ? 0 : i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PayEnterDirectly copy$default(PayEnterDirectly payEnterDirectly, List list, JsonElement jsonElement, String str, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            list = payEnterDirectly.applicable_scenes;
        }
        if ((i4 & 2) != 0) {
            jsonElement = payEnterDirectly.direct_channels;
        }
        if ((i4 & 4) != 0) {
            str = payEnterDirectly.jump_url;
        }
        if ((i4 & 8) != 0) {
            i2 = payEnterDirectly.payType;
        }
        if ((i4 & 16) != 0) {
            i3 = payEnterDirectly.type;
        }
        int i5 = i3;
        String str2 = str;
        return payEnterDirectly.copy(list, jsonElement, str2, i2, i5);
    }

    @Nullable
    public final List<Integer> component1() {
        return this.applicable_scenes;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonElement getDirect_channels() {
        return this.direct_channels;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getJump_url() {
        return this.jump_url;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPayType() {
        return this.payType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @NotNull
    public final PayEnterDirectly copy(@Nullable List<Integer> applicable_scenes, @Nullable JsonElement direct_channels, @Nullable String jump_url, int payType, int type) {
        return new PayEnterDirectly(applicable_scenes, direct_channels, jump_url, payType, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayEnterDirectly)) {
            return false;
        }
        PayEnterDirectly payEnterDirectly = (PayEnterDirectly) other;
        return Intrinsics.b(this.applicable_scenes, payEnterDirectly.applicable_scenes) && Intrinsics.b(this.direct_channels, payEnterDirectly.direct_channels) && Intrinsics.b(this.jump_url, payEnterDirectly.jump_url) && this.payType == payEnterDirectly.payType && this.type == payEnterDirectly.type;
    }

    @Nullable
    public final List<Integer> getApplicable_scenes() {
        return this.applicable_scenes;
    }

    public final int getDirectChannel() {
        JsonElement jsonElement;
        JsonArray asJsonArray;
        JsonElement jsonElement2;
        try {
            JsonElement jsonElement3 = this.direct_channels;
            if (jsonElement3 == null) {
                return 0;
            }
            if (jsonElement3 == null || !jsonElement3.isJsonArray()) {
                JsonElement jsonElement4 = this.direct_channels;
                if (jsonElement4 != null && jsonElement4.isJsonPrimitive() && (jsonElement = this.direct_channels) != null) {
                    return jsonElement.getAsInt();
                }
                return 0;
            }
            JsonElement jsonElement5 = this.direct_channels;
            if (jsonElement5 == null || (asJsonArray = jsonElement5.getAsJsonArray()) == null || (jsonElement2 = (JsonElement) CollectionsKt.Q(asJsonArray)) == null) {
                return 0;
            }
            return jsonElement2.getAsInt();
        } catch (Exception unused) {
        }
    }

    @Nullable
    public final JsonElement getDirect_channels() {
        return this.direct_channels;
    }

    @Nullable
    public final String getJump_url() {
        return this.jump_url;
    }

    public final int getPayType() {
        return this.payType;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        List<Integer> list = this.applicable_scenes;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        JsonElement jsonElement = this.direct_channels;
        int iHashCode2 = (iHashCode + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
        String str = this.jump_url;
        return Integer.hashCode(this.type) + ij6.d(this.payType, (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31);
    }

    public final void setApplicable_scenes(@Nullable List<Integer> list) {
        this.applicable_scenes = list;
    }

    public final void setDirect_channels(@Nullable JsonElement jsonElement) {
        this.direct_channels = jsonElement;
    }

    public final void setJump_url(@Nullable String str) {
        this.jump_url = str;
    }

    public final void setPayType(int i2) {
        this.payType = i2;
    }

    public final void setType(int i2) {
        this.type = i2;
    }

    @NotNull
    public String toString() {
        List<Integer> list = this.applicable_scenes;
        JsonElement jsonElement = this.direct_channels;
        String str = this.jump_url;
        int i2 = this.payType;
        int i3 = this.type;
        StringBuilder sb = new StringBuilder("PayEnterDirectly(applicable_scenes=");
        sb.append(list);
        sb.append(", direct_channels=");
        sb.append(jsonElement);
        sb.append(", jump_url=");
        yz0.l(i2, str, ", payType=", ", type=", sb);
        return js1.k(sb, ")", i3);
    }

    public PayEnterDirectly(@Nullable List<Integer> list, @Nullable JsonElement jsonElement, @Nullable String str, int i2, int i3) {
        this.applicable_scenes = list;
        this.direct_channels = jsonElement;
        this.jump_url = str;
        this.payType = i2;
        this.type = i3;
    }

    public PayEnterDirectly() {
        this(null, null, null, 0, 0, 31, null);
    }
}
