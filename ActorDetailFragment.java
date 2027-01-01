package com.newleaf.app.android.victor.actor;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.actor.ActorDetailFragment;
import com.newleaf.app.android.victor.actor.bean.ActorDetailEntity;
import com.newleaf.app.android.victor.actor.bean.ActorInfoEntity;
import com.newleaf.app.android.victor.actor.d;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import defpackage.bb;
import defpackage.cb;
import defpackage.fb;
import defpackage.jc7;
import defpackage.ji1;
import defpackage.jr0;
import defpackage.mq5;
import defpackage.xy3;
import defpackage.ya;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/actor/ActorDetailFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lxy3;", "Lcom/newleaf/app/android/victor/actor/d;", "<init>", "()V", "eb", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ActorDetailFragment extends BaseVMFragment<xy3, d> {
    public ActorDetailFragment() {
        super(true);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_actor_detail;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        String string;
        String string2;
        d dVar = (d) l();
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("_pre_page_name")) == null) {
            string = "";
        }
        dVar.l = string;
        if (arguments != null && (string2 = arguments.getString("actor_id")) != null) {
            str = string2;
        }
        dVar.k = str;
        if (arguments != null) {
            arguments.getString("play_trace_id");
        }
        if (arguments != null) {
            arguments.getString("report_info");
        }
        if (arguments != null) {
            arguments.getBoolean("is_from_deeplink");
        }
        dVar.j("New");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        ImageView imageView = ((xy3) k()).F.q;
        imageView.getClass();
        final int i2 = 0;
        jr0.L(new Function0(this) { // from class: ab
            public final /* synthetic */ ActorDetailFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                ActorDetailFragment actorDetailFragment = this.b;
                switch (i3) {
                    case 0:
                        FragmentActivity activity = actorDetailFragment.getActivity();
                        if (activity != null) {
                            activity.finish();
                        }
                        break;
                    default:
                        ((d) actorDetailFragment.l()).j("New");
                        break;
                }
                return Unit.a;
            }
        }, imageView);
        TextView textView = ((xy3) k()).F.w;
        textView.getClass();
        textView.setVisibility(8);
        ImageView imageView2 = ((xy3) k()).F.r;
        imageView2.getClass();
        imageView2.setVisibility(8);
        ((xy3) k()).B.setEmptyButtonText(ji1.o(R.string.try_again));
        ((xy3) k()).B.setEmptyErrorMsg(getString(R.string.data_is_empty));
        final int i3 = 1;
        ((xy3) k()).B.setShowButtonToEmpty(true);
        ((xy3) k()).B.setOnClickRefresh(new Function0(this) { // from class: ab
            public final /* synthetic */ ActorDetailFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                ActorDetailFragment actorDetailFragment = this.b;
                switch (i4) {
                    case 0:
                        FragmentActivity activity = actorDetailFragment.getActivity();
                        if (activity != null) {
                            activity.finish();
                        }
                        break;
                    default:
                        ((d) actorDetailFragment.l()).j("New");
                        break;
                }
                return Unit.a;
            }
        });
        ((xy3) k()).D.setCanIntercept(new ya(this, i2));
        ((xy3) k()).D.setOnScroll(new bb(this, i2));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return d.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        final int i2 = 0;
        ((d) l()).c.observe(this, new fb(0, new cb(0)));
        final int i3 = 1;
        ((d) l()).b.observe(this, new fb(0, new bb(this, i3)));
        LiveEventBus.get(EventBusConfigKt.EVENT_ACTOR_FOLLOW_CHANGE_ADD, String.class).observe(this, new jc7(this) { // from class: com.newleaf.app.android.victor.actor.a
            public final /* synthetic */ ActorDetailFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i2;
                ActorDetailFragment actorDetailFragment = this.b;
                String str = (String) obj;
                switch (i4) {
                    case 0:
                        if (actorDetailFragment.isAdded() && actorDetailFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            actorDetailFragment.l().h(null, null, new ActorDetailFragment$notifyItemFollow$1(str, actorDetailFragment, true, null));
                            break;
                        }
                        break;
                    default:
                        if (actorDetailFragment.isAdded() && actorDetailFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            actorDetailFragment.l().h(null, null, new ActorDetailFragment$notifyItemFollow$1(str, actorDetailFragment, false, null));
                            break;
                        }
                        break;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_ACTOR_FOLLOW_CHANGE_DEL, String.class).observe(this, new jc7(this) { // from class: com.newleaf.app.android.victor.actor.a
            public final /* synthetic */ ActorDetailFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                ActorDetailFragment actorDetailFragment = this.b;
                String str = (String) obj;
                switch (i4) {
                    case 0:
                        if (actorDetailFragment.isAdded() && actorDetailFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            actorDetailFragment.l().h(null, null, new ActorDetailFragment$notifyItemFollow$1(str, actorDetailFragment, true, null));
                            break;
                        }
                        break;
                    default:
                        if (actorDetailFragment.isAdded() && actorDetailFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            actorDetailFragment.l().h(null, null, new ActorDetailFragment$notifyItemFollow$1(str, actorDetailFragment, false, null));
                            break;
                        }
                        break;
                }
            }
        });
    }

    public final int v() {
        return ((xy3) k()).u.getMeasuredHeight() - ((xy3) k()).F.t.getMeasuredHeight();
    }

    public final void w(boolean z) {
        ActorInfoEntity actorInfo;
        xy3 xy3Var = (xy3) k();
        ImageView imageView = xy3Var.y;
        TextView textView = xy3Var.r;
        ConstraintLayout constraintLayout = xy3Var.q;
        if (z) {
            constraintLayout.setBackgroundResource(R.drawable.bg_ffffff_alpha_10_corner4);
            imageView.setImageResource(R.drawable.icon_confirm);
            textView.setTextColor(ji1.g(R.color.texticon_tertiary));
            textView.setText(ji1.o(R.string.actor_card_follow_btn_followed));
        } else {
            constraintLayout.setBackgroundResource(R.drawable.bg_ffffff_alpha_90_corner4);
            imageView.setImageResource(R.drawable.icon_add);
            textView.setTextColor(ji1.g(R.color.texticon_black_normal));
            textView.setText(ji1.o(R.string.actor_profile_follow_btn_add));
        }
        TextView textView2 = xy3Var.K;
        ActorDetailEntity actorDetailEntity = ((d) l()).m;
        textView2.setText(mq5.R((actorDetailEntity == null || (actorInfo = actorDetailEntity.getActorInfo()) == null) ? 0L : actorInfo.getFans_num()));
    }
}
