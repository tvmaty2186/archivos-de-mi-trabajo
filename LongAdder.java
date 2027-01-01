package com.google.common.hash;

import defpackage.f06;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class LongAdder extends Striped64 implements Serializable, f06 {
    private static final long serialVersionUID = 7249069246863182397L;

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.busy = 0;
        this.cells = null;
        this.base = objectInputStream.readLong();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeLong(sum());
    }

    @Override // defpackage.f06
    public void add(long j) {
        int length;
        e eVar;
        e[] eVarArr = this.cells;
        if (eVarArr == null) {
            long j2 = this.base;
            if (casBase(j2, j2 + j)) {
                return;
            }
        }
        int[] iArr = Striped64.threadHashCode.get();
        boolean zA = true;
        if (iArr != null && eVarArr != null && (length = eVarArr.length) >= 1 && (eVar = eVarArr[(length - 1) & iArr[0]]) != null) {
            long j3 = eVar.a;
            zA = eVar.a(j3, j3 + j);
            if (zA) {
                return;
            }
        }
        retryUpdate(j, iArr, zA);
    }

    public void decrement() {
        add(-1L);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return sum();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return sum();
    }

    @Override // com.google.common.hash.Striped64
    public final long fn(long j, long j2) {
        return j + j2;
    }

    @Override // defpackage.f06
    public void increment() {
        add(1L);
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) sum();
    }

    @Override // java.lang.Number
    public long longValue() {
        return sum();
    }

    public void reset() {
        internalReset(0L);
    }

    @Override // defpackage.f06
    public long sum() {
        long j = this.base;
        e[] eVarArr = this.cells;
        if (eVarArr != null) {
            for (e eVar : eVarArr) {
                if (eVar != null) {
                    j += eVar.a;
                }
            }
        }
        return j;
    }

    public long sumThenReset() {
        long j = this.base;
        e[] eVarArr = this.cells;
        this.base = 0L;
        if (eVarArr != null) {
            for (e eVar : eVarArr) {
                if (eVar != null) {
                    j += eVar.a;
                    eVar.a = 0L;
                }
            }
        }
        return j;
    }

    public String toString() {
        return Long.toString(sum());
    }
}
