package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.SupperMultiViewBinder;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.dialog.SameCastDialog;
import com.newleaf.app.android.victor.hall.discover.e;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.g;
import com.newleaf.app.android.victor.player.bean.Cast;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import com.newleaf.app.android.victor.view.UserAvatarView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class u08 extends SupperMultiViewBinder {
    public final SameCastDialog a;
    public final g b;

    public u08(SameCastDialog sameCastDialog, g gVar) {
        super(sameCastDialog);
        this.a = sameCastDialog;
        this.b = gVar;
    }

    public static void a(uc5 uc5Var, boolean z) {
        if (z) {
            AppCompatTextView appCompatTextView = uc5Var.q;
            appCompatTextView.setBackgroundResource(R.drawable.bg_button_secondary_normal_r4);
            appCompatTextView.setTextColor(ji1.g(R.color.texticon_secondary_inactive));
            appCompatTextView.setText(ji1.o(R.string.actor_card_follow_btn_followed));
            return;
        }
        AppCompatTextView appCompatTextView2 = uc5Var.q;
        appCompatTextView2.setBackgroundResource(R.drawable.bg_button_secondary_normal_r4);
        appCompatTextView2.setTextColor(ji1.g(R.color.texticon_primary));
        appCompatTextView2.setText(ji1.o(R.string.actor_card_follow_btn_unfollowed));
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj) {
        uk4 uk4Var;
        r08 r08Var = (r08) c0Var;
        k08 k08Var = (k08) obj;
        r08Var.getClass();
        k08Var.getClass();
        if (r08Var.getDataBinding() instanceof uc5) {
            w7b dataBinding = r08Var.getDataBinding();
            uc5 uc5Var = dataBinding instanceof uc5 ? (uc5) dataBinding : null;
            if (uc5Var != null) {
                try {
                    RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = uc5Var.t;
                    AppCompatTextView appCompatTextView = uc5Var.u;
                    TextView textView = uc5Var.v;
                    Cast cast = k08Var.a;
                    int i2 = k08Var.b;
                    UserAvatarView userAvatarView = uc5Var.s;
                    userAvatarView.getClass();
                    UserAvatarView.a(userAvatarView, cast.getActor_pic(), 0, R.drawable.icon_default_head, 6);
                    appCompatTextView.getClass();
                    cast.getActor_name();
                    appCompatTextView.setText(cast.getActor_name());
                    if (cast.getBook_count() > 0) {
                        textView.getClass();
                        textView.setVisibility(0);
                        textView.setText(ji1.p(R.string.d_series, mq5.R(cast.getBook_count())));
                    } else {
                        textView.getClass();
                        textView.setVisibility(8);
                    }
                    a(uc5Var, cast.is_follow() == 1);
                    AppCompatTextView appCompatTextView2 = uc5Var.q;
                    appCompatTextView2.getClass();
                    jr0.L(new e(this, uc5Var, cast, 3), appCompatTextView2);
                    View view = uc5Var.d;
                    view.getClass();
                    jr0.L(new ft6(uc5Var, 12, this, cast), view);
                    q adapter = recyclerViewAtViewPager2.getAdapter();
                    q08 q08Var = adapter instanceof q08 ? (q08) adapter : null;
                    if (q08Var != null) {
                        q08Var.f3923i = cast;
                        ArrayList arrayList = new ArrayList();
                        List<HallBookBean> book_info = cast.getBook_info();
                        if (book_info != null) {
                            arrayList.addAll(book_info);
                        }
                        if (i2 == 1) {
                            arrayList.add(new k49(cast));
                        }
                        q08Var.setItems(arrayList);
                        q08Var.notifyDataSetChanged();
                    }
                    if (i2 == 1) {
                        Object tag = recyclerViewAtViewPager2.getTag(R.id.key_tag_over_scroll);
                        uk4Var = tag instanceof uk4 ? (uk4) tag : null;
                        if (uk4Var != null) {
                            uk4Var.g = new cd(uc5Var, 17, this, k08Var);
                            return;
                        }
                        return;
                    }
                    Object tag2 = recyclerViewAtViewPager2.getTag(R.id.key_tag_over_scroll);
                    uk4Var = tag2 instanceof uk4 ? (uk4) tag2 : null;
                    if (uk4Var != null) {
                        uk4Var.b();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final c0 onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        uc5 uc5Var = (uc5) z02.c(layoutInflater, R.layout.item_playing_detail_samecast, viewGroup, false);
        uc5Var.s(getMLifecycleOwner());
        RecyclerView recyclerView = uc5Var.t;
        recyclerView.getClass();
        q08 q08Var = new q08();
        SameCastDialog sameCastDialog = this.a;
        q08Var.register(HallBookBean.class, (ItemViewDelegate) new s08(this, q08Var, sameCastDialog));
        q08Var.register(k49.class, (ItemViewDelegate) new t08(this, sameCastDialog));
        recyclerView.addItemDecoration(new ql9(0, 0, z69.a(5.0f), 0, 0, goa.e(16.0f), null));
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setAdapter(q08Var);
        recyclerView.setNestedScrollingEnabled(false);
        sb4 sb4Var = new sb4(8388611);
        recyclerView.setTag(R.id.key_tag_over_scroll, bh7.O(recyclerView));
        sb4Var.attachToRecyclerView(recyclerView);
        return new r08(uc5Var);
    }
}
