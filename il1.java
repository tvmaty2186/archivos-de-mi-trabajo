package defpackage;

import android.content.Context;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class il1 extends LayerDrawable {
    public final Context a;
    public final Drawable b;
    public final List c;
    public final kb0 d;
    public final nb0 e;
    public final oq0 f;
    public final Drawable g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f3029h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final bi7 f3030i;
    public gz6 j;
    public qq0 k;

    public il1(Context context, Drawable drawable, List list, kb0 kb0Var, nb0 nb0Var, oq0 oq0Var, Drawable drawable2, List list2, bi7 bi7Var, gz6 gz6Var, qq0 qq0Var) {
        context.getClass();
        list.getClass();
        list2.getClass();
        ArrayList arrayList = new ArrayList();
        if (drawable != null) {
            arrayList.add(drawable);
        }
        arrayList.addAll(new k86(list));
        if (kb0Var != null) {
            arrayList.add(kb0Var);
        }
        if (nb0Var != null) {
            arrayList.add(nb0Var);
        }
        if (oq0Var != null) {
            arrayList.add(oq0Var);
        }
        if (drawable2 != null) {
            arrayList.add(drawable2);
        }
        arrayList.addAll(new k86(list2));
        if (bi7Var != null) {
            arrayList.add(bi7Var);
        }
        super((Drawable[]) arrayList.toArray(new Drawable[0]));
        this.a = context;
        this.b = drawable;
        this.c = list;
        this.d = kb0Var;
        this.e = nb0Var;
        this.f = oq0Var;
        this.g = drawable2;
        this.f3029h = list2;
        this.f3030i = bi7Var;
        this.j = gz6Var;
        this.k = qq0Var;
        setPaddingMode(1);
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.getClass();
        qq0 qq0Var = this.k;
        if (qq0Var == null || !qq0Var.b()) {
            outline.setRect(getBounds());
            return;
        }
        Path path = new Path();
        qq0 qq0Var2 = this.k;
        Context context = this.a;
        fm1 fm1VarC = qq0Var2 != null ? qq0Var2.c(getLayoutDirection(), context, getBounds().width(), getBounds().height()) : null;
        gz6 gz6Var = this.j;
        RectF rectFQ = gz6Var != null ? gz6Var.Q(getLayoutDirection(), context) : null;
        if (fm1VarC != null) {
            fs1 fs1Var = fm1VarC.c;
            fs1 fs1Var2 = fm1VarC.d;
            fs1 fs1Var3 = fm1VarC.b;
            fs1 fs1Var4 = fm1VarC.a;
            path.addRoundRect(new RectF(getBounds()), new float[]{jr0.U(fs1Var4.a + (rectFQ != null ? rectFQ.left : 0.0f)), jr0.U(fs1Var4.b + (rectFQ != null ? rectFQ.top : 0.0f)), jr0.U(fs1Var3.a + (rectFQ != null ? rectFQ.right : 0.0f)), jr0.U(fs1Var3.b + (rectFQ != null ? rectFQ.top : 0.0f)), jr0.U(fs1Var2.a + (rectFQ != null ? rectFQ.right : 0.0f)), jr0.U(fs1Var2.b + (rectFQ != null ? rectFQ.bottom : 0.0f)), jr0.U(fs1Var.a + (rectFQ != null ? rectFQ.left : 0.0f)), jr0.U(fs1Var.b + (rectFQ != null ? rectFQ.bottom : 0.0f))}, Path.Direction.CW);
        }
        if (Build.VERSION.SDK_INT >= 30) {
            outline.setPath(path);
        } else {
            outline.setConvexPath(path);
        }
    }
}
