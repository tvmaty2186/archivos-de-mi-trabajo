package defpackage;

import android.view.View;
import android.widget.AdapterView;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.appcompat.widget.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class c7 implements AdapterView.OnItemClickListener, View.OnClickListener, View.OnLongClickListener, PopupWindow.OnDismissListener {
    public final /* synthetic */ ActivityChooserView a;

    public c7(ActivityChooserView activityChooserView) {
        this.a = activityChooserView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ActivityChooserView activityChooserView = this.a;
        b7 b7Var = activityChooserView.a;
        if (view == activityChooserView.f) {
            activityChooserView.a();
            b7Var.getClass();
            throw null;
        }
        if (view != activityChooserView.d) {
            throw new IllegalArgumentException();
        }
        b7Var.getClass();
        throw new IllegalStateException("No data model. Did you call #setDataModel?");
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        b bVar;
        hh6 hh6Var;
        ActivityChooserView activityChooserView = this.a;
        PopupWindow.OnDismissListener onDismissListener = activityChooserView.j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
        y5 y5Var = activityChooserView.g;
        if (y5Var == null || (bVar = y5Var.b) == null || (hh6Var = bVar.c) == null) {
            return;
        }
        hh6Var.d(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
        ((b7) adapterView.getAdapter()).getClass();
        ActivityChooserView activityChooserView = this.a;
        activityChooserView.a();
        activityChooserView.a.getClass();
        throw null;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ActivityChooserView activityChooserView = this.a;
        if (view != activityChooserView.f) {
            throw new IllegalArgumentException();
        }
        activityChooserView.a.getClass();
        throw null;
    }
}
