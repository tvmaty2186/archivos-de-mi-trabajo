package io.ktor.util;

import defpackage.a67;
import defpackage.cd1;
import defpackage.fa4;
import defpackage.ki1;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.r32;
import defpackage.ss1;
import defpackage.u82;
import defpackage.yt9;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-utils"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class NonceKt {
    public static final List a = cd1.i("NativePRNGNonBlocking", "WINDOWS-PRNG", "DRBG");
    public static final kotlinx.coroutines.channels.a b = r32.a(1024, 6, null);
    public static final yt9 c;

    static {
        ss1 ss1Var = new ss1("nonce-generator");
        pa2 pa2Var = ow2.a;
        c = ki1.B(fa4.a, u82.b.plus(a67.a).plus(ss1Var), CoroutineStart.LAZY, new NonceKt$nonceGeneratorJob$1(null));
    }
}
