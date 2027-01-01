package com.explorestack.protobuf;

import defpackage.x7c;
import defpackage.yz0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class r2 extends v2 {
    public final /* synthetic */ Class b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public r2(String str, String str2, Class cls) {
        this.b = cls;
        this.c = str;
        this.d = str2;
    }

    @Override // com.explorestack.protobuf.v2
    public final Descriptors.FieldDescriptor a() {
        String str = this.c;
        try {
            return ((Descriptors.FileDescriptor) this.b.getClassLoader().loadClass(str).getField("descriptor").get(null)).findExtensionByName(this.d);
        } catch (Exception e) {
            x7c.o(yz0.h("Cannot load descriptors: ", str, " is not a valid descriptor class name"), e);
            return null;
        }
    }
}
