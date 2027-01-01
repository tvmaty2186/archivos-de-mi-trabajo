package com.explorestack.protobuf;

import defpackage.c66;
import defpackage.cn8;
import defpackage.fb8;
import defpackage.gx8;
import defpackage.iu5;
import defpackage.jl5;
import defpackage.kd4;
import defpackage.n27;
import defpackage.n69;
import defpackage.nh3;
import defpackage.oz9;
import defpackage.s69;
import defpackage.v56;
import defpackage.y35;
import defpackage.ysa;
import defpackage.yz0;
import defpackage.zva;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class j4 implements n69 {
    public static final int[] q = new int[0];
    public static final Unsafe r = zva.j();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final MessageLite e;
    public final boolean f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f857h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f858i;
    public final int j;
    public final int k;
    public final n27 l;
    public final iu5 m;
    public final h5 n;
    public final nh3 o;
    public final c66 p;

    public j4(int[] iArr, Object[] objArr, int i2, int i3, MessageLite messageLite, boolean z, int[] iArr2, int i4, int i5, n27 n27Var, iu5 iu5Var, h5 h5Var, nh3 nh3Var, c66 c66Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i2;
        this.d = i3;
        this.g = z;
        this.f = nh3Var != null && nh3Var.b(messageLite);
        this.f857h = true;
        this.f858i = iArr2;
        this.j = i4;
        this.k = i5;
        this.l = n27Var;
        this.m = iu5Var;
        this.n = h5Var;
        this.o = nh3Var;
        this.e = messageLite;
        this.p = c66Var;
    }

    public static List l(b bVar, long j) {
        return (List) zva.c.l(j, bVar);
    }

    public static j4 n(oz9 oz9Var, n27 n27Var, iu5 iu5Var, h5 h5Var, nh3 nh3Var, c66 c66Var) {
        ProtoSyntax protoSyntax = ProtoSyntax.PROTO3;
        throw null;
    }

    public static long o(int i2) {
        return i2 & 1048575;
    }

    public static int p(b bVar, long j) {
        return ((Integer) zva.c.l(j, bVar)).intValue();
    }

    public static long q(b bVar, long j) {
        return ((Long) zva.c.l(j, bVar)).longValue();
    }

    public final Object a(Object obj, int i2, Object obj2, h5 h5Var) {
        y35 y35VarF;
        int i3 = this.a[i2];
        Object objL = zva.c.l(w(i2) & 1048575, obj);
        if (objL == null || (y35VarF = f(i2)) == null) {
            return obj2;
        }
        c66 c66Var = this.p;
        Map mapE = c66Var.e(objL);
        v56 v56VarB = c66Var.b(this.b[(i2 / 3) * 2]);
        Iterator it = mapE.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!y35VarF.isInRange(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    ((ysa) h5Var).getClass();
                    obj2 = l5.a();
                }
                Object key = entry.getKey();
                Object value = entry.getValue();
                WireFormat$FieldType wireFormat$FieldType = v56VarB.a;
                WireFormat$FieldType wireFormat$FieldType2 = v56VarB.c;
                ByteString.CodedBuilder codedBuilderNewCodedBuilder = ByteString.newCodedBuilder(l2.g(wireFormat$FieldType2, 2, value) + l2.g(wireFormat$FieldType, 1, key));
                n codedOutput = codedBuilderNewCodedBuilder.getCodedOutput();
                try {
                    Object key2 = entry.getKey();
                    Object value2 = entry.getValue();
                    l2.A(codedOutput, v56VarB.a, 1, key2);
                    l2.A(codedOutput, wireFormat$FieldType2, 2, value2);
                    ByteString byteStringBuild = codedBuilderNewCodedBuilder.build();
                    ((ysa) h5Var).getClass();
                    ((l5) obj2).b((i3 << 3) | 2, byteStringBuild);
                    it.remove();
                } catch (IOException e) {
                    kd4.k(e);
                    return null;
                }
            }
        }
        return obj2;
    }

    @Override // defpackage.n69
    public final void b(Object obj) {
        int[] iArr;
        int i2;
        int i3 = this.j;
        while (true) {
            iArr = this.f858i;
            i2 = this.k;
            if (i3 >= i2) {
                break;
            }
            long jW = w(iArr[i3]) & 1048575;
            Object objL = zva.c.l(jW, obj);
            if (objL != null) {
                zva.r(obj, jW, this.p.c(objL));
            }
            i3++;
        }
        int length = iArr.length;
        while (i2 < length) {
            this.m.a(iArr[i2], obj);
            i2++;
        }
        ((ysa) this.n).getClass();
        yz0.o(obj);
        throw null;
    }

    @Override // defpackage.n69
    public final Object c() {
        return this.l.a(this.e);
    }

    /* JADX WARN: Code duplicated, block: B:187:0x06af A[Catch: all -> 0x04c6, TRY_LEAVE, TryCatch #3 {all -> 0x04c6, blocks: (B:185:0x06aa, B:187:0x06af, B:196:0x06d0, B:197:0x06d5, B:134:0x03fc, B:136:0x0403, B:137:0x0414, B:138:0x0425, B:139:0x0436, B:140:0x0447, B:141:0x0458, B:142:0x0469, B:143:0x047b, B:144:0x048d, B:146:0x0499, B:149:0x04c9, B:150:0x04dd, B:151:0x04eb, B:153:0x04ef, B:155:0x04fb, B:156:0x0511, B:157:0x0529, B:158:0x053f, B:159:0x0558, B:160:0x056e, B:161:0x0584, B:163:0x0590, B:164:0x05bd, B:169:0x05dd, B:171:0x05ef, B:170:0x05e5, B:174:0x05fa, B:175:0x060e, B:176:0x0622, B:178:0x0633, B:179:0x063b, B:180:0x0651, B:181:0x0669, B:182:0x0680, B:183:0x0695), top: B:213:0x06aa }] */
    /* JADX WARN: Code duplicated, block: B:190:0x06b7 A[LOOP:3: B:189:0x06b5->B:190:0x06b7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:192:0x06c2 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:193:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:239:0x06d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x06b5 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.n69
    public final void d(Object obj, cn8 cn8Var, a2 a2Var) throws Throwable {
        Object obj2;
        Throwable th;
        int i2;
        a2 a2Var2;
        cn8 cn8Var2;
        a2 a2Var3;
        j4 j4Var = this;
        Object obj3 = obj;
        cn8 cn8Var3 = cn8Var;
        a2 a2Var4 = a2Var;
        a2Var4.getClass();
        h5 h5Var = j4Var.n;
        nh3 nh3Var = j4Var.o;
        int[] iArr = j4Var.f858i;
        int i3 = j4Var.k;
        int i4 = j4Var.j;
        Object objA = null;
        while (true) {
            try {
                int iO = cn8Var3.o();
                if (iO < j4Var.c || iO > j4Var.d) {
                    th = null;
                    i2 = -1;
                } else {
                    int[] iArr2 = j4Var.a;
                    int length = (iArr2.length / 3) - 1;
                    int i5 = 0;
                    while (true) {
                        if (i5 <= length) {
                            int i6 = (length + i5) >>> 1;
                            i2 = i6 * 3;
                            th = null;
                            int i7 = iArr2[i2];
                            if (iO != i7) {
                                if (iO < i7) {
                                    length = i6 - 1;
                                } else {
                                    i5 = i6 + 1;
                                }
                            }
                        } else {
                            th = null;
                            i2 = -1;
                        }
                    }
                }
                int i8 = i2;
                if (i8 < 0) {
                    if (iO == Integer.MAX_VALUE) {
                        while (i4 < i3) {
                            objA = j4Var.a(obj3, iArr[i4], objA, h5Var);
                            i4++;
                        }
                        if (objA == null) {
                            return;
                        }
                        ((ysa) h5Var).getClass();
                        throw yz0.d(obj3);
                    }
                    if (j4Var.f) {
                        nh3Var.a(a2Var4, j4Var.e, iO);
                    }
                    h5Var.getClass();
                    if (objA == null) {
                        yz0.o(obj3);
                        throw th;
                    }
                    if (!h5Var.a(objA, cn8Var3)) {
                        while (i4 < i3) {
                            objA = j4Var.a(obj3, iArr[i4], objA, h5Var);
                            i4++;
                        }
                        if (objA == null) {
                            return;
                        }
                        throw yz0.d(obj3);
                    }
                    j4Var = j4Var;
                    obj2 = obj3;
                    while (i4 < i3) {
                        objA = j4Var.a(obj2, iArr[i4], objA, h5Var);
                        i4++;
                    }
                    if (objA == null) {
                        throw th;
                    }
                    ((ysa) h5Var).getClass();
                    throw yz0.d(obj2);
                }
                int iW = j4Var.w(i8);
                int i9 = (267386880 & iW) >>> 20;
                iu5 iu5Var = j4Var.m;
                switch (i9) {
                    case 0:
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        j4Var = j4Var;
                        obj2 = obj3;
                        zva.o(obj2, o(iW), cn8Var2.readDouble());
                        j4Var.u(i8, obj2);
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 1:
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        j4Var = j4Var;
                        obj2 = obj3;
                        zva.p(obj2, o(iW), cn8Var2.readFloat());
                        j4Var.u(i8, obj2);
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 2:
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        j4Var = j4Var;
                        obj2 = obj3;
                        zva.c.s(obj2, o(iW), cn8Var2.u());
                        j4Var.u(i8, obj2);
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 3:
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        j4Var = j4Var;
                        obj2 = obj3;
                        zva.c.s(obj2, o(iW), cn8Var2.j());
                        j4Var.u(i8, obj2);
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 4:
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        j4Var = j4Var;
                        obj2 = obj3;
                        zva.q(cn8Var2.C(), o(iW), obj2);
                        j4Var.u(i8, obj2);
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 5:
                        a2Var2 = a2Var4;
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var;
                        zva.c.s(obj2, o(iW), cn8Var.v());
                        j4Var.u(i8, obj2);
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 6:
                        a2Var2 = a2Var4;
                        j4Var = j4Var;
                        obj2 = obj3;
                        zva.q(cn8Var.G(), o(iW), obj2);
                        j4Var.u(i8, obj2);
                        cn8Var2 = cn8Var;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 7:
                        a2Var2 = a2Var4;
                        j4Var = j4Var;
                        obj2 = obj3;
                        zva.k(obj2, o(iW), cn8Var.x());
                        j4Var.u(i8, obj2);
                        cn8Var2 = cn8Var;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 8:
                        a2Var2 = a2Var4;
                        j4Var = j4Var;
                        obj2 = obj3;
                        if ((iW & 536870912) != 0) {
                            try {
                                zva.r(obj2, iW & 1048575, cn8Var.K());
                            } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                                cn8Var2 = cn8Var;
                                try {
                                    h5Var.getClass();
                                    if (objA != null) {
                                        yz0.o(obj2);
                                        throw null;
                                    }
                                    if (!h5Var.a(objA, cn8Var2)) {
                                        while (i4 < i3) {
                                            objA = j4Var.a(obj2, iArr[i4], objA, h5Var);
                                            i4++;
                                        }
                                        if (objA == null) {
                                            return;
                                        }
                                        throw yz0.d(obj2);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                        } else {
                            zva.r(obj2, iW & 1048575, cn8Var.h());
                        }
                        j4Var.u(i8, obj2);
                        cn8Var2 = cn8Var;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 9:
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        j4Var = j4Var;
                        obj2 = obj3;
                        if (j4Var.j(i8, obj2)) {
                            Object objL = zva.c.l(o(iW), obj2);
                            Object objI = cn8Var2.I(j4Var.g(i8), a2Var2);
                            Charset charset = w3.a;
                            zva.r(obj2, o(iW), ((MessageLite) objL).toBuilder().mergeFrom((MessageLite) objI).buildPartial());
                        } else {
                            zva.r(obj2, o(iW), cn8Var2.I(j4Var.g(i8), a2Var2));
                            j4Var.u(i8, obj2);
                        }
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 10:
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        j4Var = j4Var;
                        obj2 = obj3;
                        zva.r(obj2, o(iW), cn8Var2.h());
                        j4Var.u(i8, obj2);
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 11:
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        j4Var = j4Var;
                        obj2 = obj3;
                        zva.q(cn8Var2.c(), o(iW), obj2);
                        j4Var.u(i8, obj2);
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 12:
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        j4Var = j4Var;
                        obj2 = obj3;
                        int iD = cn8Var2.d();
                        j4Var.f(i8);
                        zva.q(iD, o(iW), obj2);
                        j4Var.u(i8, obj2);
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 13:
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        j4Var = j4Var;
                        obj2 = obj3;
                        zva.q(cn8Var2.J(), o(iW), obj2);
                        j4Var.u(i8, obj2);
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 14:
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        j4Var = j4Var;
                        obj2 = obj3;
                        zva.c.s(obj2, o(iW), cn8Var2.b());
                        j4Var.u(i8, obj2);
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 15:
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        j4Var = j4Var;
                        obj2 = obj3;
                        zva.q(cn8Var2.e(), o(iW), obj2);
                        j4Var.u(i8, obj2);
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 16:
                        cn8Var2 = cn8Var3;
                        j4Var = j4Var;
                        obj2 = obj3;
                        try {
                            a2Var2 = a2Var;
                            try {
                                zva.c.s(obj2, o(iW), cn8Var2.H());
                                j4Var.u(i8, obj2);
                            } catch (InvalidProtocolBufferException.InvalidWireTypeException unused2) {
                                h5Var.getClass();
                                if (objA != null) {
                                    yz0.o(obj2);
                                    throw null;
                                }
                                if (!h5Var.a(objA, cn8Var2)) {
                                    while (i4 < i3) {
                                        objA = j4Var.a(obj2, iArr[i4], objA, h5Var);
                                        i4++;
                                    }
                                    if (objA == null) {
                                        return;
                                    }
                                    throw yz0.d(obj2);
                                }
                            }
                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused3) {
                            a2Var2 = a2Var;
                        }
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 17:
                        cn8Var2 = cn8Var3;
                        a2Var3 = a2Var4;
                        j4Var = j4Var;
                        obj2 = obj3;
                        if (j4Var.j(i8, obj2)) {
                            Object objL2 = zva.c.l(o(iW), obj2);
                            Object objG = cn8Var2.g(j4Var.g(i8), a2Var3);
                            Charset charset2 = w3.a;
                            zva.r(obj2, o(iW), ((MessageLite) objL2).toBuilder().mergeFrom((MessageLite) objG).buildPartial());
                        } else {
                            zva.r(obj2, o(iW), cn8Var2.g(j4Var.g(i8), a2Var3));
                            j4Var.u(i8, obj2);
                        }
                        a2Var2 = a2Var3;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 18:
                        cn8Var2 = cn8Var3;
                        a2Var3 = a2Var4;
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2.t(iu5Var.b(o(iW), obj2));
                        a2Var2 = a2Var3;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 19:
                        cn8Var2 = cn8Var3;
                        a2Var3 = a2Var4;
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2.q(iu5Var.b(o(iW), obj2));
                        a2Var2 = a2Var3;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 20:
                        cn8Var2 = cn8Var3;
                        a2Var3 = a2Var4;
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2.z(iu5Var.b(o(iW), obj2));
                        a2Var2 = a2Var3;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 21:
                        cn8Var2 = cn8Var3;
                        a2Var3 = a2Var4;
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2.y(iu5Var.b(o(iW), obj2));
                        a2Var2 = a2Var3;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 22:
                        cn8Var2 = cn8Var3;
                        a2Var3 = a2Var4;
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2.m(iu5Var.b(o(iW), obj2));
                        a2Var2 = a2Var3;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 23:
                        cn8Var2 = cn8Var3;
                        a2Var3 = a2Var4;
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2.D(iu5Var.b(o(iW), obj2));
                        a2Var2 = a2Var3;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 24:
                        cn8Var2 = cn8Var3;
                        a2Var3 = a2Var4;
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2.n(iu5Var.b(o(iW), obj2));
                        a2Var2 = a2Var3;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 25:
                        cn8Var2 = cn8Var3;
                        a2Var3 = a2Var4;
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2.f(iu5Var.b(o(iW), obj2));
                        a2Var2 = a2Var3;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 26:
                        cn8Var2 = cn8Var3;
                        a2Var3 = a2Var4;
                        j4Var = j4Var;
                        obj2 = obj3;
                        try {
                            j4Var.t(obj2, iW, cn8Var2);
                            a2Var2 = a2Var3;
                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused4) {
                            a2Var2 = a2Var3;
                            h5Var.getClass();
                            if (objA != null) {
                                yz0.o(obj2);
                                throw null;
                            }
                            if (!h5Var.a(objA, cn8Var2)) {
                                while (i4 < i3) {
                                    objA = j4Var.a(obj2, iArr[i4], objA, h5Var);
                                    i4++;
                                }
                                if (objA == null) {
                                    return;
                                }
                                throw yz0.d(obj2);
                            }
                        }
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 27:
                        try {
                            try {
                                j4Var.s(obj3, iW, cn8Var3, j4Var.g(i8), a2Var);
                                cn8Var2 = cn8Var3;
                                a2Var3 = a2Var;
                                j4Var = j4Var;
                                obj2 = obj3;
                                a2Var2 = a2Var3;
                            } catch (InvalidProtocolBufferException.InvalidWireTypeException unused5) {
                                a2Var2 = a2Var;
                                obj2 = obj3;
                                cn8Var2 = cn8Var3;
                                h5Var.getClass();
                                if (objA != null) {
                                    yz0.o(obj2);
                                    throw null;
                                }
                                if (!h5Var.a(objA, cn8Var2)) {
                                    while (i4 < i3) {
                                        objA = j4Var.a(obj2, iArr[i4], objA, h5Var);
                                        i4++;
                                    }
                                    if (objA == null) {
                                        return;
                                    }
                                    throw yz0.d(obj2);
                                }
                            }
                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused6) {
                            a2Var2 = a2Var;
                        }
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 28:
                        cn8Var3.s(iu5Var.b(o(iW), obj3));
                        a2Var2 = a2Var;
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 29:
                        cn8Var3.F(iu5Var.b(o(iW), obj3));
                        a2Var2 = a2Var;
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 30:
                        List listB = iu5Var.b(o(iW), obj3);
                        cn8Var3.A(listB);
                        j4Var.f(i8);
                        objA = s69.w(iO, listB, null, objA, h5Var);
                        a2Var2 = a2Var;
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 31:
                        cn8Var3.w(iu5Var.b(o(iW), obj3));
                        a2Var2 = a2Var;
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 32:
                        cn8Var3.l(iu5Var.b(o(iW), obj3));
                        a2Var2 = a2Var;
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 33:
                        cn8Var3.i(iu5Var.b(o(iW), obj3));
                        a2Var2 = a2Var;
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 34:
                        cn8Var3.a(iu5Var.b(o(iW), obj3));
                        a2Var2 = a2Var;
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 35:
                        cn8Var3.t(iu5Var.b(o(iW), obj3));
                        a2Var2 = a2Var;
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 36:
                        cn8Var3.q(iu5Var.b(o(iW), obj3));
                        a2Var2 = a2Var;
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 37:
                        cn8Var3.z(iu5Var.b(o(iW), obj3));
                        a2Var2 = a2Var;
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 38:
                        cn8Var3.y(iu5Var.b(o(iW), obj3));
                        a2Var2 = a2Var;
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 39:
                        cn8Var3.m(iu5Var.b(o(iW), obj3));
                        a2Var2 = a2Var;
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 40:
                        cn8Var3.D(iu5Var.b(o(iW), obj3));
                        a2Var2 = a2Var;
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 41:
                        cn8Var3.n(iu5Var.b(o(iW), obj3));
                        a2Var2 = a2Var;
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 42:
                        cn8Var3.f(iu5Var.b(o(iW), obj3));
                        a2Var2 = a2Var;
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 43:
                        cn8Var3.F(iu5Var.b(o(iW), obj3));
                        a2Var2 = a2Var;
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 44:
                        List listB2 = iu5Var.b(o(iW), obj3);
                        cn8Var3.A(listB2);
                        j4Var.f(i8);
                        objA = s69.w(iO, listB2, th, objA, h5Var);
                        a2Var2 = a2Var;
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 45:
                        cn8Var3.w(iu5Var.b(o(iW), obj3));
                        a2Var2 = a2Var;
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 46:
                        cn8Var3.l(iu5Var.b(o(iW), obj3));
                        a2Var2 = a2Var;
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 47:
                        cn8Var3.i(iu5Var.b(o(iW), obj3));
                        a2Var2 = a2Var;
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 48:
                        try {
                            cn8Var3.a(iu5Var.b(o(iW), obj3));
                            a2Var2 = a2Var;
                            j4Var = j4Var;
                            obj2 = obj3;
                            cn8Var2 = cn8Var3;
                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused7) {
                            a2Var2 = a2Var;
                            obj2 = obj3;
                            cn8Var2 = cn8Var3;
                            h5Var.getClass();
                            if (objA != null) {
                                yz0.o(obj2);
                                throw null;
                            }
                            if (!h5Var.a(objA, cn8Var2)) {
                                while (i4 < i3) {
                                    objA = j4Var.a(obj2, iArr[i4], objA, h5Var);
                                    i4++;
                                }
                                if (objA == null) {
                                    return;
                                }
                                throw yz0.d(obj2);
                            }
                        }
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 49:
                        try {
                            obj3 = obj;
                            try {
                                j4Var.r(obj3, o(iW), cn8Var, j4Var.g(i8), a2Var);
                                cn8Var3 = cn8Var;
                                a2Var2 = a2Var;
                                j4Var = j4Var;
                                obj2 = obj3;
                                cn8Var2 = cn8Var3;
                            } catch (InvalidProtocolBufferException.InvalidWireTypeException unused8) {
                                a2Var2 = a2Var;
                                j4Var = j4Var;
                                obj2 = obj3;
                                cn8Var2 = cn8Var;
                                h5Var.getClass();
                                if (objA != null) {
                                    yz0.o(obj2);
                                    throw null;
                                }
                                if (!h5Var.a(objA, cn8Var2)) {
                                    while (i4 < i3) {
                                        objA = j4Var.a(obj2, iArr[i4], objA, h5Var);
                                        i4++;
                                    }
                                    if (objA == null) {
                                        return;
                                    }
                                    throw yz0.d(obj2);
                                }
                            }
                            obj3 = obj2;
                            j4Var = j4Var;
                            a2Var4 = a2Var2;
                            cn8Var3 = cn8Var2;
                        } catch (Throwable th3) {
                            th = th3;
                            obj3 = obj;
                        }
                        break;
                    case 50:
                        try {
                            try {
                                j4Var.m(obj3, i8, j4Var.b[(i8 / 3) * 2], a2Var4, cn8Var3);
                                cn8Var2 = cn8Var;
                                a2Var2 = a2Var;
                                j4Var = j4Var;
                                obj2 = obj;
                            } catch (Throwable th4) {
                                th = th4;
                                j4Var = j4Var;
                                obj2 = obj;
                            }
                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused9) {
                            cn8Var2 = cn8Var;
                            a2Var2 = a2Var;
                            j4Var = j4Var;
                            obj2 = obj;
                            h5Var.getClass();
                            if (objA != null) {
                                yz0.o(obj2);
                                throw null;
                            }
                            if (!h5Var.a(objA, cn8Var2)) {
                                while (i4 < i3) {
                                    objA = j4Var.a(obj2, iArr[i4], objA, h5Var);
                                    i4++;
                                }
                                if (objA == null) {
                                    return;
                                }
                                throw yz0.d(obj2);
                            }
                        }
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 51:
                        zva.r(obj3, o(iW), Double.valueOf(cn8Var3.readDouble()));
                        j4Var.v(iO, i8, obj3);
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 52:
                        zva.r(obj3, o(iW), Float.valueOf(cn8Var3.readFloat()));
                        j4Var.v(iO, i8, obj3);
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 53:
                        zva.r(obj3, o(iW), Long.valueOf(cn8Var3.u()));
                        j4Var.v(iO, i8, obj3);
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 54:
                        zva.r(obj3, o(iW), Long.valueOf(cn8Var3.j()));
                        j4Var.v(iO, i8, obj3);
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 55:
                        zva.r(obj3, o(iW), Integer.valueOf(cn8Var3.C()));
                        j4Var.v(iO, i8, obj3);
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 56:
                        zva.r(obj3, o(iW), Long.valueOf(cn8Var3.v()));
                        j4Var.v(iO, i8, obj3);
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 57:
                        zva.r(obj3, o(iW), Integer.valueOf(cn8Var3.G()));
                        j4Var.v(iO, i8, obj3);
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 58:
                        zva.r(obj3, iW & 1048575, Boolean.valueOf(cn8Var3.x()));
                        j4Var.v(iO, i8, obj3);
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 59:
                        if ((iW & 536870912) != 0) {
                            zva.r(obj3, iW & 1048575, cn8Var3.K());
                        } else {
                            zva.r(obj3, iW & 1048575, cn8Var3.h());
                        }
                        j4Var.v(iO, i8, obj3);
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 60:
                        if (j4Var.k(iO, i8, obj3)) {
                            long j = iW & 1048575;
                            Object objL3 = zva.c.l(j, obj3);
                            Object objI2 = cn8Var3.I(j4Var.g(i8), a2Var4);
                            Charset charset3 = w3.a;
                            zva.r(obj3, j, ((MessageLite) objL3).toBuilder().mergeFrom((MessageLite) objI2).buildPartial());
                        } else {
                            zva.r(obj3, iW & 1048575, cn8Var3.I(j4Var.g(i8), a2Var4));
                            j4Var.u(i8, obj3);
                        }
                        j4Var.v(iO, i8, obj3);
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 61:
                        zva.r(obj3, iW & 1048575, cn8Var3.h());
                        j4Var.v(iO, i8, obj3);
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 62:
                        zva.r(obj3, iW & 1048575, Integer.valueOf(cn8Var3.c()));
                        j4Var.v(iO, i8, obj3);
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 63:
                        int iD2 = cn8Var3.d();
                        j4Var.f(i8);
                        zva.r(obj3, iW & 1048575, Integer.valueOf(iD2));
                        j4Var.v(iO, i8, obj3);
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 64:
                        zva.r(obj3, iW & 1048575, Integer.valueOf(cn8Var3.J()));
                        j4Var.v(iO, i8, obj3);
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 65:
                        zva.r(obj3, iW & 1048575, Long.valueOf(cn8Var3.b()));
                        j4Var.v(iO, i8, obj3);
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 66:
                        zva.r(obj3, iW & 1048575, Integer.valueOf(cn8Var3.e()));
                        j4Var.v(iO, i8, obj3);
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 67:
                        zva.r(obj3, iW & 1048575, Long.valueOf(cn8Var3.H()));
                        j4Var.v(iO, i8, obj3);
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    case 68:
                        zva.r(obj3, iW & 1048575, cn8Var3.g(j4Var.g(i8), a2Var4));
                        j4Var.v(iO, i8, obj3);
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                    default:
                        if (objA == null) {
                            try {
                                ((ysa) h5Var).getClass();
                                objA = l5.a();
                            } catch (InvalidProtocolBufferException.InvalidWireTypeException unused10) {
                                j4Var = j4Var;
                                obj2 = obj3;
                                cn8Var2 = cn8Var3;
                                a2Var2 = a2Var4;
                                h5Var.getClass();
                                if (objA != null) {
                                    yz0.o(obj2);
                                    throw null;
                                }
                                if (!h5Var.a(objA, cn8Var2)) {
                                    while (i4 < i3) {
                                        objA = j4Var.a(obj2, iArr[i4], objA, h5Var);
                                        i4++;
                                    }
                                    if (objA == null) {
                                        return;
                                    }
                                    throw yz0.d(obj2);
                                }
                            }
                        }
                        if (!h5Var.a(objA, cn8Var3)) {
                            while (i4 < i3) {
                                objA = j4Var.a(obj3, iArr[i4], objA, h5Var);
                                i4++;
                            }
                            if (objA == null) {
                                return;
                            }
                            throw yz0.d(obj3);
                        }
                        j4Var = j4Var;
                        obj2 = obj3;
                        cn8Var2 = cn8Var3;
                        a2Var2 = a2Var4;
                        obj3 = obj2;
                        j4Var = j4Var;
                        a2Var4 = a2Var2;
                        cn8Var3 = cn8Var2;
                        break;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    @Override // defpackage.n69
    public final int e(b bVar) {
        if (this.g) {
            i(bVar);
            throw null;
        }
        h(bVar);
        throw null;
    }

    public final y35 f(int i2) {
        return (y35) this.b[jl5.a(i2, 3, 2, 1)];
    }

    public final n69 g(int i2) {
        int i3 = (i2 / 3) * 2;
        Object[] objArr = this.b;
        n69 n69Var = (n69) objArr[i3];
        if (n69Var != null) {
            return n69Var;
        }
        n69 n69VarA = fb8.c.a((Class) objArr[i3 + 1]);
        objArr[i3] = n69VarA;
        return n69VarA;
    }

    public final void h(b bVar) {
        int i2;
        int i3;
        Unsafe unsafe = r;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i6 >= iArr.length) {
                ((ysa) this.n).getClass();
                yz0.o(bVar);
                throw null;
            }
            int iW = w(i6);
            int i8 = iArr[i6];
            int i9 = (267386880 & iW) >>> 20;
            boolean z = this.f857h;
            if (i9 <= 17) {
                i2 = iArr[i6 + 2];
                int i10 = i2 & i4;
                i3 = 1 << (i2 >>> 20);
                if (i10 != i5) {
                    i7 = unsafe.getInt(bVar, i10);
                    i5 = i10;
                }
            } else {
                i2 = (!z || i9 < FieldType.DOUBLE_LIST_PACKED.id() || i9 > FieldType.SINT64_LIST_PACKED.id()) ? 0 : iArr[i6 + 2] & i4;
                i3 = 0;
            }
            long j = iW & i4;
            switch (i9) {
                case 0:
                    if ((i7 & i3) != 0) {
                        Logger logger = n.a;
                    }
                    break;
                case 1:
                    if ((i7 & i3) != 0) {
                        Logger logger2 = n.a;
                    }
                    break;
                case 2:
                    if ((i7 & i3) != 0) {
                        unsafe.getLong(bVar, j);
                        Logger logger3 = n.a;
                    }
                    break;
                case 3:
                    if ((i7 & i3) != 0) {
                        unsafe.getLong(bVar, j);
                        Logger logger4 = n.a;
                    }
                    break;
                case 4:
                    if ((i7 & i3) != 0) {
                        unsafe.getInt(bVar, j);
                        Logger logger5 = n.a;
                    }
                    break;
                case 5:
                    if ((i7 & i3) != 0) {
                        Logger logger6 = n.a;
                    }
                    break;
                case 6:
                    if ((i7 & i3) != 0) {
                        Logger logger7 = n.a;
                    }
                    break;
                case 7:
                    if ((i7 & i3) != 0) {
                        Logger logger8 = n.a;
                    }
                    break;
                case 8:
                    if ((i7 & i3) != 0) {
                        Object object = unsafe.getObject(bVar, j);
                        if (object instanceof ByteString) {
                            Logger logger9 = n.a;
                            n.v(((ByteString) object).size());
                        } else {
                            n.r(i8, (String) object);
                        }
                    }
                    break;
                case 9:
                    if ((i7 & i3) != 0) {
                        s69.l(i8, unsafe.getObject(bVar, j), g(i6));
                    }
                    break;
                case 10:
                    if ((i7 & i3) != 0) {
                        n.d(i8, (ByteString) unsafe.getObject(bVar, j));
                    }
                    break;
                case 11:
                    if ((i7 & i3) != 0) {
                        unsafe.getInt(bVar, j);
                        Logger logger10 = n.a;
                    }
                    break;
                case 12:
                    if ((i7 & i3) != 0) {
                        unsafe.getInt(bVar, j);
                        Logger logger11 = n.a;
                    }
                    break;
                case 13:
                    if ((i7 & i3) != 0) {
                        Logger logger12 = n.a;
                    }
                    break;
                case 14:
                    if ((i7 & i3) != 0) {
                        Logger logger13 = n.a;
                    }
                    break;
                case 15:
                    if ((i7 & i3) != 0) {
                        unsafe.getInt(bVar, j);
                        Logger logger14 = n.a;
                    }
                    break;
                case 16:
                    if ((i7 & i3) != 0) {
                        unsafe.getLong(bVar, j);
                        Logger logger15 = n.a;
                    }
                    break;
                case 17:
                    if ((i7 & i3) != 0) {
                        n.k(i8, (MessageLite) unsafe.getObject(bVar, j), g(i6));
                    }
                    break;
                case 18:
                    s69.f(i8, (List) unsafe.getObject(bVar, j));
                    break;
                case 19:
                    s69.d(i8, (List) unsafe.getObject(bVar, j));
                    break;
                case 20:
                    s69.j(i8, (List) unsafe.getObject(bVar, j));
                    break;
                case 21:
                    s69.u(i8, (List) unsafe.getObject(bVar, j));
                    break;
                case 22:
                    s69.h(i8, (List) unsafe.getObject(bVar, j));
                    break;
                case 23:
                    s69.f(i8, (List) unsafe.getObject(bVar, j));
                    break;
                case 24:
                    s69.d(i8, (List) unsafe.getObject(bVar, j));
                    break;
                case 25:
                    List list = (List) unsafe.getObject(bVar, j);
                    Class cls = s69.a;
                    if (list.size() != 0) {
                        n.c(i8);
                    }
                    break;
                case 26:
                    s69.r(i8, (List) unsafe.getObject(bVar, j));
                    break;
                case 27:
                    s69.m(i8, (List) unsafe.getObject(bVar, j), g(i6));
                    break;
                case 28:
                    s69.a(i8, (List) unsafe.getObject(bVar, j));
                    break;
                case 29:
                    s69.s(i8, (List) unsafe.getObject(bVar, j));
                    break;
                case 30:
                    s69.b(i8, (List) unsafe.getObject(bVar, j));
                    break;
                case 31:
                    s69.d(i8, (List) unsafe.getObject(bVar, j));
                    break;
                case 32:
                    s69.f(i8, (List) unsafe.getObject(bVar, j));
                    break;
                case 33:
                    s69.n(i8, (List) unsafe.getObject(bVar, j));
                    break;
                case 34:
                    s69.p(i8, (List) unsafe.getObject(bVar, j));
                    break;
                case 35:
                    int iG = s69.g((List) unsafe.getObject(bVar, j));
                    if (iG > 0) {
                        if (z) {
                            unsafe.putInt(bVar, i2, iG);
                        }
                        Logger logger16 = n.a;
                    }
                    break;
                case 36:
                    int iE = s69.e((List) unsafe.getObject(bVar, j));
                    if (iE > 0) {
                        if (z) {
                            unsafe.putInt(bVar, i2, iE);
                        }
                        Logger logger17 = n.a;
                    }
                    break;
                case 37:
                    int iK = s69.k((List) unsafe.getObject(bVar, j));
                    if (iK > 0) {
                        if (z) {
                            unsafe.putInt(bVar, i2, iK);
                        }
                        Logger logger18 = n.a;
                    }
                    break;
                case 38:
                    int iV = s69.v((List) unsafe.getObject(bVar, j));
                    if (iV > 0) {
                        if (z) {
                            unsafe.putInt(bVar, i2, iV);
                        }
                        Logger logger19 = n.a;
                    }
                    break;
                case 39:
                    int i11 = s69.i((List) unsafe.getObject(bVar, j));
                    if (i11 > 0) {
                        if (z) {
                            unsafe.putInt(bVar, i2, i11);
                        }
                        Logger logger20 = n.a;
                    }
                    break;
                case 40:
                    int iG2 = s69.g((List) unsafe.getObject(bVar, j));
                    if (iG2 > 0) {
                        if (z) {
                            unsafe.putInt(bVar, i2, iG2);
                        }
                        Logger logger21 = n.a;
                    }
                    break;
                case 41:
                    int iE2 = s69.e((List) unsafe.getObject(bVar, j));
                    if (iE2 > 0) {
                        if (z) {
                            unsafe.putInt(bVar, i2, iE2);
                        }
                        Logger logger22 = n.a;
                    }
                    break;
                case 42:
                    List list2 = (List) unsafe.getObject(bVar, j);
                    Class cls2 = s69.a;
                    int size = list2.size();
                    if (size > 0) {
                        if (z) {
                            unsafe.putInt(bVar, i2, size);
                        }
                        Logger logger23 = n.a;
                    }
                    break;
                case 43:
                    int iT = s69.t((List) unsafe.getObject(bVar, j));
                    if (iT > 0) {
                        if (z) {
                            unsafe.putInt(bVar, i2, iT);
                        }
                        Logger logger24 = n.a;
                    }
                    break;
                case 44:
                    int iC = s69.c((List) unsafe.getObject(bVar, j));
                    if (iC > 0) {
                        if (z) {
                            unsafe.putInt(bVar, i2, iC);
                        }
                        Logger logger25 = n.a;
                    }
                    break;
                case 45:
                    int iE3 = s69.e((List) unsafe.getObject(bVar, j));
                    if (iE3 > 0) {
                        if (z) {
                            unsafe.putInt(bVar, i2, iE3);
                        }
                        Logger logger26 = n.a;
                    }
                    break;
                case 46:
                    int iG3 = s69.g((List) unsafe.getObject(bVar, j));
                    if (iG3 > 0) {
                        if (z) {
                            unsafe.putInt(bVar, i2, iG3);
                        }
                        Logger logger27 = n.a;
                    }
                    break;
                case 47:
                    int iO = s69.o((List) unsafe.getObject(bVar, j));
                    if (iO > 0) {
                        if (z) {
                            unsafe.putInt(bVar, i2, iO);
                        }
                        Logger logger28 = n.a;
                    }
                    break;
                case 48:
                    int iQ = s69.q((List) unsafe.getObject(bVar, j));
                    if (iQ > 0) {
                        if (z) {
                            unsafe.putInt(bVar, i2, iQ);
                        }
                        Logger logger29 = n.a;
                    }
                    break;
                case 49:
                    List list3 = (List) unsafe.getObject(bVar, j);
                    n69 n69VarG = g(i6);
                    Class cls3 = s69.a;
                    int size2 = list3.size();
                    if (size2 != 0) {
                        for (int i12 = 0; i12 < size2; i12++) {
                            n.k(i8, (MessageLite) list3.get(i12), n69VarG);
                        }
                    }
                    break;
                case 50:
                    this.p.d(i8, unsafe.getObject(bVar, j), this.b[(i6 / 3) * 2]);
                    break;
                case 51:
                    if (k(i8, i6, bVar)) {
                        Logger logger30 = n.a;
                    }
                    break;
                case 52:
                    if (k(i8, i6, bVar)) {
                        Logger logger31 = n.a;
                    }
                    break;
                case 53:
                    if (k(i8, i6, bVar)) {
                        q(bVar, j);
                        Logger logger32 = n.a;
                    }
                    break;
                case 54:
                    if (k(i8, i6, bVar)) {
                        q(bVar, j);
                        Logger logger33 = n.a;
                    }
                    break;
                case 55:
                    if (k(i8, i6, bVar)) {
                        p(bVar, j);
                        Logger logger34 = n.a;
                    }
                    break;
                case 56:
                    if (k(i8, i6, bVar)) {
                        Logger logger35 = n.a;
                    }
                    break;
                case 57:
                    if (k(i8, i6, bVar)) {
                        Logger logger36 = n.a;
                    }
                    break;
                case 58:
                    if (k(i8, i6, bVar)) {
                        Logger logger37 = n.a;
                    }
                    break;
                case 59:
                    if (k(i8, i6, bVar)) {
                        Object object2 = unsafe.getObject(bVar, j);
                        if (object2 instanceof ByteString) {
                            Logger logger38 = n.a;
                            n.v(((ByteString) object2).size());
                        } else {
                            n.r(i8, (String) object2);
                        }
                    }
                    break;
                case 60:
                    if (k(i8, i6, bVar)) {
                        s69.l(i8, unsafe.getObject(bVar, j), g(i6));
                    }
                    break;
                case 61:
                    if (k(i8, i6, bVar)) {
                        n.d(i8, (ByteString) unsafe.getObject(bVar, j));
                    }
                    break;
                case 62:
                    if (k(i8, i6, bVar)) {
                        p(bVar, j);
                        Logger logger39 = n.a;
                    }
                    break;
                case 63:
                    if (k(i8, i6, bVar)) {
                        p(bVar, j);
                        Logger logger40 = n.a;
                    }
                    break;
                case 64:
                    if (k(i8, i6, bVar)) {
                        Logger logger41 = n.a;
                    }
                    break;
                case 65:
                    if (k(i8, i6, bVar)) {
                        Logger logger42 = n.a;
                    }
                    break;
                case 66:
                    if (k(i8, i6, bVar)) {
                        p(bVar, j);
                        Logger logger43 = n.a;
                    }
                    break;
                case 67:
                    if (k(i8, i6, bVar)) {
                        q(bVar, j);
                        Logger logger44 = n.a;
                    }
                    break;
                case 68:
                    if (k(i8, i6, bVar)) {
                        n.k(i8, (MessageLite) unsafe.getObject(bVar, j), g(i6));
                    }
                    break;
            }
            i6 += 3;
            i4 = 1048575;
        }
    }

    public final void i(b bVar) {
        Unsafe unsafe = r;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                ((ysa) this.n).getClass();
                yz0.o(bVar);
                throw null;
            }
            int iW = w(i2);
            int i3 = (267386880 & iW) >>> 20;
            int i4 = iArr[i2];
            long j = iW & 1048575;
            int i5 = (i3 < FieldType.DOUBLE_LIST_PACKED.id() || i3 > FieldType.SINT64_LIST_PACKED.id()) ? 0 : iArr[i2 + 2] & 1048575;
            boolean z = this.f857h;
            switch (i3) {
                case 0:
                    if (j(i2, bVar)) {
                        Logger logger = n.a;
                    }
                    break;
                case 1:
                    if (j(i2, bVar)) {
                        Logger logger2 = n.a;
                    }
                    break;
                case 2:
                    if (j(i2, bVar)) {
                        zva.c.k(j, bVar);
                        Logger logger3 = n.a;
                    }
                    break;
                case 3:
                    if (j(i2, bVar)) {
                        zva.c.k(j, bVar);
                        Logger logger4 = n.a;
                    }
                    break;
                case 4:
                    if (j(i2, bVar)) {
                        zva.c.i(j, bVar);
                        Logger logger5 = n.a;
                    }
                    break;
                case 5:
                    if (j(i2, bVar)) {
                        Logger logger6 = n.a;
                    }
                    break;
                case 6:
                    if (j(i2, bVar)) {
                        Logger logger7 = n.a;
                    }
                    break;
                case 7:
                    if (j(i2, bVar)) {
                        Logger logger8 = n.a;
                    }
                    break;
                case 8:
                    if (j(i2, bVar)) {
                        Object objL = zva.c.l(j, bVar);
                        if (objL instanceof ByteString) {
                            Logger logger9 = n.a;
                            n.v(((ByteString) objL).size());
                        } else {
                            n.r(i4, (String) objL);
                        }
                    }
                    break;
                case 9:
                    if (j(i2, bVar)) {
                        s69.l(i4, zva.c.l(j, bVar), g(i2));
                    }
                    break;
                case 10:
                    if (j(i2, bVar)) {
                        n.d(i4, (ByteString) zva.c.l(j, bVar));
                    }
                    break;
                case 11:
                    if (j(i2, bVar)) {
                        zva.c.i(j, bVar);
                        Logger logger10 = n.a;
                    }
                    break;
                case 12:
                    if (j(i2, bVar)) {
                        zva.c.i(j, bVar);
                        Logger logger11 = n.a;
                    }
                    break;
                case 13:
                    if (j(i2, bVar)) {
                        Logger logger12 = n.a;
                    }
                    break;
                case 14:
                    if (j(i2, bVar)) {
                        Logger logger13 = n.a;
                    }
                    break;
                case 15:
                    if (j(i2, bVar)) {
                        zva.c.i(j, bVar);
                        Logger logger14 = n.a;
                    }
                    break;
                case 16:
                    if (j(i2, bVar)) {
                        zva.c.k(j, bVar);
                        Logger logger15 = n.a;
                    }
                    break;
                case 17:
                    if (j(i2, bVar)) {
                        n.k(i4, (MessageLite) zva.c.l(j, bVar), g(i2));
                    }
                    break;
                case 18:
                    s69.f(i4, l(bVar, j));
                    break;
                case 19:
                    s69.d(i4, l(bVar, j));
                    break;
                case 20:
                    s69.j(i4, l(bVar, j));
                    break;
                case 21:
                    s69.u(i4, l(bVar, j));
                    break;
                case 22:
                    s69.h(i4, l(bVar, j));
                    break;
                case 23:
                    s69.f(i4, l(bVar, j));
                    break;
                case 24:
                    s69.d(i4, l(bVar, j));
                    break;
                case 25:
                    List listL = l(bVar, j);
                    Class cls = s69.a;
                    if (listL.size() != 0) {
                        n.c(i4);
                    }
                    break;
                case 26:
                    s69.r(i4, l(bVar, j));
                    break;
                case 27:
                    s69.m(i4, l(bVar, j), g(i2));
                    break;
                case 28:
                    s69.a(i4, l(bVar, j));
                    break;
                case 29:
                    s69.s(i4, l(bVar, j));
                    break;
                case 30:
                    s69.b(i4, l(bVar, j));
                    break;
                case 31:
                    s69.d(i4, l(bVar, j));
                    break;
                case 32:
                    s69.f(i4, l(bVar, j));
                    break;
                case 33:
                    s69.n(i4, l(bVar, j));
                    break;
                case 34:
                    s69.p(i4, l(bVar, j));
                    break;
                case 35:
                    int iG = s69.g((List) unsafe.getObject(bVar, j));
                    if (iG > 0) {
                        if (z) {
                            unsafe.putInt(bVar, i5, iG);
                        }
                        Logger logger16 = n.a;
                    }
                    break;
                case 36:
                    int iE = s69.e((List) unsafe.getObject(bVar, j));
                    if (iE > 0) {
                        if (z) {
                            unsafe.putInt(bVar, i5, iE);
                        }
                        Logger logger17 = n.a;
                    }
                    break;
                case 37:
                    int iK = s69.k((List) unsafe.getObject(bVar, j));
                    if (iK > 0) {
                        if (z) {
                            unsafe.putInt(bVar, i5, iK);
                        }
                        Logger logger18 = n.a;
                    }
                    break;
                case 38:
                    int iV = s69.v((List) unsafe.getObject(bVar, j));
                    if (iV > 0) {
                        if (z) {
                            unsafe.putInt(bVar, i5, iV);
                        }
                        Logger logger19 = n.a;
                    }
                    break;
                case 39:
                    int i6 = s69.i((List) unsafe.getObject(bVar, j));
                    if (i6 > 0) {
                        if (z) {
                            unsafe.putInt(bVar, i5, i6);
                        }
                        Logger logger20 = n.a;
                    }
                    break;
                case 40:
                    int iG2 = s69.g((List) unsafe.getObject(bVar, j));
                    if (iG2 > 0) {
                        if (z) {
                            unsafe.putInt(bVar, i5, iG2);
                        }
                        Logger logger21 = n.a;
                    }
                    break;
                case 41:
                    int iE2 = s69.e((List) unsafe.getObject(bVar, j));
                    if (iE2 > 0) {
                        if (z) {
                            unsafe.putInt(bVar, i5, iE2);
                        }
                        Logger logger22 = n.a;
                    }
                    break;
                case 42:
                    List list = (List) unsafe.getObject(bVar, j);
                    Class cls2 = s69.a;
                    int size = list.size();
                    if (size > 0) {
                        if (z) {
                            unsafe.putInt(bVar, i5, size);
                        }
                        Logger logger23 = n.a;
                    }
                    break;
                case 43:
                    int iT = s69.t((List) unsafe.getObject(bVar, j));
                    if (iT > 0) {
                        if (z) {
                            unsafe.putInt(bVar, i5, iT);
                        }
                        Logger logger24 = n.a;
                    }
                    break;
                case 44:
                    int iC = s69.c((List) unsafe.getObject(bVar, j));
                    if (iC > 0) {
                        if (z) {
                            unsafe.putInt(bVar, i5, iC);
                        }
                        Logger logger25 = n.a;
                    }
                    break;
                case 45:
                    int iE3 = s69.e((List) unsafe.getObject(bVar, j));
                    if (iE3 > 0) {
                        if (z) {
                            unsafe.putInt(bVar, i5, iE3);
                        }
                        Logger logger26 = n.a;
                    }
                    break;
                case 46:
                    int iG3 = s69.g((List) unsafe.getObject(bVar, j));
                    if (iG3 > 0) {
                        if (z) {
                            unsafe.putInt(bVar, i5, iG3);
                        }
                        Logger logger27 = n.a;
                    }
                    break;
                case 47:
                    int iO = s69.o((List) unsafe.getObject(bVar, j));
                    if (iO > 0) {
                        if (z) {
                            unsafe.putInt(bVar, i5, iO);
                        }
                        Logger logger28 = n.a;
                    }
                    break;
                case 48:
                    int iQ = s69.q((List) unsafe.getObject(bVar, j));
                    if (iQ > 0) {
                        if (z) {
                            unsafe.putInt(bVar, i5, iQ);
                        }
                        Logger logger29 = n.a;
                    }
                    break;
                case 49:
                    List listL2 = l(bVar, j);
                    n69 n69VarG = g(i2);
                    Class cls3 = s69.a;
                    int size2 = listL2.size();
                    if (size2 != 0) {
                        for (int i7 = 0; i7 < size2; i7++) {
                            n.k(i4, (MessageLite) listL2.get(i7), n69VarG);
                        }
                    }
                    break;
                case 50:
                    this.p.d(i4, zva.c.l(j, bVar), this.b[(i2 / 3) * 2]);
                    break;
                case 51:
                    if (k(i4, i2, bVar)) {
                        Logger logger30 = n.a;
                    }
                    break;
                case 52:
                    if (k(i4, i2, bVar)) {
                        Logger logger31 = n.a;
                    }
                    break;
                case 53:
                    if (k(i4, i2, bVar)) {
                        q(bVar, j);
                        Logger logger32 = n.a;
                    }
                    break;
                case 54:
                    if (k(i4, i2, bVar)) {
                        q(bVar, j);
                        Logger logger33 = n.a;
                    }
                    break;
                case 55:
                    if (k(i4, i2, bVar)) {
                        p(bVar, j);
                        Logger logger34 = n.a;
                    }
                    break;
                case 56:
                    if (k(i4, i2, bVar)) {
                        Logger logger35 = n.a;
                    }
                    break;
                case 57:
                    if (k(i4, i2, bVar)) {
                        Logger logger36 = n.a;
                    }
                    break;
                case 58:
                    if (k(i4, i2, bVar)) {
                        Logger logger37 = n.a;
                    }
                    break;
                case 59:
                    if (k(i4, i2, bVar)) {
                        Object objL2 = zva.c.l(j, bVar);
                        if (objL2 instanceof ByteString) {
                            Logger logger38 = n.a;
                            n.v(((ByteString) objL2).size());
                        } else {
                            n.r(i4, (String) objL2);
                        }
                    }
                    break;
                case 60:
                    if (k(i4, i2, bVar)) {
                        s69.l(i4, zva.c.l(j, bVar), g(i2));
                    }
                    break;
                case 61:
                    if (k(i4, i2, bVar)) {
                        n.d(i4, (ByteString) zva.c.l(j, bVar));
                    }
                    break;
                case 62:
                    if (k(i4, i2, bVar)) {
                        p(bVar, j);
                        Logger logger39 = n.a;
                    }
                    break;
                case 63:
                    if (k(i4, i2, bVar)) {
                        p(bVar, j);
                        Logger logger40 = n.a;
                    }
                    break;
                case 64:
                    if (k(i4, i2, bVar)) {
                        Logger logger41 = n.a;
                    }
                    break;
                case 65:
                    if (k(i4, i2, bVar)) {
                        Logger logger42 = n.a;
                    }
                    break;
                case 66:
                    if (k(i4, i2, bVar)) {
                        p(bVar, j);
                        Logger logger43 = n.a;
                    }
                    break;
                case 67:
                    if (k(i4, i2, bVar)) {
                        q(bVar, j);
                        Logger logger44 = n.a;
                    }
                    break;
                case 68:
                    if (k(i4, i2, bVar)) {
                        n.k(i4, (MessageLite) zva.c.l(j, bVar), g(i2));
                    }
                    break;
            }
            i2 += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x010e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x010f A[RETURN] */
    public final boolean j(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = i3 & 1048575;
        if (j != 1048575) {
            if (((1 << (i3 >>> 20)) & zva.c.i(j, obj)) != 0) {
                return true;
            }
            return false;
        }
        int iW = w(i2);
        long j2 = iW & 1048575;
        switch ((iW & 267386880) >>> 20) {
            case 0:
                if (zva.c.g(j2, obj) != 0.0d) {
                    return true;
                }
                return false;
            case 1:
                if (zva.c.h(j2, obj) != 0.0f) {
                    return true;
                }
                return false;
            case 2:
                if (zva.c.k(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (zva.c.k(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (zva.c.i(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (zva.c.k(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (zva.c.i(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 7:
                return zva.c.d(j2, obj);
            case 8:
                Object objL = zva.c.l(j2, obj);
                if (objL instanceof String) {
                    return !((String) objL).isEmpty();
                }
                if (objL instanceof ByteString) {
                    return !ByteString.EMPTY.equals(objL);
                }
                gx8.c();
                return false;
            case 9:
                if (zva.c.l(j2, obj) != null) {
                    return true;
                }
                return false;
            case 10:
                return !ByteString.EMPTY.equals(zva.c.l(j2, obj));
            case 11:
                if (zva.c.i(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (zva.c.i(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (zva.c.i(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (zva.c.k(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (zva.c.i(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (zva.c.k(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (zva.c.l(j2, obj) != null) {
                    return true;
                }
                return false;
            default:
                gx8.c();
                return false;
        }
    }

    public final boolean k(int i2, int i3, Object obj) {
        return zva.c.i((long) (this.a[i3 + 2] & 1048575), obj) == i2;
    }

    public final void m(Object obj, int i2, Object obj2, a2 a2Var, cn8 cn8Var) {
        long jW = w(i2) & 1048575;
        Object objL = zva.c.l(jW, obj);
        c66 c66Var = this.p;
        if (objL == null) {
            objL = c66Var.f(obj2);
            zva.r(obj, jW, objL);
        } else if (c66Var.g(objL)) {
            Object objF = c66Var.f(obj2);
            c66Var.a(objF, objL);
            zva.r(obj, jW, objF);
            objL = objF;
        }
        cn8Var.r(c66Var.e(objL), c66Var.b(obj2), a2Var);
    }

    public final void r(Object obj, long j, cn8 cn8Var, n69 n69Var, a2 a2Var) {
        cn8Var.k(this.m.b(j, obj), n69Var, a2Var);
    }

    public final void s(Object obj, int i2, cn8 cn8Var, n69 n69Var, a2 a2Var) {
        cn8Var.E(this.m.b(i2 & 1048575, obj), n69Var, a2Var);
    }

    public final void t(Object obj, int i2, cn8 cn8Var) {
        boolean z = (536870912 & i2) != 0;
        iu5 iu5Var = this.m;
        if (z) {
            cn8Var.B(iu5Var.b(i2 & 1048575, obj));
        } else {
            cn8Var.p(iu5Var.b(i2 & 1048575, obj));
        }
    }

    public final void u(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        zva.q((1 << (i3 >>> 20)) | zva.c.i(j, obj), j, obj);
    }

    public final void v(int i2, int i3, Object obj) {
        zva.q(i2, this.a[i3 + 2] & 1048575, obj);
    }

    public final int w(int i2) {
        return this.a[i2 + 1];
    }
}
