package com.explorestack.protobuf;

import defpackage.il7;
import defpackage.x7c;
import defpackage.xsa;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class k5 implements MessageLite {
    public static final k5 c;
    public static final xsa d;
    public final Map a;
    public final Map b;

    static {
        Map map = Collections.EMPTY_MAP;
        c = new k5(map, map);
        d = new xsa();
    }

    public k5(Map map, Map map2) {
        this.a = map;
        this.b = map2;
    }

    public static i5 b() {
        i5 i5Var = new i5();
        i5Var.a = Collections.EMPTY_MAP;
        i5Var.b = 0;
        i5Var.c = null;
        return i5Var;
    }

    public final int a() {
        int i2 = 0;
        for (Map.Entry entry : this.a.entrySet()) {
            j5 j5Var = (j5) entry.getValue();
            int iIntValue = ((Integer) entry.getKey()).intValue();
            Iterator it = j5Var.d.iterator();
            int iD = 0;
            while (it.hasNext()) {
                iD += n.d(3, (ByteString) it.next()) + n.u(2, iIntValue) + (n.t(1) * 2);
            }
            i2 += iD;
        }
        return i2;
    }

    public final void c(n nVar) {
        for (Map.Entry entry : this.a.entrySet()) {
            j5 j5Var = (j5) entry.getValue();
            int iIntValue = ((Integer) entry.getKey()).intValue();
            Iterator it = j5Var.d.iterator();
            while (it.hasNext()) {
                nVar.Q(iIntValue, (ByteString) it.next());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k5) {
            return this.a.equals(((k5) obj).a);
        }
        return false;
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final MessageLite mo387getDefaultInstanceForType() {
        return c;
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public final il7 getParserForType() {
        return d;
    }

    @Override // com.explorestack.protobuf.MessageLite
    public final int getSerializedSize() {
        int i2 = 0;
        for (Map.Entry entry : this.a.entrySet()) {
            j5 j5Var = (j5) entry.getValue();
            int iIntValue = ((Integer) entry.getKey()).intValue();
            Iterator it = j5Var.a.iterator();
            int serializedSize = 0;
            while (it.hasNext()) {
                serializedSize += n.w(iIntValue, ((Long) it.next()).longValue());
            }
            Iterator it2 = j5Var.b.iterator();
            while (it2.hasNext()) {
                ((Integer) it2.next()).getClass();
                serializedSize += n.h(iIntValue);
            }
            Iterator it3 = j5Var.c.iterator();
            while (it3.hasNext()) {
                ((Long) it3.next()).getClass();
                serializedSize += n.i(iIntValue);
            }
            Iterator it4 = j5Var.d.iterator();
            while (it4.hasNext()) {
                serializedSize += n.d(iIntValue, (ByteString) it4.next());
            }
            Iterator it5 = j5Var.e.iterator();
            while (it5.hasNext()) {
                serializedSize += ((k5) it5.next()).getSerializedSize() + (n.t(iIntValue) * 2);
            }
            i2 += serializedSize;
        }
        return i2;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public final MessageLite.Builder newBuilderForType() {
        return b();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public final MessageLite.Builder toBuilder() {
        i5 i5VarB = b();
        i5VarB.i(this);
        return i5VarB;
    }

    @Override // com.explorestack.protobuf.MessageLite
    public final byte[] toByteArray() {
        try {
            int serializedSize = getSerializedSize();
            byte[] bArr = new byte[serializedSize];
            Logger logger = n.a;
            l lVar = new l(bArr, serializedSize);
            writeTo(lVar);
            if (lVar.z() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            x7c.o("Serializing to a byte array threw an IOException (should never happen).", e);
            return null;
        }
    }

    @Override // com.explorestack.protobuf.MessageLite
    public final ByteString toByteString() {
        try {
            ByteString.CodedBuilder codedBuilderNewCodedBuilder = ByteString.newCodedBuilder(getSerializedSize());
            writeTo(codedBuilderNewCodedBuilder.getCodedOutput());
            return codedBuilderNewCodedBuilder.build();
        } catch (IOException e) {
            x7c.o("Serializing to a ByteString threw an IOException (should never happen).", e);
            return null;
        }
    }

    public final String toString() {
        return TextFormat.printer().printToString(this);
    }

    @Override // com.explorestack.protobuf.MessageLite
    public final void writeDelimitedTo(OutputStream outputStream) {
        Logger logger = n.a;
        m mVar = new m(outputStream, 4096);
        mVar.V(getSerializedSize());
        writeTo(mVar);
        if (mVar.e > 0) {
            mVar.d0();
        }
    }

    @Override // com.explorestack.protobuf.MessageLite
    public final void writeTo(n nVar) {
        for (Map.Entry entry : this.a.entrySet()) {
            j5 j5Var = (j5) entry.getValue();
            int iIntValue = ((Integer) entry.getKey()).intValue();
            Iterator it = j5Var.a.iterator();
            while (it.hasNext()) {
                nVar.W(iIntValue, ((Long) it.next()).longValue());
            }
            Iterator it2 = j5Var.b.iterator();
            while (it2.hasNext()) {
                nVar.G(iIntValue, ((Integer) it2.next()).intValue());
            }
            Iterator it3 = j5Var.c.iterator();
            while (it3.hasNext()) {
                nVar.I(iIntValue, ((Long) it3.next()).longValue());
            }
            Iterator it4 = j5Var.d.iterator();
            while (it4.hasNext()) {
                nVar.D(iIntValue, (ByteString) it4.next());
            }
            for (k5 k5Var : j5Var.e) {
                nVar.T(iIntValue, 3);
                k5Var.writeTo(nVar);
                nVar.T(iIntValue, 4);
            }
        }
    }

    @Override // com.explorestack.protobuf.MessageLite
    public final void writeTo(OutputStream outputStream) {
        Logger logger = n.a;
        m mVar = new m(outputStream, 4096);
        writeTo(mVar);
        if (mVar.e > 0) {
            mVar.d0();
        }
    }
}
