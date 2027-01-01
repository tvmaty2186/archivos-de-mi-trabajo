package defpackage;

import android.content.Context;
import com.newleaf.app.android.victor.hall.category.CategoryFilterFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class v11 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ CategoryFilterFragment b;

    public /* synthetic */ v11(CategoryFilterFragment categoryFilterFragment, int i2) {
        this.a = i2;
        this.b = categoryFilterFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        CategoryFilterFragment categoryFilterFragment = this.b;
        switch (i2) {
            case 0:
                try {
                    Context contextRequireContext = categoryFilterFragment.requireContext();
                    contextRequireContext.getClass();
                    return new xw5(contextRequireContext);
                } catch (Exception unused) {
                    return null;
                }
            default:
                ((bz3) categoryFilterFragment.k()).q.f();
                categoryFilterFragment.v().n(false);
                return Unit.a;
        }
    }
}
