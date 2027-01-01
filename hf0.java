package defpackage;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.actor.bean.ActorInfoEntity;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.profile.message.common.BaseMessageFragment;
import com.newleaf.app.android.victor.profile.message.common.MessageInfo;
import com.newleaf.app.android.victor.profile.message.common.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class hf0 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ BaseMessageFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hf0(BaseMessageFragment baseMessageFragment, ds5 ds5Var) {
        super(ds5Var, 0, R.layout.item_message_actor_list_layout);
        this.a = baseMessageFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, yi6 yi6Var) {
        ArrayList arrayList;
        holder.getClass();
        yi6Var.getClass();
        wa5 wa5Var = (wa5) holder.getDataBinding();
        MessageInfo messageInfo = yi6Var.b;
        if (messageInfo != null) {
            AppCompatImageView appCompatImageView = wa5Var.r;
            appCompatImageView.getClass();
            appCompatImageView.setVisibility(messageInfo.isRead() == 0 ? 0 : 8);
            wa5Var.t.setText(messageInfo.getTitle());
            wa5Var.s.setText(messageInfo.getDesc());
            List<ActorInfoEntity> actorList = messageInfo.getActorList();
            if (actorList != null) {
                arrayList = new ArrayList();
                Iterator<T> it = actorList.iterator();
                while (it.hasNext()) {
                    String actor_pic = ((ActorInfoEntity) it.next()).getActor_pic();
                    if (actor_pic != null) {
                        arrayList.add(actor_pic);
                    }
                }
            } else {
                arrayList = null;
            }
            wa5Var.q.setData(arrayList);
            View view = wa5Var.d;
            BaseMessageFragment baseMessageFragment = this.a;
            goa.n(new we(baseMessageFragment, 8, wa5Var, messageInfo), view);
            ((a) baseMessageFragment.l()).j(messageInfo.getRemindId());
        }
    }
}
