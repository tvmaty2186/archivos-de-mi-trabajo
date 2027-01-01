package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.common.vote.VoteEpisodeItem;
import com.newleaf.app.android.victor.common.vote.v2.VoteCurrentRankingFragment;
import com.newleaf.app.android.victor.common.vote.v2.c;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class kjb extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ VoteCurrentRankingFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kjb(ds5 ds5Var, VoteCurrentRankingFragment voteCurrentRankingFragment) {
        super(ds5Var, 0, R.layout.item_vote_all_ranking_layout);
        this.a = voteCurrentRankingFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, VoteEpisodeItem voteEpisodeItem) {
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        holder.getClass();
        voteEpisodeItem.getClass();
        super.onBindViewHolder(holder, voteEpisodeItem);
        mg5 mg5Var = (mg5) holder.getDataBinding();
        int position = getPosition(holder);
        View view = mg5Var.s;
        ImageView imageView = mg5Var.r;
        LinearLayout linearLayout = mg5Var.t;
        TextView textView = mg5Var.x;
        view.getClass();
        VoteCurrentRankingFragment voteCurrentRankingFragment = this.a;
        c cVarV = voteCurrentRankingFragment.v();
        Lazy lazy = voteCurrentRankingFragment.f1938h;
        view.setVisibility(position == cVarV.A.size() + (-1) ? 4 : 0);
        View view2 = mg5Var.q;
        GradientDrawable gradientDrawable = new GradientDrawable();
        int[] iArr = {0, 0, 0, 0, 4, 4, 4, 4};
        ArrayList arrayList = new ArrayList(8);
        for (int i2 = 0; i2 < 8; i2++) {
            arrayList.add(Float.valueOf(goa.e(iArr[i2])));
        }
        gradientDrawable.setCornerRadii(CollectionsKt.n0(arrayList));
        List listI = cd1.i("#00000000", "#000000");
        ArrayList arrayList2 = new ArrayList(dd1.o(listI, 10));
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(Color.parseColor((String) it.next())));
        }
        gradientDrawable.setColors(CollectionsKt.p0(arrayList2));
        gradientDrawable.setOrientation(uo5.a);
        view2.setBackground(gradientDrawable);
        Context context = textView.getContext();
        context.getClass();
        textView.setBackground(new djb(context, djb.f2625i, R.drawable.btn_vote_light, 3));
        jr0.O(textView, goa.e(3.0f));
        x85 x85Var = (x85) lazy.getValue();
        linearLayout.getClass();
        x85Var.b(linearLayout);
        List<String> tag = voteEpisodeItem.getTag();
        if (tag != null) {
            for (String str : tag) {
                TextView textViewA = ((x85) lazy.getValue()).a(linearLayout, str, R.layout.view_vote_tag_text);
                if (textViewA != null) {
                    textViewA.setText(str);
                }
            }
        }
        Set set = x94.a;
        String book_pic = voteEpisodeItem.getBook_pic();
        imageView.getClass();
        x94.m(book_pic, imageView, z69.a(4.0f), numValueOf, numValueOf, null, null, null, false, false, false, new ImageProcessOptions(Integer.valueOf(goa.e(90.0f)), null, null, 6, null), 8160);
        TextView textView2 = mg5Var.v;
        textView2.getClass();
        bh7.N(textView2, voteEpisodeItem.getRank());
        TextView textView3 = mg5Var.u;
        String book_title = voteEpisodeItem.getBook_title();
        if (book_title == null) {
            book_title = "";
        }
        textView3.setText(book_title);
        mg5Var.w.setText(goa.t(Integer.valueOf(voteEpisodeItem.getVote())));
        if (voteEpisodeItem.getExpired()) {
            textView.setVisibility(8);
        }
        goa.n(new vr9(21, voteCurrentRankingFragment, voteEpisodeItem), textView);
        goa.n(new ft6(voteEpisodeItem, 24, voteCurrentRankingFragment, mg5Var), imageView);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        ((x85) this.a.f1938h.getValue()).a = ((z69.i() - (goa.e(16.0f) * 2)) - (goa.e(19.0f) * 2)) - goa.e(90.0f);
        return holderOnCreateViewHolder;
    }
}
