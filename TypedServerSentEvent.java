package io.ktor.sse;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ij6;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/sse/TypedServerSentEvent;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lio/ktor/sse/ServerSentEventMetadata;", "ktor-sse"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TypedServerSentEvent<T> implements ServerSentEventMetadata<T> {
    public final Object a = null;
    public final String b = null;
    public final String c = null;
    public final Long d = null;
    public final String e = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TypedServerSentEvent)) {
            return false;
        }
        TypedServerSentEvent typedServerSentEvent = (TypedServerSentEvent) obj;
        return Intrinsics.b(this.a, typedServerSentEvent.a) && Intrinsics.b(this.b, typedServerSentEvent.b) && Intrinsics.b(this.c, typedServerSentEvent.c) && Intrinsics.b(this.d, typedServerSentEvent.d) && Intrinsics.b(this.e, typedServerSentEvent.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.d;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.e;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TypedServerSentEvent(data=");
        sb.append(this.a);
        sb.append(", event=");
        sb.append(this.b);
        sb.append(", id=");
        sb.append(this.c);
        sb.append(", retry=");
        sb.append(this.d);
        sb.append(", comments=");
        return ij6.i(')', this.e, sb);
    }
}
