package com.google.protobuf;

import defpackage.iwb;
import defpackage.o69;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class z implements iwb {
    public final CodedOutputStream a;

    public z(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) Internal.checkNotNull(codedOutputStream, "output");
        this.a = codedOutputStream2;
        codedOutputStream2.wrapper = this;
    }

    public final void a(int i2, ByteString byteString) {
        this.a.writeBytes(i2, byteString);
    }

    public final void b(int i2, int i3) throws IOException {
        this.a.writeFixed32(i2, i3);
    }

    public final void c(int i2, long j) throws IOException {
        this.a.writeFixed64(i2, j);
    }

    public final void d(int i2, Object obj, o69 o69Var) throws IOException {
        this.a.writeGroup(i2, (MessageLite) obj, o69Var);
    }

    public final void e(int i2, int i3) throws IOException {
        this.a.writeInt32(i2, i3);
    }

    public final void f(int i2, long j) throws IOException {
        this.a.writeInt64(i2, j);
    }

    public final void g(int i2, Object obj, o69 o69Var) throws IOException {
        this.a.writeMessage(i2, (MessageLite) obj, o69Var);
    }

    public final void h(int i2, Object obj) throws IOException {
        boolean z = obj instanceof ByteString;
        CodedOutputStream codedOutputStream = this.a;
        if (z) {
            codedOutputStream.writeRawMessageSetExtension(i2, (ByteString) obj);
        } else {
            codedOutputStream.writeMessageSetExtension(i2, (MessageLite) obj);
        }
    }
}
