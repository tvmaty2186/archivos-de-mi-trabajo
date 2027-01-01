package com.newleaf.app.android.victor.webReward;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.qub;
import defpackage.v10;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0004HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\u0013JH\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00018\u0000HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0083\u0004J\n\u0010 \u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0004HÖ\u0081\u0004R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0015\u0010\t\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006\""}, d2 = {"Lcom/newleaf/app/android/victor/webReward/NativeProtocol;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/newleaf/app/android/victor/base/BaseBean;", "id", "", "code", "", "message", "name", "data", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "getId", "()Ljava/lang/String;", "getCode", "()I", "getMessage", "getName", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lcom/newleaf/app/android/victor/webReward/NativeProtocol;", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NativeProtocol<T> extends BaseBean {
    private final int code;

    @Nullable
    private final T data;

    @NotNull
    private final String id;

    @NotNull
    private final String message;

    @NotNull
    private final String name;

    public /* synthetic */ NativeProtocol(String str, int i2, String str2, String str3, Object obj, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 1 : i2, (i3 & 4) != 0 ? "success" : str2, str3, (i3 & 16) != 0 ? null : obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NativeProtocol copy$default(NativeProtocol nativeProtocol, String str, int i2, String str2, String str3, Object obj, int i3, Object obj2) {
        if ((i3 & 1) != 0) {
            str = nativeProtocol.id;
        }
        if ((i3 & 2) != 0) {
            i2 = nativeProtocol.code;
        }
        if ((i3 & 4) != 0) {
            str2 = nativeProtocol.message;
        }
        if ((i3 & 8) != 0) {
            str3 = nativeProtocol.name;
        }
        if ((i3 & 16) != 0) {
            obj = nativeProtocol.data;
        }
        Object obj3 = obj;
        String str4 = str2;
        return nativeProtocol.copy(str, i2, str4, str3, obj3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final T component5() {
        return this.data;
    }

    @NotNull
    public final NativeProtocol<T> copy(@NotNull String id, int code, @NotNull String message, @NotNull String name, @Nullable T data) {
        id.getClass();
        message.getClass();
        name.getClass();
        return new NativeProtocol<>(id, code, message, name, data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NativeProtocol)) {
            return false;
        }
        NativeProtocol nativeProtocol = (NativeProtocol) other;
        return Intrinsics.b(this.id, nativeProtocol.id) && this.code == nativeProtocol.code && Intrinsics.b(this.message, nativeProtocol.message) && Intrinsics.b(this.name, nativeProtocol.name) && Intrinsics.b(this.data, nativeProtocol.data);
    }

    public final int getCode() {
        return this.code;
    }

    @Nullable
    public final T getData() {
        return this.data;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int iD = y02.d(y02.d(ij6.d(this.code, this.id.hashCode() * 31, 31), 31, this.message), 31, this.name);
        T t = this.data;
        return iD + (t == null ? 0 : t.hashCode());
    }

    @NotNull
    public String toString() {
        String str = this.id;
        int i2 = this.code;
        String str2 = this.message;
        String str3 = this.name;
        T t = this.data;
        StringBuilder sbL = v10.l(i2, "NativeProtocol(id=", str, ", code=", ", message=");
        dv9.x(sbL, str2, ", name=", str3, ", data=");
        return v10.f(t, ")", sbL);
    }

    public NativeProtocol(@NotNull String str, int i2, @NotNull String str2, @NotNull String str3, @Nullable T t) {
        qub.D(str, str2, str3);
        this.id = str;
        this.code = i2;
        this.message = str2;
        this.name = str3;
        this.data = t;
    }
}
