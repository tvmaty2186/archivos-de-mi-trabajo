package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.VipBenefitsList;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class u88 extends q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4266i;
    public List j;

    public u88(int i2) {
        this.f4266i = i2;
        switch (i2) {
            case 1:
                break;
            default:
                this.j = new ArrayList();
                break;
        }
    }

    @Override // androidx.recyclerview.widget.q
    public final int getItemCount() {
        switch (this.f4266i) {
            case 0:
                return ((ArrayList) this.j).size();
            default:
                return this.j.isEmpty() ? 0 : Integer.MAX_VALUE;
        }
    }

    @Override // androidx.recyclerview.widget.q
    public final void onBindViewHolder(c0 c0Var, int i2) {
        switch (this.f4266i) {
            case 0:
                t88 t88Var = (t88) c0Var;
                t88Var.getClass();
                s88 s88Var = (s88) ((ArrayList) this.j).get(i2);
                s88Var.getClass();
                ed5 ed5Var = t88Var.c;
                String str = s88Var.b;
                String str2 = s88Var.c;
                Integer num = s88Var.d;
                boolean z = str == null || str.length() == 0;
                ConstraintLayout constraintLayout = ed5Var.u;
                TextView textView = ed5Var.r;
                TextView textView2 = ed5Var.x;
                TextView textView3 = ed5Var.w;
                ImageView imageView = ed5Var.s;
                TextView textView4 = ed5Var.v;
                constraintLayout.getClass();
                ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                if (layoutParams == null) {
                    j2b.o("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                } else {
                    layoutParams.height = !z ? -2 : z69.a(56.0f);
                    constraintLayout.setLayoutParams(layoutParams);
                    int iA = !z ? z69.a(16.0f) : 0;
                    constraintLayout.setPadding(constraintLayout.getPaddingLeft(), iA, constraintLayout.getPaddingRight(), iA);
                    imageView.getClass();
                    int i3 = 8;
                    imageView.setVisibility(num != null ? 0 : 8);
                    if (num != null) {
                        imageView.setImageResource(num.intValue());
                    }
                    textView3.setText(s88Var.a);
                    textView3.setMaxLines(1);
                    if (str == null) {
                        str = "";
                    }
                    textView4.setText(str);
                    textView4.setMaxLines(1);
                    textView4.setVisibility(!z ? 0 : 8);
                    textView2.setText(str2 == null ? "" : str2);
                    textView2.setVisibility((str2 == null || str2.length() == 0) ? 8 : 0);
                    int i4 = s88Var.f;
                    boolean z2 = i4 > 0;
                    textView.setText(z2 ? i4 > 99 ? "99+" : String.valueOf(i4) : "");
                    textView.setVisibility(z2 ? 0 : 8);
                    View view = ed5Var.t;
                    view.getClass();
                    if (s88Var.e && !z2) {
                        i3 = 0;
                    }
                    view.setVisibility(i3);
                    ed5Var.q.setScaleX(ji1.x() ? -1.0f : 1.0f);
                    constraintLayout.setOnClickListener(new e15(s88Var, 24));
                }
                break;
            default:
                c98 c98Var = (c98) c0Var;
                c98Var.getClass();
                List list = this.j;
                VipBenefitsList vipBenefitsList = (VipBenefitsList) list.get(i2 % list.size());
                Set set = x94.a;
                String img = vipBenefitsList.getImg();
                i93 i93Var = c98Var.c;
                x94.g(img, (ImageView) i93Var.c, Integer.valueOf(R.drawable.icon_defualt_benefits), null, null, null, false, false, false, null, 8184);
                ((TextView) i93Var.d).setText(vipBenefitsList.getName());
                break;
        }
    }

    @Override // androidx.recyclerview.widget.q
    public final c0 onCreateViewHolder(ViewGroup viewGroup, int i2) {
        switch (this.f4266i) {
            case 0:
                viewGroup.getClass();
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
                int i3 = ed5.y;
                ed5 ed5Var = (ed5) z02.c(layoutInflaterFrom, R.layout.item_profile_list_entry, viewGroup, false);
                ed5Var.getClass();
                return new t88(ed5Var);
            default:
                viewGroup.getClass();
                View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_profile_v2_benefit, viewGroup, false);
                int i4 = R.id.iv_icon;
                ImageView imageView = (ImageView) qhc.z(R.id.iv_icon, viewInflate);
                if (imageView != null) {
                    i4 = R.id.tv_text;
                    TextView textView = (TextView) qhc.z(R.id.tv_text, viewInflate);
                    if (textView != null) {
                        return new c98(new i93((LinearLayout) viewInflate, imageView, textView, false, 14));
                    }
                }
                j2b.o("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i4)));
                return null;
        }
    }
}
