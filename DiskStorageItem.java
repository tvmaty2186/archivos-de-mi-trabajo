package io.adjoe.logging.dto;

import defpackage.dv9;
import defpackage.ij6;
import io.adjoe.foundation.AbstractC3008a0;
import io.adjoe.joshi.JsonClass;
import io.adjoe.utils.Time;
import io.adjoe.utils.TimeKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@JsonClass
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/adjoe/logging/dto/DiskStorageItem;", "", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class DiskStorageItem {
    public final Time a;
    public final int b;
    public final String c;
    public final List d;
    public final String e;
    public final String f;
    public final String g;

    public DiskStorageItem(Time time, int i2, String str, List list, String str2, String str3, String str4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? TimeKt.now() : time, i2, str, (i3 & 8) != 0 ? EmptyList.INSTANCE : list, (i3 & 16) != 0 ? null : str2, (i3 & 32) != 0 ? null : str3, (i3 & 64) != 0 ? null : str4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DiskStorageItem)) {
            return false;
        }
        DiskStorageItem diskStorageItem = (DiskStorageItem) obj;
        return Intrinsics.b(this.a, diskStorageItem.a) && this.b == diskStorageItem.b && Intrinsics.b(this.c, diskStorageItem.c) && Intrinsics.b(this.d, diskStorageItem.d) && Intrinsics.b(this.e, diskStorageItem.e) && Intrinsics.b(this.f, diskStorageItem.f) && Intrinsics.b(this.g, diskStorageItem.g);
    }

    public final int hashCode() {
        int iA = dv9.a(AbstractC3008a0.a(this.c, ij6.d(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d);
        String str = this.e;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiskStorageItem(timestamp=");
        sb.append(this.a);
        sb.append(", level=");
        sb.append(this.b);
        sb.append(", message=");
        sb.append(this.c);
        sb.append(", tags=");
        sb.append(this.d);
        sb.append(", data=");
        sb.append(this.e);
        sb.append(", errorMessage=");
        sb.append(this.f);
        sb.append(", errorStackTrace=");
        return ij6.i(')', this.g, sb);
    }

    public DiskStorageItem(Time time, int i2, String str, List list, String str2, String str3, String str4) {
        time.getClass();
        str.getClass();
        list.getClass();
        this.a = time;
        this.b = i2;
        this.c = str;
        this.d = list;
        this.e = str2;
        this.f = str3;
        this.g = str4;
    }
}
