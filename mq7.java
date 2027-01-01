package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class mq7 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;

    public /* synthetic */ mq7(int i2, View view) {
        this.a = i2;
        this.b = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i2 = this.a;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        bt1 bt1Var;
        int i2 = this.a;
        View view2 = this.b;
        switch (i2) {
            case 0:
                view2.removeOnAttachStateChangeListener(this);
                Object tag = view.getTag(R.id.pip_listen_layout_change);
                if (tag instanceof ViewTreeObserver.OnGlobalLayoutListener) {
                    view.getViewTreeObserver().removeOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) tag);
                    view.setTag(R.id.pip_listen_layout_change, null);
                }
                break;
            default:
                view2.removeOnAttachStateChangeListener(this);
                Object tag2 = view.getTag(R.id.key_tag_one);
                jc7 jc7Var = tag2 instanceof jc7 ? (jc7) tag2 : null;
                if (jc7Var != null) {
                    view.setTag(R.id.key_tag_one, null);
                    ab6 ab6Var = ct1.a;
                    if (ab6Var.B().containsKey(1000)) {
                        bt1Var = (bt1) js1.g(1000, ab6Var.B());
                    } else {
                        bt1Var = new bt1(1000);
                        ab6Var.B().put(1000, bt1Var);
                    }
                    bt1Var.d(jc7Var);
                }
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
