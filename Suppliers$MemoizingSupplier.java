package com.google.common.base;

import defpackage.k2a;
import defpackage.v10;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
class Suppliers$MemoizingSupplier<T> implements k2a, Serializable {
    private static final long serialVersionUID = 0;
    public transient Object a = new Object();
    final k2a delegate;
    volatile transient boolean initialized;
    transient T value;

    public Suppliers$MemoizingSupplier(k2a k2aVar) {
        k2aVar.getClass();
        this.delegate = k2aVar;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.a = new Object();
    }

    @Override // defpackage.k2a
    public T get() {
        if (!this.initialized) {
            synchronized (this.a) {
                try {
                    if (!this.initialized) {
                        T t = (T) this.delegate.get();
                        this.value = t;
                        this.initialized = true;
                        return t;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.value;
    }

    public String toString() {
        Object objF;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (this.initialized) {
            objF = v10.f(this.value, ">", new StringBuilder("<supplier that returned "));
        } else {
            objF = this.delegate;
        }
        return v10.f(objF, ")", sb);
    }
}
