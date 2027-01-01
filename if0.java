package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.profile.message.common.BaseMessageFragment;
import com.newleaf.app.android.victor.profile.message.common.MessageInfo;
import com.newleaf.app.android.victor.profile.message.common.a;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class if0 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ BaseMessageFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public if0(BaseMessageFragment baseMessageFragment, ds5 ds5Var) {
        super(ds5Var, 0, R.layout.item_message_common_system_layout);
        this.a = baseMessageFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, kj6 kj6Var) {
        holder.getClass();
        kj6Var.getClass();
        za5 za5Var = (za5) holder.getDataBinding();
        MessageInfo messageInfo = kj6Var.b;
        if (messageInfo != null) {
            AppCompatImageView appCompatImageView = za5Var.s;
            FrameLayout frameLayout = za5Var.q;
            appCompatImageView.getClass();
            appCompatImageView.setVisibility(messageInfo.isRead() == 0 ? 0 : 8);
            za5Var.u.setText(messageInfo.getTitle());
            za5Var.t.setText(messageInfo.getDesc());
            String imagePic = messageInfo.getImagePic();
            if (imagePic == null || imagePic.length() <= 0) {
                frameLayout.getClass();
                frameLayout.setVisibility(8);
            } else {
                frameLayout.getClass();
                frameLayout.setVisibility(0);
                f6c.A(za5Var.r, messageInfo.getImagePic(), Integer.valueOf(R.drawable.icon_transparent_square_placeholder), null, null, new Pair(Integer.valueOf(goa.e(52.0f)), Integer.valueOf(goa.e(52.0f))), false, null, 8120);
            }
            View view = za5Var.d;
            BaseMessageFragment baseMessageFragment = this.a;
            goa.n(new we(baseMessageFragment, 9, za5Var, messageInfo), view);
            ((a) baseMessageFragment.l()).j(messageInfo.getRemindId());
        }
    }
}
