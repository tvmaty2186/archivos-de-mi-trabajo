package com.google.common.collect;

import defpackage.dh5;
import defpackage.i76;
import defpackage.k48;
import defpackage.xf9;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class a1 extends e {
    public final /* synthetic */ int c;
    public final Iterator d;
    public final /* synthetic */ Object e;

    public a1(j2 j2Var) {
        this.c = 2;
        this.e = j2Var;
        this.d = j2Var.e.backingMap.entrySet().iterator();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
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
        int i2 = this.c;
        Iterator it = this.d;
        Object obj = this.e;
        switch (i2) {
            case 0:
                while (true) {
                    if (!it.hasNext()) {
                        this.a = AbstractIterator$State.DONE;
                        return null;
                    }
                    Object next = it.next();
                    if (((k48) obj).apply(next)) {
                        return next;
                    }
                }
                break;
            case 1:
                while (true) {
                    if (!it.hasNext()) {
                        this.a = AbstractIterator$State.DONE;
                        return null;
                    }
                    Object next2 = it.next();
                    if (((xf9) obj).d.contains(next2)) {
                        return next2;
                    }
                }
                break;
            case 2:
                while (true) {
                    if (!it.hasNext()) {
                        this.a = AbstractIterator$State.DONE;
                        return null;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    if (((Map) entry.getValue()).containsKey(((j2) obj).d)) {
                        return new i76(this, entry);
                    }
                }
                break;
            case 3:
                if (!it.hasNext()) {
                    this.a = AbstractIterator$State.DONE;
                    return null;
                }
                Range range = (Range) it.next();
                if (!((u2) obj).b.upperBound.isLessThan(range.upperBound)) {
                    return new ImmutableEntry(range.upperBound, range);
                }
                this.a = AbstractIterator$State.DONE;
                return null;
            case 4:
                dh5 dh5Var = (dh5) it;
                if (!dh5Var.hasNext()) {
                    this.a = AbstractIterator$State.DONE;
                    return null;
                }
                Range range2 = (Range) dh5Var.next();
                if (((u2) obj).b.lowerBound.isLessThan(range2.upperBound)) {
                    return new ImmutableEntry(range2.upperBound, range2);
                }
                this.a = AbstractIterator$State.DONE;
                return null;
            default:
                v2 v2Var = (v2) obj;
                Range range3 = v2Var.b;
                if (!it.hasNext()) {
                    this.a = AbstractIterator$State.DONE;
                    return null;
                }
                Range range4 = (Range) it.next();
                if (range3.lowerBound.compareTo((Cut) range4.upperBound) >= 0) {
                    this.a = AbstractIterator$State.DONE;
                    return null;
                }
                Range rangeIntersection = range4.intersection(range3);
                if (v2Var.a.contains(rangeIntersection.lowerBound)) {
                    return new ImmutableEntry(rangeIntersection.lowerBound, rangeIntersection);
                }
                this.a = AbstractIterator$State.DONE;
                return null;
        }
    }

    public /* synthetic */ a1(defpackage.f2 f2Var, Iterator it, int i2) {
        this.c = i2;
        this.d = it;
        this.e = f2Var;
    }

    public a1(Iterator it, k48 k48Var) {
        this.c = 0;
        this.d = it;
        this.e = k48Var;
    }

    public a1(xf9 xf9Var) {
        this.c = 1;
        this.e = xf9Var;
        this.d = xf9Var.c.iterator();
    }
}
