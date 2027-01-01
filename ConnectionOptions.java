package io.ktor.http.cio;

import defpackage.cd1;
import defpackage.qub;
import defpackage.xo;
import defpackage.yo0;
import io.ktor.http.cio.internals.AsciiCharTree;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/http/cio/ConnectionOptions;", "", "Companion", "ktor-http-cio"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConnectionOptions {
    public static final /* synthetic */ int e = 0;
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final List d;

    static {
        new Companion(0);
        ConnectionOptions connectionOptions = new ConnectionOptions(14);
        ConnectionOptions connectionOptions2 = new ConnectionOptions(13);
        ConnectionOptions connectionOptions3 = new ConnectionOptions(11);
        AsciiCharTree.Companion companion = AsciiCharTree.b;
        List listI = cd1.i(new Pair("close", connectionOptions), new Pair("keep-alive", connectionOptions2), new Pair("upgrade", connectionOptions3));
        yo0 yo0Var = new yo0(23);
        xo xoVar = new xo(14);
        companion.getClass();
        AsciiCharTree.Companion.a(listI, yo0Var, xoVar);
    }

    public ConnectionOptions(int i2) {
        boolean z = (i2 & 1) == 0;
        boolean z2 = (i2 & 2) == 0;
        boolean z3 = (i2 & 4) == 0;
        EmptyList emptyList = EmptyList.INSTANCE;
        emptyList.getClass();
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = emptyList;
    }

    public final String a() {
        StringBuilder sb = new StringBuilder();
        List list = this.d;
        ArrayList arrayList = new ArrayList(list.size() + 3);
        if (this.a) {
            arrayList.add("close");
        }
        if (this.b) {
            arrayList.add("keep-alive");
        }
        if (this.c) {
            arrayList.add("Upgrade");
        }
        List list2 = list;
        if (!list2.isEmpty()) {
            arrayList.addAll(list2);
        }
        CollectionsKt.T(arrayList, sb, null, null, 126);
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ConnectionOptions.class != obj.getClass()) {
            return false;
        }
        ConnectionOptions connectionOptions = (ConnectionOptions) obj;
        return this.a == connectionOptions.a && this.b == connectionOptions.b && this.c == connectionOptions.c && Intrinsics.b(this.d, connectionOptions.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + qub.a(qub.a(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        if (!this.d.isEmpty()) {
            return a();
        }
        boolean z = this.c;
        boolean z2 = this.b;
        boolean z3 = this.a;
        if (z3 && !z2 && !z) {
            return "close";
        }
        if (z3 || !z2 || z) {
            return (!z3 && z2 && z) ? "keep-alive, Upgrade" : a();
        }
        return "keep-alive";
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lio/ktor/http/cio/ConnectionOptions$Companion;", "", "<init>", "()V", "Lio/ktor/http/cio/internals/AsciiCharTree;", "Lkotlin/Pair;", "", "Lio/ktor/http/cio/ConnectionOptions;", "knownTypes", "Lio/ktor/http/cio/internals/AsciiCharTree;", "ktor-http-cio"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        private Companion() {
        }
    }

    public ConnectionOptions() {
        this(15);
    }
}
