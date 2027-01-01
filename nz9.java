package defpackage;

import com.google.protobuf.Internal;
import com.google.protobuf.MessageLite;
import com.google.protobuf.ProtoSyntax;
import com.google.protobuf.n0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class nz9 implements cj6 {
    public final ProtoSyntax a;
    public final boolean b;
    public final int[] c;
    public final n0[] d;
    public final MessageLite e;

    public nz9(ProtoSyntax protoSyntax, boolean z, int[] iArr, n0[] n0VarArr, Object obj) {
        this.a = protoSyntax;
        this.b = z;
        this.c = iArr;
        this.d = n0VarArr;
        this.e = (MessageLite) Internal.checkNotNull(obj, "defaultInstance");
    }

    @Override // defpackage.cj6
    public final boolean a() {
        return this.b;
    }

    @Override // defpackage.cj6
    public final MessageLite b() {
        return this.e;
    }

    public final int[] c() {
        return this.c;
    }

    public final n0[] d() {
        return this.d;
    }

    @Override // defpackage.cj6
    public final ProtoSyntax getSyntax() {
        return this.a;
    }
}
