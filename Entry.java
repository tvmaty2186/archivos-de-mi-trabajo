package io.adjoe.logging.backend.dto;

import com.applovin.sdk.AppLovinEventTypes;
import defpackage.do3;
import defpackage.ij6;
import io.adjoe.foundation.AbstractC3008a0;
import io.adjoe.joshi.Json;
import io.adjoe.joshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@JsonClass
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001BO\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0002\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJX\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00022\b\b\u0003\u0010\b\u001a\u00020\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lio/adjoe/logging/backend/dto/Entry;", "", "", "timestamp", AppLovinEventTypes.USER_COMPLETED_LEVEL, "sdkService", "message", "file", "line", "stackTrace", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/logging/backend/dto/Entry;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class Entry {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public Entry(@Json(name = "Timestamp") @NotNull String str, @Json(name = "Level") @NotNull String str2, @Json(name = "SDKService") @NotNull String str3, @Json(name = "Message") @NotNull String str4, @Json(name = "File") @NotNull String str5, @Json(name = "Line") @NotNull String str6, @Json(name = "StackTrace") @Nullable String str7) {
        do3.r(str, str2, str3, str4, str5);
        str6.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
    }

    @NotNull
    public final Entry copy(@Json(name = "Timestamp") @NotNull String timestamp, @Json(name = "Level") @NotNull String level, @Json(name = "SDKService") @NotNull String sdkService, @Json(name = "Message") @NotNull String message, @Json(name = "File") @NotNull String file, @Json(name = "Line") @NotNull String line, @Json(name = "StackTrace") @Nullable String stackTrace) {
        do3.r(timestamp, level, sdkService, message, file);
        line.getClass();
        return new Entry(timestamp, level, sdkService, message, file, line, stackTrace);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Entry)) {
            return false;
        }
        Entry entry = (Entry) obj;
        return Intrinsics.b(this.a, entry.a) && Intrinsics.b(this.b, entry.b) && Intrinsics.b(this.c, entry.c) && Intrinsics.b(this.d, entry.d) && Intrinsics.b(this.e, entry.e) && Intrinsics.b(this.f, entry.f) && Intrinsics.b(this.g, entry.g);
    }

    public final int hashCode() {
        int iA = AbstractC3008a0.a(this.f, AbstractC3008a0.a(this.e, AbstractC3008a0.a(this.d, AbstractC3008a0.a(this.c, AbstractC3008a0.a(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31);
        String str = this.g;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Entry(timestamp=");
        sb.append(this.a);
        sb.append(", level=");
        sb.append(this.b);
        sb.append(", sdkService=");
        sb.append(this.c);
        sb.append(", message=");
        sb.append(this.d);
        sb.append(", file=");
        sb.append(this.e);
        sb.append(", line=");
        sb.append(this.f);
        sb.append(", stackTrace=");
        return ij6.i(')', this.g, sb);
    }
}
