package com.google.common.collect;

import defpackage.ad1;
import defpackage.cva;
import defpackage.fg8;
import defpackage.gha;
import defpackage.kd4;
import defpackage.qc1;
import defpackage.rc1;
import defpackage.rv;
import defpackage.sc1;
import defpackage.uc1;
import defpackage.xz8;
import defpackage.yu4;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class ImmutableRangeMap<K extends Comparable<?>, V> implements fg8, Serializable {
    private static final ImmutableRangeMap<Comparable<?>, Object> EMPTY = new ImmutableRangeMap<>(ImmutableList.of(), ImmutableList.of());
    private static final long serialVersionUID = 0;
    private final transient ImmutableList<Range<K>> ranges;
    private final transient ImmutableList<V> values;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class SerializedForm<K extends Comparable<?>, V> implements Serializable {
        private static final long serialVersionUID = 0;
        private final ImmutableMap<Range<K>, V> mapOfRanges;

        public SerializedForm(ImmutableMap<Range<K>, V> immutableMap) {
            this.mapOfRanges = immutableMap;
        }

        public Object createRangeMap() {
            t0 t0Var = new t0();
            cva it = this.mapOfRanges.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                t0Var.b((Range) entry.getKey(), entry.getValue());
            }
            return t0Var.a();
        }

        public Object readResolve() {
            return this.mapOfRanges.isEmpty() ? ImmutableRangeMap.of() : createRangeMap();
        }
    }

    public ImmutableRangeMap(ImmutableList<Range<K>> immutableList, ImmutableList<V> immutableList2) {
        this.ranges = immutableList;
        this.values = immutableList2;
    }

    public static <K extends Comparable<?>, V> t0 builder() {
        return new t0();
    }

    public static <K extends Comparable<?>, V> ImmutableRangeMap<K, V> copyOf(fg8 fg8Var) {
        if (fg8Var instanceof ImmutableRangeMap) {
            return (ImmutableRangeMap) fg8Var;
        }
        Map mapAsMapOfRanges = fg8Var.asMapOfRanges();
        int size = mapAsMapOfRanges.size();
        rv.k(size, "initialCapacity");
        Object[] objArrCopyOf = new Object[size];
        int size2 = mapAsMapOfRanges.size();
        rv.k(size2, "initialCapacity");
        Object[] objArrCopyOf2 = new Object[size2];
        int i2 = 0;
        int i3 = 0;
        for (Map.Entry entry : mapAsMapOfRanges.entrySet()) {
            Range range = (Range) entry.getKey();
            range.getClass();
            int i4 = i2 + 1;
            int iC = yu4.c(objArrCopyOf.length, i4);
            if (iC > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iC);
            }
            objArrCopyOf[i2] = range;
            Object value = entry.getValue();
            value.getClass();
            int i5 = i3 + 1;
            int iC2 = yu4.c(objArrCopyOf2.length, i5);
            if (iC2 > objArrCopyOf2.length) {
                objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, iC2);
            }
            objArrCopyOf2[i3] = value;
            i3 = i5;
            i2 = i4;
        }
        return new ImmutableRangeMap<>(ImmutableList.asImmutableList(objArrCopyOf, i2), ImmutableList.asImmutableList(objArrCopyOf2, i3));
    }

    public static <K extends Comparable<?>, V> ImmutableRangeMap<K, V> of(Range<K> range, V v) {
        return new ImmutableRangeMap<>(ImmutableList.of(range), ImmutableList.of(v));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <T, K extends Comparable<? super K>, V> Collector<T, ?, ImmutableRangeMap<K, V>> toImmutableRangeMap(Function<? super T, Range<K>> function, Function<? super T, ? extends V> function2) {
        Collector collector = ad1.a;
        function.getClass();
        function2.getClass();
        return Collector.of(new qc1(0), new uc1(function, function2, 0), new rc1(4), new sc1(8), new Collector.Characteristics[0]);
    }

    @Override // 
    /* JADX INFO: renamed from: asDescendingMapOfRanges, reason: merged with bridge method [inline-methods] */
    public ImmutableMap<Range<K>, V> mo447asDescendingMapOfRanges() {
        return this.ranges.isEmpty() ? ImmutableMap.of() : new ImmutableSortedMap(new RegularImmutableSortedSet(this.ranges.reverse(), Range.rangeLexOrdering().reverse()), this.values.reverse());
    }

    @Override // defpackage.fg8
    public ImmutableMap<Range<K>, V> asMapOfRanges() {
        return this.ranges.isEmpty() ? ImmutableMap.of() : new ImmutableSortedMap(new RegularImmutableSortedSet(this.ranges, Range.rangeLexOrdering()), this.values);
    }

    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    public boolean equals(Object obj) {
        if (obj instanceof fg8) {
            return asMapOfRanges().equals(((fg8) obj).asMapOfRanges());
        }
        return false;
    }

    public V get(K k) {
        int iB = a2.b(this.ranges, new kd4(14), Cut.belowValue(k), SortedLists$KeyPresentBehavior.ANY_PRESENT, SortedLists$KeyAbsentBehavior.NEXT_LOWER);
        if (iB != -1 && this.ranges.get(iB).contains(k)) {
            return this.values.get(iB);
        }
        return null;
    }

    public Map.Entry<Range<K>, V> getEntry(K k) {
        int iB = a2.b(this.ranges, new kd4(14), Cut.belowValue(k), SortedLists$KeyPresentBehavior.ANY_PRESENT, SortedLists$KeyAbsentBehavior.NEXT_LOWER);
        if (iB == -1) {
            return null;
        }
        Range<K> range = this.ranges.get(iB);
        if (range.contains(k)) {
            return new ImmutableEntry(range, this.values.get(iB));
        }
        return null;
    }

    public int hashCode() {
        return asMapOfRanges().hashCode();
    }

    @Deprecated
    public final void put(Range<K> range, V v) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final void putAll(fg8 fg8Var) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final void putCoalescing(Range<K> range, V v) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final void remove(Range<K> range) {
        throw new UnsupportedOperationException();
    }

    public Range<K> span() {
        if (this.ranges.isEmpty()) {
            gha.e();
            return null;
        }
        Range<K> range = this.ranges.get(0);
        ImmutableList<Range<K>> immutableList = this.ranges;
        return Range.create(range.lowerBound, immutableList.get(immutableList.size() - 1).upperBound);
    }

    @Override // 
    /* JADX INFO: renamed from: subRangeMap */
    public ImmutableRangeMap<K, V> mo448subRangeMap(final Range<K> range) {
        range.getClass();
        if (range.isEmpty()) {
            return of();
        }
        if (this.ranges.isEmpty() || range.encloses(span())) {
            return this;
        }
        ImmutableList<Range<K>> immutableList = this.ranges;
        kd4 kd4Var = new kd4(13);
        Comparable comparable = range.lowerBound;
        SortedLists$KeyPresentBehavior sortedLists$KeyPresentBehavior = SortedLists$KeyPresentBehavior.FIRST_AFTER;
        SortedLists$KeyAbsentBehavior sortedLists$KeyAbsentBehavior = SortedLists$KeyAbsentBehavior.NEXT_HIGHER;
        final int iB = a2.b(immutableList, kd4Var, comparable, sortedLists$KeyPresentBehavior, sortedLists$KeyAbsentBehavior);
        int iB2 = a2.b(this.ranges, new kd4(14), range.upperBound, SortedLists$KeyPresentBehavior.ANY_PRESENT, sortedLists$KeyAbsentBehavior);
        if (iB >= iB2) {
            return of();
        }
        final int i2 = iB2 - iB;
        return (ImmutableRangeMap<K, V>) new ImmutableRangeMap<K, V>(this, new ImmutableList<Range<K>>(this) { // from class: com.google.common.collect.ImmutableRangeMap.1
            final /* synthetic */ ImmutableRangeMap this$0;

            {
                this.this$0 = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.List
            public Range<K> get(int i3) {
                xz8.m(i3, i2);
                return (i3 == 0 || i3 == i2 + (-1)) ? ((Range) this.this$0.ranges.get(i3 + iB)).intersection(range) : (Range) this.this$0.ranges.get(i3 + iB);
            }

            @Override // com.google.common.collect.ImmutableCollection
            public boolean isPartialView() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return i2;
            }

            @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
            public Object writeReplace() {
                return super.writeReplace();
            }
        }, this.values.subList(iB, iB2)) { // from class: com.google.common.collect.ImmutableRangeMap.2
            final /* synthetic */ ImmutableRangeMap this$0;

            {
                this.this$0 = this;
            }

            @Override // com.google.common.collect.ImmutableRangeMap
            /* JADX INFO: renamed from: asDescendingMapOfRanges */
            public /* bridge */ /* synthetic */ Map mo447asDescendingMapOfRanges() {
                return super.mo447asDescendingMapOfRanges();
            }

            @Override // com.google.common.collect.ImmutableRangeMap, defpackage.fg8
            public /* bridge */ /* synthetic */ Map asMapOfRanges() {
                return super.asMapOfRanges();
            }

            /* JADX WARN: Multi-variable type inference failed */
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
            @Override // com.google.common.collect.ImmutableRangeMap
            /* JADX INFO: renamed from: subRangeMap, reason: merged with bridge method [inline-methods] */
            public ImmutableRangeMap<K, V> mo448subRangeMap(Range<K> range2) {
                return range.isConnected(range2) ? this.mo448subRangeMap((Range) range2.intersection(range)) : ImmutableRangeMap.of();
            }

            @Override // com.google.common.collect.ImmutableRangeMap
            public Object writeReplace() {
                return super.writeReplace();
            }
        };
    }

    public String toString() {
        return asMapOfRanges().toString();
    }

    public Object writeReplace() {
        return new SerializedForm(asMapOfRanges());
    }

    public static <K extends Comparable<?>, V> ImmutableRangeMap<K, V> of() {
        return (ImmutableRangeMap<K, V>) EMPTY;
    }
}
