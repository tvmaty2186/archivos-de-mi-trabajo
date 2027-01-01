package io.ktor.network.util;

import defpackage.tka;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-network"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UtilsKt {
    public static Timeout a(ws1 ws1Var, String str, Function1 function1) {
        tka tkaVar = new tka(7);
        ws1Var.getClass();
        return new Timeout(str, tkaVar, ws1Var, function1);
    }
}
