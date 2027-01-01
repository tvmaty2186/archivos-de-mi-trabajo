package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.actor.ActorDetailActivity;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.SupperMultiViewBinder;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.dialog.SameCastDialog;
import com.newleaf.app.android.victor.hall.discover.e;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.g;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.player.bean.Cast;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import com.newleaf.app.android.victor.view.UserAvatarView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class p08 extends SupperMultiViewBinder {
    public final SameCastDialog a;
    public final g b;

    public p08(SameCastDialog sameCastDialog, g gVar) {
        super(sameCastDialog);
        this.a = sameCastDialog;
        this.b = gVar;
    }

    public static void d(wc5 wc5Var, boolean z) {
        AppCompatTextView appCompatTextView = wc5Var.q;
        if (z) {
            appCompatTextView.setBackgroundResource(R.drawable.bg_rs_fills_default_fill_5_corner16);
            appCompatTextView.setTextColor(ji1.g(R.color.rs_texticon_default_disabled));
            appCompatTextView.setText(ji1.o(R.string.actor_card_follow_btn_followed));
        } else {
            appCompatTextView.setBackgroundResource(R.drawable.bg_rs_fills_default_fill_4_corner16);
            appCompatTextView.setTextColor(ji1.g(R.color.rs_texticon_default_primary));
            appCompatTextView.setText(ji1.o(R.string.actor_card_follow_btn_unfollowed));
        }
    }

    public final void a(wc5 wc5Var, k08 k08Var) {
        Cast cast = k08Var.a;
        UserAvatarView userAvatarView = wc5Var.r;
        AppCompatTextView appCompatTextView = wc5Var.t;
        AppCompatTextView appCompatTextView2 = wc5Var.u;
        userAvatarView.getClass();
        UserAvatarView.a(userAvatarView, cast.getActor_pic(), 0, R.drawable.icon_default_head, 6);
        appCompatTextView.getClass();
        cast.getActor_name();
        appCompatTextView.setText(cast.getActor_name());
        if (cast.getBook_count() > 0) {
            String strP = ji1.p(R.string.d_series, mq5.R(cast.getBook_count()));
            appCompatTextView2.getClass();
            appCompatTextView2.setText(strP);
            appCompatTextView2.setVisibility(0);
        } else {
            appCompatTextView2.getClass();
            appCompatTextView2.setVisibility(8);
        }
        d(wc5Var, cast.is_follow() == 1);
        AppCompatTextView appCompatTextView3 = wc5Var.q;
        appCompatTextView3.getClass();
        jr0.L(new e(this, wc5Var, cast, 2), appCompatTextView3);
        View view = wc5Var.d;
        view.getClass();
        jr0.L(new ft6(wc5Var, 10, this, cast), view);
    }

    public final void b(View view, Cast cast) {
        int i2 = ActorDetailActivity.E;
        Context context = view.getContext();
        context.getClass();
        g gVar = this.b;
        String str = gVar.o;
        if (str == null) {
            str = "";
        }
        String actor_id = cast != null ? cast.getActor_id() : null;
        h36.p(context, str, actor_id != null ? actor_id : "", gVar.r, 40);
    }

    public final void c() {
        g gVar = this.b;
        sp4 sp4Var = gVar.q;
        BaseEpisodeEntity curEpisodeEntity = sp4Var != null ? sp4Var.getCurEpisodeEntity() : null;
        c cVar = lt8.a;
        String str = gVar.n;
        int i2 = gVar.f2056i;
        sp4 sp4Var2 = gVar.q;
        String bookId = sp4Var2 != null ? sp4Var2.getBookId() : null;
        String str2 = bookId == null ? "" : bookId;
        String chapter_id = curEpisodeEntity != null ? curEpisodeEntity.getChapter_id() : null;
        c.S(cVar, str, "view_all_click", str2, chapter_id == null ? "" : chapter_id, Integer.valueOf(curEpisodeEntity != null ? curEpisodeEntity.getSerial_number() : 0), i2, 64);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj) {
        m08 m08Var = (m08) c0Var;
        k08 k08Var = (k08) obj;
        m08Var.getClass();
        k08Var.getClass();
        w7b dataBinding = m08Var.getDataBinding();
        wc5 wc5Var = dataBinding instanceof wc5 ? (wc5) dataBinding : null;
        if (wc5Var != null) {
            try {
                RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = wc5Var.s;
                a(wc5Var, k08Var);
                int i2 = k08Var.b;
                Cast cast = k08Var.a;
                q adapter = recyclerViewAtViewPager2.getAdapter();
                l08 l08Var = adapter instanceof l08 ? (l08) adapter : null;
                if (l08Var != null) {
                    l08Var.f3541i = cast;
                    ArrayList arrayList = new ArrayList();
                    List<HallBookBean> book_info = cast.getBook_info();
                    if (book_info != null) {
                        arrayList.addAll(book_info);
                    }
                    if (i2 == 1) {
                        arrayList.add(new k49(cast));
                    }
                    l08Var.setItems(arrayList);
                    l08Var.notifyDataSetChanged();
                }
                Object tag = recyclerViewAtViewPager2.getTag(R.id.key_tag_over_scroll);
                uk4 uk4Var = tag instanceof uk4 ? (uk4) tag : null;
                if (i2 != 1) {
                    if (uk4Var != null) {
                        uk4Var.b();
                    }
                } else if (uk4Var != null) {
                    uk4Var.g = new cd(this, 16, wc5Var, k08Var);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final c0 onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        wc5 wc5Var = (wc5) z02.c(layoutInflater, R.layout.item_playing_detail_samecast_v2, viewGroup, false);
        wc5Var.s(getMLifecycleOwner());
        RecyclerView recyclerView = wc5Var.s;
        recyclerView.getClass();
        l08 l08Var = new l08();
        SameCastDialog sameCastDialog = this.a;
        l08Var.register(HallBookBean.class, (ItemViewDelegate) new n08(this, sameCastDialog));
        l08Var.register(k49.class, (ItemViewDelegate) new o08(this, sameCastDialog));
        recyclerView.addItemDecoration(new ql9(0, 0, goa.e(5.0f), 0, 0, goa.e(16.0f), null));
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setAdapter(l08Var);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setTag(R.id.key_tag_over_scroll, bh7.O(recyclerView));
        new sb4(8388611).attachToRecyclerView(recyclerView);
        return new m08(wc5Var);
    }
}
