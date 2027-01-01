package com.google.common.collect;

import defpackage.dh5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class s2 extends e {
    public final /* synthetic */ int c;
    public Cut d;
    public final /* synthetic */ dh5 e;
    public final /* synthetic */ t2 f;

    public /* synthetic */ s2(t2 t2Var, Cut cut, dh5 dh5Var, int i2) {
        this.c = i2;
        this.e = dh5Var;
        this.f = t2Var;
        this.d = cut;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.common.collect.e
    public final Object a() {
        Range rangeCreate;
        int i2 = this.c;
        dh5 dh5Var = this.e;
        t2 t2Var = this.f;
        switch (i2) {
            case 0:
                if (t2Var.c.upperBound.isLessThan(this.d) || this.d == Cut.aboveAll()) {
                    this.a = AbstractIterator$State.DONE;
                    return null;
                }
                if (dh5Var.hasNext()) {
                    Range range = (Range) dh5Var.next();
                    rangeCreate = Range.create(this.d, range.lowerBound);
                    this.d = range.upperBound;
                } else {
                    rangeCreate = Range.create(this.d, Cut.aboveAll());
                    this.d = Cut.aboveAll();
                }
                return new ImmutableEntry(rangeCreate.lowerBound, rangeCreate);
            default:
                Range range2 = t2Var.c;
                if (this.d == Cut.belowAll()) {
                    this.a = AbstractIterator$State.DONE;
                    return null;
                }
                if (dh5Var.hasNext()) {
                    Range range3 = (Range) dh5Var.next();
                    Range rangeCreate2 = Range.create(range3.upperBound, this.d);
                    this.d = range3.lowerBound;
                    if (range2.lowerBound.isLessThan(rangeCreate2.lowerBound)) {
                        return new ImmutableEntry(rangeCreate2.lowerBound, rangeCreate2);
                    }
                } else if (range2.lowerBound.isLessThan(Cut.belowAll())) {
                    Range rangeCreate3 = Range.create(Cut.belowAll(), this.d);
                    this.d = Cut.belowAll();
                    return new ImmutableEntry(Cut.belowAll(), rangeCreate3);
                }
                this.a = AbstractIterator$State.DONE;
                return null;
        }
    }
}
