package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.tabs.b;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.dialog.RewardGuideDialog;
import com.newleaf.app.android.victor.hall.MainFragment;
import com.newleaf.app.android.victor.hall.TabType;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class n46 implements View.OnLayoutChangeListener {
    public final /* synthetic */ ws1 a;
    public final /* synthetic */ Ref$ObjectRef b;
    public final /* synthetic */ Ref$ObjectRef c;
    public final /* synthetic */ MainFragment d;
    public final /* synthetic */ TabType e;

    public n46(ws1 ws1Var, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, MainFragment mainFragment, TabType tabType) {
        this.a = ws1Var;
        this.b = ref$ObjectRef;
        this.c = ref$ObjectRef2;
        this.d = mainFragment;
        this.e = tabType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        h46 h46Var;
        View view2;
        view.removeOnLayoutChangeListener(this);
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = -1;
        MainFragment mainFragment = this.d;
        ArrayList arrayList = mainFragment.g;
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            h46Var = null;
            if (i11 >= size) {
                break;
            }
            Object obj = arrayList.get(i11);
            i11++;
            int i12 = i10 + 1;
            if (i10 < 0) {
                cd1.n();
                throw null;
            }
            h46Var = (h46) obj;
            if (h46Var.a == TabType.REWARDS) {
                ref$IntRef.element = i10;
                break;
            }
            i10 = i12;
        }
        if (ref$IntRef.element == -1 || h46Var == null) {
            return;
        }
        RewardGuideDialog rewardGuideDialog = new RewardGuideDialog();
        String str = (String) this.b.element;
        if (str == null) {
            str = "";
        }
        rewardGuideDialog.f1953i = str;
        String str2 = (String) this.c.element;
        rewardGuideDialog.j = str2 != null ? str2 : "";
        b bVarH = ((k8) mainFragment.k()).x.h(ref$IntRef.element);
        if (bVarH == null || (view2 = bVarH.f) == null) {
            return;
        }
        view2.getGlobalVisibleRect(rewardGuideDialog.k);
        rewardGuideDialog.o = new vg1(view2, 2);
        TextView textView = (TextView) view2.findViewById(R.id.tv_tab);
        if (textView != null) {
            textView.getGlobalVisibleRect(rewardGuideDialog.m);
            CharSequence text = textView.getText();
            text.getClass();
            rewardGuideDialog.n = text;
        }
        ImageView imageView = (ImageView) view2.findViewById(R.id.iv_tab);
        if (imageView != null) {
            imageView.getGlobalVisibleRect(rewardGuideDialog.l);
            rewardGuideDialog.p = new xr2(mainFragment, 14);
            rewardGuideDialog.q = new ub1(this.a, 2, mainFragment, ref$IntRef);
        }
        HashMap map = nk2.a;
        nk2.a(this.e).b(rewardGuideDialog);
    }
}
