package com.newleaf.app.android.victor.common.vote;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Path;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.util.ValueAnimatorSet$PlayMode;
import com.newleaf.app.android.victor.util.p;
import defpackage.ds5;
import defpackage.dv9;
import defpackage.fjb;
import defpackage.gf8;
import defpackage.gjb;
import defpackage.goa;
import defpackage.h25;
import defpackage.i2b;
import defpackage.ijb;
import defpackage.j57;
import defpackage.jjb;
import defpackage.ki1;
import defpackage.mq5;
import defpackage.ng5;
import defpackage.qjb;
import defpackage.r32;
import defpackage.s2b;
import defpackage.sg5;
import defpackage.xh5;
import defpackage.y94;
import defpackage.yt9;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ QuickMultiTypeViewHolder2 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ b(QuickMultiTypeViewHolder2 quickMultiTypeViewHolder2, Object obj, Object obj2, int i2) {
        this.a = i2;
        this.b = quickMultiTypeViewHolder2;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004b  */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Integer numValueOf;
        String strH;
        boolean z;
        int i2 = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        QuickMultiTypeViewHolder2 quickMultiTypeViewHolder2 = this.b;
        switch (i2) {
            case 0:
                c cVar = (c) quickMultiTypeViewHolder2;
                ng5 ng5Var = (ng5) obj2;
                ConstraintLayout constraintLayout = ng5Var.r;
                QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) obj;
                if (cVar.m > 0) {
                    if (System.currentTimeMillis() - cVar.b < 300) {
                        cVar.c++;
                    } else {
                        cVar.c = 0;
                    }
                    cVar.b = System.currentTimeMillis();
                    View view2 = ng5Var.L;
                    constraintLayout.getClass();
                    Path path = new Path();
                    path.moveTo(1.0f, 1.0f);
                    path.lineTo(1.04f, 1.04f);
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(constraintLayout, "scaleX", "scaleY", path);
                    objectAnimatorOfFloat.setDuration(100L);
                    objectAnimatorOfFloat.addListener(new ijb(cVar, 1));
                    objectAnimatorOfFloat.addListener(new ijb(cVar, 0));
                    objectAnimatorOfFloat.addListener(new jjb(cVar, constraintLayout, 0));
                    gf8.e(objectAnimatorOfFloat, constraintLayout, R.id.tag_view_vote_btn_animator);
                    ConstraintLayout constraintLayout2 = ng5Var.s;
                    constraintLayout2.getClass();
                    if (constraintLayout2.getScaleX() < 1.2f) {
                        yt9 yt9Var = cVar.e;
                        if (yt9Var != null) {
                            yt9Var.h(null);
                        }
                        constraintLayout2.setTranslationY(0.0f);
                        Path path2 = new Path();
                        path2.moveTo(constraintLayout2.getScaleX(), constraintLayout2.getScaleY());
                        path2.lineTo(constraintLayout2.getScaleX() * 1.2f, constraintLayout2.getScaleY() * 1.2f);
                        Unit unit = Unit.a;
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(constraintLayout2, "scaleX", "scaleY", path2);
                        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(constraintLayout2, "alpha", constraintLayout2.getAlpha() == 0.0f ? 0.0f : 1.0f, 1.0f);
                        Map map = y94.a;
                        if (y94.b()) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3);
                            animatorSet.setDuration(100L);
                            animatorSet.addListener(new ijb(cVar, 3));
                            animatorSet.addListener(new ijb(cVar, 2));
                            animatorSet.addListener(new jjb(cVar, constraintLayout2, 1));
                            gf8.e(animatorSet, constraintLayout2, R.id.tag_view_vote_pop_animator);
                        } else {
                            p pVar = new p();
                            pVar.a(objectAnimatorOfFloat2);
                            pVar.a(objectAnimatorOfFloat3);
                            pVar.d(100L);
                            pVar.f(ValueAnimatorSet$PlayMode.TOGETHER);
                            pVar.f2329h = new fjb(cVar, 1);
                            pVar.j = new fjb(cVar, 2);
                            pVar.f2330i = new gjb(cVar, constraintLayout2, 0);
                            pVar.g();
                        }
                    }
                    if (cVar.c > 3 && view2.getAlpha() == 0.0f) {
                        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 1.0f);
                        objectAnimatorOfFloat4.setDuration(667L);
                        gf8.e(objectAnimatorOfFloat4, view2, R.id.tag_view_vote_bg_alpha_animator);
                    }
                    cVar.k++;
                    yt9 yt9Var2 = cVar.d;
                    if (yt9Var2 != null) {
                        yt9Var2.h(null);
                    }
                    ds5 mLifecycleOwner = cVar.getMLifecycleOwner();
                    cVar.d = mLifecycleOwner != null ? ki1.C(androidx.lifecycle.b.a(mLifecycleOwner), null, null, new VoteContentViewHolder$onBindViewHolder$1$6$1(ng5Var, cVar, null), 3) : null;
                    cVar.l++;
                    cVar.m--;
                    com.newleaf.app.android.victor.common.vote.v2.d dVar = cVar.a;
                    dVar.r++;
                    dVar.u = true;
                    Integer num = dVar.p;
                    if (num != null) {
                        int iIntValue = num.intValue() - 1;
                        numValueOf = Integer.valueOf(iIntValue < 0 ? 0 : iIntValue);
                    } else {
                        numValueOf = null;
                    }
                    dVar.p = numValueOf;
                    TextView textView = ng5Var.D;
                    textView.setText(textView.getContext().getString(R.string.daily_vote_available, String.valueOf(cVar.m)));
                    cVar.j++;
                    ng5Var.E.setText("x" + (cVar.c + 1));
                    if (cVar.m <= 0) {
                        TextView textView2 = ng5Var.C;
                        textView2.setText(textView2.getContext().getString(R.string.vote_tomorrow));
                        constraintLayout.setAlpha(0.3f);
                        Lazy lazy = s2b.a;
                        if (!s2b.k().a(" get_more_vote_guide_animator", false).booleanValue()) {
                            c.b(holder);
                        }
                    }
                    break;
                }
                break;
            default:
                final qjb qjbVar = (qjb) quickMultiTypeViewHolder2;
                VoteCommend voteCommend = (VoteCommend) obj2;
                sg5 sg5Var = (sg5) obj;
                LinkedHashMap linkedHashMap = qjbVar.d;
                LinkedHashMap linkedHashMap2 = qjbVar.b;
                LinkedHashMap linkedHashMap3 = qjbVar.e;
                LinkedHashMap linkedHashMap4 = qjbVar.c;
                String recommend_id = voteCommend.getRecommend_id();
                if (recommend_id == null) {
                    recommend_id = "";
                }
                String recommend_id2 = voteCommend.getRecommend_id();
                if (recommend_id2 == null) {
                    strH = dv9.h("local_", System.identityHashCode(voteCommend));
                } else {
                    if (recommend_id2.length() <= 0) {
                        recommend_id2 = null;
                    }
                    if (recommend_id2 == null) {
                        strH = dv9.h("local_", System.identityHashCode(voteCommend));
                    } else {
                        strH = recommend_id2;
                    }
                }
                qjbVar.f++;
                i2b.g();
                if (recommend_id.length() > 0) {
                    Object obj3 = linkedHashMap3.get(recommend_id);
                    if (obj3 == null) {
                        obj3 = 0;
                    }
                    linkedHashMap3.put(recommend_id, Integer.valueOf(((Number) obj3).intValue() + 1));
                }
                voteCommend.setHot(voteCommend.getHot() + 1);
                TextView textView3 = sg5Var.z;
                View view3 = sg5Var.q;
                View view4 = sg5Var.A;
                textView3.setText(String.valueOf(mq5.r(voteCommend.getHot())));
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - ((Number) linkedHashMap2.getOrDefault(strH, 0L)).longValue() < 300) {
                    linkedHashMap4.put(strH, Integer.valueOf(((Number) linkedHashMap4.getOrDefault(strH, 0)).intValue() + 1));
                } else {
                    linkedHashMap4.put(strH, 0);
                }
                linkedHashMap2.put(strH, Long.valueOf(jCurrentTimeMillis));
                if (((Number) linkedHashMap4.getOrDefault(strH, 0)).intValue() > 3) {
                    view4.getClass();
                    if (view4.getVisibility() != 0) {
                        int width = sg5Var.s.getWidth();
                        view4.setVisibility(0);
                        float f = width;
                        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view4, "translationX", -f, f);
                        objectAnimatorOfFloat5.setDuration(1500L);
                        objectAnimatorOfFloat5.addListener(new j57(7, view4));
                        gf8.e(objectAnimatorOfFloat5, view4, R.id.tag_view_animator);
                    }
                    if (view3.getAlpha() == 0.0f) {
                        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view3, "alpha", 0.0f, 1.0f);
                        objectAnimatorOfFloat6.setDuration(667L);
                        gf8.e(objectAnimatorOfFloat6, view3, R.id.tag_view_vote_like_btn_alpha_animator);
                    }
                }
                int iIntValue2 = ((Number) linkedHashMap4.getOrDefault(strH, 0)).intValue() + 1;
                if (!r32.z().booleanValue()) {
                    FrameLayout frameLayout = sg5Var.t;
                    frameLayout.getClass();
                    if (frameLayout.getChildCount() >= qjbVar.g) {
                        z = false;
                        View childAt = frameLayout.getChildAt(0);
                        childAt.getClass();
                        qjb.a(childAt);
                        frameLayout.removeView(childAt);
                    } else {
                        z = false;
                    }
                    final View viewInflate = LayoutInflater.from(frameLayout.getContext()).inflate(R.layout.item_vote_like_pop_layout, frameLayout, z);
                    viewInflate.setAlpha(0.0f);
                    ((TextView) viewInflate.findViewById(R.id.tv_like_num_pop)).setText("x" + iIntValue2);
                    frameLayout.addView(viewInflate, new FrameLayout.LayoutParams(-2, -2, 8388693));
                    final h25 h25Var = new h25(3, viewInflate);
                    Path path3 = new Path();
                    path3.moveTo(1.0f, 1.0f);
                    path3.lineTo(1.7f, 1.7f);
                    Unit unit2 = Unit.a;
                    ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(viewInflate, "scaleX", "scaleY", path3);
                    ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(viewInflate, "alpha", 0.0f, 1.0f);
                    Map map2 = y94.a;
                    if (y94.b()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        animatorSet2.setDuration(100L);
                        animatorSet2.playTogether(objectAnimatorOfFloat7, objectAnimatorOfFloat8);
                        animatorSet2.addListener(new e(qjbVar, viewInflate, h25Var));
                        gf8.e(animatorSet2, viewInflate, R.id.tag_view_vote_like_pop_alpha_animator);
                    } else {
                        p pVar2 = new p();
                        pVar2.a(objectAnimatorOfFloat7);
                        pVar2.a(objectAnimatorOfFloat8);
                        pVar2.d(100L);
                        pVar2.f(ValueAnimatorSet$PlayMode.TOGETHER);
                        pVar2.f2330i = new Function0() { // from class: com.newleaf.app.android.victor.common.vote.d
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                ds5 mLifecycleOwner2 = qjbVar.getMLifecycleOwner();
                                if (mLifecycleOwner2 != null) {
                                    ki1.C(androidx.lifecycle.b.a(mLifecycleOwner2), null, null, new VoteLikeItemViewHolder$hotAlphaAndScaleShowAnimator$2$1$1(viewInflate, h25Var, null), 3);
                                }
                                return Unit.a;
                            }
                        };
                        pVar2.g();
                    }
                    ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(viewInflate, "translationY", -goa.e(48.0f));
                    objectAnimatorOfFloat9.setDuration(430L);
                    objectAnimatorOfFloat9.addListener(new j57(5, viewInflate));
                    gf8.e(objectAnimatorOfFloat9, viewInflate, R.id.tag_view_vote_like_pop_animator);
                }
                xh5 xh5Var = (xh5) linkedHashMap.getOrDefault(strH, null);
                if (xh5Var != null) {
                    xh5Var.h(null);
                }
                ds5 mLifecycleOwner2 = qjbVar.getMLifecycleOwner();
                linkedHashMap.put(strH, mLifecycleOwner2 != null ? ki1.C(androidx.lifecycle.b.a(mLifecycleOwner2), null, null, new VoteLikeItemViewHolder$handleHeatClick$1$1(sg5Var, qjbVar, null), 3) : null);
                ConstraintLayout constraintLayout3 = sg5Var.r;
                constraintLayout3.getClass();
                Path path4 = new Path();
                path4.moveTo(1.0f, 1.0f);
                path4.lineTo(1.32f, 1.32f);
                Unit unit3 = Unit.a;
                ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(constraintLayout3, "scaleX", "scaleY", path4);
                objectAnimatorOfFloat10.setDuration(67L);
                objectAnimatorOfFloat10.addListener(new j57(6, constraintLayout3));
                gf8.e(objectAnimatorOfFloat10, constraintLayout3, R.id.tag_view_vote_like_btn_animator);
                break;
        }
    }
}
