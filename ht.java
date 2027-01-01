package defpackage;

import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.appchannel.AppChannelActivity;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ht extends QuickMultiTypeViewHolder {
    public final /* synthetic */ AppChannelActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ht(AppChannelActivity appChannelActivity) {
        super(appChannelActivity, 4, R.layout.item_app_task_desc_img_view);
        this.a = appChannelActivity;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, String str) {
        holder.getClass();
        str.getClass();
        super.onBindViewHolder(holder, str);
        w7b dataBinding = holder.getDataBinding();
        dataBinding.getClass();
        c65 c65Var = (c65) dataBinding;
        int i2 = (int) (((z69.i() - z69.a(18.0f)) - (z69.a(7.0f) * 2)) / 2.35f);
        int iA = (int) (i2 / (z69.a(150.0f) / z69.a(325.0f)));
        ConstraintLayout constraintLayout = c65Var.q;
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        layoutParams.width = i2;
        layoutParams.height = iA;
        constraintLayout.setLayoutParams(layoutParams);
        ImageView imageView = c65Var.r;
        imageView.setContentDescription(imageView.getContext().getString(R.string.description_jump));
        Set set = x94.a;
        imageView.getClass();
        x94.m(str, imageView, z69.a(10.0f), Integer.valueOf(R.drawable.img_place_width150_height325_corner10), null, null, null, new Pair(Integer.valueOf(i2), Integer.valueOf(iA)), false, false, false, null, 16240);
        goa.n(new we(this.a, 5, this, holder), constraintLayout);
    }
}
