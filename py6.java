package defpackage;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class py6 extends q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f3918i;
    public final h63 j;
    public final /* synthetic */ qy6 k;

    public py6(qy6 qy6Var, List list, h63 h63Var) {
        list.getClass();
        this.k = qy6Var;
        this.f3918i = list;
        this.j = h63Var;
    }

    @Override // androidx.recyclerview.widget.q
    public final int getItemCount() {
        return this.f3918i.size();
    }

    @Override // androidx.recyclerview.widget.q
    public final void onBindViewHolder(c0 c0Var, int i2) {
        oy6 oy6Var = (oy6) c0Var;
        oy6Var.getClass();
        String str = (String) this.f3918i.get(i2);
        py6 py6Var = oy6Var.d;
        qy6 qy6Var = py6Var.k;
        i93 i93Var = oy6Var.c;
        str.getClass();
        if (i2 == 0) {
            ((TextView) i93Var.d).setVisibility(0);
            ((RoundImageView) i93Var.c).setAlpha(0.4f);
            qy6.u(qy6Var, (TextView) i93Var.d, Color.parseColor("#141414"), Color.parseColor("#00141414"), goa.g(4.0f));
        } else if (i2 == 1) {
            ((TextView) i93Var.d).setVisibility(8);
            ((RoundImageView) i93Var.c).setAlpha(1.0f);
        } else if (i2 == py6Var.f3918i.size() - 1) {
            ((TextView) i93Var.d).setVisibility(0);
            ((RoundImageView) i93Var.c).setAlpha(0.4f);
            qy6.u(qy6Var, (TextView) i93Var.d, Color.parseColor("#00141414"), Color.parseColor("#141414"), goa.g(4.0f));
        } else {
            ((TextView) i93Var.d).setVisibility(8);
            ((RoundImageView) i93Var.c).setAlpha(0.4f);
        }
        oy6Var.a(i2, str);
    }

    @Override // androidx.recyclerview.widget.q
    public final c0 onCreateViewHolder(ViewGroup viewGroup, int i2) {
        viewGroup.getClass();
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_dialog_negative_feed_back_tips_img, viewGroup, false);
        int i3 = R.id.iv_image;
        RoundImageView roundImageView = (RoundImageView) qhc.z(R.id.iv_image, viewInflate);
        if (roundImageView != null) {
            i3 = R.id.tv_bg_cover;
            TextView textView = (TextView) qhc.z(R.id.tv_bg_cover, viewInflate);
            if (textView != null) {
                return new oy6(this, new i93((ConstraintLayout) viewInflate, roundImageView, textView, false, 13));
            }
        }
        j2b.o("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
        return null;
    }

    @Override // androidx.recyclerview.widget.q
    public final void onBindViewHolder(c0 c0Var, int i2, List list) {
        oy6 oy6Var = (oy6) c0Var;
        oy6Var.getClass();
        list.getClass();
        if (list.contains("config_changed")) {
            String str = (String) this.f3918i.get(i2);
            str.getClass();
            oy6Var.a(i2, str);
            return;
        }
        super.onBindViewHolder(oy6Var, i2, list);
    }
}
