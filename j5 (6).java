package com.explorestack.protobuf;

import defpackage.du4;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class j5 {
    public List a;
    public List b;
    public List c;
    public List d;
    public List e;

    static {
        du4 du4Var = new du4();
        du4Var.a = new j5();
        du4Var.o();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j5)) {
            return false;
        }
        j5 j5Var = (j5) obj;
        return Arrays.equals(new Object[]{this.a, this.b, this.c, this.d, this.e}, new Object[]{j5Var.a, j5Var.b, j5Var.c, j5Var.d, j5Var.e});
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
