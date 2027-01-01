package io.ktor.sse;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-sse"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ServerSentEventKt {
    public static final Regex a = new Regex("\r\n|\r|\n");

    public static final void a(Object obj, String str, StringBuilder sb) {
        if (obj != null) {
            Iterator<T> it = a.split(obj.toString(), 0).iterator();
            while (it.hasNext()) {
                sb.append(str + ": " + ((String) it.next()) + "\r\n");
            }
        }
    }
}
