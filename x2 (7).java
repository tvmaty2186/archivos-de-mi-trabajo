package com.explorestack.protobuf;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class x2 {
    public final Iterator a;

    public x2(GeneratedMessage.ExtendableMessage extendableMessage) {
        Iterator itU = extendableMessage.extensions.u();
        this.a = itU;
        if (itU.hasNext()) {
        }
    }
}
