package defpackage;

import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke;
import androidx.datastore.preferences.protobuf.n;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class o58 extends n {
    private static final o58 DEFAULT_INSTANCE;
    private static volatile jl7 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private g45 strings_ = jb8.d;

    static {
        o58 o58Var = new o58();
        DEFAULT_INSTANCE = o58Var;
        n.i(o58.class, o58Var);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void l(o58 o58Var, Iterable iterable) {
        g45 g45Var = o58Var.strings_;
        if (!((o2) g45Var).a) {
            int size = g45Var.size();
            o58Var.strings_ = g45Var.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
        }
        List list = o58Var.strings_;
        Charset charset = h45.a;
        if (iterable instanceof jq5) {
            List underlyingElements = ((jq5) iterable).getUnderlyingElements();
            if (list != null) {
                j2b.c();
                return;
            }
            list.size();
            Iterator it = underlyingElements.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                if (next instanceof ByteString) {
                    throw null;
                }
                if (next instanceof byte[]) {
                    ByteString.copyFrom((byte[]) next);
                    throw null;
                }
                throw null;
            }
            return;
        }
        if (iterable instanceof o68) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
        }
        int size2 = list.size();
        for (Object obj : iterable) {
            if (obj == null) {
                String str = "Element at index " + (list.size() - size2) + " is null.";
                for (int size3 = list.size() - 1; size3 >= size2; size3--) {
                    list.remove(size3);
                }
                j2b.o(str);
                return;
            }
            list.add(obj);
        }
    }

    public static o58 m() {
        return DEFAULT_INSTANCE;
    }

    public static n58 o() {
        o58 o58Var = DEFAULT_INSTANCE;
        o58Var.getClass();
        return (n58) ((s64) o58Var.b(GeneratedMessageLite$MethodToInvoke.NEW_BUILDER));
    }

    @Override // androidx.datastore.preferences.protobuf.n
    public final Object b(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke) {
        jl7 t64Var;
        switch (j58.a[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new o58();
            case 2:
                return new n58(DEFAULT_INSTANCE);
            case 3:
                return new og8(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                jl7 jl7Var = PARSER;
                if (jl7Var != null) {
                    return jl7Var;
                }
                synchronized (o58.class) {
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

    public final g45 n() {
        return this.strings_;
    }
}
