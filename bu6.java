package defpackage;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.profile.myprops.PropsDetail;
import com.newleaf.app.android.victor.profile.myprops.props.MyPropsFragment;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class bu6 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ FragmentActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bu6(MyPropsFragment myPropsFragment, FragmentActivity fragmentActivity) {
        super(myPropsFragment, 4, R.layout.item_my_props_layout);
        this.a = fragmentActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, PropsDetail propsDetail) {
        holder.getClass();
        propsDetail.getClass();
        int position = getPosition(holder);
        gb5 gb5Var = (gb5) holder.getDataBinding();
        TextView textView = gb5Var.u;
        TextView textView2 = gb5Var.t;
        String typeName = propsDetail.getTypeName();
        if (typeName == null) {
            typeName = "";
        }
        textView.setText(typeName);
        if (propsDetail.getExpireTime() > 0) {
            textView2.getClass();
            textView2.setVisibility(0);
            textView2.setText(ji1.p(R.string.expires_time, mq5.A(propsDetail.getExpireTime())));
        } else {
            textView2.getClass();
            textView2.setVisibility(8);
        }
        gb5Var.v.setText("x" + propsDetail.getNum());
        Set set = x94.a;
        String icon = propsDetail.getIcon();
        ImageView imageView = gb5Var.r;
        imageView.getClass();
        x94.g(icon, imageView, null, null, null, new Pair(Integer.valueOf(z69.a(80.0f)), Integer.valueOf(z69.a(80.0f))), false, false, false, new ImageProcessOptions(Integer.valueOf(goa.e(80.0f)), null, null, 6, null), 4060);
        String small_icon = propsDetail.getSmall_icon();
        ImageView imageView2 = gb5Var.q;
        imageView2.getClass();
        x94.g(small_icon, imageView2, null, null, null, new Pair(Integer.valueOf(z69.a(16.0f)), Integer.valueOf(z69.a(16.0f))), false, false, false, null, 8156);
        goa.n(new vb(propsDetail, this.a, position, 7), gb5Var.d);
    }
}
