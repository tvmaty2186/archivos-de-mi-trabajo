package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.actor.bean.ActorInfoEntity;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.profile.message.common.BaseMessageFragment;
import com.newleaf.app.android.victor.profile.message.common.MessageInfo;
import com.newleaf.app.android.victor.profile.message.common.a;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class gf0 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ BaseMessageFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gf0(BaseMessageFragment baseMessageFragment, ds5 ds5Var) {
        super(ds5Var, 0, R.layout.item_message_book_info_layout);
        this.a = baseMessageFragment;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00ec  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, bj6 bj6Var) {
        TagBean tagBean;
        TagBean tagBean2;
        TagBean tagBean3;
        TagBean tagBean4;
        holder.getClass();
        bj6Var.getClass();
        ya5 ya5Var = (ya5) holder.getDataBinding();
        MessageInfo messageInfo = bj6Var.b;
        if (messageInfo != null) {
            AppCompatImageView appCompatImageView = ya5Var.t;
            ConstraintLayout constraintLayout = ya5Var.q;
            AppCompatTextView appCompatTextView = ya5Var.v;
            appCompatImageView.getClass();
            appCompatImageView.setVisibility(messageInfo.isRead() == 0 ? 0 : 8);
            ya5Var.y.setText(messageInfo.getTitle());
            appCompatTextView.setText(messageInfo.getDesc());
            f6c.A(ya5Var.s, messageInfo.getBookCover(), Integer.valueOf(R.drawable.image_paceholder_message_item), null, null, new Pair(Integer.valueOf(z69.a(67.0f)), Integer.valueOf(z69.a(90.0f))), false, Integer.valueOf(goa.e(67.0f)), 6072);
            TextView textView = ya5Var.w;
            List<TagBean> tagList = messageInfo.getTagList();
            String tagName = null;
            c6b.g(textView, (tagList == null || (tagBean4 = (TagBean) CollectionsKt.R(0, tagList)) == null) ? null : tagBean4.getTagName());
            TextView textView2 = ya5Var.x;
            List<TagBean> tagList2 = messageInfo.getTagList();
            c6b.g(textView2, (tagList2 == null || (tagBean3 = (TagBean) CollectionsKt.R(1, tagList2)) == null) ? null : tagBean3.getTagName());
            List<ActorInfoEntity> actorList = messageInfo.getActorList();
            ActorInfoEntity actorInfoEntity = actorList != null ? (ActorInfoEntity) CollectionsKt.firstOrNull(actorList) : null;
            if (actorInfoEntity != null) {
                List<TagBean> tagList3 = messageInfo.getTagList();
                String tagName2 = (tagList3 == null || (tagBean2 = (TagBean) CollectionsKt.R(0, tagList3)) == null) ? null : tagBean2.getTagName();
                if (tagName2 == null || tagName2.length() == 0) {
                    List<TagBean> tagList4 = messageInfo.getTagList();
                    if (tagList4 != null && (tagBean = (TagBean) CollectionsKt.R(1, tagList4)) != null) {
                        tagName = tagBean.getTagName();
                    }
                    if (tagName == null || tagName.length() == 0) {
                        appCompatTextView.setMaxLines(2);
                    } else {
                        appCompatTextView.setMaxLines(1);
                    }
                } else {
                    appCompatTextView.setMaxLines(1);
                }
                appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                constraintLayout.getClass();
                constraintLayout.setVisibility(0);
                ya5Var.u.setText(actorInfoEntity.getActor_name());
                f6c.A(ya5Var.r, actorInfoEntity.getActor_pic(), Integer.valueOf(R.drawable.icon_default_head), null, null, new Pair(Integer.valueOf(goa.e(20.0f)), Integer.valueOf(goa.e(20.0f))), false, null, 8088);
            } else {
                appCompatTextView.setMaxLines(2);
                appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                constraintLayout.getClass();
                constraintLayout.setVisibility(8);
            }
            View view = ya5Var.d;
            BaseMessageFragment baseMessageFragment = this.a;
            goa.n(new we(baseMessageFragment, 7, ya5Var, messageInfo), view);
            ((a) baseMessageFragment.l()).j(messageInfo.getRemindId());
        }
    }
}
