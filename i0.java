package defpackage;

import com.crazymaple.reelshort.common.bean.BookInfoEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.sequences.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class i0 {
    public final ArrayList a;
    public final Object b;
    public Object c;

    public i0(Object obj) {
        this.b = obj;
        this.a = new ArrayList();
        this.c = obj;
    }

    public void a() {
        this.a.clear();
        this.c = this.b;
        g();
    }

    public void b(Object obj) {
        this.a.add(this.c);
        this.c = obj;
    }

    public String c() {
        try {
            List list = (List) this.c;
            String strI = list != null ? a.i("\u2060, ", new qn3(a.k(new nz(list, 1), new cb(25)), true, new cb(26))) : null;
            return strI == null ? "" : strI;
        } catch (Exception unused) {
            return "";
        }
    }

    public abstract void d(int i2, Object obj);

    public abstract void e(int i2, Object obj);

    public abstract void f(int i2, int i3, int i4);

    public abstract void g();

    public abstract void i(int i2, int i3);

    public void j() {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            n39.K("empty stack");
            throw null;
        }
        this.c = arrayList.remove(arrayList.size() - 1);
    }

    public i0(BookInfoEntity bookInfoEntity, ArrayList arrayList, List list) {
        this.b = bookInfoEntity;
        this.a = arrayList;
        this.c = list;
    }

    public void h() {
    }
}
