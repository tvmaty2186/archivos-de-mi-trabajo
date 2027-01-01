package com.newleaf.app.android.victor.common.vote;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteFragmentV2;
import com.newleaf.app.android.victor.util.ValueAnimatorSet$PlayMode;
import com.newleaf.app.android.victor.util.p;
import com.newleaf.app.android.victor.view.ScrollTextView;
import defpackage.bb3;
import defpackage.bh7;
import defpackage.cd1;
import defpackage.dd1;
import defpackage.djb;
import defpackage.ds5;
import defpackage.fjb;
import defpackage.gf8;
import defpackage.gjb;
import defpackage.goa;
import defpackage.hjb;
import defpackage.ijb;
import defpackage.jjb;
import defpackage.jr0;
import defpackage.ki1;
import defpackage.ng5;
import defpackage.os6;
import defpackage.qjb;
import defpackage.s2b;
import defpackage.uo5;
import defpackage.vr9;
import defpackage.w34;
import defpackage.y94;
import defpackage.yt9;
import defpackage.z69;
import defpackage.za3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c extends QuickMultiTypeViewHolder2 {
    public final com.newleaf.app.android.victor.common.vote.v2.d a;
    public long b;
    public int c;
    public yt9 d;
    public yt9 e;
    public ObjectAnimator f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1934h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1935i;
    public int j;
    public int k;
    public int l;
    public int m;
    public za3 n;
    public bb3 o;
    public qjb p;

    public c(EpisodeVoteFragmentV2 episodeVoteFragmentV2, com.newleaf.app.android.victor.common.vote.v2.d dVar) {
        super(episodeVoteFragmentV2, 0, R.layout.item_vote_content_layout);
        this.a = dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(QuickMultiTypeViewHolder2.Holder holder) {
        ng5 ng5Var = (ng5) holder.getDataBinding();
        Lazy lazy = s2b.a;
        s2b.k().g(" get_more_vote_guide_animator", true);
        LottieAnimationView lottieAnimationView = ng5Var.u;
        lottieAnimationView.getClass();
        lottieAnimationView.setVisibility(0);
        LottieAnimationView lottieAnimationView2 = ng5Var.u;
        lottieAnimationView2.i();
        lottieAnimationView2.c(new hjb(ng5Var));
    }

    public static void c(View view) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        List listI = cd1.i("#00F8C18E", "#F8C18E", "#00F8C18E");
        ArrayList arrayList = new ArrayList(dd1.o(listI, 10));
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Color.parseColor((String) it.next())));
        }
        gradientDrawable.setColors(CollectionsKt.p0(arrayList));
        gradientDrawable.setOrientation(uo5.a);
        view.setBackground(gradientDrawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, BookVoteBean bookVoteBean) {
        holder.getClass();
        bookVoteBean.getClass();
        super.onBindViewHolder(holder, bookVoteBean);
        ng5 ng5Var = (ng5) holder.getDataBinding();
        View view = ng5Var.v;
        ConstraintLayout constraintLayout = ng5Var.r;
        TextView textView = ng5Var.C;
        View view2 = ng5Var.K;
        AppCompatTextView appCompatTextView = ng5Var.y;
        view.getClass();
        c(view);
        View view3 = ng5Var.w;
        view3.getClass();
        c(view3);
        AppCompatTextView appCompatTextView2 = ng5Var.B;
        appCompatTextView2.getClass();
        appCompatTextView2.setTextColor(-1);
        w34.J(appCompatTextView2, new String[]{"#FF9350", "#FFF1D9"}, 1);
        AppCompatTextView appCompatTextView3 = ng5Var.G;
        appCompatTextView3.getClass();
        appCompatTextView3.setTextColor(-1);
        w34.J(appCompatTextView3, new String[]{"#FF9350", "#FFF1D9"}, 1);
        VoteBar ranking = bookVoteBean.getRanking();
        if (ranking != null) {
            AppCompatTextView appCompatTextView4 = ng5Var.A;
            String title = ranking.getTitle();
            if (title == null) {
                title = "";
            }
            appCompatTextView4.setText(title);
            String string = appCompatTextView2.getContext().getString(R.string.vote_ranking);
            string.getClass();
            appCompatTextView2.setText(String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(ranking.getNumber())}, 1)));
        }
        VoteBar number_votes = bookVoteBean.getNumber_votes();
        if (number_votes != null) {
            AppCompatTextView appCompatTextView5 = ng5Var.H;
            String title2 = number_votes.getTitle();
            if (title2 == null) {
                title2 = "";
            }
            appCompatTextView5.setText(title2);
            this.l = number_votes.getNumber();
            ScrollTextView scrollTextView = ng5Var.I;
            scrollTextView.getClass();
            ScrollTextView.a(scrollTextView, goa.t(Integer.valueOf(this.l)));
        }
        VoteBar vote_lead = bookVoteBean.getVote_lead();
        if (vote_lead != null) {
            AppCompatTextView appCompatTextView6 = ng5Var.F;
            String title3 = vote_lead.getTitle();
            appCompatTextView6.setText(title3 != null ? title3 : "");
            appCompatTextView3.setText(goa.t(Integer.valueOf(vote_lead.getNumber())));
        }
        this.m = bookVoteBean.getDaily_left();
        TextView textView2 = ng5Var.D;
        textView2.setText(textView2.getContext().getString(R.string.daily_vote_available, String.valueOf(this.m)));
        textView.setText(bookVoteBean.getDaily_left() > 0 ? textView.getContext().getString(R.string.text_vote) : textView.getContext().getString(R.string.vote_tomorrow));
        RecyclerView recyclerView = ng5Var.x;
        recyclerView.getClass();
        bh7.U(recyclerView);
        view2.getClass();
        jr0.O(view2, goa.e(3.0f));
        Context context = view2.getContext();
        context.getClass();
        view2.setBackground(new djb(context, djb.f2625i, R.drawable.btn_vote_light, 3));
        constraintLayout.setAlpha(bookVoteBean.getDaily_left() <= 0 ? 0.3f : 1.0f);
        appCompatTextView.getClass();
        jr0.O(appCompatTextView, goa.e(3.0f));
        Context context2 = appCompatTextView.getContext();
        context2.getClass();
        appCompatTextView.setBackground(new djb(context2, djb.j, R.drawable.btn_vote_campaign, 3));
        int i2 = 0;
        if (bookVoteBean.getDaily_left() <= 0) {
            Lazy lazy = s2b.a;
            if (!s2b.k().a(" get_more_vote_guide_animator", false).booleanValue()) {
                b(holder);
            }
        }
        goa.n(new vr9(20, bookVoteBean, this), appCompatTextView);
        goa.n(new fjb(this, 0), ng5Var.z);
        Group group = ng5Var.t;
        group.getClass();
        Arguments arguments = this.a.f1944h;
        group.setVisibility(arguments != null ? arguments.getShowViewFullRank() : true ? 0 : 8);
        constraintLayout.setOnClickListener(new b(this, ng5Var, holder, i2));
    }

    public final void d(View view) {
        Path path = new Path();
        path.moveTo(view.getScaleX(), view.getScaleY());
        path.lineTo(view.getScaleX() * 0.7f, view.getScaleY() * 0.7f);
        Unit unit = Unit.a;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", "scaleY", path);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationY", 0.0f, -goa.e(12.0f));
        Map map = y94.a;
        if (y94.b()) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(500L);
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.addListener(new ijb(this, 5));
            animatorSet.addListener(new jjb(this, view, 2));
            animatorSet.addListener(new ijb(this, 4));
            gf8.e(animatorSet, view, R.id.tag_view_vote_pop_animator);
        } else {
            p pVar = new p();
            pVar.a(objectAnimatorOfFloat);
            pVar.a(objectAnimatorOfFloat2);
            pVar.d(500L);
            pVar.f(ValueAnimatorSet$PlayMode.TOGETHER);
            pVar.f2329h = new fjb(this, 3);
            pVar.j = new fjb(this, 4);
            pVar.f2330i = new gjb(this, view, 1);
            pVar.g();
        }
        ObjectAnimator objectAnimator = this.f;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        yt9 yt9Var = this.e;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        ds5 mLifecycleOwner = getMLifecycleOwner();
        this.e = mLifecycleOwner != null ? ki1.C(androidx.lifecycle.b.a(mLifecycleOwner), null, null, new VoteContentViewHolder$votePopDismissAnimator$5(this, view, null), 3) : null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        ng5 ng5Var = (ng5) holderOnCreateViewHolder.getDataBinding();
        if (z69.m(os6.a.d())) {
            View view = ng5Var.L;
            view.getClass();
            goa.l(goa.e(-12.0f), view);
        } else {
            View view2 = ng5Var.L;
            view2.getClass();
            goa.l(goa.e(-6.0f), view2);
        }
        RecyclerView recyclerView = ng5Var.x;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        com.newleaf.app.android.victor.common.vote.v2.d dVar = this.a;
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(dVar.k);
        qjb qjbVar = new qjb(getMLifecycleOwner(), dVar);
        this.p = qjbVar;
        observableListMultiTypeAdapter.register(VoteCommend.class, (ItemViewDelegate) qjbVar);
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        return holderOnCreateViewHolder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onViewRecycled(c0 c0Var) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        holder.getClass();
        super.onViewRecycled(holder);
        ((ng5) holder.getDataBinding()).u.d();
        yt9 yt9Var = this.e;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        yt9 yt9Var2 = this.d;
        if (yt9Var2 != null) {
            yt9Var2.h(null);
        }
        for (Pair pair : cd1.i(new Pair(((ng5) holder.getDataBinding()).s, Integer.valueOf(R.id.tag_view_vote_pop_animator)), new Pair(((ng5) holder.getDataBinding()).s, Integer.valueOf(R.id.tag_view_vote_pop_alpha_animator)), new Pair(((ng5) holder.getDataBinding()).r, Integer.valueOf(R.id.tag_view_vote_btn_animator)), new Pair(((ng5) holder.getDataBinding()).L, Integer.valueOf(R.id.tag_view_vote_bg_alpha_animator)))) {
            Object objComponent1 = pair.component1();
            objComponent1.getClass();
            View view = (View) objComponent1;
            int iIntValue = ((Number) pair.component2()).intValue();
            Object tag = view.getTag(iIntValue);
            Animator animator = tag instanceof Animator ? (Animator) tag : null;
            if (animator != null) {
                view.setTag(iIntValue, null);
                if (animator.isRunning()) {
                    animator.cancel();
                }
            }
        }
    }
}
