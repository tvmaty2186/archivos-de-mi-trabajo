package io.ktor.http.cio.internals;

import defpackage.v10;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/cio/internals/MutableRange;", "", "ktor-http-cio"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MutableRange {
    public int a = 0;
    public int b = 0;

    public final String toString() {
        StringBuilder sb = new StringBuilder("MutableRange(start=");
        sb.append(this.a);
        sb.append(", end=");
        return v10.g(sb, this.b, ')');
    }
}
