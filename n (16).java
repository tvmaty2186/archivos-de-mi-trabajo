package androidx.datastore.preferences.protobuf;

import com.facebook.g0;
import defpackage.aa4;
import defpackage.bwa;
import defpackage.dv9;
import defpackage.ib8;
import defpackage.j2b;
import defpackage.l2c;
import defpackage.p69;
import defpackage.x7c;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n extends a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, n> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected x unknownFields;

    public n() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = x.f;
    }

    public static n c(Class cls) {
        n nVar = defaultInstanceMap.get(cls);
        if (nVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                nVar = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                l2c.q("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (nVar != null) {
            return nVar;
        }
        n nVar2 = (n) bwa.b(cls);
        nVar2.getClass();
        n nVar3 = (n) nVar2.b(GeneratedMessageLite$MethodToInvoke.GET_DEFAULT_INSTANCE);
        if (nVar3 != null) {
            defaultInstanceMap.put(cls, nVar3);
            return nVar3;
        }
        g0.e();
        return null;
    }

    public static Object d(Method method, n nVar, Object... objArr) {
        try {
            return method.invoke(nVar, objArr);
        } catch (IllegalAccessException e) {
            x7c.o("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            x7c.o("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static final boolean e(n nVar, boolean z) {
        byte bByteValue = ((Byte) nVar.b(GeneratedMessageLite$MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        ib8 ib8Var = ib8.c;
        ib8Var.getClass();
        boolean zD = ib8Var.a(nVar.getClass()).d(nVar);
        if (z) {
            nVar.b(GeneratedMessageLite$MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED);
        }
        return zD;
    }

    public static void i(Class cls, n nVar) {
        nVar.g();
        defaultInstanceMap.put(cls, nVar);
    }

    @Override // androidx.datastore.preferences.protobuf.a
    public final int a(p69 p69Var) {
        int i2;
        int i3;
        if (f()) {
            if (p69Var == null) {
                ib8 ib8Var = ib8.c;
                ib8Var.getClass();
                i3 = ib8Var.a(getClass()).i(this);
            } else {
                i3 = p69Var.i(this);
            }
            if (i3 >= 0) {
                return i3;
            }
            j2b.h(dv9.h("serialized size must be non-negative, was ", i3));
            return 0;
        }
        int i4 = this.memoizedSerializedSize;
        if ((i4 & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i4 & Integer.MAX_VALUE;
        }
        if (p69Var == null) {
            ib8 ib8Var2 = ib8.c;
            ib8Var2.getClass();
            i2 = ib8Var2.a(getClass()).i(this);
        } else {
            i2 = p69Var.i(this);
        }
        j(i2);
        return i2;
    }

    public abstract Object b(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ib8 ib8Var = ib8.c;
        ib8Var.getClass();
        return ib8Var.a(getClass()).f(this, (n) obj);
    }

    public final boolean f() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public final void g() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final n h() {
        return (n) b(GeneratedMessageLite$MethodToInvoke.NEW_MUTABLE_INSTANCE);
    }

    public final int hashCode() {
        if (f()) {
            ib8 ib8Var = ib8.c;
            ib8Var.getClass();
            return ib8Var.a(getClass()).j(this);
        }
        if (this.memoizedHashCode == 0) {
            ib8 ib8Var2 = ib8.c;
            ib8Var2.getClass();
            this.memoizedHashCode = ib8Var2.a(getClass()).j(this);
        }
        return this.memoizedHashCode;
    }

    public final void j(int i2) {
        if (i2 < 0) {
            j2b.h(dv9.h("serialized size must be non-negative, was ", i2));
        } else {
            this.memoizedSerializedSize = (i2 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
        }
    }

    public final void k(l lVar) {
        ib8 ib8Var = ib8.c;
        ib8Var.getClass();
        p69 p69VarA = ib8Var.a(getClass());
        aa4 aa4Var = lVar.a;
        if (aa4Var == null) {
            aa4Var = new aa4(lVar);
        }
        p69VarA.e(this, aa4Var);
    }

    public final String toString() {
        return o.d(this, super.toString());
    }
}
