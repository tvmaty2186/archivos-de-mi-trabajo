package defpackage;

import android.content.Context;
import com.newleaf.app.android.victor.manager.o;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.VerticalScrollSearchView;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class h2b implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ VerticalScrollSearchView b;

    public /* synthetic */ h2b(VerticalScrollSearchView verticalScrollSearchView, int i2) {
        this.a = i2;
        this.b = verticalScrollSearchView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        VerticalScrollSearchView verticalScrollSearchView = this.b;
        switch (i2) {
            case 0:
                int i3 = VerticalScrollSearchView.B;
                Context context = verticalScrollSearchView.getContext();
                context.getClass();
                ql4.D(context, "discover", null, null, null, null, null, 0, "discover_right_corner", null, 1532);
                c cVar = lt8.a;
                Lazy lazy = o.a;
                cVar.j1("appEntry_click", "discover_right_corner", o.d());
                break;
            case 1:
                Function0 function0 = verticalScrollSearchView.logoClickAction;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            default:
                Function0 function1 = verticalScrollSearchView.filterClickAction;
                if (function1 != null) {
                    function1.invoke();
                }
                break;
        }
        return Unit.a;
    }
}
