package com.google.common.collect;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class e0 extends e {
    public int c = -1;
    public final int d;
    public final /* synthetic */ DenseImmutableTable.ImmutableArrayMap e;

    public e0(DenseImmutableTable.ImmutableArrayMap immutableArrayMap) {
        this.e = immutableArrayMap;
        this.d = immutableArrayMap.keyToIndex().size();
    }

    @Override // com.google.common.collect.e
    public final Object a() {
        this.c++;
        while (true) {
            int i2 = this.c;
            if (i2 >= this.d) {
                this.a = AbstractIterator$State.DONE;
                return null;
            }
            DenseImmutableTable.ImmutableArrayMap immutableArrayMap = this.e;
            Object value = immutableArrayMap.getValue(i2);
            int i3 = this.c;
            if (value != null) {
                return new ImmutableEntry(immutableArrayMap.getKey(i3), value);
            }
            this.c = i3 + 1;
        }
    }
}
