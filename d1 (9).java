package com.google.common.collect;

import defpackage.ag9;
import defpackage.l8c;
import defpackage.mt5;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class d1 extends ag9 implements mt5 {
    public final Object b;
    public LinkedHashMultimap.ValueEntry[] c;
    public int d;
    public int e;
    public mt5 f;
    public mt5 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMultimap f1087h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(LinkedHashMultimap linkedHashMultimap, Object obj, int i2) {
        super(0);
        this.f1087h = linkedHashMultimap;
        this.d = 0;
        this.e = 0;
        this.b = obj;
        this.f = this;
        this.g = this;
        this.c = new LinkedHashMultimap.ValueEntry[l8c.c(i2, 1.0d)];
    }

    @Override // defpackage.ag9, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int iW = l8c.w(obj);
        LinkedHashMultimap.ValueEntry[] valueEntryArr = this.c;
        int length = (valueEntryArr.length - 1) & iW;
        LinkedHashMultimap.ValueEntry valueEntry = valueEntryArr[length];
        for (LinkedHashMultimap.ValueEntry valueEntry2 = valueEntry; valueEntry2 != null; valueEntry2 = valueEntry2.nextInValueBucket) {
            if (valueEntry2.matchesValue(obj, iW)) {
                return false;
            }
        }
        LinkedHashMultimap.ValueEntry valueEntry3 = new LinkedHashMultimap.ValueEntry(this.b, obj, iW, valueEntry);
        LinkedHashMultimap.succeedsInValueSet(this.g, valueEntry3);
        LinkedHashMultimap.succeedsInValueSet(valueEntry3, this);
        LinkedHashMultimap linkedHashMultimap = this.f1087h;
        LinkedHashMultimap.succeedsInMultimap(linkedHashMultimap.multimapHeaderEntry.getPredecessorInMultimap(), valueEntry3);
        LinkedHashMultimap.succeedsInMultimap(valueEntry3, linkedHashMultimap.multimapHeaderEntry);
        LinkedHashMultimap.ValueEntry[] valueEntryArr2 = this.c;
        valueEntryArr2[length] = valueEntry3;
        int i2 = this.d + 1;
        this.d = i2;
        this.e++;
        int length2 = valueEntryArr2.length;
        if (i2 > 1.0d * ((double) length2) && length2 < 1073741824) {
            int length3 = valueEntryArr2.length * 2;
            LinkedHashMultimap.ValueEntry[] valueEntryArr3 = new LinkedHashMultimap.ValueEntry[length3];
            this.c = valueEntryArr3;
            int i3 = length3 - 1;
            for (mt5 successorInValueSet = this.f; successorInValueSet != this; successorInValueSet = successorInValueSet.getSuccessorInValueSet()) {
                LinkedHashMultimap.ValueEntry valueEntry4 = (LinkedHashMultimap.ValueEntry) successorInValueSet;
                int i4 = valueEntry4.smearedValueHash & i3;
                valueEntry4.nextInValueBucket = valueEntryArr3[i4];
                valueEntryArr3[i4] = valueEntry4;
            }
        }
        return true;
    }

    @Override // defpackage.ag9, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        Arrays.fill(this.c, (Object) null);
        this.d = 0;
        for (mt5 successorInValueSet = this.f; successorInValueSet != this; successorInValueSet = successorInValueSet.getSuccessorInValueSet()) {
            LinkedHashMultimap.deleteFromMultimap((LinkedHashMultimap.ValueEntry) successorInValueSet);
        }
        LinkedHashMultimap.succeedsInValueSet(this, this);
        this.e++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int iW = l8c.w(obj);
        LinkedHashMultimap.ValueEntry[] valueEntryArr = this.c;
        for (LinkedHashMultimap.ValueEntry valueEntry = valueEntryArr[(valueEntryArr.length - 1) & iW]; valueEntry != null; valueEntry = valueEntry.nextInValueBucket) {
            if (valueEntry.matchesValue(obj, iW)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.mt5
    public final mt5 getPredecessorInValueSet() {
        return this.g;
    }

    @Override // defpackage.mt5
    public final mt5 getSuccessorInValueSet() {
        return this.f;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new c1(this);
    }

    @Override // defpackage.ag9, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iW = l8c.w(obj);
        LinkedHashMultimap.ValueEntry[] valueEntryArr = this.c;
        int length = (valueEntryArr.length - 1) & iW;
        LinkedHashMultimap.ValueEntry valueEntry = null;
        for (LinkedHashMultimap.ValueEntry valueEntry2 = valueEntryArr[length]; valueEntry2 != null; valueEntry2 = valueEntry2.nextInValueBucket) {
            if (valueEntry2.matchesValue(obj, iW)) {
                if (valueEntry == null) {
                    this.c[length] = valueEntry2.nextInValueBucket;
                } else {
                    valueEntry.nextInValueBucket = valueEntry2.nextInValueBucket;
                }
                LinkedHashMultimap.deleteFromValueSet(valueEntry2);
                LinkedHashMultimap.deleteFromMultimap(valueEntry2);
                this.d--;
                this.e++;
                return true;
            }
            valueEntry = valueEntry2;
        }
        return false;
    }

    @Override // defpackage.mt5
    public final void setPredecessorInValueSet(mt5 mt5Var) {
        this.g = mt5Var;
    }

    @Override // defpackage.mt5
    public final void setSuccessorInValueSet(mt5 mt5Var) {
        this.f = mt5Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d;
    }
}
