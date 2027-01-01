package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class in0 extends yc2 {
    public final /* synthetic */ int c = 1;
    public final gn0 d;
    public final boolean e;
    public final Object f;

    public in0(jd0 jd0Var, gn0 gn0Var, qg6 qg6Var, boolean z) {
        super(jd0Var);
        this.d = gn0Var;
        this.f = qg6Var;
        this.e = z;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00a3 A[Catch: all -> 0x00be, TRY_LEAVE, TryCatch #3 {all -> 0x00be, blocks: (B:24:0x0045, B:27:0x0050, B:29:0x0057, B:31:0x0065, B:33:0x006b, B:40:0x0090, B:45:0x0099, B:46:0x009d, B:47:0x00a0, B:49:0x00a3, B:57:0x00b5, B:59:0x00ba, B:60:0x00bd, B:35:0x0071, B:37:0x0089, B:44:0x0096, B:51:0x00a9, B:56:0x00b2), top: B:70:0x0045, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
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
    @Override // defpackage.jd0
    public final void h(int i2, Object obj) {
        u62 u62VarC;
        u62 u62Var;
        int i3 = this.c;
        gn0 gn0Var = this.d;
        Object obj2 = this.f;
        boolean z = this.e;
        jd0 jd0Var = this.b;
        switch (i3) {
            case 0:
                u62 u62Var2 = (u62) obj;
                qg6 qg6Var = ((jn0) obj2).b;
                try {
                    w34.y();
                    boolean zA = jd0.a(i2);
                    if (u62Var2 != null) {
                        if (jd0.l(i2, 8)) {
                            jd0Var.g(i2, u62Var2);
                        } else if (zA || (u62Var = qg6Var.get(gn0Var)) == null) {
                            u62VarC = z ? qg6Var.c(gn0Var, u62Var2) : null;
                            if (zA) {
                                try {
                                    jd0Var.i(1.0f);
                                } catch (Throwable th) {
                                    u62.p(u62VarC);
                                    throw th;
                                }
                            }
                            if (u62VarC != null) {
                                u62Var2 = u62VarC;
                            }
                            jd0Var.g(i2, u62Var2);
                            u62.p(u62VarC);
                        } else {
                            try {
                                qv4 qv4VarS0 = ((za1) u62Var2.r()).s0();
                                qv4 qv4VarS1 = ((za1) u62Var.r()).s0();
                                if (qv4VarS1.c || qv4VarS1.a >= qv4VarS0.a) {
                                    jd0Var.g(i2, u62Var);
                                    u62Var.close();
                                } else {
                                    u62Var.close();
                                    if (z) {
                                    }
                                    if (zA) {
                                        jd0Var.i(1.0f);
                                    }
                                    if (u62VarC != null) {
                                        u62Var2 = u62VarC;
                                    }
                                    jd0Var.g(i2, u62Var2);
                                    u62.p(u62VarC);
                                }
                            } catch (Throwable th2) {
                                u62Var.close();
                                throw th2;
                            }
                        }
                    } else if (zA) {
                        jd0Var.g(i2, null);
                    }
                    w34.y();
                    return;
                } catch (Throwable th3) {
                    w34.y();
                    throw th3;
                }
            default:
                u62 u62Var3 = (u62) obj;
                if (u62Var3 == null) {
                    if (jd0.a(i2)) {
                        jd0Var.g(i2, null);
                        return;
                    }
                    return;
                } else {
                    if (jd0.b(i2)) {
                        return;
                    }
                    u62VarC = z ? ((qg6) obj2).c(gn0Var, u62Var3) : null;
                    try {
                        jd0Var.i(1.0f);
                        if (u62VarC != null) {
                            u62Var3 = u62VarC;
                        }
                        jd0Var.g(i2, u62Var3);
                        return;
                    } finally {
                        u62.p(u62VarC);
                    }
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public in0(jn0 jn0Var, jd0 jd0Var, gn0 gn0Var, boolean z) {
        super(jd0Var);
        this.f = jn0Var;
        this.d = gn0Var;
        this.e = z;
    }
}
