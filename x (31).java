package com.google.common.collect;

import defpackage.aq9;
import defpackage.bq9;
import defpackage.c3;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class x extends defpackage.z1 implements aq9 {
    final Comparator<Object> comparator;
    private transient aq9 descendingMultiset;

    public x(Comparator comparator) {
        comparator.getClass();
        this.comparator = comparator;
    }

    public aq9 createDescendingMultiset() {
        return new c3(this);
    }

    @Override // defpackage.z1
    public NavigableSet<Object> createElementSet() {
        return new bq9(this);
    }

    public abstract Iterator descendingEntryIterator();

    public Iterator<Object> descendingIterator() {
        return a2.i(descendingMultiset());
    }

    public aq9 descendingMultiset() {
        aq9 aq9Var = this.descendingMultiset;
        if (aq9Var != null) {
            return aq9Var;
        }
        aq9 aq9VarCreateDescendingMultiset = createDescendingMultiset();
        this.descendingMultiset = aq9VarCreateDescendingMultiset;
        return aq9VarCreateDescendingMultiset;
    }

    @Override // defpackage.z1, defpackage.xq6
    public NavigableSet elementSet() {
        return (NavigableSet) super.elementSet();
    }

    public x() {
        this(c2.natural());
    }
}
