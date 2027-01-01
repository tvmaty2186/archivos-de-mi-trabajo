package defpackage;

import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class tn3 {
    public final Signature a;
    public final Cipher b;
    public final Mac c;

    public tn3(Signature signature) {
        this.a = signature;
        this.b = null;
        this.c = null;
    }

    public tn3(Cipher cipher) {
        this.b = cipher;
        this.a = null;
        this.c = null;
    }

    public tn3(Mac mac) {
        this.c = mac;
        this.b = null;
        this.a = null;
    }
}
