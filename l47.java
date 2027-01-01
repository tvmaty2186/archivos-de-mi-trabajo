package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.player.bean.ButtonBean;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.newunlock.NewPlayerPanelView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class l47 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ RecyclerView a;
    public final /* synthetic */ NewPlayerPanelView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l47(RecyclerView recyclerView, NewPlayerPanelView newPlayerPanelView, ds5 ds5Var) {
        super(ds5Var, 4, R.layout.item_player_iaa_unlock_panel_ad_layout);
        this.a = recyclerView;
        this.b = newPlayerPanelView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, ButtonBean buttonBean) {
        AdvUnlockEntity advUnlock;
        holder.getClass();
        buttonBean.getClass();
        NewPlayerPanelView newPlayerPanelView = this.b;
        EpisodeEntity episodeEntity = newPlayerPanelView.getEpisodeEntity();
        if (episodeEntity == null || (advUnlock = episodeEntity.getAdvUnlock()) == null) {
            return;
        }
        hc adButtonHelper = newPlayerPanelView.getAdButtonHelper();
        AppCompatTextView appCompatTextView = ((ic5) holder.getDataBinding()).r.t;
        appCompatTextView.getClass();
        AppCompatTextView appCompatTextView2 = ((ic5) holder.getDataBinding()).r.s;
        appCompatTextView2.getClass();
        if (adButtonHelper.b(advUnlock, appCompatTextView, appCompatTextView2)) {
            ((ic5) holder.getDataBinding()).r.r.setImageResource(R.drawable.icon_unlock_button_ad_grey);
            ((ic5) holder.getDataBinding()).r.t.setTextColor(ji1.g(R.color.texticon_quaternary));
            ((ic5) holder.getDataBinding()).r.s.setTextColor(ji1.g(R.color.texticon_quaternary));
            ((ic5) holder.getDataBinding()).r.q.setBackgroundResource(R.drawable.bg_ffffff_alpha_10_corner2);
            ((ic5) holder.getDataBinding()).r.q.setOnClickListener(null);
            return;
        }
        ((ic5) holder.getDataBinding()).r.q.setBackgroundResource(R.drawable.bg_ffffff_corner_4);
        ((ic5) holder.getDataBinding()).r.r.setImageResource(R.drawable.icon_unlock_button_ad_black);
        ((ic5) holder.getDataBinding()).r.t.setTextColor(ji1.g(R.color.texticon_black_normal));
        ((ic5) holder.getDataBinding()).r.s.setTextColor(ji1.g(R.color.texticon_black_normal));
        goa.n(newPlayerPanelView.y, ((ic5) holder.getDataBinding()).r.q);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        Context context = this.a.getContext();
        context.getClass();
        if (u8b.m((Activity) context)) {
            ConstraintLayout constraintLayout = ((ic5) holderOnCreateViewHolder.getDataBinding()).r.q;
            constraintLayout.getClass();
            u8b.a(constraintLayout, Integer.valueOf(goa.e(311.0f)), Integer.valueOf(goa.e(48.0f)));
            return holderOnCreateViewHolder;
        }
        ConstraintLayout constraintLayout2 = ((ic5) holderOnCreateViewHolder.getDataBinding()).r.q;
        constraintLayout2.getClass();
        u8b.a(constraintLayout2, -1, Integer.valueOf(goa.e(48.0f)));
        return holderOnCreateViewHolder;
    }
}
