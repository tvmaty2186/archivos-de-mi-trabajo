package defpackage;

import android.util.SparseArray;
import com.facebook.react.common.mapbuffer.MapBuffer$DataType;
import com.facebook.react.common.mapbuffer.WritableMapBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class fwb implements i56 {
    public final int a;
    public final int b;
    public final MapBuffer$DataType c;
    public final /* synthetic */ WritableMapBuffer d;

    public fwb(WritableMapBuffer writableMapBuffer, int i2) {
        MapBuffer$DataType mapBuffer$DataType;
        this.d = writableMapBuffer;
        this.a = i2;
        SparseArray sparseArray = writableMapBuffer.a;
        int iKeyAt = sparseArray.keyAt(i2);
        this.b = iKeyAt;
        Object objValueAt = sparseArray.valueAt(i2);
        objValueAt.getClass();
        if (objValueAt instanceof Boolean) {
            mapBuffer$DataType = MapBuffer$DataType.BOOL;
        } else if (objValueAt instanceof Integer) {
            mapBuffer$DataType = MapBuffer$DataType.INT;
        } else if (objValueAt instanceof Long) {
            mapBuffer$DataType = MapBuffer$DataType.LONG;
        } else if (objValueAt instanceof Double) {
            mapBuffer$DataType = MapBuffer$DataType.DOUBLE;
        } else if (objValueAt instanceof String) {
            mapBuffer$DataType = MapBuffer$DataType.STRING;
        } else {
            if (!(objValueAt instanceof j56)) {
                ed6.f(" has value of unknown type: ", "Key ", iKeyAt, objValueAt.getClass());
                throw null;
            }
            mapBuffer$DataType = MapBuffer$DataType.MAP;
        }
        this.c = mapBuffer$DataType;
    }

    @Override // defpackage.i56
    public final boolean a() {
        Object objValueAt = this.d.a.valueAt(this.a);
        int i2 = this.b;
        if (objValueAt == null) {
            gha.i(dv9.h("Key not found: ", i2));
            return false;
        }
        if (objValueAt instanceof Boolean) {
            return ((Boolean) objValueAt).booleanValue();
        }
        l57.o(Boolean.class, i2, ", found ", objValueAt.getClass());
        return false;
    }

    @Override // defpackage.i56
    public final j56 b() {
        Object objValueAt = this.d.a.valueAt(this.a);
        int i2 = this.b;
        if (objValueAt == null) {
            gha.i(dv9.h("Key not found: ", i2));
            return null;
        }
        if (objValueAt instanceof j56) {
            return (j56) objValueAt;
        }
        l57.o(j56.class, i2, ", found ", objValueAt.getClass());
        return null;
    }

    @Override // defpackage.i56
    public final double getDoubleValue() {
        Object objValueAt = this.d.a.valueAt(this.a);
        int i2 = this.b;
        if (objValueAt == null) {
            gha.i(dv9.h("Key not found: ", i2));
            return 0.0d;
        }
        if (objValueAt instanceof Double) {
            return ((Number) objValueAt).doubleValue();
        }
        l57.o(Double.class, i2, ", found ", objValueAt.getClass());
        return 0.0d;
    }

    @Override // defpackage.i56
    public final int getIntValue() {
        Object objValueAt = this.d.a.valueAt(this.a);
        int i2 = this.b;
        if (objValueAt == null) {
            gha.i(dv9.h("Key not found: ", i2));
            return 0;
        }
        if (objValueAt instanceof Integer) {
            return ((Number) objValueAt).intValue();
        }
        l57.o(Integer.class, i2, ", found ", objValueAt.getClass());
        return 0;
    }

    @Override // defpackage.i56
    public final int getKey() {
        return this.b;
    }

    @Override // defpackage.i56
    public final long getLongValue() {
        Object objValueAt = this.d.a.valueAt(this.a);
        int i2 = this.b;
        if (objValueAt == null) {
            gha.i(dv9.h("Key not found: ", i2));
            return 0L;
        }
        if (objValueAt instanceof Long) {
            return ((Number) objValueAt).longValue();
        }
        l57.o(Long.class, i2, ", found ", objValueAt.getClass());
        return 0L;
    }

    @Override // defpackage.i56
    public final String getStringValue() {
        Object objValueAt = this.d.a.valueAt(this.a);
        int i2 = this.b;
        if (objValueAt == null) {
            gha.i(dv9.h("Key not found: ", i2));
            return null;
        }
        if (objValueAt instanceof String) {
            return (String) objValueAt;
        }
        l57.o(String.class, i2, ", found ", objValueAt.getClass());
        return null;
    }

    @Override // defpackage.i56
    public final MapBuffer$DataType getType() {
        return this.c;
    }
}
