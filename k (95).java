package com.explorestack.protobuf;

import defpackage.cn8;
import defpackage.dq0;
import defpackage.fb8;
import defpackage.i06;
import defpackage.iq5;
import defpackage.lq3;
import defpackage.my5;
import defpackage.n69;
import defpackage.v56;
import defpackage.vz4;
import defpackage.wx2;
import defpackage.zb1;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements cn8 {
    public final j a;
    public int b;
    public int c;
    public int d = 0;

    public k(j jVar) {
        Charset charset = w3.a;
        this.a = jVar;
        jVar.b = this;
    }

    public static void S(int i2) throws InvalidProtocolBufferException {
        if ((i2 & 3) != 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    public static void T(int i2) throws InvalidProtocolBufferException {
        if ((i2 & 7) != 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    @Override // defpackage.cn8
    public final void A(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        boolean z = list instanceof vz4;
        int i2 = this.b;
        j jVar = this.a;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 0) {
                do {
                    list.add(Integer.valueOf(jVar.o()));
                    if (jVar.f()) {
                        return;
                    } else {
                        iF = jVar.F();
                    }
                } while (iF == this.b);
                this.d = iF;
                return;
            }
            if (i3 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iE = jVar.e() + jVar.G();
            do {
                list.add(Integer.valueOf(jVar.o()));
            } while (jVar.e() < iE);
            P(iE);
            return;
        }
        vz4 vz4Var = (vz4) list;
        int i4 = i2 & 7;
        if (i4 == 0) {
            do {
                vz4Var.addInt(jVar.o());
                if (jVar.f()) {
                    return;
                } else {
                    iF2 = jVar.F();
                }
            } while (iF2 == this.b);
            this.d = iF2;
            return;
        }
        if (i4 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iE2 = jVar.e() + jVar.G();
        do {
            vz4Var.addInt(jVar.o());
        } while (jVar.e() < iE2);
        P(iE2);
    }

    @Override // defpackage.cn8
    public final void B(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        O(list, true);
    }

    @Override // defpackage.cn8
    public final int C() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(0);
        return this.a.t();
    }

    @Override // defpackage.cn8
    public final void D(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        boolean z = list instanceof i06;
        int i2 = this.b;
        j jVar = this.a;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 1) {
                do {
                    list.add(Long.valueOf(jVar.q()));
                    if (jVar.f()) {
                        return;
                    } else {
                        iF = jVar.F();
                    }
                } while (iF == this.b);
                this.d = iF;
                return;
            }
            if (i3 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iG = jVar.G();
            T(iG);
            int iE = jVar.e() + iG;
            do {
                list.add(Long.valueOf(jVar.q()));
            } while (jVar.e() < iE);
            return;
        }
        i06 i06Var = (i06) list;
        int i4 = i2 & 7;
        if (i4 == 1) {
            do {
                i06Var.addLong(jVar.q());
                if (jVar.f()) {
                    return;
                } else {
                    iF2 = jVar.F();
                }
            } while (iF2 == this.b);
            this.d = iF2;
            return;
        }
        if (i4 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iG2 = jVar.G();
        T(iG2);
        int iE2 = jVar.e() + iG2;
        do {
            i06Var.addLong(jVar.q());
        } while (jVar.e() < iE2);
    }

    @Override // defpackage.cn8
    public final void E(List list, n69 n69Var, a2 a2Var) throws InvalidProtocolBufferException {
        if ((this.b & 7) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        N(n69Var, a2Var);
        throw null;
    }

    @Override // defpackage.cn8
    public final void F(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        boolean z = list instanceof vz4;
        int i2 = this.b;
        j jVar = this.a;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 0) {
                do {
                    list.add(Integer.valueOf(jVar.G()));
                    if (jVar.f()) {
                        return;
                    } else {
                        iF = jVar.F();
                    }
                } while (iF == this.b);
                this.d = iF;
                return;
            }
            if (i3 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iE = jVar.e() + jVar.G();
            do {
                list.add(Integer.valueOf(jVar.G()));
            } while (jVar.e() < iE);
            P(iE);
            return;
        }
        vz4 vz4Var = (vz4) list;
        int i4 = i2 & 7;
        if (i4 == 0) {
            do {
                vz4Var.addInt(jVar.G());
                if (jVar.f()) {
                    return;
                } else {
                    iF2 = jVar.F();
                }
            } while (iF2 == this.b);
            this.d = iF2;
            return;
        }
        if (i4 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iE2 = jVar.e() + jVar.G();
        do {
            vz4Var.addInt(jVar.G());
        } while (jVar.e() < iE2);
        P(iE2);
    }

    @Override // defpackage.cn8
    public final int G() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(5);
        return this.a.p();
    }

    @Override // defpackage.cn8
    public final long H() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(0);
        return this.a.C();
    }

    @Override // defpackage.cn8
    public final Object I(n69 n69Var, a2 a2Var) throws InvalidProtocolBufferException {
        Q(2);
        N(n69Var, a2Var);
        throw null;
    }

    @Override // defpackage.cn8
    public final int J() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(5);
        return this.a.z();
    }

    @Override // defpackage.cn8
    public final String K() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(2);
        return this.a.E();
    }

    public final Object L(WireFormat$FieldType wireFormat$FieldType, Class cls, a2 a2Var) throws InvalidProtocolBufferException {
        switch (zb1.a[wireFormat$FieldType.ordinal()]) {
            case 1:
                return Boolean.valueOf(x());
            case 2:
                return h();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(d());
            case 5:
                return Integer.valueOf(G());
            case 6:
                return Long.valueOf(v());
            case 7:
                return Float.valueOf(readFloat());
            case 8:
                return Integer.valueOf(C());
            case 9:
                return Long.valueOf(u());
            case 10:
                Q(2);
                N(fb8.c.a(cls), a2Var);
                throw null;
            case 11:
                return Integer.valueOf(J());
            case 12:
                return Long.valueOf(b());
            case 13:
                return Integer.valueOf(e());
            case 14:
                return Long.valueOf(H());
            case 15:
                return K();
            case 16:
                return Integer.valueOf(c());
            case 17:
                return Long.valueOf(j());
            default:
                my5.h("unsupported field type.");
                return null;
        }
    }

    public final Object M(n69 n69Var, a2 a2Var) {
        int i2 = this.c;
        this.c = ((this.b >>> 3) << 3) | 4;
        try {
            Object objC = n69Var.c();
            n69Var.d(objC, this, a2Var);
            n69Var.b(objC);
            throw null;
        } catch (Throwable th) {
            this.c = i2;
            throw th;
        }
    }

    public final Object N(n69 n69Var, a2 a2Var) throws InvalidProtocolBufferException {
        j jVar = this.a;
        int iG = jVar.G();
        if (jVar.a >= 100) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        jVar.k(iG);
        Object objC = n69Var.c();
        jVar.a++;
        n69Var.d(objC, this, a2Var);
        n69Var.b(objC);
        throw null;
    }

    public final void O(List list, boolean z) throws InvalidProtocolBufferException.InvalidWireTypeException {
        String strD;
        int iF;
        int iF2;
        if ((this.b & 7) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        boolean z2 = list instanceof iq5;
        j jVar = this.a;
        if (z2 && !z) {
            iq5 iq5Var = (iq5) list;
            do {
                iq5Var.a(h());
                if (jVar.f()) {
                    return;
                } else {
                    iF2 = jVar.F();
                }
            } while (iF2 == this.b);
            this.d = iF2;
            return;
        }
        do {
            if (z) {
                strD = K();
            } else {
                Q(2);
                strD = jVar.D();
            }
            list.add(strD);
            if (jVar.f()) {
                return;
            } else {
                iF = jVar.F();
            }
        } while (iF == this.b);
        this.d = iF;
    }

    public final void P(int i2) throws InvalidProtocolBufferException {
        if (this.a.e() != i2) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    public final void Q(int i2) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if ((this.b & 7) != i2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
    }

    public final boolean R() {
        int i2;
        j jVar = this.a;
        if (jVar.f() || (i2 = this.b) == this.c) {
            return false;
        }
        return jVar.I(i2);
    }

    @Override // defpackage.cn8
    public final void a(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        boolean z = list instanceof i06;
        int i2 = this.b;
        j jVar = this.a;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 0) {
                do {
                    list.add(Long.valueOf(jVar.C()));
                    if (jVar.f()) {
                        return;
                    } else {
                        iF = jVar.F();
                    }
                } while (iF == this.b);
                this.d = iF;
                return;
            }
            if (i3 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iE = jVar.e() + jVar.G();
            do {
                list.add(Long.valueOf(jVar.C()));
            } while (jVar.e() < iE);
            P(iE);
            return;
        }
        i06 i06Var = (i06) list;
        int i4 = i2 & 7;
        if (i4 == 0) {
            do {
                i06Var.addLong(jVar.C());
                if (jVar.f()) {
                    return;
                } else {
                    iF2 = jVar.F();
                }
            } while (iF2 == this.b);
            this.d = iF2;
            return;
        }
        if (i4 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iE2 = jVar.e() + jVar.G();
        do {
            i06Var.addLong(jVar.C());
        } while (jVar.e() < iE2);
        P(iE2);
    }

    @Override // defpackage.cn8
    public final long b() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(1);
        return this.a.A();
    }

    @Override // defpackage.cn8
    public final int c() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(0);
        return this.a.G();
    }

    @Override // defpackage.cn8
    public final int d() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(0);
        return this.a.o();
    }

    @Override // defpackage.cn8
    public final int e() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(0);
        return this.a.B();
    }

    @Override // defpackage.cn8
    public final void f(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        boolean z = list instanceof dq0;
        int i2 = this.b;
        j jVar = this.a;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 0) {
                do {
                    list.add(Boolean.valueOf(jVar.l()));
                    if (jVar.f()) {
                        return;
                    } else {
                        iF = jVar.F();
                    }
                } while (iF == this.b);
                this.d = iF;
                return;
            }
            if (i3 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iE = jVar.e() + jVar.G();
            do {
                list.add(Boolean.valueOf(jVar.l()));
            } while (jVar.e() < iE);
            P(iE);
            return;
        }
        dq0 dq0Var = (dq0) list;
        int i4 = i2 & 7;
        if (i4 == 0) {
            do {
                dq0Var.addBoolean(jVar.l());
                if (jVar.f()) {
                    return;
                } else {
                    iF2 = jVar.F();
                }
            } while (iF2 == this.b);
            this.d = iF2;
            return;
        }
        if (i4 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iE2 = jVar.e() + jVar.G();
        do {
            dq0Var.addBoolean(jVar.l());
        } while (jVar.e() < iE2);
        P(iE2);
    }

    @Override // defpackage.cn8
    public final Object g(n69 n69Var, a2 a2Var) throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(3);
        M(n69Var, a2Var);
        throw null;
    }

    @Override // defpackage.cn8
    public final int getTag() {
        return this.b;
    }

    @Override // defpackage.cn8
    public final ByteString h() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(2);
        return this.a.m();
    }

    @Override // defpackage.cn8
    public final void i(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        boolean z = list instanceof vz4;
        int i2 = this.b;
        j jVar = this.a;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 0) {
                do {
                    list.add(Integer.valueOf(jVar.B()));
                    if (jVar.f()) {
                        return;
                    } else {
                        iF = jVar.F();
                    }
                } while (iF == this.b);
                this.d = iF;
                return;
            }
            if (i3 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iE = jVar.e() + jVar.G();
            do {
                list.add(Integer.valueOf(jVar.B()));
            } while (jVar.e() < iE);
            P(iE);
            return;
        }
        vz4 vz4Var = (vz4) list;
        int i4 = i2 & 7;
        if (i4 == 0) {
            do {
                vz4Var.addInt(jVar.B());
                if (jVar.f()) {
                    return;
                } else {
                    iF2 = jVar.F();
                }
            } while (iF2 == this.b);
            this.d = iF2;
            return;
        }
        if (i4 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iE2 = jVar.e() + jVar.G();
        do {
            vz4Var.addInt(jVar.B());
        } while (jVar.e() < iE2);
        P(iE2);
    }

    @Override // defpackage.cn8
    public final long j() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(0);
        return this.a.H();
    }

    @Override // defpackage.cn8
    public final void k(List list, n69 n69Var, a2 a2Var) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if ((this.b & 7) != 3) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        M(n69Var, a2Var);
        throw null;
    }

    @Override // defpackage.cn8
    public final void l(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        boolean z = list instanceof i06;
        int i2 = this.b;
        j jVar = this.a;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 1) {
                do {
                    list.add(Long.valueOf(jVar.A()));
                    if (jVar.f()) {
                        return;
                    } else {
                        iF = jVar.F();
                    }
                } while (iF == this.b);
                this.d = iF;
                return;
            }
            if (i3 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iG = jVar.G();
            T(iG);
            int iE = jVar.e() + iG;
            do {
                list.add(Long.valueOf(jVar.A()));
            } while (jVar.e() < iE);
            return;
        }
        i06 i06Var = (i06) list;
        int i4 = i2 & 7;
        if (i4 == 1) {
            do {
                i06Var.addLong(jVar.A());
                if (jVar.f()) {
                    return;
                } else {
                    iF2 = jVar.F();
                }
            } while (iF2 == this.b);
            this.d = iF2;
            return;
        }
        if (i4 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iG2 = jVar.G();
        T(iG2);
        int iE2 = jVar.e() + iG2;
        do {
            i06Var.addLong(jVar.A());
        } while (jVar.e() < iE2);
    }

    @Override // defpackage.cn8
    public final void m(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        boolean z = list instanceof vz4;
        int i2 = this.b;
        j jVar = this.a;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 0) {
                do {
                    list.add(Integer.valueOf(jVar.t()));
                    if (jVar.f()) {
                        return;
                    } else {
                        iF = jVar.F();
                    }
                } while (iF == this.b);
                this.d = iF;
                return;
            }
            if (i3 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iE = jVar.e() + jVar.G();
            do {
                list.add(Integer.valueOf(jVar.t()));
            } while (jVar.e() < iE);
            P(iE);
            return;
        }
        vz4 vz4Var = (vz4) list;
        int i4 = i2 & 7;
        if (i4 == 0) {
            do {
                vz4Var.addInt(jVar.t());
                if (jVar.f()) {
                    return;
                } else {
                    iF2 = jVar.F();
                }
            } while (iF2 == this.b);
            this.d = iF2;
            return;
        }
        if (i4 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iE2 = jVar.e() + jVar.G();
        do {
            vz4Var.addInt(jVar.t());
        } while (jVar.e() < iE2);
        P(iE2);
    }

    @Override // defpackage.cn8
    public final void n(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        boolean z = list instanceof vz4;
        int i2 = this.b;
        j jVar = this.a;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 2) {
                int iG = jVar.G();
                S(iG);
                int iE = jVar.e() + iG;
                do {
                    list.add(Integer.valueOf(jVar.p()));
                } while (jVar.e() < iE);
                return;
            }
            if (i3 != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Integer.valueOf(jVar.p()));
                if (jVar.f()) {
                    return;
                } else {
                    iF = jVar.F();
                }
            } while (iF == this.b);
            this.d = iF;
            return;
        }
        vz4 vz4Var = (vz4) list;
        int i4 = i2 & 7;
        if (i4 == 2) {
            int iG2 = jVar.G();
            S(iG2);
            int iE2 = jVar.e() + iG2;
            do {
                vz4Var.addInt(jVar.p());
            } while (jVar.e() < iE2);
            return;
        }
        if (i4 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            vz4Var.addInt(jVar.p());
            if (jVar.f()) {
                return;
            } else {
                iF2 = jVar.F();
            }
        } while (iF2 == this.b);
        this.d = iF2;
    }

    @Override // defpackage.cn8
    public final int o() {
        int i2 = this.d;
        if (i2 != 0) {
            this.b = i2;
            this.d = 0;
        } else {
            this.b = this.a.F();
        }
        int i3 = this.b;
        if (i3 == 0 || i3 == this.c) {
            return Integer.MAX_VALUE;
        }
        return i3 >>> 3;
    }

    @Override // defpackage.cn8
    public final void p(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        O(list, false);
    }

    @Override // defpackage.cn8
    public final void q(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        boolean z = list instanceof lq3;
        int i2 = this.b;
        j jVar = this.a;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 2) {
                int iG = jVar.G();
                S(iG);
                int iE = jVar.e() + iG;
                do {
                    list.add(Float.valueOf(jVar.r()));
                } while (jVar.e() < iE);
                return;
            }
            if (i3 != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Float.valueOf(jVar.r()));
                if (jVar.f()) {
                    return;
                } else {
                    iF = jVar.F();
                }
            } while (iF == this.b);
            this.d = iF;
            return;
        }
        lq3 lq3Var = (lq3) list;
        int i4 = i2 & 7;
        if (i4 == 2) {
            int iG2 = jVar.G();
            S(iG2);
            int iE2 = jVar.e() + iG2;
            do {
                lq3Var.addFloat(jVar.r());
            } while (jVar.e() < iE2);
            return;
        }
        if (i4 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            lq3Var.addFloat(jVar.r());
            if (jVar.f()) {
                return;
            } else {
                iF2 = jVar.F();
            }
        } while (iF2 == this.b);
        this.d = iF2;
    }

    @Override // defpackage.cn8
    public final void r(Map map, v56 v56Var, a2 a2Var) throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(2);
        j jVar = this.a;
        int iK = jVar.k(jVar.G());
        Object objL = v56Var.b;
        Object obj = v56Var.d;
        Object objL2 = obj;
        while (true) {
            try {
                int iO = o();
                if (iO == Integer.MAX_VALUE || jVar.f()) {
                    break;
                }
                if (iO == 1) {
                    objL = L(v56Var.a, null, null);
                } else if (iO != 2) {
                    try {
                        if (!R()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                        if (!R()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    }
                } else {
                    objL2 = L(v56Var.c, obj.getClass(), a2Var);
                }
            } catch (Throwable th) {
                jVar.j(iK);
                throw th;
            }
        }
        map.put(objL, objL2);
        jVar.j(iK);
    }

    @Override // defpackage.cn8
    public final double readDouble() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(1);
        return this.a.n();
    }

    @Override // defpackage.cn8
    public final float readFloat() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(5);
        return this.a.r();
    }

    @Override // defpackage.cn8
    public final void s(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iF;
        if ((this.b & 7) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            list.add(h());
            j jVar = this.a;
            if (jVar.f()) {
                return;
            } else {
                iF = jVar.F();
            }
        } while (iF == this.b);
        this.d = iF;
    }

    @Override // defpackage.cn8
    public final void t(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        boolean z = list instanceof wx2;
        int i2 = this.b;
        j jVar = this.a;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 1) {
                do {
                    list.add(Double.valueOf(jVar.n()));
                    if (jVar.f()) {
                        return;
                    } else {
                        iF = jVar.F();
                    }
                } while (iF == this.b);
                this.d = iF;
                return;
            }
            if (i3 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iG = jVar.G();
            T(iG);
            int iE = jVar.e() + iG;
            do {
                list.add(Double.valueOf(jVar.n()));
            } while (jVar.e() < iE);
            return;
        }
        wx2 wx2Var = (wx2) list;
        int i4 = i2 & 7;
        if (i4 == 1) {
            do {
                wx2Var.addDouble(jVar.n());
                if (jVar.f()) {
                    return;
                } else {
                    iF2 = jVar.F();
                }
            } while (iF2 == this.b);
            this.d = iF2;
            return;
        }
        if (i4 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iG2 = jVar.G();
        T(iG2);
        int iE2 = jVar.e() + iG2;
        do {
            wx2Var.addDouble(jVar.n());
        } while (jVar.e() < iE2);
    }

    @Override // defpackage.cn8
    public final long u() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(0);
        return this.a.u();
    }

    @Override // defpackage.cn8
    public final long v() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(1);
        return this.a.q();
    }

    @Override // defpackage.cn8
    public final void w(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        boolean z = list instanceof vz4;
        int i2 = this.b;
        j jVar = this.a;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 2) {
                int iG = jVar.G();
                S(iG);
                int iE = jVar.e() + iG;
                do {
                    list.add(Integer.valueOf(jVar.z()));
                } while (jVar.e() < iE);
                return;
            }
            if (i3 != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Integer.valueOf(jVar.z()));
                if (jVar.f()) {
                    return;
                } else {
                    iF = jVar.F();
                }
            } while (iF == this.b);
            this.d = iF;
            return;
        }
        vz4 vz4Var = (vz4) list;
        int i4 = i2 & 7;
        if (i4 == 2) {
            int iG2 = jVar.G();
            S(iG2);
            int iE2 = jVar.e() + iG2;
            do {
                vz4Var.addInt(jVar.z());
            } while (jVar.e() < iE2);
            return;
        }
        if (i4 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            vz4Var.addInt(jVar.z());
            if (jVar.f()) {
                return;
            } else {
                iF2 = jVar.F();
            }
        } while (iF2 == this.b);
        this.d = iF2;
    }

    @Override // defpackage.cn8
    public final boolean x() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(0);
        return this.a.l();
    }

    @Override // defpackage.cn8
    public final void y(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        boolean z = list instanceof i06;
        int i2 = this.b;
        j jVar = this.a;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 0) {
                do {
                    list.add(Long.valueOf(jVar.H()));
                    if (jVar.f()) {
                        return;
                    } else {
                        iF = jVar.F();
                    }
                } while (iF == this.b);
                this.d = iF;
                return;
            }
            if (i3 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iE = jVar.e() + jVar.G();
            do {
                list.add(Long.valueOf(jVar.H()));
            } while (jVar.e() < iE);
            P(iE);
            return;
        }
        i06 i06Var = (i06) list;
        int i4 = i2 & 7;
        if (i4 == 0) {
            do {
                i06Var.addLong(jVar.H());
                if (jVar.f()) {
                    return;
                } else {
                    iF2 = jVar.F();
                }
            } while (iF2 == this.b);
            this.d = iF2;
            return;
        }
        if (i4 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iE2 = jVar.e() + jVar.G();
        do {
            i06Var.addLong(jVar.H());
        } while (jVar.e() < iE2);
        P(iE2);
    }

    @Override // defpackage.cn8
    public final void z(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        boolean z = list instanceof i06;
        int i2 = this.b;
        j jVar = this.a;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 0) {
                do {
                    list.add(Long.valueOf(jVar.u()));
                    if (jVar.f()) {
                        return;
                    } else {
                        iF = jVar.F();
                    }
                } while (iF == this.b);
                this.d = iF;
                return;
            }
            if (i3 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iE = jVar.e() + jVar.G();
            do {
                list.add(Long.valueOf(jVar.u()));
            } while (jVar.e() < iE);
            P(iE);
            return;
        }
        i06 i06Var = (i06) list;
        int i4 = i2 & 7;
        if (i4 == 0) {
            do {
                i06Var.addLong(jVar.u());
                if (jVar.f()) {
                    return;
                } else {
                    iF2 = jVar.F();
                }
            } while (iF2 == this.b);
            this.d = iF2;
            return;
        }
        if (i4 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iE2 = jVar.e() + jVar.G();
        do {
            i06Var.addLong(jVar.u());
        } while (jVar.e() < iE2);
        P(iE2);
    }
}
