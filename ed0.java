package defpackage;

import com.crazymaple.reelshort.comic.utils.ComicViewType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ed0 {
    public String a;
    public int b;
    public int c;

    public abstract boolean a(ed0 ed0Var);

    public abstract boolean b(ed0 ed0Var);

    public abstract Object c(ed0 ed0Var);

    public abstract String d();

    public abstract String e();

    public abstract ComicViewType f();

    public abstract String g();

    public final float h() {
        int i2 = this.c;
        if (i2 < 1) {
            i2 = 1;
        }
        float f = i2;
        int i3 = this.b;
        return f / (i3 >= 1 ? i3 : 1);
    }

    public final boolean i() {
        String str = this.a;
        return !(str == null || str.length() == 0);
    }
}
