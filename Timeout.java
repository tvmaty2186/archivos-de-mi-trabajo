package io.ktor.network.util;

import defpackage.ki1;
import defpackage.ss1;
import defpackage.ws1;
import defpackage.yt9;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/network/util/Timeout;", "", "ktor-network"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Timeout {
    public final Function0 a;
    public final ws1 b;
    public final Function1 c;
    public final yt9 d;

    @NotNull
    volatile /* synthetic */ int isStarted;

    @NotNull
    volatile /* synthetic */ long lastActivityTime;

    public Timeout(String str, Function0 function0, ws1 ws1Var, Function1 function1) {
        ws1Var.getClass();
        this.a = function0;
        this.b = ws1Var;
        this.c = function1;
        this.lastActivityTime = 0L;
        this.isStarted = 0;
        this.d = ki1.C(ws1Var, ws1Var.getC().plus(new ss1("Timeout ".concat(str))), null, new Timeout$initTimeoutJob$1(this, null), 2);
    }

    public final void a() {
        this.lastActivityTime = ((Number) this.a.invoke()).longValue();
        this.isStarted = 1;
    }

    public final void b() {
        this.isStarted = 0;
    }
}
