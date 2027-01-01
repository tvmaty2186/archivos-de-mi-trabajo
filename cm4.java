package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class cm4 implements ql6 {
    public static final eh7 b = eh7.a(2500, "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout");
    public final iy4 a;

    public cm4(iy4 iy4Var) {
        this.a = iy4Var;
    }

    @Override // defpackage.ql6
    public final pl6 a(Object obj, int i2, int i3, ih7 ih7Var) {
        r94 r94Var = (r94) obj;
        iy4 iy4Var = this.a;
        if (iy4Var != null) {
            ml6 ml6Var = (ml6) iy4Var.a;
            nl6 nl6VarA = nl6.a(r94Var);
            Object objB = ml6Var.b(nl6VarA);
            ArrayDeque arrayDeque = nl6.b;
            synchronized (arrayDeque) {
                arrayDeque.offer(nl6VarA);
            }
            r94 r94Var2 = (r94) objB;
            if (r94Var2 == null) {
                ml6Var.e(nl6.a(r94Var), r94Var);
            } else {
                r94Var = r94Var2;
            }
        }
        return new pl6(r94Var, new zm4(r94Var, ((Integer) ih7Var.a(b)).intValue()));
    }

    @Override // defpackage.ql6
    public final /* bridge */ /* synthetic */ boolean b(Object obj) {
        return true;
    }
}
