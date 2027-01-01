package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class xla {
    public static Collection a(Object obj) {
        if ((obj instanceof bl5) && !(obj instanceof cl5)) {
            j(obj, "kotlin.collections.MutableCollection");
            throw null;
        }
        try {
            return (Collection) obj;
        } catch (ClassCastException e) {
            Intrinsics.e(e, xla.class.getName());
            throw e;
        }
    }

    public static List b(Object obj) {
        if ((obj instanceof bl5) && !(obj instanceof dl5)) {
            j(obj, "kotlin.collections.MutableList");
            throw null;
        }
        try {
            return (List) obj;
        } catch (ClassCastException e) {
            Intrinsics.e(e, xla.class.getName());
            throw e;
        }
    }

    public static Map c(Object obj) {
        if ((obj instanceof bl5) && !(obj instanceof fl5)) {
            j(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e) {
            Intrinsics.e(e, xla.class.getName());
            throw e;
        }
    }

    public static Map.Entry d(Map.Entry entry) {
        if (!(entry instanceof bl5) || (entry instanceof el5)) {
            return entry;
        }
        j(entry, "kotlin.collections.MutableMap.MutableEntry");
        throw null;
    }

    public static void e(int i2, Object obj) {
        if (obj == null || f(i2, obj)) {
            return;
        }
        j(obj, "kotlin.jvm.functions.Function" + i2);
        throw null;
    }

    public static boolean f(int i2, Object obj) {
        int arity;
        if (obj instanceof x44) {
            if (obj instanceof f54) {
                arity = ((f54) obj).getArity();
            } else if (obj instanceof Function0) {
                arity = 0;
            } else if (obj instanceof Function1) {
                arity = 1;
            } else if (obj instanceof Function2) {
                arity = 2;
            } else if (obj instanceof u44) {
                arity = 3;
            } else if (obj instanceof w44) {
                arity = 4;
            } else if (obj instanceof y44) {
                arity = 5;
            } else if (obj instanceof z44) {
                arity = 6;
            } else if (obj instanceof a54) {
                arity = 7;
            } else if (obj instanceof b54) {
                arity = 8;
            } else if (obj instanceof c54) {
                arity = 9;
            } else if (obj instanceof h44) {
                arity = 10;
            } else if (obj instanceof i44) {
                arity = 11;
            } else {
                boolean z = obj instanceof FunctionImpl;
                if (z) {
                    arity = 12;
                } else if (obj instanceof j44) {
                    arity = 13;
                } else if (obj instanceof k44) {
                    arity = 14;
                } else if (obj instanceof l44) {
                    arity = 15;
                } else if (obj instanceof m44) {
                    arity = 16;
                } else if (obj instanceof n44) {
                    arity = 17;
                } else if (obj instanceof o44) {
                    arity = 18;
                } else if (obj instanceof p44) {
                    arity = 19;
                } else if (obj instanceof r44) {
                    arity = 20;
                } else if (obj instanceof s44) {
                    arity = 21;
                } else {
                    arity = z ? 22 : -1;
                }
            }
            if (arity == i2) {
                return true;
            }
        }
        return false;
    }

    public static boolean g(Object obj) {
        if (obj instanceof List) {
            return !(obj instanceof bl5) || (obj instanceof dl5);
        }
        return false;
    }

    public static boolean h(Object obj) {
        if (obj instanceof Map) {
            return !(obj instanceof bl5) || (obj instanceof fl5);
        }
        return false;
    }

    public static boolean i(Object obj) {
        if (obj instanceof Map.Entry) {
            return !(obj instanceof bl5) || (obj instanceof el5);
        }
        return false;
    }

    public static void j(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(js1.i(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        Intrinsics.e(classCastException, xla.class.getName());
        throw classCastException;
    }
}
