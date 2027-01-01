package defpackage;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.profile.actor.FollowedActorEntity;
import com.newleaf.app.android.victor.profile.actor.MyFollowedActorActivity;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.Set;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ns6 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ MyFollowedActorActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ns6(MyFollowedActorActivity myFollowedActorActivity) {
        super(myFollowedActorActivity, 4, R.layout.item_my_followed_actor);
        this.a = myFollowedActorActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, FollowedActorEntity followedActorEntity) {
        String strI;
        String strI2;
        holder.getClass();
        followedActorEntity.getClass();
        super.onBindViewHolder(holder, followedActorEntity);
        Set set = x94.a;
        String actor_pic = followedActorEntity.getActor_pic();
        RoundImageView roundImageView = ((bb5) holder.getDataBinding()).q;
        roundImageView.getClass();
        x94.g(actor_pic, roundImageView, Integer.valueOf(R.drawable.icon_default_head), null, null, null, false, false, false, null, 8184);
        AppCompatTextView appCompatTextView = ((bb5) holder.getDataBinding()).u;
        String actor_name = followedActorEntity.getActor_name();
        Lazy lazy = qy9.a;
        if (actor_name == null) {
            actor_name = "";
        }
        appCompatTextView.setText(actor_name);
        boolean zX = ji1.x();
        MyFollowedActorActivity myFollowedActorActivity = this.a;
        if (zX) {
            String string = pq1.getString(myFollowedActorActivity, R.string.actor_follow_manager_item_works_count);
            string.getClass();
            strI = js1.i(mq5.u(string), " ", mq5.u(String.valueOf(followedActorEntity.getBook_num())));
        } else {
            String strU = mq5.u(String.valueOf(followedActorEntity.getBook_num()));
            String string2 = pq1.getString(myFollowedActorActivity, R.string.actor_follow_manager_item_works_count);
            string2.getClass();
            strI = js1.i(strU, " ", mq5.u(string2));
        }
        ((bb5) holder.getDataBinding()).v.setText(strI);
        if (ji1.x()) {
            String string3 = pq1.getString(myFollowedActorActivity, R.string.actor_profile_header_followers_count);
            string3.getClass();
            String strU2 = mq5.u(string3);
            String strR = mq5.R(followedActorEntity.getFans_num());
            strR.getClass();
            strI2 = js1.i(strU2, " ", mq5.u(strR));
        } else {
            String strR2 = mq5.R(followedActorEntity.getFans_num());
            strR2.getClass();
            String strU3 = mq5.u(strR2);
            String string4 = pq1.getString(myFollowedActorActivity, R.string.actor_profile_header_followers_count);
            string4.getClass();
            strI2 = js1.i(strU3, " ", mq5.u(string4));
        }
        ((bb5) holder.getDataBinding()).s.setText(strI2);
        if (followedActorEntity.getNew_num() > 0) {
            AppCompatTextView appCompatTextView2 = ((bb5) holder.getDataBinding()).t;
            appCompatTextView2.getClass();
            appCompatTextView2.setVisibility(0);
            ((bb5) holder.getDataBinding()).t.setText(followedActorEntity.getNew_num() > 99 ? "99+" : String.valueOf(followedActorEntity.getNew_num()));
        } else {
            AppCompatTextView appCompatTextView3 = ((bb5) holder.getDataBinding()).t;
            appCompatTextView3.getClass();
            appCompatTextView3.setVisibility(8);
        }
        ((bb5) holder.getDataBinding()).r.setScaleX(ji1.x() ? -1.0f : 1.0f);
        View view = ((bb5) holder.getDataBinding()).d;
        view.getClass();
        jr0.L(new we(followedActorEntity, 28, holder, myFollowedActorActivity), view);
    }
}
