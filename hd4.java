package defpackage;

import android.util.SparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class hd4 implements r53, s53 {
    public final /* synthetic */ int a;
    public final boolean b;
    public final boolean c;
    public long d;
    public final boolean[] e;
    public String f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f2932h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2933i;
    public final Object j;
    public final Object k;
    public final Object l;
    public final Object m;
    public Object n;
    public Object o;
    public final Object p;

    public hd4(na9 na9Var, boolean z, boolean z2) {
        this.a = 1;
        this.j = na9Var;
        this.b = z;
        this.c = z2;
        this.e = new boolean[3];
        this.k = new eu6(7, 1);
        this.l = new eu6(8, 1);
        this.m = new eu6(6, 1);
        this.f2932h = C.TIME_UNSET;
        this.p = new hl7();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0279  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.s53
    public void a(hl7 hl7Var) {
        int i2;
        byte[] bArr;
        int i3;
        int i4;
        long j;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z;
        eu6 eu6Var = (eu6) this.l;
        eu6 eu6Var2 = (eu6) this.k;
        eu6 eu6Var3 = (eu6) this.m;
        jna.i((dha) this.n);
        int i10 = iya.a;
        int i11 = hl7Var.b;
        int i12 = hl7Var.c;
        byte[] bArr2 = hl7Var.a;
        this.d += (long) hl7Var.a();
        ((dha) this.n).d(hl7Var.a(), hl7Var);
        while (true) {
            int iR = jna.r(bArr2, i11, i12, this.e);
            if (iR == i12) {
                e(bArr2, i11, i12);
                return;
            }
            int i13 = iR + 3;
            int i14 = bArr2[i13] & 31;
            int i15 = iR - i11;
            if (i15 > 0) {
                e(bArr2, i11, iR);
            }
            int i16 = i12 - iR;
            long j2 = this.d - ((long) i16);
            int i17 = i15 < 0 ? -i15 : 0;
            long j3 = this.f2932h;
            hl7 hl7Var2 = (hl7) this.p;
            if (!this.g || ((gd4) this.o).c) {
                eu6Var2.b(i17);
                eu6Var.b(i17);
                boolean z2 = this.g;
                boolean z3 = eu6Var2.d;
                if (z2) {
                    i2 = i12;
                    bArr = bArr2;
                    i3 = i13;
                    i4 = i14;
                    j = j2;
                    if (z3) {
                        pu6 pu6VarW = jna.W(3, eu6Var2.f, (byte[]) eu6Var2.e);
                        ((gd4) this.o).d.append(pu6VarW.d, pu6VarW);
                        eu6Var2.d();
                    } else if (eu6Var.d) {
                        b31 b31Var = new b31(4, eu6Var.f, 5, (byte[]) eu6Var.e);
                        int iM = b31Var.m();
                        int iM2 = b31Var.m();
                        b31Var.s();
                        ((gd4) this.o).e.append(iM, new nu6(iM, iM2, b31Var.h()));
                        eu6Var.d();
                    }
                } else if (z3 && eu6Var.d) {
                    ArrayList arrayList = new ArrayList();
                    i2 = i12;
                    arrayList.add(Arrays.copyOf((byte[]) eu6Var2.e, eu6Var2.f));
                    arrayList.add(Arrays.copyOf((byte[]) eu6Var.e, eu6Var.f));
                    bArr = bArr2;
                    pu6 pu6VarW2 = jna.W(3, eu6Var2.f, (byte[]) eu6Var2.e);
                    i3 = i13;
                    j = j2;
                    b31 b31Var2 = new b31(4, eu6Var.f, 5, (byte[]) eu6Var.e);
                    int iM3 = b31Var2.m();
                    int iM4 = b31Var2.m();
                    b31Var2.s();
                    nu6 nu6Var = new nu6(iM3, iM4, b31Var2.h());
                    String str = String.format("avc1.%02X%02X%02X", Integer.valueOf(pu6VarW2.a), Integer.valueOf(pu6VarW2.b), Integer.valueOf(pu6VarW2.c));
                    dha dhaVar = (dha) this.n;
                    nx3 nx3Var = new nx3();
                    i4 = i14;
                    nx3Var.a = this.f;
                    nx3Var.k = "video/avc";
                    nx3Var.f3762h = str;
                    nx3Var.p = pu6VarW2.e;
                    nx3Var.q = pu6VarW2.f;
                    nx3Var.t = pu6VarW2.g;
                    nx3Var.m = arrayList;
                    dhaVar.b(new ox3(nx3Var));
                    this.g = true;
                    ((gd4) this.o).d.append(pu6VarW2.d, pu6VarW2);
                    ((gd4) this.o).e.append(iM3, nu6Var);
                    eu6Var2.d();
                    eu6Var.d();
                } else {
                    i2 = i12;
                    bArr = bArr2;
                    i3 = i13;
                    i4 = i14;
                    j = j2;
                }
            } else {
                i2 = i12;
                bArr = bArr2;
                i3 = i13;
                i4 = i14;
                j = j2;
            }
            if (eu6Var3.b(i17)) {
                hl7Var2.y((byte[]) eu6Var3.e, jna.f0((byte[]) eu6Var3.e, eu6Var3.f));
                hl7Var2.A(4);
                e94.o(j3, hl7Var2, ((na9) this.j).c);
            }
            gd4 gd4Var = (gd4) this.o;
            boolean z4 = this.g;
            boolean z5 = this.f2933i;
            if (gd4Var.f2852i == 9) {
                if (!z4 && gd4Var.o) {
                    long j4 = gd4Var.j;
                    int i18 = i16 + ((int) (j - j4));
                    long j5 = gd4Var.q;
                    if (j5 != C.TIME_UNSET) {
                        gd4Var.a.c(j5, gd4Var.r ? 1 : 0, (int) (j4 - gd4Var.p), i18, null);
                    }
                }
                gd4Var.p = gd4Var.j;
                gd4Var.q = gd4Var.l;
                gd4Var.r = false;
                gd4Var.o = true;
            } else {
                if (gd4Var.c) {
                    ed4 ed4Var = gd4Var.n;
                    ed4 ed4Var2 = gd4Var.m;
                    if (ed4Var.a) {
                        if (ed4Var2.a) {
                            pu6 pu6Var = (pu6) ed4Var.p;
                            jna.i(pu6Var);
                            pu6 pu6Var2 = (pu6) ed4Var2.p;
                            jna.i(pu6Var2);
                            int i19 = pu6Var2.k;
                            if (ed4Var.e != ed4Var2.e || ed4Var.f != ed4Var2.f || ed4Var.g != ed4Var2.g || ((ed4Var.f2675h && ed4Var2.f2675h && ed4Var.f2676i != ed4Var2.f2676i) || (((i7 = ed4Var.c) != (i8 = ed4Var2.c) && (i7 == 0 || i8 == 0)) || (((i9 = pu6Var.k) == 0 && i19 == 0 && (ed4Var.l != ed4Var2.l || ed4Var.m != ed4Var2.m)) || ((i9 == 1 && i19 == 1 && (ed4Var.n != ed4Var2.n || ed4Var.o != ed4Var2.o)) || (z = ed4Var.j) != ed4Var2.j || (z && ed4Var.k != ed4Var2.k)))))) {
                            }
                        }
                        if (!z4) {
                        }
                        gd4Var.p = gd4Var.j;
                        gd4Var.q = gd4Var.l;
                        gd4Var.r = false;
                        gd4Var.o = true;
                    }
                }
                z5 = z5;
            }
            if (gd4Var.b) {
                ed4 ed4Var3 = gd4Var.n;
                z5 = ed4Var3.b && ((i6 = ed4Var3.d) == 7 || i6 == 2);
            }
            boolean z6 = gd4Var.r;
            int i20 = gd4Var.f2852i;
            boolean z7 = z6 | (i20 == 5 || (z5 && i20 == 1));
            gd4Var.r = z7;
            if (z7) {
                this.f2933i = false;
            }
            long j6 = this.f2932h;
            if (!this.g || ((gd4) this.o).c) {
                i5 = i4;
                eu6Var2.e(i5);
                eu6Var.e(i5);
            } else {
                i5 = i4;
            }
            eu6Var3.e(i5);
            gd4 gd4Var2 = (gd4) this.o;
            gd4Var2.f2852i = i5;
            gd4Var2.l = j6;
            gd4Var2.j = j;
            if ((gd4Var2.b && i5 == 1) || (gd4Var2.c && (i5 == 5 || i5 == 1 || i5 == 2))) {
                ed4 ed4Var4 = gd4Var2.m;
                gd4Var2.m = gd4Var2.n;
                gd4Var2.n = ed4Var4;
                ed4Var4.b = false;
                ed4Var4.a = false;
                gd4Var2.f2851h = 0;
                gd4Var2.k = true;
            }
            i12 = i2;
            bArr2 = bArr;
            i11 = i3;
        }
    }

    @Override // defpackage.r53, defpackage.s53
    public final void b(int i2, long j) {
        switch (this.a) {
            case 0:
                this.f2932h = j;
                this.f2933i = ((i2 & 2) != 0) | this.f2933i;
                break;
            default:
                if (j != C.TIME_UNSET) {
                    this.f2932h = j;
                }
                this.f2933i = ((i2 & 2) != 0) | this.f2933i;
                break;
        }
    }

    @Override // defpackage.s53
    public void c(gi3 gi3Var, fla flaVar) {
        flaVar.d();
        flaVar.e();
        this.f = (String) flaVar.f;
        flaVar.e();
        dha dhaVarMo564track = gi3Var.mo564track(flaVar.e, 2);
        this.n = dhaVarMo564track;
        this.o = new gd4(dhaVarMo564track, this.b, this.c);
        ((na9) this.j).b(gi3Var, flaVar);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0294  */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x022b  */
    /* JADX WARN: Code duplicated, block: B:74:0x022d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0243  */
    /* JADX WARN: Code duplicated, block: B:81:0x024a  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void d(long j, int i2, int i3, long j2) {
        long j3;
        int i4;
        long j4;
        long j5;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z5;
        gl7 gl7Var = (gl7) this.p;
        eu6 eu6Var = (eu6) this.m;
        cy0 cy0Var = (cy0) ((rl7) this.j).d;
        eu6 eu6Var2 = (eu6) this.k;
        eu6 eu6Var3 = (eu6) this.l;
        if (!this.g || ((fd4) this.o).c) {
            eu6Var2.b(i3);
            eu6Var3.b(i3);
            boolean z6 = this.g;
            boolean z7 = eu6Var2.d;
            if (z6) {
                if (z7) {
                    ou6 ou6VarK = ofa.K(3, eu6Var2.f, (byte[]) eu6Var2.e);
                    int i9 = ou6VarK.s;
                    cy0Var.getClass();
                    bxb.m(i9 >= 0);
                    cy0Var.a = i9;
                    cy0Var.c(i9);
                    ((fd4) this.o).d.append(ou6VarK.d, ou6VarK);
                    eu6Var2.d();
                } else if (eu6Var3.d) {
                    b31 b31Var = new b31(4, eu6Var3.f, 4, (byte[]) eu6Var3.e);
                    int iM = b31Var.m();
                    int iM2 = b31Var.m();
                    b31Var.s();
                    ((fd4) this.o).e.append(iM, new mu6(iM, iM2, b31Var.h()));
                    eu6Var3.d();
                }
            } else if (z7 && eu6Var3.d) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf((byte[]) eu6Var2.e, eu6Var2.f));
                arrayList.add(Arrays.copyOf((byte[]) eu6Var3.e, eu6Var3.f));
                ou6 ou6VarK2 = ofa.K(3, eu6Var2.f, (byte[]) eu6Var2.e);
                int i10 = ou6VarK2.s;
                b31 b31Var2 = new b31(4, eu6Var3.f, 4, (byte[]) eu6Var3.e);
                int iM3 = b31Var2.m();
                int iM4 = b31Var2.m();
                b31Var2.s();
                mu6 mu6Var = new mu6(iM3, iM4, b31Var2.h());
                int i11 = ou6VarK2.a;
                int i12 = ou6VarK2.b;
                int i13 = ou6VarK2.c;
                byte[] bArr = wb1.a;
                String str = String.format("avc1.%02X%02X%02X", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
                cha chaVar = (cha) this.n;
                mx3 mx3Var = new mx3();
                mx3Var.a = this.f;
                mx3Var.l = rk6.p("video/mp2t");
                mx3Var.m = rk6.p("video/avc");
                mx3Var.j = str;
                mx3Var.t = ou6VarK2.e;
                mx3Var.u = ou6VarK2.f;
                mx3Var.A = new pd1(ou6VarK2.p, ou6VarK2.q, ou6VarK2.r, ou6VarK2.f3845h + 8, ou6VarK2.f3846i + 8, null);
                mx3Var.x = ou6VarK2.g;
                mx3Var.p = arrayList;
                mx3Var.o = i10;
                dv9.t(mx3Var, chaVar);
                this.g = true;
                cy0Var.getClass();
                bxb.m(i10 >= 0);
                cy0Var.a = i10;
                cy0Var.c(i10);
                ((fd4) this.o).d.append(ou6VarK2.d, ou6VarK2);
                ((fd4) this.o).e.append(iM3, mu6Var);
                eu6Var2.d();
                eu6Var3.d();
            }
        }
        if (eu6Var.b(i3)) {
            gl7Var.D((byte[]) eu6Var.e, ofa.f0((byte[]) eu6Var.e, eu6Var.f));
            gl7Var.F(4);
            cy0Var.a(j2, gl7Var);
        }
        fd4 fd4Var = (fd4) this.o;
        boolean z8 = this.g;
        if (fd4Var.f2759i == 9) {
            if (z8 && fd4Var.o) {
                j3 = fd4Var.j;
                i4 = i2 + ((int) (j - j3));
                j4 = fd4Var.q;
                if (j4 != C.TIME_UNSET) {
                    j5 = fd4Var.p;
                    if (j3 != j5) {
                        fd4Var.a.c(j4, fd4Var.r ? 1 : 0, (int) (j3 - j5), i4, null);
                    }
                }
            }
            fd4Var.p = fd4Var.j;
            fd4Var.q = fd4Var.l;
            fd4Var.r = false;
            fd4Var.o = true;
        } else if (fd4Var.c) {
            ed4 ed4Var = fd4Var.n;
            ed4 ed4Var2 = fd4Var.m;
            if (ed4Var.a) {
                if (ed4Var2.a) {
                    ou6 ou6Var = (ou6) ed4Var.p;
                    bxb.n(ou6Var);
                    ou6 ou6Var2 = (ou6) ed4Var2.p;
                    bxb.n(ou6Var2);
                    int i14 = ou6Var2.m;
                    if (ed4Var.e != ed4Var2.e || ed4Var.f != ed4Var2.f || ed4Var.g != ed4Var2.g || ((ed4Var.f2675h && ed4Var2.f2675h && ed4Var.f2676i != ed4Var2.f2676i) || (((i6 = ed4Var.c) != (i7 = ed4Var2.c) && (i6 == 0 || i7 == 0)) || (((i8 = ou6Var.m) == 0 && i14 == 0 && (ed4Var.l != ed4Var2.l || ed4Var.m != ed4Var2.m)) || ((i8 == 1 && i14 == 1 && (ed4Var.n != ed4Var2.n || ed4Var.o != ed4Var2.o)) || (z5 = ed4Var.j) != ed4Var2.j || (z5 && ed4Var.k != ed4Var2.k)))))) {
                        if (z8) {
                            j3 = fd4Var.j;
                            i4 = i2 + ((int) (j - j3));
                            j4 = fd4Var.q;
                            if (j4 != C.TIME_UNSET) {
                                j5 = fd4Var.p;
                                if (j3 != j5) {
                                    fd4Var.a.c(j4, fd4Var.r ? 1 : 0, (int) (j3 - j5), i4, null);
                                }
                            }
                        }
                        fd4Var.p = fd4Var.j;
                        fd4Var.q = fd4Var.l;
                        fd4Var.r = false;
                        fd4Var.o = true;
                    }
                } else {
                    if (z8) {
                        j3 = fd4Var.j;
                        i4 = i2 + ((int) (j - j3));
                        j4 = fd4Var.q;
                        if (j4 != C.TIME_UNSET) {
                            j5 = fd4Var.p;
                            if (j3 != j5) {
                                fd4Var.a.c(j4, fd4Var.r ? 1 : 0, (int) (j3 - j5), i4, null);
                            }
                        }
                    }
                    fd4Var.p = fd4Var.j;
                    fd4Var.q = fd4Var.l;
                    fd4Var.r = false;
                    fd4Var.o = true;
                }
            }
        }
        if (fd4Var.b) {
            ed4 ed4Var3 = fd4Var.n;
            z = ed4Var3.b && ((i5 = ed4Var3.d) == 7 || i5 == 2);
        } else {
            z = fd4Var.s;
        }
        boolean z9 = fd4Var.r;
        int i15 = fd4Var.f2759i;
        if (i15 != 5) {
            if (z) {
                z2 = true;
                if (i15 == 1) {
                }
                z4 = z9 | z3;
                fd4Var.r = z4;
                fd4Var.f2759i = 24;
                if (z4) {
                    this.f2933i = false;
                }
            }
            z3 = false;
            z4 = z9 | z3;
            fd4Var.r = z4;
            fd4Var.f2759i = 24;
            if (z4) {
                this.f2933i = false;
            }
        }
        z2 = true;
        z3 = z2;
        z4 = z9 | z3;
        fd4Var.r = z4;
        fd4Var.f2759i = 24;
        if (z4) {
            this.f2933i = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:153:0x029d  */
    /* JADX WARN: Code duplicated, block: B:154:0x029f  */
    /* JADX WARN: Code duplicated, block: B:156:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:159:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:160:0x02af  */
    /* JADX WARN: Code duplicated, block: B:163:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:166:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:175:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:176:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:192:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:58:0x0113  */
    /* JADX WARN: Code duplicated, block: B:59:0x0115  */
    /* JADX WARN: Code duplicated, block: B:61:0x0118  */
    /* JADX WARN: Code duplicated, block: B:64:0x0120  */
    /* JADX WARN: Code duplicated, block: B:65:0x0125  */
    /* JADX WARN: Code duplicated, block: B:68:0x012a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0132  */
    /* JADX WARN: Code duplicated, block: B:80:0x0148  */
    /* JADX WARN: Code duplicated, block: B:81:0x014a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0173  */
    public final void e(byte[] bArr, int i2, int i3) {
        boolean z;
        boolean zH;
        boolean zH2;
        boolean z2;
        int iM;
        int i4;
        int iN;
        int i5;
        int i6;
        int iN2;
        boolean zH3;
        boolean zH4;
        boolean z3;
        boolean z4;
        int iM2;
        int i7;
        int iN3;
        int i8;
        int i9;
        int iN4;
        int i10 = this.a;
        Object obj = this.m;
        Object obj2 = this.l;
        Object obj3 = this.k;
        switch (i10) {
            case 0:
                if (!this.g || ((fd4) this.o).c) {
                    ((eu6) obj3).a(bArr, i2, i3);
                    ((eu6) obj2).a(bArr, i2, i3);
                }
                ((eu6) obj).a(bArr, i2, i3);
                fd4 fd4Var = (fd4) this.o;
                SparseArray sparseArray = fd4Var.e;
                b31 b31Var = fd4Var.f;
                if (fd4Var.k) {
                    int i11 = i3 - i2;
                    byte[] bArr2 = fd4Var.g;
                    int length = bArr2.length;
                    int i12 = fd4Var.f2758h + i11;
                    if (length < i12) {
                        fd4Var.g = Arrays.copyOf(bArr2, i12 * 2);
                    }
                    System.arraycopy(bArr, i2, fd4Var.g, fd4Var.f2758h, i11);
                    int i13 = fd4Var.f2758h + i11;
                    fd4Var.f2758h = i13;
                    b31Var.d = fd4Var.g;
                    b31Var.c = 0;
                    b31Var.b = i13;
                    b31Var.e = 0;
                    b31Var.a();
                    if (b31Var.d(8)) {
                        b31Var.s();
                        int i14 = b31Var.i(2);
                        b31Var.t(5);
                        if (b31Var.e()) {
                            b31Var.m();
                            if (b31Var.e()) {
                                int iM3 = b31Var.m();
                                if (!fd4Var.c) {
                                    fd4Var.k = false;
                                    ed4 ed4Var = fd4Var.n;
                                    ed4Var.d = iM3;
                                    ed4Var.b = true;
                                    break;
                                } else if (b31Var.e()) {
                                    int iM4 = b31Var.m();
                                    if (sparseArray.indexOfKey(iM4) >= 0) {
                                        mu6 mu6Var = (mu6) sparseArray.get(iM4);
                                        SparseArray sparseArray2 = fd4Var.d;
                                        int i15 = mu6Var.a;
                                        boolean z5 = mu6Var.b;
                                        ou6 ou6Var = (ou6) sparseArray2.get(i15);
                                        boolean z6 = ou6Var.j;
                                        int i16 = ou6Var.n;
                                        int i17 = ou6Var.l;
                                        if (z6) {
                                            if (b31Var.d(2)) {
                                                b31Var.t(2);
                                            }
                                        }
                                        if (b31Var.d(i17)) {
                                            int i18 = b31Var.i(i17);
                                            if (!ou6Var.k) {
                                                if (b31Var.d(1)) {
                                                    zH = b31Var.h();
                                                    if (!zH) {
                                                        z = false;
                                                    } else if (b31Var.d(1)) {
                                                        zH2 = b31Var.h();
                                                        z = true;
                                                    }
                                                    if (fd4Var.f2759i == 5) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    if (z2) {
                                                        iM = 0;
                                                    } else if (!b31Var.e()) {
                                                        iM = b31Var.m();
                                                    }
                                                    i4 = ou6Var.m;
                                                    if (i4 == 0) {
                                                        if (i4 != 1 && !ou6Var.o) {
                                                            if (b31Var.e()) {
                                                                int iN5 = b31Var.n();
                                                                if (!z5 || zH) {
                                                                    i5 = iN5;
                                                                    iN = 0;
                                                                } else if (b31Var.e()) {
                                                                    iN2 = b31Var.n();
                                                                    i5 = iN5;
                                                                    iN = 0;
                                                                    i6 = 0;
                                                                }
                                                                ed4 ed4Var2 = fd4Var.n;
                                                                ed4Var2.p = ou6Var;
                                                                ed4Var2.c = i14;
                                                                ed4Var2.d = iM3;
                                                                ed4Var2.e = i18;
                                                                ed4Var2.f = iM4;
                                                                ed4Var2.g = zH;
                                                                ed4Var2.f2675h = z;
                                                                ed4Var2.f2676i = zH2;
                                                                ed4Var2.j = z2;
                                                                ed4Var2.k = iM;
                                                                ed4Var2.l = i6;
                                                                ed4Var2.m = iN;
                                                                ed4Var2.n = i5;
                                                                ed4Var2.o = iN2;
                                                                ed4Var2.a = true;
                                                                ed4Var2.b = true;
                                                                fd4Var.k = false;
                                                                break;
                                                            }
                                                        } else {
                                                            iN = 0;
                                                            i5 = 0;
                                                        }
                                                        i6 = 0;
                                                    } else if (!b31Var.d(i16)) {
                                                        i6 = b31Var.i(i16);
                                                        if (z5 || zH) {
                                                            iN = 0;
                                                        } else if (b31Var.e()) {
                                                            iN = b31Var.n();
                                                        }
                                                        i5 = 0;
                                                    }
                                                    iN2 = 0;
                                                    ed4 ed4Var3 = fd4Var.n;
                                                    ed4Var3.p = ou6Var;
                                                    ed4Var3.c = i14;
                                                    ed4Var3.d = iM3;
                                                    ed4Var3.e = i18;
                                                    ed4Var3.f = iM4;
                                                    ed4Var3.g = zH;
                                                    ed4Var3.f2675h = z;
                                                    ed4Var3.f2676i = zH2;
                                                    ed4Var3.j = z2;
                                                    ed4Var3.k = iM;
                                                    ed4Var3.l = i6;
                                                    ed4Var3.m = iN;
                                                    ed4Var3.n = i5;
                                                    ed4Var3.o = iN2;
                                                    ed4Var3.a = true;
                                                    ed4Var3.b = true;
                                                    fd4Var.k = false;
                                                    break;
                                                }
                                            } else {
                                                z = false;
                                                zH = false;
                                            }
                                            zH2 = false;
                                            if (fd4Var.f2759i == 5) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            if (z2) {
                                                iM = 0;
                                            } else if (!b31Var.e()) {
                                                iM = b31Var.m();
                                            }
                                            i4 = ou6Var.m;
                                            if (i4 == 0) {
                                                if (i4 != 1) {
                                                    iN = 0;
                                                    i5 = 0;
                                                    i6 = 0;
                                                } else {
                                                    iN = 0;
                                                    i5 = 0;
                                                    i6 = 0;
                                                }
                                                ed4 ed4Var4 = fd4Var.n;
                                                ed4Var4.p = ou6Var;
                                                ed4Var4.c = i14;
                                                ed4Var4.d = iM3;
                                                ed4Var4.e = i18;
                                                ed4Var4.f = iM4;
                                                ed4Var4.g = zH;
                                                ed4Var4.f2675h = z;
                                                ed4Var4.f2676i = zH2;
                                                ed4Var4.j = z2;
                                                ed4Var4.k = iM;
                                                ed4Var4.l = i6;
                                                ed4Var4.m = iN;
                                                ed4Var4.n = i5;
                                                ed4Var4.o = iN2;
                                                ed4Var4.a = true;
                                                ed4Var4.b = true;
                                                fd4Var.k = false;
                                                break;
                                            } else if (!b31Var.d(i16)) {
                                                i6 = b31Var.i(i16);
                                                if (z5) {
                                                    iN = 0;
                                                } else {
                                                    iN = 0;
                                                }
                                                i5 = 0;
                                            }
                                            iN2 = 0;
                                            ed4 ed4Var5 = fd4Var.n;
                                            ed4Var5.p = ou6Var;
                                            ed4Var5.c = i14;
                                            ed4Var5.d = iM3;
                                            ed4Var5.e = i18;
                                            ed4Var5.f = iM4;
                                            ed4Var5.g = zH;
                                            ed4Var5.f2675h = z;
                                            ed4Var5.f2676i = zH2;
                                            ed4Var5.j = z2;
                                            ed4Var5.k = iM;
                                            ed4Var5.l = i6;
                                            ed4Var5.m = iN;
                                            ed4Var5.n = i5;
                                            ed4Var5.o = iN2;
                                            ed4Var5.a = true;
                                            ed4Var5.b = true;
                                            fd4Var.k = false;
                                            break;
                                        }
                                    } else {
                                        fd4Var.k = false;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            default:
                if (!this.g || ((gd4) this.o).c) {
                    ((eu6) obj3).a(bArr, i2, i3);
                    ((eu6) obj2).a(bArr, i2, i3);
                }
                ((eu6) obj).a(bArr, i2, i3);
                gd4 gd4Var = (gd4) this.o;
                SparseArray sparseArray3 = gd4Var.e;
                b31 b31Var2 = gd4Var.f;
                if (gd4Var.k) {
                    int i19 = i3 - i2;
                    byte[] bArr3 = gd4Var.g;
                    int length2 = bArr3.length;
                    int i20 = gd4Var.f2851h + i19;
                    if (length2 < i20) {
                        gd4Var.g = Arrays.copyOf(bArr3, i20 * 2);
                    }
                    System.arraycopy(bArr, i2, gd4Var.g, gd4Var.f2851h, i19);
                    int i21 = gd4Var.f2851h + i19;
                    gd4Var.f2851h = i21;
                    b31Var2.d = gd4Var.g;
                    b31Var2.c = 0;
                    b31Var2.b = i21;
                    b31Var2.e = 0;
                    b31Var2.a();
                    if (b31Var2.d(8)) {
                        b31Var2.s();
                        int i22 = b31Var2.i(2);
                        b31Var2.t(5);
                        if (b31Var2.e()) {
                            b31Var2.m();
                            if (b31Var2.e()) {
                                int iM5 = b31Var2.m();
                                if (!gd4Var.c) {
                                    gd4Var.k = false;
                                    ed4 ed4Var6 = gd4Var.n;
                                    ed4Var6.d = iM5;
                                    ed4Var6.b = true;
                                    break;
                                } else if (b31Var2.e()) {
                                    int iM6 = b31Var2.m();
                                    if (sparseArray3.indexOfKey(iM6) >= 0) {
                                        nu6 nu6Var = (nu6) sparseArray3.get(iM6);
                                        SparseArray sparseArray4 = gd4Var.d;
                                        int i23 = nu6Var.a;
                                        boolean z7 = nu6Var.b;
                                        pu6 pu6Var = (pu6) sparseArray4.get(i23);
                                        boolean z8 = pu6Var.f3912h;
                                        int i24 = pu6Var.l;
                                        int i25 = pu6Var.j;
                                        if (z8) {
                                            if (b31Var2.d(2)) {
                                                b31Var2.t(2);
                                            }
                                        }
                                        if (b31Var2.d(i25)) {
                                            int i26 = b31Var2.i(i25);
                                            if (!pu6Var.f3913i) {
                                                if (b31Var2.d(1)) {
                                                    zH3 = b31Var2.h();
                                                    if (!zH3) {
                                                        zH4 = false;
                                                    } else if (b31Var2.d(1)) {
                                                        zH4 = b31Var2.h();
                                                        z3 = true;
                                                    }
                                                    if (gd4Var.f2852i == 5) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                    if (z4) {
                                                        iM2 = 0;
                                                    } else if (!b31Var2.e()) {
                                                        iM2 = b31Var2.m();
                                                    }
                                                    i7 = pu6Var.k;
                                                    if (i7 == 0) {
                                                        if (i7 != 1 && !pu6Var.m) {
                                                            if (b31Var2.e()) {
                                                                int iN6 = b31Var2.n();
                                                                if (!z7 || zH3) {
                                                                    i8 = iN6;
                                                                    iN3 = 0;
                                                                } else if (b31Var2.e()) {
                                                                    iN4 = b31Var2.n();
                                                                    i8 = iN6;
                                                                    iN3 = 0;
                                                                    i9 = 0;
                                                                }
                                                                ed4 ed4Var7 = gd4Var.n;
                                                                ed4Var7.p = pu6Var;
                                                                ed4Var7.c = i22;
                                                                ed4Var7.d = iM5;
                                                                ed4Var7.e = i26;
                                                                ed4Var7.f = iM6;
                                                                ed4Var7.g = zH3;
                                                                ed4Var7.f2675h = z3;
                                                                ed4Var7.f2676i = zH4;
                                                                ed4Var7.j = z4;
                                                                ed4Var7.k = iM2;
                                                                ed4Var7.l = i9;
                                                                ed4Var7.m = iN3;
                                                                ed4Var7.n = i8;
                                                                ed4Var7.o = iN4;
                                                                ed4Var7.a = true;
                                                                ed4Var7.b = true;
                                                                gd4Var.k = false;
                                                                break;
                                                            }
                                                        } else {
                                                            iN3 = 0;
                                                            i8 = 0;
                                                        }
                                                        i9 = 0;
                                                    } else if (!b31Var2.d(i24)) {
                                                        i9 = b31Var2.i(i24);
                                                        if (z7 || zH3) {
                                                            iN3 = 0;
                                                        } else if (b31Var2.e()) {
                                                            iN3 = b31Var2.n();
                                                        }
                                                        i8 = 0;
                                                    }
                                                    iN4 = 0;
                                                    ed4 ed4Var8 = gd4Var.n;
                                                    ed4Var8.p = pu6Var;
                                                    ed4Var8.c = i22;
                                                    ed4Var8.d = iM5;
                                                    ed4Var8.e = i26;
                                                    ed4Var8.f = iM6;
                                                    ed4Var8.g = zH3;
                                                    ed4Var8.f2675h = z3;
                                                    ed4Var8.f2676i = zH4;
                                                    ed4Var8.j = z4;
                                                    ed4Var8.k = iM2;
                                                    ed4Var8.l = i9;
                                                    ed4Var8.m = iN3;
                                                    ed4Var8.n = i8;
                                                    ed4Var8.o = iN4;
                                                    ed4Var8.a = true;
                                                    ed4Var8.b = true;
                                                    gd4Var.k = false;
                                                    break;
                                                }
                                            } else {
                                                zH3 = false;
                                                zH4 = false;
                                            }
                                            z3 = zH4;
                                            if (gd4Var.f2852i == 5) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            if (z4) {
                                                iM2 = 0;
                                            } else if (!b31Var2.e()) {
                                                iM2 = b31Var2.m();
                                            }
                                            i7 = pu6Var.k;
                                            if (i7 == 0) {
                                                if (i7 != 1) {
                                                    iN3 = 0;
                                                    i8 = 0;
                                                    i9 = 0;
                                                } else {
                                                    iN3 = 0;
                                                    i8 = 0;
                                                    i9 = 0;
                                                }
                                                ed4 ed4Var9 = gd4Var.n;
                                                ed4Var9.p = pu6Var;
                                                ed4Var9.c = i22;
                                                ed4Var9.d = iM5;
                                                ed4Var9.e = i26;
                                                ed4Var9.f = iM6;
                                                ed4Var9.g = zH3;
                                                ed4Var9.f2675h = z3;
                                                ed4Var9.f2676i = zH4;
                                                ed4Var9.j = z4;
                                                ed4Var9.k = iM2;
                                                ed4Var9.l = i9;
                                                ed4Var9.m = iN3;
                                                ed4Var9.n = i8;
                                                ed4Var9.o = iN4;
                                                ed4Var9.a = true;
                                                ed4Var9.b = true;
                                                gd4Var.k = false;
                                                break;
                                            } else if (!b31Var2.d(i24)) {
                                                i9 = b31Var2.i(i24);
                                                if (z7) {
                                                    iN3 = 0;
                                                } else {
                                                    iN3 = 0;
                                                }
                                                i8 = 0;
                                            }
                                            iN4 = 0;
                                            ed4 ed4Var10 = gd4Var.n;
                                            ed4Var10.p = pu6Var;
                                            ed4Var10.c = i22;
                                            ed4Var10.d = iM5;
                                            ed4Var10.e = i26;
                                            ed4Var10.f = iM6;
                                            ed4Var10.g = zH3;
                                            ed4Var10.f2675h = z3;
                                            ed4Var10.f2676i = zH4;
                                            ed4Var10.j = z4;
                                            ed4Var10.k = iM2;
                                            ed4Var10.l = i9;
                                            ed4Var10.m = iN3;
                                            ed4Var10.n = i8;
                                            ed4Var10.o = iN4;
                                            ed4Var10.a = true;
                                            ed4Var10.b = true;
                                            gd4Var.k = false;
                                            break;
                                        }
                                    } else {
                                        gd4Var.k = false;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    public void f(long j, int i2, long j2) {
        if (!this.g || ((fd4) this.o).c) {
            ((eu6) this.k).e(i2);
            ((eu6) this.l).e(i2);
        }
        ((eu6) this.m).e(i2);
        fd4 fd4Var = (fd4) this.o;
        boolean z = this.f2933i;
        fd4Var.f2759i = i2;
        fd4Var.l = j2;
        fd4Var.j = j;
        fd4Var.s = z;
        if (!fd4Var.b || i2 != 1) {
            if (!fd4Var.c) {
                return;
            }
            if (i2 != 5 && i2 != 1 && i2 != 2) {
                return;
            }
        }
        ed4 ed4Var = fd4Var.m;
        fd4Var.m = fd4Var.n;
        fd4Var.n = ed4Var;
        ed4Var.b = false;
        ed4Var.a = false;
        fd4Var.f2758h = 0;
        fd4Var.k = true;
    }

    @Override // defpackage.r53
    public void i(gl7 gl7Var) {
        int i2;
        bxb.n((cha) this.n);
        int i3 = jya.a;
        int i4 = gl7Var.b;
        int i5 = gl7Var.c;
        byte[] bArr = gl7Var.a;
        this.d += (long) gl7Var.a();
        ((cha) this.n).a(gl7Var, gl7Var.a(), 0);
        while (true) {
            int iL = ofa.l(bArr, i4, i5, this.e);
            if (iL == i5) {
                e(bArr, i4, i5);
                return;
            }
            int i6 = bArr[iL + 3] & 31;
            if (iL <= 0 || bArr[iL - 1] != 0) {
                i2 = 3;
            } else {
                iL--;
                i2 = 4;
            }
            int i7 = iL;
            int i8 = i2;
            int i9 = i7 - i4;
            if (i9 > 0) {
                e(bArr, i4, i7);
            }
            int i10 = i5 - i7;
            long j = this.d - ((long) i10);
            d(j, i10, i9 < 0 ? -i9 : 0, this.f2932h);
            f(j, i6, this.f2932h);
            i4 = i7 + i8;
        }
    }

    @Override // defpackage.r53
    public void j(fi3 fi3Var, fla flaVar) {
        flaVar.d();
        flaVar.e();
        this.f = (String) flaVar.f;
        flaVar.e();
        cha chaVarTrack = fi3Var.track(flaVar.e, 2);
        this.n = chaVarTrack;
        this.o = new fd4(chaVarTrack, this.b, this.c);
        ((rl7) this.j).V(fi3Var, flaVar);
    }

    @Override // defpackage.r53
    public void k(boolean z) {
        bxb.n((cha) this.n);
        int i2 = jya.a;
        if (z) {
            ((cy0) ((rl7) this.j).d).c(0);
            d(this.d, 0, 0, this.f2932h);
            f(this.d, 9, this.f2932h);
            d(this.d, 0, 0, this.f2932h);
        }
    }

    @Override // defpackage.r53, defpackage.s53
    public final void seek() {
        int i2 = this.a;
        Object obj = this.m;
        Object obj2 = this.l;
        Object obj3 = this.k;
        boolean[] zArr = this.e;
        switch (i2) {
            case 0:
                this.d = 0L;
                this.f2933i = false;
                this.f2932h = C.TIME_UNSET;
                ofa.c(zArr);
                ((eu6) obj3).d();
                ((eu6) obj2).d();
                ((eu6) obj).d();
                ((cy0) ((rl7) this.j).d).c(0);
                fd4 fd4Var = (fd4) this.o;
                if (fd4Var != null) {
                    fd4Var.k = false;
                    fd4Var.o = false;
                    ed4 ed4Var = fd4Var.n;
                    ed4Var.b = false;
                    ed4Var.a = false;
                }
                break;
            default:
                this.d = 0L;
                this.f2933i = false;
                this.f2932h = C.TIME_UNSET;
                jna.m(zArr);
                ((eu6) obj3).d();
                ((eu6) obj2).d();
                ((eu6) obj).d();
                gd4 gd4Var = (gd4) this.o;
                if (gd4Var != null) {
                    gd4Var.k = false;
                    gd4Var.o = false;
                    ed4 ed4Var2 = gd4Var.n;
                    ed4Var2.b = false;
                    ed4Var2.a = false;
                }
                break;
        }
    }

    @Override // defpackage.s53
    public void packetFinished() {
    }

    public hd4(rl7 rl7Var, boolean z, boolean z2) {
        this.a = 0;
        this.j = rl7Var;
        this.b = z;
        this.c = z2;
        this.e = new boolean[3];
        this.k = new eu6(7, 0);
        this.l = new eu6(8, 0);
        this.m = new eu6(6, 0);
        this.f2932h = C.TIME_UNSET;
        this.p = new gl7();
    }
}
