package defpackage;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.NegativeFeedBackPanelInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ic0 extends q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f3006i = 0;
    public final List j;
    public final Object k;

    public ic0(List list, h63 h63Var) {
        list.getClass();
        this.j = list;
        this.k = h63Var;
    }

    @Override // androidx.recyclerview.widget.q
    public final int getItemCount() {
        int i2 = this.f3006i;
        List list = this.j;
        switch (i2) {
            case 0:
                ArrayList arrayList = (ArrayList) list;
                if (arrayList.size() > 1) {
                    return Integer.MAX_VALUE;
                }
                return arrayList.size();
            case 1:
                return list.size();
            default:
                return list.size();
        }
    }

    @Override // androidx.recyclerview.widget.q
    public final void onBindViewHolder(c0 c0Var, int i2) {
        int i3 = this.f3006i;
        List list = this.j;
        switch (i3) {
            case 0:
                c0Var.getClass();
                ((hc0) this.k).m(c0Var, i2 % ((ArrayList) list).size());
                break;
            case 1:
                ly6 ly6Var = (ly6) c0Var;
                ly6Var.getClass();
                NegativeFeedBackPanelInfo negativeFeedBackPanelInfo = (NegativeFeedBackPanelInfo) list.get(i2);
                ly6Var.c.q.setText(negativeFeedBackPanelInfo.getValue());
                goa.n(new r55(16, this, negativeFeedBackPanelInfo), ly6Var.itemView);
                break;
            default:
                u8a u8aVar = (u8a) c0Var;
                u8aVar.getClass();
                v8a v8aVar = (v8a) list.get(i2);
                u8aVar.c.setText(String.valueOf(v8aVar.a));
                u8aVar.d.setText(v8aVar.b);
                u8aVar.e.setText(v8aVar.c);
                TextView textView = u8aVar.f;
                textView.setText("已适配");
                textView.setBackgroundResource(R.drawable.bg_ffffff_border_corner_4);
                textView.setTextColor(Color.parseColor("#4CAF50"));
                u8aVar.itemView.setOnClickListener(new zo0(11, this, v8aVar));
                break;
        }
    }

    @Override // androidx.recyclerview.widget.q
    public final c0 onCreateViewHolder(ViewGroup viewGroup, int i2) {
        switch (this.f3006i) {
            case 0:
                viewGroup.getClass();
                return ((hc0) this.k).f(viewGroup);
            case 1:
                viewGroup.getClass();
                hb5 hb5Var = (hb5) z02.c(LayoutInflater.from(viewGroup.getContext()), R.layout.item_negative_feedback_option_layout, viewGroup, false);
                hb5Var.getClass();
                return new ly6(hb5Var);
            default:
                viewGroup.getClass();
                View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_dialog_test, viewGroup, false);
                viewInflate.getClass();
                return new u8a(viewInflate);
        }
    }

    public ic0(ArrayList arrayList, hc0 hc0Var) {
        this.j = arrayList;
        this.k = hc0Var;
    }

    public ic0(List list, p8a p8aVar) {
        list.getClass();
        this.j = list;
        this.k = p8aVar;
    }
}
