package defpackage;

import androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.UninitializedMessageException;
import androidx.datastore.preferences.protobuf.n;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s64 implements Cloneable {
    public final n a;
    public n b;

    public s64(n nVar) {
        this.a = nVar;
        if (nVar.f()) {
            zg0.p("Default instance must be immutable.");
            throw null;
        }
        this.b = nVar.h();
    }

    public final n a() {
        n nVarB = b();
        nVarB.getClass();
        if (n.e(nVarB, true)) {
            return nVarB;
        }
        throw new UninitializedMessageException(nVarB);
    }

    public final n b() {
        boolean zF = this.b.f();
        n nVar = this.b;
        if (!zF) {
            return nVar;
        }
        nVar.getClass();
        ib8 ib8Var = ib8.c;
        ib8Var.getClass();
        ib8Var.a(nVar.getClass()).b(nVar);
        nVar.g();
        return this.b;
    }

    public final void c() {
        if (this.b.f()) {
            return;
        }
        n nVarH = this.a.h();
        n nVar = this.b;
        ib8 ib8Var = ib8.c;
        ib8Var.getClass();
        ib8Var.a(nVarH.getClass()).a(nVarH, nVar);
        this.b = nVarH;
    }

    public final Object clone() {
        n nVar = this.a;
        nVar.getClass();
        s64 s64Var = (s64) nVar.b(GeneratedMessageLite$MethodToInvoke.NEW_BUILDER);
        s64Var.b = b();
        return s64Var;
    }

    public final s64 d(byte[] bArr) throws InvalidProtocolBufferException {
        int length = bArr.length;
        lh3 lh3VarA = lh3.a();
        c();
        try {
            ib8 ib8Var = ib8.c;
            n nVar = this.b;
            ib8Var.getClass();
            ib8Var.a(nVar.getClass()).g(this.b, bArr, 0, length, new gy(lh3VarA));
            return this;
        } catch (InvalidProtocolBufferException e) {
            throw e;
        } catch (IOException e2) {
            x7c.o("Reading from byte array should not throw IOException.", e2);
            return null;
        } catch (IndexOutOfBoundsException unused) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }
}
