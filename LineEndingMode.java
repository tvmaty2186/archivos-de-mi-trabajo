package io.ktor.utils.io;

import defpackage.cd1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@InternalAPI
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0087@\u0018\u00002\u00020\u0001:\u0001\u0002\u0088\u0001\u0003\u0092\u0001\u00020\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/utils/io/LineEndingMode;", "", "Companion", "mode", "", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LineEndingMode {
    public static final Companion b = new Companion(0);
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 4;
    public static final int f = 7;
    public static final List g = cd1.i(new LineEndingMode(1), new LineEndingMode(2), new LineEndingMode(4));
    public final int a;

    public /* synthetic */ LineEndingMode(int i2) {
        this.a = i2;
    }

    public static String a(int i2) {
        if (i2 == c) {
            return "CR";
        }
        if (i2 == d) {
            return "LF";
        }
        if (i2 == e) {
            return "CRLF";
        }
        List list = g;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if ((((LineEndingMode) obj).a | i2) == i2) {
                arrayList.add(obj);
            }
        }
        return arrayList.toString();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof LineEndingMode) {
            return this.a == ((LineEndingMode) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return a(this.a);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lio/ktor/utils/io/LineEndingMode$Companion;", "", "<init>", "()V", "", "Lio/ktor/utils/io/LineEndingMode;", "values", "Ljava/util/List;", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        private Companion() {
        }
    }
}
