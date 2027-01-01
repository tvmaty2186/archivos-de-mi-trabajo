package com.google.common.collect;

import defpackage.gha;
import defpackage.xz8;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class b1 implements Iterator {
    public LinkedHashMultimap.ValueEntry a;
    public LinkedHashMultimap.ValueEntry b;
    public final /* synthetic */ LinkedHashMultimap c;

    public b1(LinkedHashMultimap linkedHashMultimap) {
        this.c = linkedHashMultimap;
        this.a = linkedHashMultimap.multimapHeaderEntry.getSuccessorInMultimap();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a != this.c.multimapHeaderEntry;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            gha.e();
            return null;
        }
        LinkedHashMultimap.ValueEntry valueEntry = this.a;
        this.b = valueEntry;
        this.a = valueEntry.getSuccessorInMultimap();
        return valueEntry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        xz8.s("no calls to next() since the last call to remove()", this.b != null);
        this.c.remove(this.b.getKey(), this.b.getValue());
        this.b = null;
    }
}
