package com.explorestack.protobuf;

import defpackage.du4;
import defpackage.x7c;
import defpackage.zg0;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class i5 implements MessageLite.Builder {
    public Map a;
    public int b;
    public du4 c;

    public final void a(int i2, j5 j5Var) {
        if (i2 == 0) {
            zg0.p("Zero is not a valid field number.");
            return;
        }
        if (this.c != null && this.b == i2) {
            this.c = null;
            this.b = 0;
        }
        if (this.a.isEmpty()) {
            this.a = new TreeMap();
        }
        this.a.put(Integer.valueOf(i2), j5Var);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final k5 build() {
        k5 k5Var;
        c(0);
        if (this.a.isEmpty()) {
            k5Var = k5.c;
        } else {
            k5Var = new k5(Collections.unmodifiableMap(this.a), Collections.unmodifiableMap(((TreeMap) this.a).descendingMap()));
        }
        this.a = null;
        return k5Var;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final MessageLite buildPartial() {
        return build();
    }

    public final du4 c(int i2) {
        du4 du4Var = this.c;
        if (du4Var != null) {
            int i3 = this.b;
            if (i2 == i3) {
                return du4Var;
            }
            a(i3, du4Var.o());
        }
        if (i2 == 0) {
            return null;
        }
        j5 j5Var = (j5) this.a.get(Integer.valueOf(i2));
        this.b = i2;
        du4 du4Var2 = new du4();
        du4Var2.a = new j5();
        this.c = du4Var2;
        if (j5Var != null) {
            du4Var2.r(j5Var);
        }
        return this.c;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final MessageLite.Builder clear() {
        this.a = Collections.EMPTY_MAP;
        this.b = 0;
        this.c = null;
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final MessageLite.Builder mo379clone() {
        c(0);
        Map mapUnmodifiableMap = Collections.unmodifiableMap(((TreeMap) this.a).descendingMap());
        i5 i5VarB = k5.b();
        i5VarB.i(new k5(this.a, mapUnmodifiableMap));
        return i5VarB;
    }

    public final void d(int i2, j5 j5Var) {
        if (i2 == 0) {
            zg0.p("Zero is not a valid field number.");
            return;
        }
        if (i2 == 0) {
            zg0.p("Zero is not a valid field number.");
        } else if (i2 == this.b || this.a.containsKey(Integer.valueOf(i2))) {
            c(i2).r(j5Var);
        } else {
            a(i2, j5Var);
        }
    }

    public final boolean e(int i2, j jVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            du4 du4VarC = c(i3);
            long jU = jVar.u();
            j5 j5Var = (j5) du4VarC.a;
            if (j5Var.a == null) {
                j5Var.a = new ArrayList();
            }
            ((j5) du4VarC.a).a.add(Long.valueOf(jU));
            return true;
        }
        if (i4 == 1) {
            du4 du4VarC2 = c(i3);
            long jQ = jVar.q();
            j5 j5Var2 = (j5) du4VarC2.a;
            if (j5Var2.c == null) {
                j5Var2.c = new ArrayList();
            }
            ((j5) du4VarC2.a).c.add(Long.valueOf(jQ));
            return true;
        }
        if (i4 == 2) {
            du4 du4VarC3 = c(i3);
            ByteString byteStringM = jVar.m();
            j5 j5Var3 = (j5) du4VarC3.a;
            if (j5Var3.d == null) {
                j5Var3.d = new ArrayList();
            }
            ((j5) du4VarC3.a).d.add(byteStringM);
            return true;
        }
        if (i4 == 3) {
            i5 i5VarB = k5.b();
            jVar.s(i3, i5VarB, z1.f884h);
            du4 du4VarC4 = c(i3);
            k5 k5VarBuild = i5VarB.build();
            j5 j5Var4 = (j5) du4VarC4.a;
            if (j5Var4.e == null) {
                j5Var4.e = new ArrayList();
            }
            ((j5) du4VarC4.a).e.add(k5VarBuild);
            return true;
        }
        if (i4 == 4) {
            return false;
        }
        if (i4 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        du4 du4VarC5 = c(i3);
        int iP = jVar.p();
        j5 j5Var5 = (j5) du4VarC5.a;
        if (j5Var5.b == null) {
            j5Var5.b = new ArrayList();
        }
        ((j5) du4VarC5.a).b.add(Integer.valueOf(iP));
        return true;
    }

    public final void f(int i2, int i3, byte[] bArr) throws InvalidProtocolBufferException {
        try {
            f fVarG = j.g(bArr, i2, i3, false);
            h(fVarG);
            fVarG.a(0);
        } catch (InvalidProtocolBufferException e) {
            throw e;
        } catch (IOException e2) {
            x7c.o("Reading from a byte array threw an IOException (should never happen).", e2);
        }
    }

    public final void g(ByteString byteString) throws InvalidProtocolBufferException {
        try {
            j jVarNewCodedInput = byteString.newCodedInput();
            h(jVarNewCodedInput);
            jVarNewCodedInput.a(0);
        } catch (InvalidProtocolBufferException e) {
            throw e;
        } catch (IOException e2) {
            x7c.o("Reading from a ByteString threw an IOException (should never happen).", e2);
        }
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final MessageLite mo387getDefaultInstanceForType() {
        return k5.c;
    }

    public final void h(j jVar) {
        int iF;
        do {
            iF = jVar.F();
            if (iF == 0) {
                return;
            }
        } while (e(iF, jVar));
    }

    public final void i(k5 k5Var) {
        if (k5Var != k5.c) {
            for (Map.Entry entry : k5Var.a.entrySet()) {
                d(((Integer) entry.getKey()).intValue(), (j5) entry.getValue());
            }
        }
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    public final void j(byte[] bArr) throws InvalidProtocolBufferException {
        try {
            f fVarG = j.g(bArr, 0, bArr.length, false);
            h(fVarG);
            fVarG.a(0);
        } catch (InvalidProtocolBufferException e) {
            throw e;
        } catch (IOException e2) {
            x7c.o("Reading from a byte array threw an IOException (should never happen).", e2);
        }
    }

    public final void k(int i2, int i3) {
        if (i2 == 0) {
            zg0.p("Zero is not a valid field number.");
            return;
        }
        du4 du4VarC = c(i2);
        long j = i3;
        j5 j5Var = (j5) du4VarC.a;
        if (j5Var.a == null) {
            j5Var.a = new ArrayList();
        }
        ((j5) du4VarC.a).a.add(Long.valueOf(j));
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final boolean mergeDelimitedFrom(InputStream inputStream) throws IOException {
        int i2 = inputStream.read();
        if (i2 == -1) {
            return false;
        }
        j jVarH = j.h(new defpackage.t1(inputStream, j.y(i2, inputStream)));
        h(jVarH);
        jVarH.a(0);
        return true;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder
    public final MessageLite.Builder mergeFrom(MessageLite messageLite) {
        if (messageLite instanceof k5) {
            i((k5) messageLite);
            return this;
        }
        zg0.p("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(j jVar) {
        h(jVar);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(byte[] bArr) throws InvalidProtocolBufferException {
        j(bArr);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(byte[] bArr, int i2, int i3) throws InvalidProtocolBufferException {
        f(i2, i3, bArr);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final MessageLite.Builder mergeFrom(InputStream inputStream) {
        j jVarH = j.h(inputStream);
        h(jVarH);
        jVarH.a(0);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final MessageLite.Builder mergeFrom(InputStream inputStream, a2 a2Var) {
        j jVarH = j.h(inputStream);
        h(jVarH);
        jVarH.a(0);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final MessageLite.Builder mergeFrom(j jVar, a2 a2Var) {
        h(jVar);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final MessageLite.Builder mergeFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        g(byteString);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final MessageLite.Builder mergeFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        j(bArr);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final MessageLite.Builder mergeFrom(byte[] bArr, int i2, int i3, a2 a2Var) throws InvalidProtocolBufferException {
        f(i2, i3, bArr);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final boolean mergeDelimitedFrom(InputStream inputStream, a2 a2Var) {
        return mergeDelimitedFrom(inputStream);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(ByteString byteString) throws InvalidProtocolBufferException {
        g(byteString);
        return this;
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public final Object m419clone() {
        c(0);
        Map mapUnmodifiableMap = Collections.unmodifiableMap(((TreeMap) this.a).descendingMap());
        i5 i5VarB = k5.b();
        i5VarB.i(new k5(this.a, mapUnmodifiableMap));
        return i5VarB;
    }
}
