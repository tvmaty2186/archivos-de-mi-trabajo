package com.google.protobuf;

import defpackage.j2b;
import defpackage.nz9;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class StructuralMessageInfo$Builder {
    private int[] checkInitialized;
    private Object defaultInstance;
    private final List<n0> fields;
    private boolean messageSetWireFormat;
    private ProtoSyntax syntax;
    private boolean wasBuilt;

    public StructuralMessageInfo$Builder() {
        this.checkInitialized = null;
        this.fields = new ArrayList();
    }

    public nz9 build() {
        if (this.wasBuilt) {
            j2b.h("Builder can only build once");
            return null;
        }
        if (this.syntax == null) {
            j2b.h("Must specify a proto syntax");
            return null;
        }
        this.wasBuilt = true;
        Collections.sort(this.fields);
        return new nz9(this.syntax, this.messageSetWireFormat, this.checkInitialized, (n0[]) this.fields.toArray(new n0[0]), this.defaultInstance);
    }

    public void withCheckInitialized(int[] iArr) {
        this.checkInitialized = iArr;
    }

    public void withDefaultInstance(Object obj) {
        this.defaultInstance = obj;
    }

    public void withField(n0 n0Var) {
        if (this.wasBuilt) {
            j2b.h("Builder can only build once");
        } else {
            this.fields.add(n0Var);
        }
    }

    public void withMessageSetWireFormat(boolean z) {
        this.messageSetWireFormat = z;
    }

    public void withSyntax(ProtoSyntax protoSyntax) {
        this.syntax = (ProtoSyntax) Internal.checkNotNull(protoSyntax, "syntax");
    }

    public StructuralMessageInfo$Builder(int i2) {
        this.checkInitialized = null;
        this.fields = new ArrayList(i2);
    }
}
