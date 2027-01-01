package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ.\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/newleaf/app/android/victor/bean/UrlTypeInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "type", "", "encode", "dpi", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getType", "()Ljava/lang/String;", "getEncode", "getDpi", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/newleaf/app/android/victor/bean/UrlTypeInfo;", "equals", "", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UrlTypeInfo extends BaseBean {

    @Nullable
    private final Integer dpi;

    @NotNull
    private final String encode;

    @NotNull
    private final String type;

    public UrlTypeInfo(@NotNull String str, @NotNull String str2, @Nullable Integer num) {
        str.getClass();
        str2.getClass();
        this.type = str;
        this.encode = str2;
        this.dpi = num;
    }

    public static /* synthetic */ UrlTypeInfo copy$default(UrlTypeInfo urlTypeInfo, String str, String str2, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = urlTypeInfo.type;
        }
        if ((i2 & 2) != 0) {
            str2 = urlTypeInfo.encode;
        }
        if ((i2 & 4) != 0) {
            num = urlTypeInfo.dpi;
        }
        return urlTypeInfo.copy(str, str2, num);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEncode() {
        return this.encode;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getDpi() {
        return this.dpi;
    }

    @NotNull
    public final UrlTypeInfo copy(@NotNull String type, @NotNull String encode, @Nullable Integer dpi) {
        type.getClass();
        encode.getClass();
        return new UrlTypeInfo(type, encode, dpi);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UrlTypeInfo)) {
            return false;
        }
        UrlTypeInfo urlTypeInfo = (UrlTypeInfo) other;
        return Intrinsics.b(this.type, urlTypeInfo.type) && Intrinsics.b(this.encode, urlTypeInfo.encode) && Intrinsics.b(this.dpi, urlTypeInfo.dpi);
    }

    @Nullable
    public final Integer getDpi() {
        return this.dpi;
    }

    @NotNull
    public final String getEncode() {
        return this.encode;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iD = y02.d(this.type.hashCode() * 31, 31, this.encode);
        Integer num = this.dpi;
        return iD + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        String str = this.type;
        String str2 = this.encode;
        Integer num = this.dpi;
        StringBuilder sbO = dv9.o("UrlTypeInfo(type=", str, ", encode=", str2, ", dpi=");
        sbO.append(num);
        sbO.append(")");
        return sbO.toString();
    }
}
