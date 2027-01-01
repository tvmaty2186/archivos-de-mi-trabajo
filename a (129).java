package io.bidmachine.iab.mraid;

import defpackage.abc;
import defpackage.c91;
import defpackage.ns1;
import defpackage.rv;
import defpackage.uq1;
import defpackage.yt9;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a {
    public final Function0 a;
    public final Function0 b;
    public final b c;
    public final ns1 d;
    public final ns1 e;
    public final uq1 f;
    public final c91 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicReference f3163h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public yt9 f3164i;

    public a(Function0 function0, Function0 function1, b bVar) {
        io.bidmachine.util.b bVar2 = io.bidmachine.util.b.g;
        ns1 ns1VarB = bVar2.b();
        ns1 ns1VarA = bVar2.a();
        ns1VarB.getClass();
        ns1VarA.getClass();
        this.a = function0;
        this.b = function1;
        this.c = bVar;
        this.d = ns1VarB;
        this.e = ns1VarA;
        this.f = abc.b(kotlin.coroutines.f.plus(rv.b(), ns1VarB));
        this.g = new c91();
        this.f3163h = new AtomicReference(MraidAdRedirectHandler$Companion$a.a);
    }
}
