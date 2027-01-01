package defpackage;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding;
import com.newleaf.app.android.victor.manager.o;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class av2 extends QuickMultiTypeViewHolderNoBinding {
    public static final int a = Color.parseColor("#F2CA91");
    public static final int b = Color.parseColor("#FFF0DC");
    public static final int c = Color.parseColor("#FFFFFF");
    public static final int d = Color.parseColor("#FFF0E0");

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, sg4 sg4Var) {
        baseRecyclerViewRootViewHolder.getClass();
        sg4Var.getClass();
        super.onBindViewHolder(baseRecyclerViewRootViewHolder, sg4Var);
        TextView textView = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_title);
        String title = sg4Var.a.getTitle();
        if (title == null) {
            title = "";
        }
        textView.setText(title);
        TextView textView2 = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_des);
        String subtitle = sg4Var.a.getSubtitle();
        if (subtitle == null) {
            subtitle = "";
        }
        textView2.setText(subtitle);
        TextView textView3 = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_renewal);
        String buttonText = sg4Var.a.getButtonText();
        textView3.setText(buttonText != null ? buttonText : "");
        Lazy lazy = o.a;
        String strB = o.b(sg4Var.a.getMark(), null);
        TextView textView4 = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_vip_discount);
        if (strB == null || strB.length() <= 0) {
            goa.i(textView4);
        } else {
            goa.s(textView4);
            textView4.setText(strB);
        }
        goa.n(new hu2(baseRecyclerViewRootViewHolder, 1), baseRecyclerViewRootViewHolder.itemView);
        lt8.a.j1("appEntry_show", "discover_banner", o.d());
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj, List list) {
        BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder = (BaseRecyclerViewRootViewHolder) c0Var;
        sg4 sg4Var = (sg4) obj;
        baseRecyclerViewRootViewHolder.getClass();
        sg4Var.getClass();
        list.getClass();
        if (!(CollectionsKt.firstOrNull(list) instanceof Boolean)) {
            super.onBindViewHolder(baseRecyclerViewRootViewHolder, sg4Var, list);
            return;
        }
        Lazy lazy = o.a;
        String strB = o.b(sg4Var.a.getMark(), null);
        TextView textView = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_vip_discount);
        if (strB == null || strB.length() <= 0) {
            goa.i(textView);
        } else {
            goa.s(textView);
            textView.setText(strB);
        }
        TextView textView2 = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_title);
        String title = sg4Var.a.getTitle();
        if (title == null) {
            title = "";
        }
        textView2.setText(title);
        TextView textView3 = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_des);
        String subtitle = sg4Var.a.getSubtitle();
        textView3.setText(subtitle != null ? subtitle : "");
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final BaseRecyclerViewRootViewHolder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        View view = baseRecyclerViewRootViewHolderOnCreateViewHolder.itemView;
        view.getClass();
        u8b.t(view);
        View view2 = baseRecyclerViewRootViewHolderOnCreateViewHolder.itemView;
        view2.getClass();
        u8b.r(goa.e(4.0f), view2);
        View view3 = baseRecyclerViewRootViewHolderOnCreateViewHolder.itemView;
        int i2 = a;
        qx1 qx1Var = new qx1(i2, 0.0f);
        int i3 = b;
        view3.setBackground(new xx1(cd1.k(new rx1(cd1.k(qx1Var, new qx1(i3, 0.16f), new qx1(i2, 0.29f), new qx1(i3, 1.0f)), ji1.x() ? CustomBackgroundLinearDrawable$Angle.RIGHT_TO_LEFT : CustomBackgroundLinearDrawable$Angle.LEFT_TO_RIGHT)), z69.a(4.0f), new rx1(cd1.k(new qx1(c, 0.0f), new qx1(d, 0.1f)), CustomBackgroundLinearDrawable$Angle.TOP_BOTTOM), z69.a(0.5f), 0.0f, null, 0.0f, 0.0f, 496));
        baseRecyclerViewRootViewHolderOnCreateViewHolder.view(R.id.v_decoration).setScaleX(ji1.x() ? -1.0f : 1.0f);
        w34.J((TextView) baseRecyclerViewRootViewHolderOnCreateViewHolder.view(R.id.tv_title), new String[]{"#2D1300", "#642F00"}, 0);
        w34.J((TextView) baseRecyclerViewRootViewHolderOnCreateViewHolder.view(R.id.tv_des), new String[]{"#2D1300", "#642F00"}, 0);
        return baseRecyclerViewRootViewHolderOnCreateViewHolder;
    }
}
