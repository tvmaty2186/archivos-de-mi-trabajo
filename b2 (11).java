package com.explorestack.protobuf;

import defpackage.j2b;
import defpackage.nh3;
import defpackage.zva;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class b2 extends nh3 {
    public static final /* synthetic */ int a = 0;

    static {
        try {
            zva.c.m(GeneratedMessageV3.ExtendableMessage.class.getDeclaredField("extensions"));
        } catch (Throwable unused) {
            j2b.h("Unable to lookup extension field offset");
        }
    }

    @Override // defpackage.nh3
    public final void a(a2 a2Var, MessageLite messageLite, int i2) {
        if (((z1) a2Var).f.get(new x1(((Message) messageLite).getDescriptorForType(), i2)) == null) {
            return;
        }
        j2b.c();
    }

    @Override // defpackage.nh3
    public final boolean b(MessageLite messageLite) {
        return messageLite instanceof GeneratedMessageV3.ExtendableMessage;
    }
}
