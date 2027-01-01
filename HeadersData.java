package io.ktor.http.cio;

import defpackage.nz;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/http/cio/HeadersData;", "", "<init>", "()V", "ktor-http-cio"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class HeadersData {
    public final ArrayList a = new ArrayList();

    public final int a(int i2) {
        return ((int[]) this.a.get(i2 / 768))[i2 % 768];
    }

    public final nz b() {
        return new nz(new HeadersData$headersStarts$1(this, null), 2);
    }

    public final void c(int i2, int i3) {
        ((int[]) this.a.get(i2 / 768))[i2 % 768] = i3;
    }
}
