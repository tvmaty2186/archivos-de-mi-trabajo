package com.explorestack.protobuf;

import defpackage.j2b;
import defpackage.tp5;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class g3 {
    public final Iterator a;
    public Map.Entry b;
    public final boolean c;

    public g3(GeneratedMessageV3.ExtendableMessage extendableMessage, boolean z) {
        Iterator itU = extendableMessage.extensions.u();
        this.a = itU;
        if (itU.hasNext()) {
            this.b = (Map.Entry) itU.next();
        }
        this.c = z;
    }

    public final void a(n nVar) {
        while (true) {
            Map.Entry entry = this.b;
            if (entry == null || ((Descriptors.FieldDescriptor) entry.getKey()).getNumber() >= 536870912) {
                return;
            }
            Descriptors.FieldDescriptor fieldDescriptor = (Descriptors.FieldDescriptor) this.b.getKey();
            if (!this.c || fieldDescriptor.getLiteJavaType() != WireFormat$JavaType.MESSAGE || fieldDescriptor.isRepeated()) {
                l2.C(fieldDescriptor, this.b.getValue(), nVar);
            } else {
                if (this.b instanceof tp5) {
                    fieldDescriptor.getNumber();
                    ((tp5) this.b).a.getValue().getClass();
                    j2b.c();
                    return;
                }
                nVar.P(fieldDescriptor.getNumber(), (Message) this.b.getValue());
            }
            Iterator it = this.a;
            if (it.hasNext()) {
                this.b = (Map.Entry) it.next();
            } else {
                this.b = null;
            }
        }
    }
}
