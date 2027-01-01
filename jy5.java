package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.newleaf.app.android.victor.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class jy5 extends Dialog {
    public final View a;

    public jy5(Activity activity, View view) {
        super(activity, R.style.Theme_Catalyst_LogBox);
        this.a = view;
        requestWindowFeature(1);
        if (view != null) {
            setContentView(view);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(-16777216));
        }
        View view = this.a;
        if (view != null) {
            kw3 kw3Var = new kw3(new lm4(4), 9);
            WeakHashMap weakHashMap = d7b.a;
            r6b.u(view, kw3Var);
        }
    }
}
