package com.explorestack.protobuf;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class x1 {
    public final Descriptors.Descriptor a;
    public final int b;

    public x1(Descriptors.Descriptor descriptor, int i2) {
        this.a = descriptor;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x1)) {
            return false;
        }
        x1 x1Var = (x1) obj;
        return this.a == x1Var.a && this.b == x1Var.b;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 65535) + this.b;
    }
}
