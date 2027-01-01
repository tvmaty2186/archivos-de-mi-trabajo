package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.common.vote.HistoryVotedItem;
import com.newleaf.app.android.victor.common.vote.v2.VoteHistoryFragment;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class njb extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ VoteHistoryFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public njb(ds5 ds5Var, VoteHistoryFragment voteHistoryFragment) {
        super(ds5Var, 0, R.layout.item_vote_history_layout);
        this.a = voteHistoryFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, HistoryVotedItem historyVotedItem) {
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        holder.getClass();
        historyVotedItem.getClass();
        super.onBindViewHolder(holder, historyVotedItem);
        qg5 qg5Var = (qg5) holder.getDataBinding();
        int position = getPosition(holder);
        boolean z = position == 0;
        VoteHistoryFragment voteHistoryFragment = this.a;
        boolean z2 = position == voteHistoryFragment.v().B.size() - 1;
        ConstraintLayout constraintLayout = qg5Var.q;
        ImageView imageView = qg5Var.s;
        TextView textView = qg5Var.x;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#211313"));
        int[] iArr = {z ? 10 : 0, z ? 10 : 0, z ? 10 : 0, z ? 10 : 0, z2 ? 10 : 0, z2 ? 10 : 0, z2 ? 10 : 0, z2 ? 10 : 0};
        ArrayList arrayList = new ArrayList(8);
        for (int i2 = 0; i2 < 8; i2++) {
            arrayList.add(Float.valueOf(goa.e(iArr[i2])));
        }
        gradientDrawable.setCornerRadii(CollectionsKt.n0(arrayList));
        constraintLayout.setBackground(gradientDrawable);
        View view = qg5Var.t;
        view.getClass();
        view.setVisibility(z2 ? 4 : 0);
        View view2 = qg5Var.r;
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        int[] iArr2 = {0, 0, 0, 0, 4, 4, 4, 4};
        ArrayList arrayList2 = new ArrayList(8);
        for (int i3 = 0; i3 < 8; i3++) {
            arrayList2.add(Float.valueOf(goa.e(iArr2[i3])));
        }
        gradientDrawable2.setCornerRadii(CollectionsKt.n0(arrayList2));
        List listI = cd1.i("#00000000", "#000000");
        ArrayList arrayList3 = new ArrayList(dd1.o(listI, 10));
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            arrayList3.add(Integer.valueOf(Color.parseColor((String) it.next())));
        }
        gradientDrawable2.setColors(CollectionsKt.p0(arrayList3));
        gradientDrawable2.setOrientation(uo5.a);
        view2.setBackground(gradientDrawable2);
        Context context = textView.getContext();
        context.getClass();
        textView.setBackground(new djb(context, djb.f2625i, R.drawable.btn_vote_light, 3));
        jr0.O(textView, goa.e(3.0f));
        Set set = x94.a;
        String book_pic = historyVotedItem.getBook_pic();
        imageView.getClass();
        x94.m(book_pic, imageView, z69.a(4.0f), numValueOf, numValueOf, null, null, null, false, false, false, null, 16352);
        TextView textView2 = qg5Var.w;
        textView2.getClass();
        bh7.N(textView2, historyVotedItem.getRank());
        TextView textView3 = qg5Var.u;
        String book_title = historyVotedItem.getBook_title();
        if (book_title == null) {
            book_title = "";
        }
        textView3.setText(book_title);
        TextView textView4 = qg5Var.v;
        String lead_by = historyVotedItem.getLead_by();
        textView4.setText(lead_by != null ? lead_by : "");
        if (historyVotedItem.getExpired()) {
            textView.setVisibility(8);
        }
        goa.n(new vr9(22, voteHistoryFragment, historyVotedItem), textView);
        goa.n(new ft6(historyVotedItem, 25, voteHistoryFragment, qg5Var), imageView);
        ExecutorService executorService = od8.a;
        Arguments arguments = voteHistoryFragment.v().f1943i;
        od8.b((arguments == null || !arguments.getIsHall()) ? PvPage.VotedTab : PvPage.DiscoverVotedTab, 0, null, voteHistoryFragment.getViewLifecycleOwner(), new lh1(position, historyVotedItem, voteHistoryFragment, 17), 22);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        return super.onCreateViewHolder(layoutInflater, viewGroup);
    }
}
