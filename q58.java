package defpackage;

import androidx.datastore.preferences.PreferencesProto$Value$ValueCase;
import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke;
import androidx.datastore.preferences.protobuf.n;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class q58 extends n {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final q58 DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile jl7 PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    static {
        q58 q58Var = new q58();
        DEFAULT_INSTANCE = q58Var;
        n.i(q58.class, q58Var);
    }

    public static p58 D() {
        q58 q58Var = DEFAULT_INSTANCE;
        q58Var.getClass();
        return (p58) ((s64) q58Var.b(GeneratedMessageLite$MethodToInvoke.NEW_BUILDER));
    }

    public static void l(q58 q58Var, long j) {
        q58Var.valueCase_ = 4;
        q58Var.value_ = Long.valueOf(j);
    }

    public static void m(q58 q58Var, String str) {
        q58Var.getClass();
        q58Var.valueCase_ = 5;
        q58Var.value_ = str;
    }

    public static void n(q58 q58Var, o58 o58Var) {
        q58Var.getClass();
        q58Var.value_ = o58Var;
        q58Var.valueCase_ = 6;
    }

    public static void o(q58 q58Var, double d) {
        q58Var.valueCase_ = 7;
        q58Var.value_ = Double.valueOf(d);
    }

    public static void p(q58 q58Var, ByteString byteString) {
        q58Var.getClass();
        byteString.getClass();
        q58Var.valueCase_ = 8;
        q58Var.value_ = byteString;
    }

    public static void q(q58 q58Var, boolean z) {
        q58Var.valueCase_ = 1;
        q58Var.value_ = Boolean.valueOf(z);
    }

    public static void r(q58 q58Var, float f) {
        q58Var.valueCase_ = 2;
        q58Var.value_ = Float.valueOf(f);
    }

    public static void s(q58 q58Var, int i2) {
        q58Var.valueCase_ = 3;
        q58Var.value_ = Integer.valueOf(i2);
    }

    public static q58 v() {
        return DEFAULT_INSTANCE;
    }

    public final String A() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    public final o58 B() {
        return this.valueCase_ == 6 ? (o58) this.value_ : o58.m();
    }

    public final PreferencesProto$Value$ValueCase C() {
        return PreferencesProto$Value$ValueCase.forNumber(this.valueCase_);
    }

    @Override // androidx.datastore.preferences.protobuf.n
    public final Object b(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke) {
        jl7 t64Var;
        switch (j58.a[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new q58();
            case 2:
                return new p58(DEFAULT_INSTANCE);
            case 3:
                return new og8(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", o58.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                jl7 jl7Var = PARSER;
                if (jl7Var != null) {
                    return jl7Var;
                }
                synchronized (q58.class) {
                    try {
                        t64Var = PARSER;
                        if (t64Var == null) {
                            t64Var = new t64();
                            PARSER = t64Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return t64Var;
            case 6:
                return (byte) 1;
            default:
                cp.g();
            case 7:
                return null;
        }
    }

    public final boolean t() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    public final ByteString u() {
        return this.valueCase_ == 8 ? (ByteString) this.value_ : ByteString.EMPTY;
    }

    public final double w() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    public final float x() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    public final int y() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    public final long z() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }
}
