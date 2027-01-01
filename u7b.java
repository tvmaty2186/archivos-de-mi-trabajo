package defpackage;

import android.view.View;
import com.newleaf.app.android.victor.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class u7b implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int a;

    public /* synthetic */ u7b(int i2) {
        this.a = i2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.a) {
            case 0:
                (view != null ? (w7b) view.getTag(R.id.dataBinding) : null).a.run();
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap = d7b.a;
                p6b.c(view);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        int i2 = this.a;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
