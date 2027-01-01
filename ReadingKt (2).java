package io.ktor.utils.io.jvm.javaio;

import defpackage.ow2;
import defpackage.pa2;
import defpackage.sy4;
import defpackage.u82;
import io.ktor.utils.io.pool.ByteArrayPoolKt;
import io.ktor.utils.io.pool.ByteArrayPoolKt$ByteArrayPool$1;
import java.io.InputStream;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ReadingKt {
    public static RawSourceChannel a(InputStream inputStream) {
        pa2 pa2Var = ow2.a;
        u82 u82Var = u82.b;
        ByteArrayPoolKt$ByteArrayPool$1 byteArrayPoolKt$ByteArrayPool$1 = ByteArrayPoolKt.a;
        inputStream.getClass();
        u82Var.getClass();
        byteArrayPoolKt$ByteArrayPool$1.getClass();
        return new RawSourceChannel(new sy4(inputStream), u82Var);
    }
}
