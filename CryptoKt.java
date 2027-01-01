package io.ktor.util;

import defpackage.at0;
import defpackage.ki1;
import defpackage.r34;
import defpackage.t41;
import io.ktor.utils.io.core.StringsKt;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"io/ktor/util/CryptoKt__CryptoJvmKt", "io/ktor/util/CryptoKt__CryptoKt"}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class CryptoKt {
    public static final byte[] a() {
        char[] cArr = CryptoKt__CryptoKt.a;
        at0 at0Var = new at0();
        while (((int) at0Var.c) < 16) {
            String str = (String) t41.a(NonceKt.b.l());
            if (str == null) {
                NonceKt.c.start();
                str = (String) ki1.K(EmptyCoroutineContext.INSTANCE, new CryptoKt__CryptoJvmKt$generateNonceBlocking$1(null));
            }
            StringsKt.c(at0Var, str);
        }
        return r34.B(at0Var, 16);
    }

    public static final String b(byte[] bArr) {
        char[] cArr = CryptoKt__CryptoKt.a;
        bArr.getClass();
        char[] cArr2 = new char[bArr.length * 2];
        char[] cArr3 = CryptoKt__CryptoKt.a;
        int i2 = 0;
        for (byte b : bArr) {
            int i3 = i2 + 1;
            cArr2[i2] = cArr3[(b & 255) >> 4];
            i2 += 2;
            cArr2[i3] = cArr3[b & 15];
        }
        return new String(cArr2);
    }
}
