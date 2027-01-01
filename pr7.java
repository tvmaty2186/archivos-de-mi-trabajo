package defpackage;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.plantgrass.b;
import com.newleaf.app.android.victor.view.ExpandTextView3;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class pr7 extends QuickMultiTypeViewHolder2 {
    public final b a;
    public final Function1 b;

    public pr7(ds5 ds5Var, b bVar, Function1 function1) {
        super(ds5Var, 0, R.layout.item_plant_grass_series_detail_header);
        this.a = bVar;
        this.b = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, or7 or7Var) {
        holder.getClass();
        or7Var.getClass();
        super.onBindViewHolder(holder, or7Var);
        fc5 fc5Var = (fc5) holder.getDataBinding();
        AppCompatTextView appCompatTextView = fc5Var.y;
        AppCompatImageView appCompatImageView = fc5Var.r;
        appCompatTextView.setText(or7Var.b);
        fc5Var.w.setText(or7Var.c);
        String str = or7Var.e;
        boolean zV = StringsKt.V(str);
        Group group = fc5Var.q;
        boolean z = false;
        if (zV) {
            group.getClass();
            group.setVisibility(8);
        } else {
            group.getClass();
            group.setVisibility(0);
            ExpandTextView3 expandTextView3 = fc5Var.v;
            boolean z2 = or7Var.l;
            expandTextView3.getClass();
            boolean zB = Intrinsics.b(expandTextView3.q.toString(), str.toString());
            boolean zB2 = Intrinsics.b(null, null);
            if (!zB || !zB2 || expandTextView3.r != z2) {
                expandTextView3.q = str;
                expandTextView3.r = z2;
                expandTextView3.requestLayout();
                expandTextView3.invalidate();
            }
        }
        AppCompatTextView appCompatTextView2 = fc5Var.z;
        appCompatTextView2.getClass();
        v23 v23Var = new v23();
        v23Var.a(String.valueOf(or7Var.f3835h), new gd7(4));
        v23Var.a(dv9.h("/", or7Var.f3836i), new gd7(5));
        Unit unit = Unit.a;
        appCompatTextView2.setText(v23Var.a);
        fc5Var.x.setText(mq5.R(or7Var.j));
        goa.n(new ft6(this, 5, fc5Var, or7Var), fc5Var.A);
        Object tag = appCompatImageView.getTag();
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        if (bool != null && !bool.equals(Boolean.valueOf(or7Var.k))) {
            z = true;
        }
        appCompatImageView.setTag(Boolean.valueOf(or7Var.k));
        b(fc5Var, or7Var.k, z);
        f6c.A(fc5Var.s, or7Var.d, Integer.valueOf(R.drawable.icon_default_head), null, null, new Pair(Integer.valueOf(goa.e(24.0f)), Integer.valueOf(goa.e(24.0f))), false, null, 8088);
    }

    public final void b(fc5 fc5Var, boolean z, boolean z2) {
        View view = fc5Var.A;
        AppCompatImageView appCompatImageView = fc5Var.r;
        view.setBackgroundResource(z ? R.drawable.bg_rs_fills_default_fill_5_corner24 : R.drawable.bg_rs_fills_brand_default_corner24);
        fc5Var.u.setText(z ? R.string.added : R.string.add_to_my_list);
        if (!z2) {
            appCompatImageView.clearAnimation();
            appCompatImageView.setImageResource(z ? R.drawable.icon_collect_yellow_16 : R.drawable.icon_collect_white_16);
            return;
        }
        appCompatImageView.getClass();
        appCompatImageView.clearAnimation();
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(appCompatImageView.getContext(), R.anim.baner_text_anim_click_in);
        animationLoadAnimation.setDuration(120L);
        animationLoadAnimation.setAnimationListener(new hr1(new we1(appCompatImageView, z, this), 2));
        appCompatImageView.startAnimation(animationLoadAnimation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        ((fc5) holderOnCreateViewHolder.getDataBinding()).E.setBackground(new asa(new float[]{0.0f, 0.5f, 1.0f}, new int[]{Color.parseColor("#66AD0D0D"), Color.parseColor("#00AD0D0D"), Color.parseColor("#00000000")}));
        ((fc5) holderOnCreateViewHolder.getDataBinding()).v.setClickExpandAction(this.b);
        return holderOnCreateViewHolder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onViewRecycled(c0 c0Var) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        holder.getClass();
        ((fc5) holder.getDataBinding()).A.setOnClickListener(null);
        ((fc5) holder.getDataBinding()).r.clearAnimation();
        ((fc5) holder.getDataBinding()).r.setTag(null);
        super.onViewRecycled(holder);
    }
}
