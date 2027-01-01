package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class jh implements b22 {
    public final b22 a;
    public final byte[] b;
    public final byte[] c;
    public CipherInputStream d;

    public jh(b22 b22Var, byte[] bArr, byte[] bArr2) {
        this.a = b22Var;
        this.b = bArr;
        this.c = bArr2;
    }

    @Override // defpackage.b22
    public final void close() {
        if (this.d != null) {
            this.d = null;
            this.a.close();
        }
    }

    @Override // defpackage.b22
    public final void d(m62 m62Var) {
        m62Var.getClass();
        this.a.d(m62Var);
    }

    @Override // defpackage.b22
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // defpackage.b22
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // defpackage.b22
    public final long j(e22 e22Var) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.b, "AES"), new IvParameterSpec(this.c));
                d22 d22Var = new d22(this.a, e22Var);
                this.d = new CipherInputStream(d22Var, cipher);
                if (d22Var.d) {
                    return -1L;
                }
                d22Var.a.j(d22Var.b);
                d22Var.d = true;
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                kd4.k(e);
                return 0L;
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            kd4.k(e2);
            return 0L;
        }
    }

    @Override // defpackage.q12
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        this.d.getClass();
        int i4 = this.d.read(bArr, i2, i3);
        if (i4 < 0) {
            return -1;
        }
        return i4;
    }
}
