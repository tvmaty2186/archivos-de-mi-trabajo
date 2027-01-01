package defpackage;

import com.google.common.hash.Funnel;
import com.google.common.hash.a;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class v0 implements gh4 {
    public a hashBytes(ByteBuffer byteBuffer) {
        ar6 ar6Var = (ar6) newHasher(byteBuffer.remaining());
        ar6Var.getClass();
        ByteOrder byteOrderOrder = byteBuffer.order();
        try {
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            ar6Var.e(byteBuffer);
            return ar6Var.a();
        } finally {
            byteBuffer.order(byteOrderOrder);
        }
    }

    public a hashInt(int i2) {
        ar6 ar6Var = (ar6) newHasher(4);
        ar6Var.a.putInt(i2);
        ar6Var.c();
        return ar6Var.a();
    }

    public a hashLong(long j) {
        ar6 ar6Var = (ar6) newHasher(8);
        ar6Var.a.putLong(j);
        ar6Var.c();
        return ar6Var.a();
    }

    @Override // defpackage.gh4
    public <T> a hashObject(T t, Funnel<? super T> funnel) {
        ar6 ar6Var = (ar6) newHasher();
        ar6Var.getClass();
        funnel.funnel(t, ar6Var);
        return ar6Var.a();
    }

    public a hashString(CharSequence charSequence, Charset charset) {
        ar6 ar6Var = (ar6) newHasher();
        ar6Var.getClass();
        byte[] bytes = charSequence.toString().getBytes(charset);
        ar6Var.e(ByteBuffer.wrap(bytes, 0, bytes.length).order(ByteOrder.LITTLE_ENDIAN));
        return ar6Var.a();
    }

    public a hashUnencodedChars(CharSequence charSequence) {
        ar6 ar6Var = (ar6) newHasher(charSequence.length() * 2);
        ar6Var.getClass();
        int length = charSequence.length();
        for (int i2 = 0; i2 < length; i2++) {
            ar6Var.a.putChar(charSequence.charAt(i2));
            ar6Var.c();
        }
        return ar6Var.a();
    }

    public jh4 newHasher(int i2) {
        xz8.g(i2, "expectedInputSize must be >= 0 but was %s", i2 >= 0);
        return newHasher();
    }

    public a hashBytes(byte[] bArr, int i2, int i3) {
        xz8.q(i2, i2 + i3, bArr.length);
        ar6 ar6Var = (ar6) newHasher(i3);
        ar6Var.getClass();
        ar6Var.e(ByteBuffer.wrap(bArr, i2, i3).order(ByteOrder.LITTLE_ENDIAN));
        return ar6Var.a();
    }

    public a hashBytes(byte[] bArr) {
        return hashBytes(bArr, 0, bArr.length);
    }
}
