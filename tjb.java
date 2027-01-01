package defpackage;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.common.vote.PreviewBook;
import com.newleaf.app.android.victor.common.vote.VoteWinnerItemV2;
import com.newleaf.app.android.victor.common.vote.WinsBook;
import com.newleaf.app.android.victor.common.vote.v2.RemindStatusImageView;
import com.newleaf.app.android.victor.common.vote.v2.VotePreviousWinsFragment;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class tjb extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ VotePreviousWinsFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tjb(ds5 ds5Var, VotePreviousWinsFragment votePreviousWinsFragment) {
        super(ds5Var, 0, R.layout.item_vote_previous_wins_layout);
        this.a = votePreviousWinsFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, VoteWinnerItemV2 voteWinnerItemV2) {
        String book_pic;
        String book_title;
        String book_pic2;
        List<String> tag;
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        holder.getClass();
        voteWinnerItemV2.getClass();
        super.onBindViewHolder(holder, voteWinnerItemV2);
        B dataBinding = holder.getDataBinding();
        VotePreviousWinsFragment votePreviousWinsFragment = this.a;
        Lazy lazy = votePreviousWinsFragment.f1940i;
        rg5 rg5Var = (rg5) dataBinding;
        ConstraintLayout constraintLayout = rg5Var.s;
        TextView textView = rg5Var.z;
        LinearLayout linearLayout = rg5Var.x;
        RemindStatusImageView remindStatusImageView = rg5Var.w;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(goa.e(10.0f));
        gradientDrawable.setColor(Color.parseColor("#211313"));
        constraintLayout.setBackground(gradientDrawable);
        ConstraintLayout constraintLayout2 = rg5Var.q;
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        int[] iArr = {0, 0, 0, 0, 10, 10, 10, 10};
        ArrayList arrayList = new ArrayList(8);
        for (int i2 = 0; i2 < 8; i2++) {
            arrayList.add(Float.valueOf(goa.e(iArr[i2])));
        }
        gradientDrawable2.setCornerRadii(CollectionsKt.n0(arrayList));
        gradientDrawable2.setColor(Color.parseColor("#2E1D1D"));
        constraintLayout2.setBackground(gradientDrawable2);
        rg5Var.B.setText(voteWinnerItemV2.getTitle());
        Set set = x94.a;
        WinsBook win_book = voteWinnerItemV2.getWin_book();
        if (win_book == null || (book_pic = win_book.getBook_pic()) == null) {
            book_pic = "";
        }
        ImageView imageView = rg5Var.u;
        imageView.getClass();
        x94.m(book_pic, imageView, z69.a(4.0f), numValueOf, numValueOf, null, null, null, false, false, false, new ImageProcessOptions(Integer.valueOf(goa.e(65.0f)), null, null, 6, null), 8160);
        TextView textView2 = rg5Var.y;
        WinsBook win_book2 = voteWinnerItemV2.getWin_book();
        if (win_book2 == null || (book_title = win_book2.getBook_title()) == null) {
            book_title = "";
        }
        textView2.setText(book_title);
        x85 x85Var = (x85) lazy.getValue();
        linearLayout.getClass();
        x85Var.b(linearLayout);
        WinsBook win_book3 = voteWinnerItemV2.getWin_book();
        if (win_book3 != null && (tag = win_book3.getTag()) != null) {
            for (String str : tag) {
                TextView textViewA = ((x85) lazy.getValue()).a(linearLayout, str, R.layout.view_vote_tag_text);
                if (textViewA != null) {
                    textViewA.setText(str);
                }
            }
        }
        if (ji1.x()) {
            rg5Var.t.setScaleX(-1.0f);
        }
        goa.n(new rjb(voteWinnerItemV2, votePreviousWinsFragment, rg5Var, 0), rg5Var.r);
        Set set2 = x94.a;
        PreviewBook next_season_book = voteWinnerItemV2.getNext_season_book();
        if (next_season_book == null || (book_pic2 = next_season_book.getBook_pic()) == null) {
            book_pic2 = "";
        }
        ImageView imageView2 = rg5Var.v;
        imageView2.getClass();
        x94.m(book_pic2, imageView2, z69.a(2.0f), numValueOf, numValueOf, null, null, null, false, false, false, new ImageProcessOptions(Integer.valueOf(goa.e(38.0f)), null, null, 6, null), 8160);
        PreviewBook next_season_book2 = voteWinnerItemV2.getNext_season_book();
        Integer numValueOf2 = next_season_book2 != null ? Integer.valueOf(next_season_book2.getOnline_status()) : null;
        if (numValueOf2 != null && numValueOf2.intValue() == 1) {
            String book_title2 = voteWinnerItemV2.getNext_season_book().getBook_title();
            if (book_title2 == null) {
                book_title2 = "";
            }
            textView.setText(book_title2);
            remindStatusImageView.setAlpha(1.0f);
            remindStatusImageView.setImageResource(R.drawable.icon_vote_player);
            goa.n(new rjb(voteWinnerItemV2, votePreviousWinsFragment, rg5Var, 1), constraintLayout2);
            goa.n(new rjb(voteWinnerItemV2, votePreviousWinsFragment, rg5Var, 2), remindStatusImageView);
        } else if (numValueOf2 != null && numValueOf2.intValue() == 0) {
            String online_title = voteWinnerItemV2.getNext_season_book().getOnline_title();
            if (online_title == null) {
                online_title = "";
            }
            textView.setText(online_title);
            remindStatusImageView.setPreviewBook(voteWinnerItemV2.getNext_season_book());
            remindStatusImageView.setVisibility(voteWinnerItemV2.getNext_season_book().getCan_set_remind() != 0 ? 0 : 8);
            remindStatusImageView.setImageResource(R.drawable.icon_vote_remind);
            remindStatusImageView.setAlpha(voteWinnerItemV2.getNext_season_book().getSet_remind() != 0 ? 0.3f : 1.0f);
            goa.n(new ehb(10), constraintLayout2);
            goa.n(new rjb(voteWinnerItemV2, rg5Var, votePreviousWinsFragment), remindStatusImageView);
        }
        goa.n(new vr9(23, voteWinnerItemV2, votePreviousWinsFragment), rg5Var.A);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        ((x85) this.a.f1940i.getValue()).a = ((z69.i() - (goa.e(16.0f) * 2)) - (goa.e(19.0f) * 2)) - goa.e(60.0f);
        return holderOnCreateViewHolder;
    }
}
