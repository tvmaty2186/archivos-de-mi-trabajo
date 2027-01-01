package io.bidmachine.analytics.internal.p005d;

import defpackage.cd1;
import defpackage.gd1;
import io.bidmachine.analytics.internal.p006e.b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import javax.crypto.KeyAgreement;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a {
    private final byte[] a;
    private final String b;
    private final byte[] c;
    private final boolean d;
    private final byte[] e;
    private final Key f;
    private final b g;

    public a(byte[] bArr, String str, byte[] bArr2, boolean z) {
        this.a = bArr;
        this.b = str;
        this.c = bArr2;
        this.d = z;
        KeyPair keyPairA = new io.bidmachine.analytics.internal.p007f.a().a();
        this.e = keyPairA.getPublic().getEncoded();
        this.f = keyPairA.getPrivate();
        this.g = new io.bidmachine.analytics.internal.p006e.a();
    }

    private final byte[] a(byte[] bArr, byte[] bArr2) throws IOException {
        ArrayList arrayListK = cd1.k(ByteBuffer.wrap(bArr), ByteBuffer.wrap(bArr2));
        gd1.q(arrayListK);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(((ByteBuffer) arrayListK.get(0)).array());
        byteArrayOutputStream.write(((ByteBuffer) arrayListK.get(1)).array());
        return byteArrayOutputStream.toByteArray();
    }

    public final byte[] b() {
        return this.e;
    }

    public /* synthetic */ a(byte[] bArr, String str, byte[] bArr2, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, str, (i2 & 4) != 0 ? null : bArr2, (i2 & 8) != 0 ? false : z);
    }

    public final Key a(Key key, byte[] bArr, byte[] bArr2) {
        return new SecretKeySpec(this.g.a(a(key, bArr2), this.d ? a(bArr, bArr2) : null, this.c), this.b);
    }

    private final byte[] a(Key key, byte[] bArr) throws InvalidKeySpecException, NoSuchAlgorithmException, InvalidKeyException {
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(bArr));
        KeyAgreement keyAgreement = KeyAgreement.getInstance("ECDH");
        keyAgreement.init(key);
        keyAgreement.doPhase(publicKeyGeneratePublic, true);
        return keyAgreement.generateSecret();
    }

    public final Key a() {
        return a(this.f, this.e, this.a);
    }
}
