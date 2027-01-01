package com.google.protobuf;

import defpackage.bn8;
import defpackage.hb8;
import defpackage.o69;
import defpackage.zg0;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class s implements bn8 {
    public final CodedInputStream a;
    public int b;
    public int c;
    public int d = 0;

    public s(CodedInputStream codedInputStream) {
        CodedInputStream codedInputStream2 = (CodedInputStream) Internal.checkNotNull(codedInputStream, "input");
        this.a = codedInputStream2;
        codedInputStream2.wrapper = this;
    }

    public static void Y(int i2) throws InvalidProtocolBufferException {
        if ((i2 & 3) != 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    public static void Z(int i2) throws InvalidProtocolBufferException {
        if ((i2 & 7) != 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    public static s a(CodedInputStream codedInputStream) {
        s sVar = codedInputStream.wrapper;
        return sVar != null ? sVar : new s(codedInputStream);
    }

    public final void A(List list) throws IOException {
        int tag;
        int tag2;
        boolean z = list instanceof h1;
        int i2 = this.b;
        CodedInputStream codedInputStream = this.a;
        if (!z) {
            int tagWireType = WireFormat.getTagWireType(i2);
            if (tagWireType == 0) {
                do {
                    list.add(Long.valueOf(codedInputStream.readInt64()));
                    if (codedInputStream.isAtEnd()) {
                        return;
                    } else {
                        tag = codedInputStream.readTag();
                    }
                } while (tag == this.b);
                this.d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = codedInputStream.getTotalBytesRead() + codedInputStream.readUInt32();
            do {
                list.add(Long.valueOf(codedInputStream.readInt64()));
            } while (codedInputStream.getTotalBytesRead() < totalBytesRead);
            V(totalBytesRead);
            return;
        }
        h1 h1Var = (h1) list;
        int tagWireType2 = WireFormat.getTagWireType(i2);
        if (tagWireType2 == 0) {
            do {
                h1Var.addLong(codedInputStream.readInt64());
                if (codedInputStream.isAtEnd()) {
                    return;
                } else {
                    tag2 = codedInputStream.readTag();
                }
            } while (tag2 == this.b);
            this.d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = codedInputStream.getTotalBytesRead() + codedInputStream.readUInt32();
        do {
            h1Var.addLong(codedInputStream.readInt64());
        } while (codedInputStream.getTotalBytesRead() < totalBytesRead2);
        V(totalBytesRead2);
    }

    public final void B(MapFieldLite mapFieldLite, j1 j1Var, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        W(2);
        CodedInputStream codedInputStream = this.a;
        int iPushLimit = codedInputStream.pushLimit(codedInputStream.readUInt32());
        Object objP = j1Var.b;
        Object obj = j1Var.d;
        Object objP2 = obj;
        while (true) {
            try {
                int iB = b();
                if (iB == Integer.MAX_VALUE || codedInputStream.isAtEnd()) {
                    break;
                }
                if (iB == 1) {
                    objP = p(j1Var.a, null, null);
                } else if (iB != 2) {
                    try {
                        if (!X()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                        if (!X()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    }
                } else {
                    objP2 = p(j1Var.c, obj.getClass(), extensionRegistryLite);
                }
            } catch (Throwable th) {
                codedInputStream.popLimit(iPushLimit);
                throw th;
            }
        }
        mapFieldLite.put(objP, objP2);
        codedInputStream.popLimit(iPushLimit);
    }

    public final Object C(Class cls, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        W(2);
        o69 o69VarA = hb8.c.a(cls);
        Object objC = o69VarA.c();
        g(objC, o69VarA, extensionRegistryLite);
        o69VarA.b(objC);
        return objC;
    }

    public final void D(List list, o69 o69Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        int tag;
        if (WireFormat.getTagWireType(this.b) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int i2 = this.b;
        do {
            Object objC = o69Var.c();
            g(objC, o69Var, extensionRegistryLite);
            o69Var.b(objC);
            list.add(objC);
            CodedInputStream codedInputStream = this.a;
            if (codedInputStream.isAtEnd() || this.d != 0) {
                return;
            } else {
                tag = codedInputStream.readTag();
            }
        } while (tag == i2);
        this.d = tag;
    }

    public final int E() throws InvalidProtocolBufferException.InvalidWireTypeException {
        W(5);
        return this.a.readSFixed32();
    }

    public final void F(List list) throws IOException {
        int tag;
        int tag2;
        boolean z = list instanceof y0;
        int i2 = this.b;
        CodedInputStream codedInputStream = this.a;
        if (!z) {
            int tagWireType = WireFormat.getTagWireType(i2);
            if (tagWireType == 2) {
                int uInt32 = codedInputStream.readUInt32();
                Y(uInt32);
                int totalBytesRead = codedInputStream.getTotalBytesRead() + uInt32;
                do {
                    list.add(Integer.valueOf(codedInputStream.readSFixed32()));
                } while (codedInputStream.getTotalBytesRead() < totalBytesRead);
                return;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Integer.valueOf(codedInputStream.readSFixed32()));
                if (codedInputStream.isAtEnd()) {
                    return;
                } else {
                    tag = codedInputStream.readTag();
                }
            } while (tag == this.b);
            this.d = tag;
            return;
        }
        y0 y0Var = (y0) list;
        int tagWireType2 = WireFormat.getTagWireType(i2);
        if (tagWireType2 == 2) {
            int uInt33 = codedInputStream.readUInt32();
            Y(uInt33);
            int totalBytesRead2 = codedInputStream.getTotalBytesRead() + uInt33;
            do {
                y0Var.addInt(codedInputStream.readSFixed32());
            } while (codedInputStream.getTotalBytesRead() < totalBytesRead2);
            return;
        }
        if (tagWireType2 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            y0Var.addInt(codedInputStream.readSFixed32());
            if (codedInputStream.isAtEnd()) {
                return;
            } else {
                tag2 = codedInputStream.readTag();
            }
        } while (tag2 == this.b);
        this.d = tag2;
    }

    public final long G() throws InvalidProtocolBufferException.InvalidWireTypeException {
        W(1);
        return this.a.readSFixed64();
    }

    public final void H(List list) throws IOException {
        int tag;
        int tag2;
        boolean z = list instanceof h1;
        int i2 = this.b;
        CodedInputStream codedInputStream = this.a;
        if (!z) {
            int tagWireType = WireFormat.getTagWireType(i2);
            if (tagWireType == 1) {
                do {
                    list.add(Long.valueOf(codedInputStream.readSFixed64()));
                    if (codedInputStream.isAtEnd()) {
                        return;
                    } else {
                        tag = codedInputStream.readTag();
                    }
                } while (tag == this.b);
                this.d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int uInt32 = codedInputStream.readUInt32();
            Z(uInt32);
            int totalBytesRead = codedInputStream.getTotalBytesRead() + uInt32;
            do {
                list.add(Long.valueOf(codedInputStream.readSFixed64()));
            } while (codedInputStream.getTotalBytesRead() < totalBytesRead);
            return;
        }
        h1 h1Var = (h1) list;
        int tagWireType2 = WireFormat.getTagWireType(i2);
        if (tagWireType2 == 1) {
            do {
                h1Var.addLong(codedInputStream.readSFixed64());
                if (codedInputStream.isAtEnd()) {
                    return;
                } else {
                    tag2 = codedInputStream.readTag();
                }
            } while (tag2 == this.b);
            this.d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int uInt33 = codedInputStream.readUInt32();
        Z(uInt33);
        int totalBytesRead2 = codedInputStream.getTotalBytesRead() + uInt33;
        do {
            h1Var.addLong(codedInputStream.readSFixed64());
        } while (codedInputStream.getTotalBytesRead() < totalBytesRead2);
    }

    public final int I() throws InvalidProtocolBufferException.InvalidWireTypeException {
        W(0);
        return this.a.readSInt32();
    }

    public final void J(List list) throws IOException {
        int tag;
        int tag2;
        boolean z = list instanceof y0;
        int i2 = this.b;
        CodedInputStream codedInputStream = this.a;
        if (!z) {
            int tagWireType = WireFormat.getTagWireType(i2);
            if (tagWireType == 0) {
                do {
                    list.add(Integer.valueOf(codedInputStream.readSInt32()));
                    if (codedInputStream.isAtEnd()) {
                        return;
                    } else {
                        tag = codedInputStream.readTag();
                    }
                } while (tag == this.b);
                this.d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = codedInputStream.getTotalBytesRead() + codedInputStream.readUInt32();
            do {
                list.add(Integer.valueOf(codedInputStream.readSInt32()));
            } while (codedInputStream.getTotalBytesRead() < totalBytesRead);
            V(totalBytesRead);
            return;
        }
        y0 y0Var = (y0) list;
        int tagWireType2 = WireFormat.getTagWireType(i2);
        if (tagWireType2 == 0) {
            do {
                y0Var.addInt(codedInputStream.readSInt32());
                if (codedInputStream.isAtEnd()) {
                    return;
                } else {
                    tag2 = codedInputStream.readTag();
                }
            } while (tag2 == this.b);
            this.d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = codedInputStream.getTotalBytesRead() + codedInputStream.readUInt32();
        do {
            y0Var.addInt(codedInputStream.readSInt32());
        } while (codedInputStream.getTotalBytesRead() < totalBytesRead2);
        V(totalBytesRead2);
    }

    public final long K() throws InvalidProtocolBufferException.InvalidWireTypeException {
        W(0);
        return this.a.readSInt64();
    }

    public final void L(List list) throws IOException {
        int tag;
        int tag2;
        boolean z = list instanceof h1;
        int i2 = this.b;
        CodedInputStream codedInputStream = this.a;
        if (!z) {
            int tagWireType = WireFormat.getTagWireType(i2);
            if (tagWireType == 0) {
                do {
                    list.add(Long.valueOf(codedInputStream.readSInt64()));
                    if (codedInputStream.isAtEnd()) {
                        return;
                    } else {
                        tag = codedInputStream.readTag();
                    }
                } while (tag == this.b);
                this.d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = codedInputStream.getTotalBytesRead() + codedInputStream.readUInt32();
            do {
                list.add(Long.valueOf(codedInputStream.readSInt64()));
            } while (codedInputStream.getTotalBytesRead() < totalBytesRead);
            V(totalBytesRead);
            return;
        }
        h1 h1Var = (h1) list;
        int tagWireType2 = WireFormat.getTagWireType(i2);
        if (tagWireType2 == 0) {
            do {
                h1Var.addLong(codedInputStream.readSInt64());
                if (codedInputStream.isAtEnd()) {
                    return;
                } else {
                    tag2 = codedInputStream.readTag();
                }
            } while (tag2 == this.b);
            this.d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = codedInputStream.getTotalBytesRead() + codedInputStream.readUInt32();
        do {
            h1Var.addLong(codedInputStream.readSInt64());
        } while (codedInputStream.getTotalBytesRead() < totalBytesRead2);
        V(totalBytesRead2);
    }

    public final String M() throws InvalidProtocolBufferException.InvalidWireTypeException {
        W(2);
        return this.a.readString();
    }

    public final void N(List list) throws IOException {
        O(list, false);
    }

    public final void O(List list, boolean z) throws IOException {
        int tag;
        int tag2;
        if (WireFormat.getTagWireType(this.b) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        boolean z2 = list instanceof LazyStringList;
        CodedInputStream codedInputStream = this.a;
        if (!z2 || z) {
            do {
                list.add(z ? Q() : M());
                if (codedInputStream.isAtEnd()) {
                    return;
                } else {
                    tag = codedInputStream.readTag();
                }
            } while (tag == this.b);
            this.d = tag;
            return;
        }
        LazyStringList lazyStringList = (LazyStringList) list;
        do {
            lazyStringList.add(j());
            if (codedInputStream.isAtEnd()) {
                return;
            } else {
                tag2 = codedInputStream.readTag();
            }
        } while (tag2 == this.b);
        this.d = tag2;
    }

    public final void P(List list) throws IOException {
        O(list, true);
    }

    public final String Q() throws InvalidProtocolBufferException.InvalidWireTypeException {
        W(2);
        return this.a.readStringRequireUtf8();
    }

    public final int R() throws InvalidProtocolBufferException.InvalidWireTypeException {
        W(0);
        return this.a.readUInt32();
    }

    public final void S(List list) throws IOException {
        int tag;
        int tag2;
        boolean z = list instanceof y0;
        int i2 = this.b;
        CodedInputStream codedInputStream = this.a;
        if (!z) {
            int tagWireType = WireFormat.getTagWireType(i2);
            if (tagWireType == 0) {
                do {
                    list.add(Integer.valueOf(codedInputStream.readUInt32()));
                    if (codedInputStream.isAtEnd()) {
                        return;
                    } else {
                        tag = codedInputStream.readTag();
                    }
                } while (tag == this.b);
                this.d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = codedInputStream.getTotalBytesRead() + codedInputStream.readUInt32();
            do {
                list.add(Integer.valueOf(codedInputStream.readUInt32()));
            } while (codedInputStream.getTotalBytesRead() < totalBytesRead);
            V(totalBytesRead);
            return;
        }
        y0 y0Var = (y0) list;
        int tagWireType2 = WireFormat.getTagWireType(i2);
        if (tagWireType2 == 0) {
            do {
                y0Var.addInt(codedInputStream.readUInt32());
                if (codedInputStream.isAtEnd()) {
                    return;
                } else {
                    tag2 = codedInputStream.readTag();
                }
            } while (tag2 == this.b);
            this.d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = codedInputStream.getTotalBytesRead() + codedInputStream.readUInt32();
        do {
            y0Var.addInt(codedInputStream.readUInt32());
        } while (codedInputStream.getTotalBytesRead() < totalBytesRead2);
        V(totalBytesRead2);
    }

    public final long T() throws InvalidProtocolBufferException.InvalidWireTypeException {
        W(0);
        return this.a.readUInt64();
    }

    public final void U(List list) throws IOException {
        int tag;
        int tag2;
        boolean z = list instanceof h1;
        int i2 = this.b;
        CodedInputStream codedInputStream = this.a;
        if (!z) {
            int tagWireType = WireFormat.getTagWireType(i2);
            if (tagWireType == 0) {
                do {
                    list.add(Long.valueOf(codedInputStream.readUInt64()));
                    if (codedInputStream.isAtEnd()) {
                        return;
                    } else {
                        tag = codedInputStream.readTag();
                    }
                } while (tag == this.b);
                this.d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = codedInputStream.getTotalBytesRead() + codedInputStream.readUInt32();
            do {
                list.add(Long.valueOf(codedInputStream.readUInt64()));
            } while (codedInputStream.getTotalBytesRead() < totalBytesRead);
            V(totalBytesRead);
            return;
        }
        h1 h1Var = (h1) list;
        int tagWireType2 = WireFormat.getTagWireType(i2);
        if (tagWireType2 == 0) {
            do {
                h1Var.addLong(codedInputStream.readUInt64());
                if (codedInputStream.isAtEnd()) {
                    return;
                } else {
                    tag2 = codedInputStream.readTag();
                }
            } while (tag2 == this.b);
            this.d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = codedInputStream.getTotalBytesRead() + codedInputStream.readUInt32();
        do {
            h1Var.addLong(codedInputStream.readUInt64());
        } while (codedInputStream.getTotalBytesRead() < totalBytesRead2);
        V(totalBytesRead2);
    }

    public final void V(int i2) throws InvalidProtocolBufferException {
        if (this.a.getTotalBytesRead() != i2) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    public final void W(int i2) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if (WireFormat.getTagWireType(this.b) != i2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
    }

    public final boolean X() {
        int i2;
        CodedInputStream codedInputStream = this.a;
        if (codedInputStream.isAtEnd() || (i2 = this.b) == this.c) {
            return false;
        }
        return codedInputStream.skipField(i2);
    }

    public final int b() {
        int i2 = this.d;
        if (i2 != 0) {
            this.b = i2;
            this.d = 0;
        } else {
            this.b = this.a.readTag();
        }
        int i3 = this.b;
        if (i3 == 0 || i3 == this.c) {
            return Integer.MAX_VALUE;
        }
        return WireFormat.getTagFieldNumber(i3);
    }

    public final int c() {
        return this.b;
    }

    public final void d(Object obj, o69 o69Var, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        W(3);
        e(obj, o69Var, extensionRegistryLite);
    }

    public final void e(Object obj, o69 o69Var, ExtensionRegistryLite extensionRegistryLite) {
        int i2 = this.c;
        this.c = WireFormat.makeTag(WireFormat.getTagFieldNumber(this.b), 4);
        try {
            o69Var.h(obj, this, extensionRegistryLite);
            if (this.b != this.c) {
                throw InvalidProtocolBufferException.parseFailure();
            }
            this.c = i2;
        } catch (Throwable th) {
            this.c = i2;
            throw th;
        }
    }

    public final void f(Object obj, o69 o69Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        W(2);
        g(obj, o69Var, extensionRegistryLite);
    }

    public final void g(Object obj, o69 o69Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        CodedInputStream codedInputStream = this.a;
        int uInt32 = codedInputStream.readUInt32();
        if (codedInputStream.recursionDepth >= codedInputStream.recursionLimit) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        int iPushLimit = codedInputStream.pushLimit(uInt32);
        codedInputStream.recursionDepth++;
        o69Var.h(obj, this, extensionRegistryLite);
        codedInputStream.checkLastTagWas(0);
        codedInputStream.recursionDepth--;
        codedInputStream.popLimit(iPushLimit);
    }

    public final boolean h() throws InvalidProtocolBufferException.InvalidWireTypeException {
        W(0);
        return this.a.readBool();
    }

    public final void i(List list) throws IOException {
        int tag;
        int tag2;
        boolean z = list instanceof h;
        int i2 = this.b;
        CodedInputStream codedInputStream = this.a;
        if (!z) {
            int tagWireType = WireFormat.getTagWireType(i2);
            if (tagWireType == 0) {
                do {
                    list.add(Boolean.valueOf(codedInputStream.readBool()));
                    if (codedInputStream.isAtEnd()) {
                        return;
                    } else {
                        tag = codedInputStream.readTag();
                    }
                } while (tag == this.b);
                this.d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = codedInputStream.getTotalBytesRead() + codedInputStream.readUInt32();
            do {
                list.add(Boolean.valueOf(codedInputStream.readBool()));
            } while (codedInputStream.getTotalBytesRead() < totalBytesRead);
            V(totalBytesRead);
            return;
        }
        h hVar = (h) list;
        int tagWireType2 = WireFormat.getTagWireType(i2);
        if (tagWireType2 == 0) {
            do {
                hVar.addBoolean(codedInputStream.readBool());
                if (codedInputStream.isAtEnd()) {
                    return;
                } else {
                    tag2 = codedInputStream.readTag();
                }
            } while (tag2 == this.b);
            this.d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = codedInputStream.getTotalBytesRead() + codedInputStream.readUInt32();
        do {
            hVar.addBoolean(codedInputStream.readBool());
        } while (codedInputStream.getTotalBytesRead() < totalBytesRead2);
        V(totalBytesRead2);
    }

    public final ByteString j() throws InvalidProtocolBufferException.InvalidWireTypeException {
        W(2);
        return this.a.readBytes();
    }

    public final void k(List list) throws IOException {
        int tag;
        if (WireFormat.getTagWireType(this.b) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            list.add(j());
            CodedInputStream codedInputStream = this.a;
            if (codedInputStream.isAtEnd()) {
                return;
            } else {
                tag = codedInputStream.readTag();
            }
        } while (tag == this.b);
        this.d = tag;
    }

    public final double l() throws InvalidProtocolBufferException.InvalidWireTypeException {
        W(1);
        return this.a.readDouble();
    }

    public final void m(List list) throws IOException {
        int tag;
        int tag2;
        boolean z = list instanceof a0;
        int i2 = this.b;
        CodedInputStream codedInputStream = this.a;
        if (!z) {
            int tagWireType = WireFormat.getTagWireType(i2);
            if (tagWireType == 1) {
                do {
                    list.add(Double.valueOf(codedInputStream.readDouble()));
                    if (codedInputStream.isAtEnd()) {
                        return;
                    } else {
                        tag = codedInputStream.readTag();
                    }
                } while (tag == this.b);
                this.d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int uInt32 = codedInputStream.readUInt32();
            Z(uInt32);
            int totalBytesRead = codedInputStream.getTotalBytesRead() + uInt32;
            do {
                list.add(Double.valueOf(codedInputStream.readDouble()));
            } while (codedInputStream.getTotalBytesRead() < totalBytesRead);
            return;
        }
        a0 a0Var = (a0) list;
        int tagWireType2 = WireFormat.getTagWireType(i2);
        if (tagWireType2 == 1) {
            do {
                a0Var.addDouble(codedInputStream.readDouble());
                if (codedInputStream.isAtEnd()) {
                    return;
                } else {
                    tag2 = codedInputStream.readTag();
                }
            } while (tag2 == this.b);
            this.d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int uInt33 = codedInputStream.readUInt32();
        Z(uInt33);
        int totalBytesRead2 = codedInputStream.getTotalBytesRead() + uInt33;
        do {
            a0Var.addDouble(codedInputStream.readDouble());
        } while (codedInputStream.getTotalBytesRead() < totalBytesRead2);
    }

    public final int n() throws InvalidProtocolBufferException.InvalidWireTypeException {
        W(0);
        return this.a.readEnum();
    }

    public final void o(List list) throws IOException {
        int tag;
        int tag2;
        boolean z = list instanceof y0;
        int i2 = this.b;
        CodedInputStream codedInputStream = this.a;
        if (!z) {
            int tagWireType = WireFormat.getTagWireType(i2);
            if (tagWireType == 0) {
                do {
                    list.add(Integer.valueOf(codedInputStream.readEnum()));
                    if (codedInputStream.isAtEnd()) {
                        return;
                    } else {
                        tag = codedInputStream.readTag();
                    }
                } while (tag == this.b);
                this.d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = codedInputStream.getTotalBytesRead() + codedInputStream.readUInt32();
            do {
                list.add(Integer.valueOf(codedInputStream.readEnum()));
            } while (codedInputStream.getTotalBytesRead() < totalBytesRead);
            V(totalBytesRead);
            return;
        }
        y0 y0Var = (y0) list;
        int tagWireType2 = WireFormat.getTagWireType(i2);
        if (tagWireType2 == 0) {
            do {
                y0Var.addInt(codedInputStream.readEnum());
                if (codedInputStream.isAtEnd()) {
                    return;
                } else {
                    tag2 = codedInputStream.readTag();
                }
            } while (tag2 == this.b);
            this.d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = codedInputStream.getTotalBytesRead() + codedInputStream.readUInt32();
        do {
            y0Var.addInt(codedInputStream.readEnum());
        } while (codedInputStream.getTotalBytesRead() < totalBytesRead2);
        V(totalBytesRead2);
    }

    public final Object p(WireFormat.FieldType fieldType, Class cls, ExtensionRegistryLite extensionRegistryLite) {
        switch (r.a[fieldType.ordinal()]) {
            case 1:
                return Boolean.valueOf(h());
            case 2:
                return j();
            case 3:
                return Double.valueOf(l());
            case 4:
                return Integer.valueOf(n());
            case 5:
                return Integer.valueOf(q());
            case 6:
                return Long.valueOf(s());
            case 7:
                return Float.valueOf(u());
            case 8:
                return Integer.valueOf(x());
            case 9:
                return Long.valueOf(z());
            case 10:
                return C(cls, extensionRegistryLite);
            case 11:
                return Integer.valueOf(E());
            case 12:
                return Long.valueOf(G());
            case 13:
                return Integer.valueOf(I());
            case 14:
                return Long.valueOf(K());
            case 15:
                return Q();
            case 16:
                return Integer.valueOf(R());
            case 17:
                return Long.valueOf(T());
            default:
                zg0.p("unsupported field type.");
                return null;
        }
    }

    public final int q() throws InvalidProtocolBufferException.InvalidWireTypeException {
        W(5);
        return this.a.readFixed32();
    }

    public final void r(List list) throws IOException {
        int tag;
        int tag2;
        boolean z = list instanceof y0;
        int i2 = this.b;
        CodedInputStream codedInputStream = this.a;
        if (!z) {
            int tagWireType = WireFormat.getTagWireType(i2);
            if (tagWireType == 2) {
                int uInt32 = codedInputStream.readUInt32();
                Y(uInt32);
                int totalBytesRead = codedInputStream.getTotalBytesRead() + uInt32;
                do {
                    list.add(Integer.valueOf(codedInputStream.readFixed32()));
                } while (codedInputStream.getTotalBytesRead() < totalBytesRead);
                return;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Integer.valueOf(codedInputStream.readFixed32()));
                if (codedInputStream.isAtEnd()) {
                    return;
                } else {
                    tag = codedInputStream.readTag();
                }
            } while (tag == this.b);
            this.d = tag;
            return;
        }
        y0 y0Var = (y0) list;
        int tagWireType2 = WireFormat.getTagWireType(i2);
        if (tagWireType2 == 2) {
            int uInt33 = codedInputStream.readUInt32();
            Y(uInt33);
            int totalBytesRead2 = codedInputStream.getTotalBytesRead() + uInt33;
            do {
                y0Var.addInt(codedInputStream.readFixed32());
            } while (codedInputStream.getTotalBytesRead() < totalBytesRead2);
            return;
        }
        if (tagWireType2 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            y0Var.addInt(codedInputStream.readFixed32());
            if (codedInputStream.isAtEnd()) {
                return;
            } else {
                tag2 = codedInputStream.readTag();
            }
        } while (tag2 == this.b);
        this.d = tag2;
    }

    public final long s() throws InvalidProtocolBufferException.InvalidWireTypeException {
        W(1);
        return this.a.readFixed64();
    }

    public final void t(List list) throws IOException {
        int tag;
        int tag2;
        boolean z = list instanceof h1;
        int i2 = this.b;
        CodedInputStream codedInputStream = this.a;
        if (!z) {
            int tagWireType = WireFormat.getTagWireType(i2);
            if (tagWireType == 1) {
                do {
                    list.add(Long.valueOf(codedInputStream.readFixed64()));
                    if (codedInputStream.isAtEnd()) {
                        return;
                    } else {
                        tag = codedInputStream.readTag();
                    }
                } while (tag == this.b);
                this.d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int uInt32 = codedInputStream.readUInt32();
            Z(uInt32);
            int totalBytesRead = codedInputStream.getTotalBytesRead() + uInt32;
            do {
                list.add(Long.valueOf(codedInputStream.readFixed64()));
            } while (codedInputStream.getTotalBytesRead() < totalBytesRead);
            return;
        }
        h1 h1Var = (h1) list;
        int tagWireType2 = WireFormat.getTagWireType(i2);
        if (tagWireType2 == 1) {
            do {
                h1Var.addLong(codedInputStream.readFixed64());
                if (codedInputStream.isAtEnd()) {
                    return;
                } else {
                    tag2 = codedInputStream.readTag();
                }
            } while (tag2 == this.b);
            this.d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int uInt33 = codedInputStream.readUInt32();
        Z(uInt33);
        int totalBytesRead2 = codedInputStream.getTotalBytesRead() + uInt33;
        do {
            h1Var.addLong(codedInputStream.readFixed64());
        } while (codedInputStream.getTotalBytesRead() < totalBytesRead2);
    }

    public final float u() throws InvalidProtocolBufferException.InvalidWireTypeException {
        W(5);
        return this.a.readFloat();
    }

    public final void v(List list) throws IOException {
        int tag;
        int tag2;
        boolean z = list instanceof s0;
        int i2 = this.b;
        CodedInputStream codedInputStream = this.a;
        if (!z) {
            int tagWireType = WireFormat.getTagWireType(i2);
            if (tagWireType == 2) {
                int uInt32 = codedInputStream.readUInt32();
                Y(uInt32);
                int totalBytesRead = codedInputStream.getTotalBytesRead() + uInt32;
                do {
                    list.add(Float.valueOf(codedInputStream.readFloat()));
                } while (codedInputStream.getTotalBytesRead() < totalBytesRead);
                return;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Float.valueOf(codedInputStream.readFloat()));
                if (codedInputStream.isAtEnd()) {
                    return;
                } else {
                    tag = codedInputStream.readTag();
                }
            } while (tag == this.b);
            this.d = tag;
            return;
        }
        s0 s0Var = (s0) list;
        int tagWireType2 = WireFormat.getTagWireType(i2);
        if (tagWireType2 == 2) {
            int uInt33 = codedInputStream.readUInt32();
            Y(uInt33);
            int totalBytesRead2 = codedInputStream.getTotalBytesRead() + uInt33;
            do {
                s0Var.addFloat(codedInputStream.readFloat());
            } while (codedInputStream.getTotalBytesRead() < totalBytesRead2);
            return;
        }
        if (tagWireType2 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            s0Var.addFloat(codedInputStream.readFloat());
            if (codedInputStream.isAtEnd()) {
                return;
            } else {
                tag2 = codedInputStream.readTag();
            }
        } while (tag2 == this.b);
        this.d = tag2;
    }

    public final void w(List list, o69 o69Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        int tag;
        if (WireFormat.getTagWireType(this.b) != 3) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int i2 = this.b;
        do {
            Object objC = o69Var.c();
            e(objC, o69Var, extensionRegistryLite);
            o69Var.b(objC);
            list.add(objC);
            CodedInputStream codedInputStream = this.a;
            if (codedInputStream.isAtEnd() || this.d != 0) {
                return;
            } else {
                tag = codedInputStream.readTag();
            }
        } while (tag == i2);
        this.d = tag;
    }

    public final int x() throws InvalidProtocolBufferException.InvalidWireTypeException {
        W(0);
        return this.a.readInt32();
    }

    public final void y(List list) throws IOException {
        int tag;
        int tag2;
        boolean z = list instanceof y0;
        int i2 = this.b;
        CodedInputStream codedInputStream = this.a;
        if (!z) {
            int tagWireType = WireFormat.getTagWireType(i2);
            if (tagWireType == 0) {
                do {
                    list.add(Integer.valueOf(codedInputStream.readInt32()));
                    if (codedInputStream.isAtEnd()) {
                        return;
                    } else {
                        tag = codedInputStream.readTag();
                    }
                } while (tag == this.b);
                this.d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = codedInputStream.getTotalBytesRead() + codedInputStream.readUInt32();
            do {
                list.add(Integer.valueOf(codedInputStream.readInt32()));
            } while (codedInputStream.getTotalBytesRead() < totalBytesRead);
            V(totalBytesRead);
            return;
        }
        y0 y0Var = (y0) list;
        int tagWireType2 = WireFormat.getTagWireType(i2);
        if (tagWireType2 == 0) {
            do {
                y0Var.addInt(codedInputStream.readInt32());
                if (codedInputStream.isAtEnd()) {
                    return;
                } else {
                    tag2 = codedInputStream.readTag();
                }
            } while (tag2 == this.b);
            this.d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = codedInputStream.getTotalBytesRead() + codedInputStream.readUInt32();
        do {
            y0Var.addInt(codedInputStream.readInt32());
        } while (codedInputStream.getTotalBytesRead() < totalBytesRead2);
        V(totalBytesRead2);
    }

    public final long z() throws InvalidProtocolBufferException.InvalidWireTypeException {
        W(0);
        return this.a.readInt64();
    }
}
