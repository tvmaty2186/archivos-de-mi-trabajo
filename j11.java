package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.player.view.CatalogView;
import com.newleaf.app.android.victor.view.SLoadingIndicatorView2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class j11 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ CatalogView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j11(CatalogView catalogView) {
        super(null, 0, R.layout.item_catalog_chapter);
        this.a = catalogView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, nn4 nn4Var) {
        holder.getClass();
        nn4Var.getClass();
        super.onBindViewHolder(holder, nn4Var);
        int position = getPosition(holder);
        if (nn4Var.getIs_Playing()) {
            SLoadingIndicatorView2 sLoadingIndicatorView2 = ((y65) holder.getDataBinding()).s;
            sLoadingIndicatorView2.getClass();
            sLoadingIndicatorView2.setVisibility(0);
            ((y65) holder.getDataBinding()).q.setImageResource(R.drawable.bg_catalog_item);
            ((y65) holder.getDataBinding()).q.setAlpha(0.4f);
        } else {
            SLoadingIndicatorView2 sLoadingIndicatorView3 = ((y65) holder.getDataBinding()).s;
            sLoadingIndicatorView3.getClass();
            sLoadingIndicatorView3.setVisibility(8);
            ((y65) holder.getDataBinding()).q.setImageDrawable(null);
            ((y65) holder.getDataBinding()).q.setAlpha(1.0f);
        }
        if (nn4Var.getVideo_type() != 1 || nn4Var.getSerial_number() == 0) {
            ((y65) holder.getDataBinding()).t.setText(ji1.o(R.string.trailer));
        } else {
            ((y65) holder.getDataBinding()).t.setText(String.valueOf(nn4Var.getSerial_number()));
        }
        ((y65) holder.getDataBinding()).t.setTextColor(ji1.g(R.color.color_white90));
        if (!nn4Var.getIs_Playing() && nn4Var.isWatched()) {
            ((y65) holder.getDataBinding()).t.setTextColor(ji1.g(R.color.texticon_quaternary));
        }
        if (nn4Var.isRecentUpdate()) {
            View view = ((y65) holder.getDataBinding()).u;
            view.getClass();
            view.setVisibility(0);
        } else {
            View view2 = ((y65) holder.getDataBinding()).u;
            view2.getClass();
            view2.setVisibility(8);
        }
        if (nn4Var.isDurationCardFree()) {
            ImageView imageView = ((y65) holder.getDataBinding()).r;
            imageView.getClass();
            imageView.setVisibility(0);
            ImageView imageView2 = ((y65) holder.getDataBinding()).r;
            imageView2.getClass();
            u8b.a(imageView2, Integer.valueOf(goa.e(16.0f)), Integer.valueOf(goa.e(14.0f)));
            ((y65) holder.getDataBinding()).r.setBackgroundResource(R.drawable.bg_tag_tertiary_normal_corner_top_end_bottom_start4);
            ((y65) holder.getDataBinding()).r.setImageResource(R.drawable.ic_catalog_duration_card_12);
        } else if (nn4Var.getIs_lock() == 1) {
            ImageView imageView3 = ((y65) holder.getDataBinding()).r;
            imageView3.getClass();
            imageView3.setVisibility(0);
            if (nn4Var.vipSneakPeek() == 1) {
                ((y65) holder.getDataBinding()).r.setBackground(null);
                ImageView imageView4 = ((y65) holder.getDataBinding()).r;
                imageView4.getClass();
                u8b.a(imageView4, Integer.valueOf(goa.e(24.0f)), Integer.valueOf(goa.e(14.0f)));
                ((y65) holder.getDataBinding()).r.setImageResource(R.drawable.icon_cattalog_item_vip);
            } else {
                ImageView imageView5 = ((y65) holder.getDataBinding()).r;
                imageView5.getClass();
                u8b.a(imageView5, Integer.valueOf(goa.e(16.0f)), Integer.valueOf(goa.e(14.0f)));
                ((y65) holder.getDataBinding()).r.setBackgroundResource(R.drawable.bg_tag_tertiary_normal_corner_top_end_bottom_start4);
                ((y65) holder.getDataBinding()).r.setImageResource(R.drawable.ic_catalog_lock_12);
            }
        } else {
            ((y65) holder.getDataBinding()).r.setBackground(null);
            if (nn4Var.vipFree() == 1) {
                ImageView imageView6 = ((y65) holder.getDataBinding()).r;
                imageView6.getClass();
                imageView6.setVisibility(0);
                ImageView imageView7 = ((y65) holder.getDataBinding()).r;
                imageView7.getClass();
                u8b.a(imageView7, Integer.valueOf(goa.e(24.0f)), Integer.valueOf(goa.e(14.0f)));
                ((y65) holder.getDataBinding()).r.setImageResource(R.drawable.icon_cattalog_item_vip);
            } else {
                ImageView imageView8 = ((y65) holder.getDataBinding()).r;
                imageView8.getClass();
                imageView8.setVisibility(8);
            }
        }
        goa.n(new vb(this.a, position, nn4Var, 1), ((y65) holder.getDataBinding()).d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        if (this.a.f == 1) {
            View view = ((y65) holderOnCreateViewHolder.getDataBinding()).d;
            view.getClass();
            u8b.a(view, -1, Integer.valueOf(goa.e(48.0f)));
            return holderOnCreateViewHolder;
        }
        View view2 = ((y65) holderOnCreateViewHolder.getDataBinding()).d;
        view2.getClass();
        u8b.a(view2, Integer.valueOf(goa.e(60.0f)), Integer.valueOf(goa.e(48.0f)));
        return holderOnCreateViewHolder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onViewRecycled(c0 c0Var) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        holder.getClass();
        super.onViewRecycled(holder);
        Animation animation = ((y65) holder.getDataBinding()).s.getAnimation();
        if (animation != null) {
            animation.cancel();
        }
        SLoadingIndicatorView2 sLoadingIndicatorView2 = ((y65) holder.getDataBinding()).s;
        sLoadingIndicatorView2.getClass();
        goa.i(sLoadingIndicatorView2);
    }
}
