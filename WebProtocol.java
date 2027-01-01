package com.newleaf.app.android.victor.webReward;

import com.google.gson.JsonObject;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.tapjoy.TJAdUnitConstants;
import defpackage.dv9;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/WebProtocol;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "id", "", "name", TJAdUnitConstants.String.BEACON_PARAMS, "Lcom/google/gson/JsonObject;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonObject;)V", "getId", "()Ljava/lang/String;", "getName", "getParams", "()Lcom/google/gson/JsonObject;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WebProtocol extends BaseBean {

    @NotNull
    private final String id;

    @NotNull
    private final String name;

    @Nullable
    private final JsonObject params;

    public WebProtocol(@NotNull String str, @NotNull String str2, @Nullable JsonObject jsonObject) {
        str.getClass();
        str2.getClass();
        this.id = str;
        this.name = str2;
        this.params = jsonObject;
    }

    public static /* synthetic */ WebProtocol copy$default(WebProtocol webProtocol, String str, String str2, JsonObject jsonObject, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = webProtocol.id;
        }
        if ((i2 & 2) != 0) {
            str2 = webProtocol.name;
        }
        if ((i2 & 4) != 0) {
            jsonObject = webProtocol.params;
        }
        return webProtocol.copy(str, str2, jsonObject);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final JsonObject getParams() {
        return this.params;
    }

    @NotNull
    public final WebProtocol copy(@NotNull String id, @NotNull String name, @Nullable JsonObject params) {
        id.getClass();
        name.getClass();
        return new WebProtocol(id, name, params);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebProtocol)) {
            return false;
        }
        WebProtocol webProtocol = (WebProtocol) other;
        return Intrinsics.b(this.id, webProtocol.id) && Intrinsics.b(this.name, webProtocol.name) && Intrinsics.b(this.params, webProtocol.params);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final JsonObject getParams() {
        return this.params;
    }

    public int hashCode() {
        int iD = y02.d(this.id.hashCode() * 31, 31, this.name);
        JsonObject jsonObject = this.params;
        return iD + (jsonObject == null ? 0 : jsonObject.hashCode());
    }

    @NotNull
    public String toString() {
        String str = this.id;
        String str2 = this.name;
        JsonObject jsonObject = this.params;
        StringBuilder sbO = dv9.o("WebProtocol(id=", str, ", name=", str2, ", params=");
        sbO.append(jsonObject);
        sbO.append(")");
        return sbO.toString();
    }

    public /* synthetic */ WebProtocol(String str, String str2, JsonObject jsonObject, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, str2, (i2 & 4) != 0 ? null : jsonObject);
    }
}
