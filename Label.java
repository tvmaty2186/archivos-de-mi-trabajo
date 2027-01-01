package io.adjoe.monitoring.dto;

import defpackage.do3;
import defpackage.ij6;
import io.adjoe.foundation.AbstractC3008a0;
import io.adjoe.joshi.Json;
import io.adjoe.joshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@JsonClass
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0081\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJB\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lio/adjoe/monitoring/dto/Label;", "", "", "sdkHash", "wrapper", "sdkVersion", "osVersion", "platform", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/monitoring/dto/Label;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class Label {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public Label(@Json(name = "SDKHash") @NotNull String str, @Json(name = "Wrapper") @NotNull String str2, @Json(name = "SDKVersion") @NotNull String str3, @Json(name = "OSVersion") @NotNull String str4, @Json(name = "Platform") @NotNull String str5) {
        do3.r(str, str2, str3, str4, str5);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }

    @NotNull
    public final Label copy(@Json(name = "SDKHash") @NotNull String sdkHash, @Json(name = "Wrapper") @NotNull String wrapper, @Json(name = "SDKVersion") @NotNull String sdkVersion, @Json(name = "OSVersion") @NotNull String osVersion, @Json(name = "Platform") @NotNull String platform) {
        sdkHash.getClass();
        wrapper.getClass();
        sdkVersion.getClass();
        osVersion.getClass();
        platform.getClass();
        return new Label(sdkHash, wrapper, sdkVersion, osVersion, platform);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Label)) {
            return false;
        }
        Label label = (Label) obj;
        return Intrinsics.b(this.a, label.a) && Intrinsics.b(this.b, label.b) && Intrinsics.b(this.c, label.c) && Intrinsics.b(this.d, label.d) && Intrinsics.b(this.e, label.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC3008a0.a(this.d, AbstractC3008a0.a(this.c, AbstractC3008a0.a(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Label(sdkHash=");
        sb.append(this.a);
        sb.append(", wrapper=");
        sb.append(this.b);
        sb.append(", sdkVersion=");
        sb.append(this.c);
        sb.append(", osVersion=");
        sb.append(this.d);
        sb.append(", platform=");
        return ij6.i(')', this.e, sb);
    }
}
