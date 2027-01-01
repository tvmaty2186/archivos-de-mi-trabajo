package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.tabs.b;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.MainFragment;
import com.newleaf.app.android.victor.hall.TabType;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class m46 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ MainFragment a;

    public m46(MainFragment mainFragment) {
        this.a = mainFragment;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        MainFragment mainFragment = this.a;
        ArrayList arrayList = mainFragment.g;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                i3 = -1;
                break;
            }
            Object obj = arrayList.get(i4);
            i4++;
            if (((h46) obj).a == TabType.REWARDS) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 != -1) {
            b bVarH = ((k8) mainFragment.k()).x.h(i3);
            View view = bVarH != null ? bVarH.f : null;
            if (view != null) {
                TextView textView = (TextView) view.findViewById(R.id.tv_tab);
                int[] iArr = new int[2];
                textView.getLocationInWindow(iArr);
                float fMeasureText = (textView.getPaint().measureText(textView.getText().toString()) / 2.0f) + iArr[0];
                if (fMeasureText != 0.0f) {
                    float fI = fMeasureText / z69.i();
                    View view2 = ((k8) mainFragment.k()).y;
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                        if (ji1.x()) {
                            fI = 1.0f - fI;
                        }
                        layoutParams2.E = fI;
                    }
                    view2.setLayoutParams(layoutParams);
                }
            }
        }
        int size2 = arrayList.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size2) {
                i2 = -1;
                break;
            }
            Object obj2 = arrayList.get(i5);
            i5++;
            if (((h46) obj2).a == TabType.FOR_YOU) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 != -1) {
            b bVarH2 = ((k8) mainFragment.k()).x.h(i2);
            View view3 = bVarH2 != null ? bVarH2.f : null;
            if (view3 != null) {
                ((TextView) view3.findViewById(R.id.tv_tab)).getLocationInWindow(new int[2]);
            }
        }
        ((k8) mainFragment.k()).x.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
