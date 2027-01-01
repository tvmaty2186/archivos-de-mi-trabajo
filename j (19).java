package io.bidmachine.internal;

import android.util.Base64;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class j {
    public final Lazy a;

    public j(final String str) {
        this.a = kotlin.a.b(new Function0() { // from class: io.bidmachine.internal.v$a
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final byte[] invoke() {
                byte[] bytes = str.getBytes(Charsets.UTF_8);
                bytes.getClass();
                return bytes;
            }
        });
    }

    public final String a(byte[] bArr) {
        String strEncodeToString;
        bArr.getClass();
        Lazy lazy = this.a;
        if (((byte[]) lazy.getValue()).length == 0 || bArr.length == 0) {
            return "";
        }
        byte[] bArr2 = new byte[bArr.length];
        int length = bArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            bArr2[i2] = (byte) (bArr[i2] ^ ((byte[]) lazy.getValue())[i2 % ((byte[]) lazy.getValue()).length]);
        }
        try {
            strEncodeToString = Base64.encodeToString(bArr2, 2);
        } catch (Throwable unused) {
            strEncodeToString = null;
        }
        return strEncodeToString == null ? "" : strEncodeToString;
    }
}
