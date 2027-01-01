package defpackage;

import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.common.vote.VoteCountDownText;
import com.newleaf.app.android.victor.common.vote.VoteHead;
import com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteFragmentV2;
import com.newleaf.app.android.victor.common.vote.v2.d;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class cb3 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ EpisodeVoteFragmentV2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb3(EpisodeVoteFragmentV2 episodeVoteFragmentV2) {
        super(episodeVoteFragmentV2, 0, R.layout.item_vote_head_layout);
        this.a = episodeVoteFragmentV2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, VoteHead voteHead) {
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        holder.getClass();
        voteHead.getClass();
        super.onBindViewHolder(holder, voteHead);
        pg5 pg5Var = (pg5) holder.getDataBinding();
        boolean zM = z69.m(os6.a.d());
        ImageView imageView = pg5Var.q;
        RoundImageView roundImageView = pg5Var.r;
        ImageView imageView2 = pg5Var.q;
        VoteCountDownText voteCountDownText = pg5Var.u;
        AppCompatTextView appCompatTextView = pg5Var.v;
        AppCompatTextView appCompatTextView2 = pg5Var.t;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        EpisodeVoteFragmentV2 episodeVoteFragmentV2 = this.a;
        Arguments arguments = ((d) episodeVoteFragmentV2.l()).f1944h;
        int iE = goa.e((arguments == null || !arguments.getIsFromPlayer()) ? 261.0f : 310.0f);
        imageView2.getClass();
        u8b.a(imageView2, -1, Integer.valueOf(iE));
        Set set = x94.a;
        Integer numValueOf2 = Integer.valueOf(zM ? R.drawable.img_vote_main_large_bg1 : R.drawable.img_vote_main_bg1);
        imageView2.getClass();
        x94.f(numValueOf2, imageView2, new Pair(Integer.valueOf(z69.i()), Integer.valueOf(iE)), null, 4060);
        appCompatTextView2.setTextColor(-1);
        w34.J(appCompatTextView2, new String[]{"#FFF1D9", "#FF9350"}, 1);
        appCompatTextView2.setText(voteHead.getModuleName());
        appCompatTextView.setTextColor(-1);
        w34.J(appCompatTextView, new String[]{"#FFF1D9", "#FF9350"}, 1);
        appCompatTextView.setText(voteHead.getTitle());
        long count_down = voteHead.getCount_down();
        String subtitle = voteHead.getSubtitle();
        if (subtitle == null) {
            subtitle = "";
        }
        voteCountDownText.i(episodeVoteFragmentV2, count_down, subtitle);
        Arguments arguments2 = ((d) episodeVoteFragmentV2.l()).f1944h;
        if (arguments2 != null && !arguments2.getIsFromPlayer()) {
            appCompatTextView2.setVisibility(8);
            appCompatTextView.setVisibility(8);
            voteCountDownText.setVisibility(8);
        }
        String bookPic = voteHead.getBookPic();
        roundImageView.getClass();
        x94.m(bookPic, roundImageView, z69.a(4.0f), numValueOf, numValueOf, null, null, new Pair(Integer.valueOf(z69.a(111.0f)), Integer.valueOf(z69.a(148.0f))), false, false, false, new ImageProcessOptions(Integer.valueOf(goa.e(111.0f)), null, null, 6, null), 8032);
        Arguments arguments3 = ((d) episodeVoteFragmentV2.l()).f1944h;
        if (arguments3 == null || !arguments3.getCoverClickable()) {
            return;
        }
        ImageView imageView3 = pg5Var.s;
        imageView3.getClass();
        imageView3.setVisibility(0);
        goa.n(new we(voteHead, 23, episodeVoteFragmentV2, pg5Var), roundImageView);
    }
}
