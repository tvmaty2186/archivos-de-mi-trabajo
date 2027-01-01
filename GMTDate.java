package io.ktor.util.date;

import defpackage.d94;
import defpackage.gc9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.qy3;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@gc9
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/util/date/GMTDate;", "", "Companion", "$serializer", "ktor-utils"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GMTDate implements Comparable<GMTDate> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);
    public static final Lazy[] j;
    public final int a;
    public final int b;
    public final int c;
    public final WeekDay d;
    public final int e;
    public final int f;
    public final Month g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3306h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f3307i;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        j = new Lazy[]{null, null, null, a.a(lazyThreadSafetyMode, new qy3(3)), null, null, a.a(lazyThreadSafetyMode, new qy3(4)), null, null};
        DateJvmKt.b(0L);
    }

    public /* synthetic */ GMTDate(int i2, int i3, int i4, int i5, WeekDay weekDay, int i6, int i7, Month month, int i8, long j2) {
        if (511 != (i2 & EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE)) {
            d94.R(i2, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, GMTDate$$serializer.a.getDescriptor());
            throw null;
        }
        this.a = i3;
        this.b = i4;
        this.c = i5;
        this.d = weekDay;
        this.e = i6;
        this.f = i7;
        this.g = month;
        this.f3306h = i8;
        this.f3307i = j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(GMTDate gMTDate) {
        GMTDate gMTDate2 = gMTDate;
        gMTDate2.getClass();
        return Intrinsics.d(this.f3307i, gMTDate2.f3307i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GMTDate)) {
            return false;
        }
        GMTDate gMTDate = (GMTDate) obj;
        return this.a == gMTDate.a && this.b == gMTDate.b && this.c == gMTDate.c && this.d == gMTDate.d && this.e == gMTDate.e && this.f == gMTDate.f && this.g == gMTDate.g && this.f3306h == gMTDate.f3306h && this.f3307i == gMTDate.f3307i;
    }

    public final int hashCode() {
        return Long.hashCode(this.f3307i) + ij6.d(this.f3306h, (this.g.hashCode() + ij6.d(this.f, ij6.d(this.e, (this.d.hashCode() + ij6.d(this.c, ij6.d(this.b, Integer.hashCode(this.a) * 31, 31), 31)) * 31, 31), 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GMTDate(seconds=");
        sb.append(this.a);
        sb.append(", minutes=");
        sb.append(this.b);
        sb.append(", hours=");
        sb.append(this.c);
        sb.append(", dayOfWeek=");
        sb.append(this.d);
        sb.append(", dayOfMonth=");
        sb.append(this.e);
        sb.append(", dayOfYear=");
        sb.append(this.f);
        sb.append(", month=");
        sb.append(this.g);
        sb.append(", year=");
        sb.append(this.f3306h);
        sb.append(", timestamp=");
        return js1.j(sb, this.f3307i, ')');
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lio/ktor/util/date/GMTDate$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lio/ktor/util/date/GMTDate;", "serializer", "()Lkotlinx/serialization/KSerializer;", "ktor-utils"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return GMTDate$$serializer.a;
        }

        private Companion() {
        }
    }

    public GMTDate(int i2, int i3, int i4, WeekDay weekDay, int i5, int i6, Month month, int i7, long j2) {
        weekDay.getClass();
        month.getClass();
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = weekDay;
        this.e = i5;
        this.f = i6;
        this.g = month;
        this.f3306h = i7;
        this.f3307i = j2;
    }
}
