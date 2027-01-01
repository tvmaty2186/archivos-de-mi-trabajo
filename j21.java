package defpackage;

import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding;
import com.newleaf.app.android.victor.hall.category.CategoryFilterViewV2;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class j21 extends QuickMultiTypeViewHolderNoBinding {
    public final /* synthetic */ CategoryFilterViewV2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j21(CategoryFilterViewV2 categoryFilterViewV2, AppCompatActivity appCompatActivity) {
        super(appCompatActivity, R.layout.item_category_v2_view);
        this.a = categoryFilterViewV2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0056  */
    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    public final void a(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, z11 z11Var) {
        boolean z;
        z11 z11Var2;
        String str;
        q bindingAdapter = baseRecyclerViewRootViewHolder.getBindingAdapter();
        TextView textView = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_text);
        String str2 = z11Var.c;
        String str3 = z11Var.b;
        b21 b21Var = z11Var.d;
        List list = b21Var.e;
        if (str2 == null) {
            str2 = "";
        }
        textView.setText(str2);
        List list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            if (list.isEmpty()) {
                z11Var2 = b21Var.d;
                if (z11Var2 == null) {
                    if (z11Var2 != null) {
                        str = z11Var2.b;
                    } else {
                        str = null;
                    }
                    if (Intrinsics.b(str, str3)) {
                    }
                } else {
                    if (z11Var2 != null) {
                        str = z11Var2.b;
                    } else {
                        str = null;
                    }
                    if (Intrinsics.b(str, str3)) {
                    }
                }
                z = true;
            }
            z = false;
        } else {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    if (list.isEmpty()) {
                        z11Var2 = b21Var.d;
                        if (z11Var2 == null || z11Var.a != 0) {
                            if (z11Var2 != null) {
                                str = z11Var2.b;
                            } else {
                                str = null;
                            }
                            if (Intrinsics.b(str, str3)) {
                            }
                        }
                    }
                    z = false;
                } else if (Intrinsics.b(((z11) it.next()).b, str3)) {
                }
                z = true;
            }
        }
        boolean z2 = z;
        textView.setTextAppearance(z2 ? R.style.rs_footnote_medium : R.style.rs_footnote_regular);
        textView.setTextColor(ji1.g(z2 ? R.color.rs_texticon_default_primary : R.color.rs_texticon_default_secondary));
        textView.setBackgroundResource(z2 ? R.drawable.bg_rs_fills_default_fill_3_stroke_line_3_corner49 : R.drawable.bg_rs_line_default_line_3_stroke_corner49);
        jr0.K(100, textView, new bd(z11Var, bindingAdapter, this.a, z2, 1));
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj, List list) {
        BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder = (BaseRecyclerViewRootViewHolder) c0Var;
        z11 z11Var = (z11) obj;
        baseRecyclerViewRootViewHolder.getClass();
        z11Var.getClass();
        list.getClass();
        if (list.contains("update")) {
            a(baseRecyclerViewRootViewHolder, z11Var);
        } else {
            super.onBindViewHolder(baseRecyclerViewRootViewHolder, z11Var, list);
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj) {
        BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder = (BaseRecyclerViewRootViewHolder) c0Var;
        z11 z11Var = (z11) obj;
        baseRecyclerViewRootViewHolder.getClass();
        z11Var.getClass();
        super.onBindViewHolder(baseRecyclerViewRootViewHolder, z11Var);
        a(baseRecyclerViewRootViewHolder, z11Var);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding
    public final void onBindViewHolder(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, Object obj) {
        z11 z11Var = (z11) obj;
        baseRecyclerViewRootViewHolder.getClass();
        z11Var.getClass();
        super.onBindViewHolder(baseRecyclerViewRootViewHolder, z11Var);
        a(baseRecyclerViewRootViewHolder, z11Var);
    }
}
