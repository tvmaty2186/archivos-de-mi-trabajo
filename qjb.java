package defpackage;

import android.animation.Animator;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.common.vote.VoteCommend;
import com.newleaf.app.android.victor.common.vote.b;
import com.newleaf.app.android.victor.common.vote.v2.d;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qjb extends QuickMultiTypeViewHolder2 {
    public final d a;
    public final LinkedHashMap b;
    public final LinkedHashMap c;
    public final LinkedHashMap d;
    public final LinkedHashMap e;
    public int f;
    public final int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qjb(ds5 ds5Var, d dVar) {
        super(ds5Var, 0, R.layout.item_vote_recommend_layout);
        dVar.getClass();
        this.a = dVar;
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = new LinkedHashMap();
        this.g = 12;
    }

    public static void a(View view) {
        Iterator it = cd1.i(Integer.valueOf(R.id.tag_view_vote_like_pop_animator), Integer.valueOf(R.id.tag_view_vote_like_pop_alpha_animator)).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            Object tag = view.getTag(iIntValue);
            Animator animator = tag instanceof Animator ? (Animator) tag : null;
            if (animator != null && animator.isRunning()) {
                animator.cancel();
            }
            view.setTag(iIntValue, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, VoteCommend voteCommend) {
        Integer numValueOf = Integer.valueOf(R.drawable.icon_default_head);
        holder.getClass();
        voteCommend.getClass();
        super.onBindViewHolder(holder, voteCommend);
        sg5 sg5Var = (sg5) holder.getDataBinding();
        ConstraintLayout constraintLayout = sg5Var.s;
        Group group = sg5Var.u;
        TextView textView = sg5Var.z;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#0DFFC896"));
        gradientDrawable.setCornerRadius(goa.e(4.0f));
        constraintLayout.setBackground(gradientDrawable);
        AppCompatTextView appCompatTextView = sg5Var.y;
        String text = voteCommend.getText();
        if (text == null) {
            text = "";
        }
        appCompatTextView.setText(text);
        textView.getClass();
        w34.r(textView);
        textView.setText(String.valueOf(mq5.r(voteCommend.getHot())));
        String pic = voteCommend.getPic();
        if (pic == null || pic.length() == 0) {
            group.getClass();
            group.setVisibility(8);
        } else {
            group.getClass();
            group.setVisibility(0);
            Set set = x94.a;
            String pic2 = voteCommend.getPic();
            ImageView imageView = sg5Var.v;
            imageView.getClass();
            x94.c(pic2, imageView, numValueOf, numValueOf, new Pair(Integer.valueOf(z69.a(30.0f)), Integer.valueOf(z69.a(30.0f))), false, false, false, null, 8112);
        }
        ConstraintLayout constraintLayout2 = sg5Var.x;
        constraintLayout2.getClass();
        jr0.O(constraintLayout2, goa.e(4.0f));
        sg5Var.w.setOnClickListener(new b(this, voteCommend, sg5Var, 1));
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        return super.onCreateViewHolder(layoutInflater, viewGroup);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onViewRecycled(c0 c0Var) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        Integer numValueOf = Integer.valueOf(R.id.tag_view_vote_like_btn_animator);
        holder.getClass();
        super.onViewRecycled(holder);
        LinkedHashMap linkedHashMap = this.d;
        for (xh5 xh5Var : linkedHashMap.values()) {
            if (xh5Var != null) {
                xh5Var.h(null);
            }
        }
        linkedHashMap.clear();
        sg5 sg5Var = (sg5) holder.getDataBinding();
        sg5Var.w.setOnClickListener(null);
        FrameLayout frameLayout = sg5Var.t;
        frameLayout.getClass();
        int childCount = frameLayout.getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                break;
            }
            View childAt = frameLayout.getChildAt(childCount);
            childAt.getClass();
            a(childAt);
        }
        frameLayout.removeAllViews();
        for (Pair pair : cd1.i(new Pair(sg5Var.w, numValueOf), new Pair(sg5Var.r, numValueOf), new Pair(sg5Var.A, Integer.valueOf(R.id.tag_view_animator)), new Pair(sg5Var.q, Integer.valueOf(R.id.tag_view_vote_like_btn_alpha_animator)))) {
            Object objComponent1 = pair.component1();
            objComponent1.getClass();
            Object tag = ((View) objComponent1).getTag(((Number) pair.component2()).intValue());
            Animator animator = tag instanceof Animator ? (Animator) tag : null;
            if (animator != null && animator.isRunning()) {
                animator.cancel();
            }
        }
    }
}
