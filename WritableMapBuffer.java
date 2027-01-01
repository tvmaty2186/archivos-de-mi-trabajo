package com.facebook.react.common.mapbuffer;

import android.util.SparseArray;
import defpackage.dv9;
import defpackage.f1;
import defpackage.gha;
import defpackage.j56;
import defpackage.l57;
import defpackage.ox2;
import java.util.Iterator;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@ox2
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/facebook/react/common/mapbuffer/WritableMapBuffer;", "Lj56;", "<init>", "()V", "", "getKeys", "()[I", "", "", "getValues", "()[Ljava/lang/Object;", "fwb", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WritableMapBuffer implements j56 {
    public final SparseArray a = new SparseArray();

    @ox2
    private final int[] getKeys() {
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = sparseArray.keyAt(i2);
        }
        return iArr;
    }

    @ox2
    private final Object[] getValues() {
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        Object[] objArr = new Object[size];
        for (int i2 = 0; i2 < size; i2++) {
            Object objValueAt = sparseArray.valueAt(i2);
            objValueAt.getClass();
            objArr[i2] = objValueAt;
        }
        return objArr;
    }

    @Override // defpackage.j56
    public final j56 d(int i2) {
        Object obj = this.a.get(i2);
        if (obj == null) {
            gha.i(dv9.h("Key not found: ", i2));
            return null;
        }
        if (obj instanceof j56) {
            return (j56) obj;
        }
        l57.o(j56.class, i2, ", found ", obj.getClass());
        return null;
    }

    @Override // defpackage.j56
    public final boolean getBoolean(int i2) {
        Object obj = this.a.get(i2);
        if (obj == null) {
            gha.i(dv9.h("Key not found: ", i2));
            return false;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        l57.o(Boolean.class, i2, ", found ", obj.getClass());
        return false;
    }

    @Override // defpackage.j56
    /* JADX INFO: renamed from: getCount */
    public final int getC() {
        return this.a.size();
    }

    @Override // defpackage.j56
    public final double getDouble(int i2) {
        Object obj = this.a.get(i2);
        if (obj == null) {
            gha.i(dv9.h("Key not found: ", i2));
            return 0.0d;
        }
        if (obj instanceof Double) {
            return ((Number) obj).doubleValue();
        }
        l57.o(Double.class, i2, ", found ", obj.getClass());
        return 0.0d;
    }

    @Override // defpackage.j56
    public final int getInt(int i2) {
        Object obj = this.a.get(i2);
        if (obj == null) {
            gha.i(dv9.h("Key not found: ", i2));
            return 0;
        }
        if (obj instanceof Integer) {
            return ((Number) obj).intValue();
        }
        l57.o(Integer.class, i2, ", found ", obj.getClass());
        return 0;
    }

    @Override // defpackage.j56
    public final String getString(int i2) {
        Object obj = this.a.get(i2);
        if (obj == null) {
            gha.i(dv9.h("Key not found: ", i2));
            return null;
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        l57.o(String.class, i2, ", found ", obj.getClass());
        return null;
    }

    @Override // defpackage.j56
    public final boolean h(int i2) {
        return this.a.get(i2) != null;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new f1(this, 7);
    }
}
