package io.bidmachine.analytics.internal.p007f;

import java.security.KeyPair;
import java.security.KeyPairGenerator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public interface b {
    default KeyPair a() {
        return b().generateKeyPair();
    }

    KeyPairGenerator b();
}
