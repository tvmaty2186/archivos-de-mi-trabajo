package defpackage;

import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class gw5 {
    public final l38 a;
    public final List b;
    public final String c;

    public gw5(Class cls, Class cls2, Class cls3, List list, l38 l38Var) {
        this.a = l38Var;
        if (list.isEmpty()) {
            zg0.p("Must not be empty.");
            throw null;
        }
        this.b = list;
        this.c = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public final fw8 a(int i2, int i3, u12 u12Var, ih7 ih7Var, j8c j8cVar) {
        l38 l38Var = this.a;
        Object objE = l38Var.e();
        in7.q(objE, "Argument must not be null");
        List list = (List) objE;
        try {
            List list2 = this.b;
            int size = list2.size();
            fw8 fw8VarA = null;
            for (int i4 = 0; i4 < size; i4++) {
                try {
                    fw8VarA = ((w32) list2.get(i4)).a(i2, i3, u12Var, ih7Var, j8cVar);
                } catch (GlideException e) {
                    list.add(e);
                }
                if (fw8VarA != null) {
                    break;
                }
            }
            if (fw8VarA == null) {
                throw new GlideException(this.c, new ArrayList(list));
            }
            l38Var.d(list);
            return fw8VarA;
        } catch (Throwable th) {
            l38Var.d(list);
            throw th;
        }
    }

    public final String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.b.toArray()) + '}';
    }
}
