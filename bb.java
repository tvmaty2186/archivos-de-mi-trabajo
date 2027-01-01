package defpackage;

import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.viewpager2.widget.ViewPager2;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.actor.ActorDetailFragment;
import com.newleaf.app.android.victor.actor.bean.ActorDetailEntity;
import com.newleaf.app.android.victor.actor.bean.ActorInfoEntity;
import com.newleaf.app.android.victor.actor.bean.BookInfoEntity;
import com.newleaf.app.android.victor.actor.d;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.view.ExpandTextView2;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.UserAvatarView;
import defpackage.rea;
import java.util.List;
import java.util.Set;
import jp.wasabeef.glide.transformations.BlurTransformation;
import jp.wasabeef.glide.transformations.RoundedCornersTransformation;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class bb implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ActorDetailFragment b;

    public /* synthetic */ bb(ActorDetailFragment actorDetailFragment, int i2) {
        this.a = i2;
        this.b = actorDetailFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List<HallBookBean> books;
        int i2 = this.a;
        final ActorDetailFragment actorDetailFragment = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj).getClass();
                try {
                    int scrollY = ((xy3) actorDetailFragment.k()).D.getScrollY();
                    if (scrollY >= ((xy3) actorDetailFragment.k()).F.t.getMeasuredHeight()) {
                        ((xy3) actorDetailFragment.k()).w.setAlpha(0.0f);
                        ((xy3) actorDetailFragment.k()).F.t.setBackgroundColor(ji1.g(R.color.backgrounds_background_2));
                    } else {
                        double measuredHeight = (((double) scrollY) * 1.0d) / ((double) ((xy3) actorDetailFragment.k()).F.t.getMeasuredHeight());
                        float f = (float) (1.0d * measuredHeight);
                        if (f > 1.0f) {
                            f = 1.0f;
                        }
                        ((xy3) actorDetailFragment.k()).w.setAlpha(1.0f - f);
                        ((xy3) actorDetailFragment.k()).F.t.setBackgroundColor(Color.argb((int) (255.0d * measuredHeight), 20, 20, 20));
                    }
                    if (Math.abs(scrollY - actorDetailFragment.v()) < 2) {
                        ((xy3) actorDetailFragment.k()).A.setBackgroundResource(R.color.backgrounds_background_2);
                    } else {
                        ((xy3) actorDetailFragment.k()).A.setBackgroundResource(R.drawable.bg_color_141414_left_top_right_top_r16);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            default:
                Integer num = (Integer) obj;
                final int i3 = 1;
                if (num != null && num.intValue() == 1) {
                    ((xy3) actorDetailFragment.k()).B.k();
                } else if (num != null && num.intValue() == 11) {
                    ((xy3) actorDetailFragment.k()).B.i();
                } else if ((num != null && num.intValue() == 5) || num == null || num.intValue() != -1) {
                    ((xy3) actorDetailFragment.k()).B.f();
                } else {
                    ((xy3) actorDetailFragment.k()).B.f();
                    ConstraintLayout constraintLayout = ((xy3) actorDetailFragment.k()).t;
                    constraintLayout.getClass();
                    final int i4 = 0;
                    constraintLayout.setVisibility(0);
                    View view = ((xy3) actorDetailFragment.k()).P;
                    view.getClass();
                    u8b.a(view, Integer.valueOf(z69.i()), Integer.valueOf(z69.i()));
                    ImageView imageView = ((xy3) actorDetailFragment.k()).x;
                    imageView.getClass();
                    u8b.a(imageView, -1, Integer.valueOf(z69.i()));
                    View view2 = ((xy3) actorDetailFragment.k()).O;
                    view2.getClass();
                    u8b.a(view2, -1, Integer.valueOf(z69.i()));
                    ActorDetailEntity actorDetailEntity = ((d) actorDetailFragment.l()).m;
                    if (actorDetailEntity != null) {
                        kq6 kq6Var = new kq6(new RoundedCornersTransformation(12, 0), new BlurTransformation(25, 15));
                        Set set = x94.a;
                        String actor_pic = actorDetailEntity.getActorInfo().getActor_pic();
                        ImageView imageView2 = ((xy3) actorDetailFragment.k()).x;
                        imageView2.getClass();
                        x94.m(actor_pic, imageView2, 0, null, null, null, kq6Var, new Pair(Integer.valueOf(z69.i()), Integer.valueOf(z69.i())), false, false, false, null, 16184);
                        final xy3 xy3Var = (xy3) actorDetailFragment.k();
                        ConstraintLayout constraintLayout2 = xy3Var.A;
                        TextView textView = xy3Var.H;
                        ExpandTextView2 expandTextView2 = xy3Var.G;
                        String actor_pic2 = actorDetailEntity.getActorInfo().getActor_pic();
                        if (actor_pic2 == null || actor_pic2.length() == 0) {
                            ((xy3) actorDetailFragment.k()).P.setBackground(new oh(3));
                            View view3 = ((xy3) actorDetailFragment.k()).O;
                            view3.getClass();
                            view3.setVisibility(8);
                            ImageView imageView3 = ((xy3) actorDetailFragment.k()).x;
                            imageView3.getClass();
                            imageView3.setVisibility(8);
                        }
                        UserAvatarView userAvatarView = xy3Var.z;
                        userAvatarView.getClass();
                        UserAvatarView.a(userAvatarView, actorDetailEntity.getActorInfo().getActor_pic(), 0, R.drawable.icon_default_head, 6);
                        xy3Var.M.setText(actorDetailEntity.getActorInfo().getActor_name());
                        String intro = actorDetailEntity.getActorInfo().getIntro();
                        if (intro == null || intro.length() == 0) {
                            expandTextView2.setVisibility(8);
                            textView.setVisibility(8);
                        } else {
                            expandTextView2.setVisibility(0);
                            expandTextView2.setClickExpandAction(new b0(xy3Var, 5));
                            textView.getClass();
                            jr0.L(new db(xy3Var, i4), textView);
                            expandTextView2.setRealWidth(z69.i() - z69.a(32.0f));
                            expandTextView2.setContentText(actorDetailEntity.getActorInfo().getIntro());
                        }
                        ConstraintLayout constraintLayout3 = xy3Var.q;
                        constraintLayout3.getClass();
                        jr0.L(new Function0() { // from class: com.newleaf.app.android.victor.actor.b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                ActorInfoEntity actorInfo;
                                ActorDetailFragment actorDetailFragment2 = actorDetailFragment;
                                ActorDetailEntity actorDetailEntity2 = ((d) actorDetailFragment2.l()).m;
                                if (actorDetailEntity2 != null && (actorInfo = actorDetailEntity2.getActorInfo()) != null) {
                                    if (actorInfo.is_follow() == 1) {
                                        actorInfo.set_follow(0);
                                        actorInfo.setFans_num(actorInfo.getFans_num() - 1);
                                    } else {
                                        actorInfo.set_follow(1);
                                        actorInfo.setFans_num(actorInfo.getFans_num() + 1);
                                    }
                                    actorDetailFragment2.w(actorInfo.is_follow() == 1);
                                    rea.g(actorInfo.is_follow() == 1 ? R.string.actor_action_follow_toast_success : R.string.actor_action_unfollow_toast_success);
                                    Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                                    com.newleaf.app.android.victor.util.c.c(null, "/api/ms/hall/actor/follow", new ActorDetailFragment$clickFollow$1(actorInfo, actorDetailFragment2, null), new ActorDetailFragment$clickFollow$2(actorDetailFragment2, actorInfo, null));
                                }
                                return Unit.a;
                            }
                        }, constraintLayout3);
                        TextView textView2 = xy3Var.N;
                        textView2.getClass();
                        jr0.L(new Function0() { // from class: za
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i5 = i3;
                                xy3 xy3Var2 = xy3Var;
                                ActorDetailFragment actorDetailFragment2 = actorDetailFragment;
                                switch (i5) {
                                    case 0:
                                        ((xy3) actorDetailFragment2.k()).Q.setCurrentItem(1);
                                        xy3Var2.N.setTextColor(ji1.g(R.color.texticon_tertiary));
                                        xy3Var2.L.setTextColor(ji1.g(R.color.texticon_primary));
                                        break;
                                    default:
                                        ((xy3) actorDetailFragment2.k()).Q.setCurrentItem(0);
                                        xy3Var2.N.setTextColor(ji1.g(R.color.texticon_primary));
                                        xy3Var2.L.setTextColor(ji1.g(R.color.texticon_tertiary));
                                        break;
                                }
                                return Unit.a;
                            }
                        }, textView2);
                        TextView textView3 = xy3Var.L;
                        textView3.getClass();
                        jr0.L(new Function0() { // from class: za
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i5 = i4;
                                xy3 xy3Var2 = xy3Var;
                                ActorDetailFragment actorDetailFragment2 = actorDetailFragment;
                                switch (i5) {
                                    case 0:
                                        ((xy3) actorDetailFragment2.k()).Q.setCurrentItem(1);
                                        xy3Var2.N.setTextColor(ji1.g(R.color.texticon_tertiary));
                                        xy3Var2.L.setTextColor(ji1.g(R.color.texticon_primary));
                                        break;
                                    default:
                                        ((xy3) actorDetailFragment2.k()).Q.setCurrentItem(0);
                                        xy3Var2.N.setTextColor(ji1.g(R.color.texticon_primary));
                                        xy3Var2.L.setTextColor(ji1.g(R.color.texticon_tertiary));
                                        break;
                                }
                                return Unit.a;
                            }
                        }, textView3);
                        actorDetailFragment.w(actorDetailEntity.getActorInfo().is_follow() == 1);
                        constraintLayout2.getClass();
                        if (!constraintLayout2.isLaidOut() || constraintLayout2.isLayoutRequested()) {
                            constraintLayout2.addOnLayoutChangeListener(new gb(0, actorDetailFragment, xy3Var));
                        } else {
                            int[] iArr = new int[2];
                            constraintLayout2.getLocationInWindow(iArr);
                            u8b.a(constraintLayout2, -1, Integer.valueOf(((xy3) actorDetailFragment.k()).C.getMeasuredHeight() - (iArr[1] - actorDetailFragment.v())));
                        }
                        TextView textView4 = ((xy3) actorDetailFragment.k()).I;
                        BookInfoEntity bookInfoEntity = actorDetailEntity.getBookInfoEntity();
                        String title = bookInfoEntity != null ? bookInfoEntity.getTitle() : null;
                        BookInfoEntity bookInfoEntity2 = actorDetailEntity.getBookInfoEntity();
                        textView4.setText(title + " · " + (bookInfoEntity2 != null ? Integer.valueOf(bookInfoEntity2.getCount()) : null));
                        BookInfoEntity bookInfoEntity3 = actorDetailEntity.getBookInfoEntity();
                        if (bookInfoEntity3 != null && (books = bookInfoEntity3.getBooks()) != null && !books.isEmpty()) {
                            ViewPager2 viewPager2 = ((xy3) actorDetailFragment.k()).Q;
                            viewPager2.setUserInputEnabled(false);
                            viewPager2.setSaveEnabled(false);
                            viewPager2.setAdapter(new eb(actorDetailFragment, cd1.i("New", "Hot")));
                            viewPager2.setCurrentItem(0);
                        } else if (actorDetailEntity.getBookInfoEntity() != null) {
                            xy3 xy3Var2 = (xy3) actorDetailFragment.k();
                            LoadFailView loadFailView = xy3Var2.E;
                            Group group = xy3Var2.s;
                            group.getClass();
                            group.setVisibility(8);
                            TextView textView5 = xy3Var2.I;
                            textView5.getClass();
                            textView5.setVisibility(8);
                            loadFailView.setAsyncBackground(true);
                            loadFailView.setEmptyErrorMsg(actorDetailFragment.getString(R.string.common_no_data));
                            loadFailView.h();
                            ViewPager2 viewPager3 = xy3Var2.Q;
                            viewPager3.getClass();
                            viewPager3.setVisibility(8);
                        }
                    }
                }
                break;
        }
        return Unit.a;
    }
}
