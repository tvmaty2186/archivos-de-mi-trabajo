package defpackage;

import android.view.ViewGroup;
import android.widget.ImageView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.appchannel.AppChannelActivity;
import com.newleaf.app.android.victor.appchannel.AppInfoBean;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class jt extends QuickMultiTypeViewHolder {
    public final /* synthetic */ AppChannelActivity a;
    public final /* synthetic */ m6 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jt(AppChannelActivity appChannelActivity, m6 m6Var) {
        super(appChannelActivity, 4, R.layout.item_app_task_more_game_view);
        this.a = appChannelActivity;
        this.b = m6Var;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, AppInfoBean appInfoBean) {
        holder.getClass();
        appInfoBean.getClass();
        super.onBindViewHolder(holder, appInfoBean);
        w7b dataBinding = holder.getDataBinding();
        dataBinding.getClass();
        d65 d65Var = (d65) dataBinding;
        int i2 = (int) (((z69.i() - z69.a(18.0f)) - (z69.a(15.0f) * 3)) / 3.5f);
        ImageView imageView = d65Var.q;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width = i2;
        layoutParams.height = i2;
        imageView.setLayoutParams(layoutParams);
        Set set = x94.a;
        String app_logo = appInfoBean.getApp_logo();
        imageView.getClass();
        x94.m(app_logo, imageView, z69.a(26.0f), Integer.valueOf(R.drawable.img_place_width90_height90_corner10), null, null, null, new Pair(Integer.valueOf(i2), Integer.valueOf(i2)), false, false, false, null, 16240);
        imageView.setContentDescription(appInfoBean.getApp_name());
        d65Var.r.setText(appInfoBean.getApp_name());
        goa.n(new we(this.a, 6, this.b, appInfoBean), imageView);
    }
}
