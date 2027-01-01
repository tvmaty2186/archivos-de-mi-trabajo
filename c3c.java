package defpackage;

import android.view.View;
import android.widget.RelativeLayout;
import io.bidmachine.rendering.internal.adform.a;
import io.bidmachine.rendering.model.SideType;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c3c extends RelativeLayout.LayoutParams {
    public final int a;
    public final int b;
    public float c;
    public float d;

    public c3c(int i2, int i3) {
        super(i2, i3);
        this.a = i2;
        this.b = i3;
        this.c = 1.0f;
        this.d = 1.0f;
    }

    public final void a(qk9 qk9Var, SideType sideType, int i2, int i3, int i4, List list) {
        Object next;
        if (qk9Var == null) {
            return;
        }
        String str = qk9Var.b;
        View viewB = null;
        if (str != null && str.length() != 0) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.b(((a) ((v0c) next)).f.m, str));
            v0c v0cVar = (v0c) next;
            if (v0cVar != null) {
                viewB = ((a) v0cVar).B();
            }
        }
        if (viewB == null) {
            addRule(i4);
            return;
        }
        if (qk9Var.a != sideType) {
            i2 = i3;
        }
        addRule(i2, viewB.getId());
    }
}
