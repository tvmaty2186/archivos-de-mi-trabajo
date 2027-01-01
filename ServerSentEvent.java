package io.ktor.sse;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lio/ktor/sse/ServerSentEvent;", "Lio/ktor/sse/ServerSentEventMetadata;", "", "ktor-sse"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ServerSentEvent implements ServerSentEventMetadata<String> {
    public final String a;
    public final String b;
    public final String c;
    public final Long d;
    public final String e;

    public ServerSentEvent(String str, String str2, String str3, String str4, Long l) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = l;
        this.e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServerSentEvent)) {
            return false;
        }
        ServerSentEvent serverSentEvent = (ServerSentEvent) obj;
        return Intrinsics.b(this.a, serverSentEvent.a) && Intrinsics.b(this.b, serverSentEvent.b) && Intrinsics.b(this.c, serverSentEvent.c) && Intrinsics.b(this.d, serverSentEvent.d) && Intrinsics.b(this.e, serverSentEvent.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.d;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str4 = this.e;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        Regex regex = ServerSentEventKt.a;
        StringBuilder sb = new StringBuilder();
        ServerSentEventKt.a(this.b, NotificationCompat.CATEGORY_EVENT, sb);
        ServerSentEventKt.a(this.a, "data", sb);
        ServerSentEventKt.a(this.c, "id", sb);
        ServerSentEventKt.a(this.d, "retry", sb);
        ServerSentEventKt.a(this.e, "", sb);
        return sb.toString();
    }

    public ServerSentEvent() {
        this(null, null, null, null, null);
    }
}
