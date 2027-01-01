package defpackage;

import java.io.FileNotFoundException;
import java.util.List;
import okio.internal.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class fm3 {
    public static final al5 a;

    static {
        al5 al5Var;
        try {
            Class.forName("java.nio.file.Files");
            al5Var = new m57();
        } catch (ClassNotFoundException unused) {
            al5Var = new al5();
        }
        a = al5Var;
        String str = ul7.b;
        String property = System.getProperty("java.io.tmpdir");
        property.getClass();
        nl4.x(property);
        ClassLoader classLoader = a.class.getClassLoader();
        classLoader.getClass();
        new a(classLoader);
    }

    public abstract im9 a(ul7 ul7Var);

    public abstract void b(ul7 ul7Var, ul7 ul7Var2);

    public abstract void c(ul7 ul7Var);

    public abstract void d(ul7 ul7Var);

    public final void e(ul7 ul7Var) {
        ul7Var.getClass();
        d(ul7Var);
    }

    public final boolean f(ul7 ul7Var) {
        ul7Var.getClass();
        return i(ul7Var) != null;
    }

    public abstract List g(ul7 ul7Var);

    public final ef2 h(ul7 ul7Var) throws FileNotFoundException {
        ul7Var.getClass();
        ef2 ef2VarI = i(ul7Var);
        if (ef2VarI != null) {
            return ef2VarI;
        }
        m53.h(ul7Var, "no such file: ");
        return null;
    }

    public abstract ef2 i(ul7 ul7Var);

    public abstract zk5 j(ul7 ul7Var);

    public abstract im9 k(ul7 ul7Var);

    public abstract fq9 l(ul7 ul7Var);
}
