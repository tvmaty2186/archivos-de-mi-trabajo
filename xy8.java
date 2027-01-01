package defpackage;

import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class xy8 {
    public static final void a(of5 of5Var, String str) {
        boolean z = str == null || str.length() == 0;
        AppCompatTextView appCompatTextView = of5Var.u;
        LinearLayout linearLayout = of5Var.s;
        if (str == null) {
            str = "";
        }
        appCompatTextView.setText(str);
        of5Var.u.setVisibility(!z ? 0 : 8);
        of5Var.r.setVisibility(z ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        if (z) {
            layoutParams2.u = -1;
            layoutParams2.v = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = 0;
            layoutParams2.setMarginEnd(0);
        } else {
            layoutParams2.u = R.id.icon_coins;
            layoutParams2.v = -1;
            ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = goa.e(8.0f);
            layoutParams2.setMarginEnd(goa.e(8.0f));
        }
        linearLayout.setLayoutParams(layoutParams2);
    }
}
