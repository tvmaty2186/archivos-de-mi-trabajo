package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.profile.store.StoreOldFragment;
import com.newleaf.app.android.victor.profile.store.StoreTopTip;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class jx9 extends QuickMultiTypeViewHolder {
    public final /* synthetic */ StoreOldFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jx9(StoreOldFragment storeOldFragment, ds5 ds5Var) {
        super(ds5Var, 4, R.layout.item_store_top_balance_layout);
        this.a = storeOldFragment;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, StoreTopTip storeTopTip) {
        holder.getClass();
        storeTopTip.getClass();
        w7b dataBinding = holder.getDataBinding();
        l lVar = xxa.a;
        dataBinding.u(7, lVar);
        holder.getDataBinding().h();
        if (holder.getDataBinding() instanceof je5) {
            w7b dataBinding2 = holder.getDataBinding();
            je5 je5Var = dataBinding2 instanceof je5 ? (je5) dataBinding2 : null;
            if (je5Var != null) {
                AppCompatTextView appCompatTextView = je5Var.y;
                ImageView imageView = je5Var.q;
                ImageView imageView2 = je5Var.s;
                View view = je5Var.z;
                je5Var.A.setBackground(new ax9());
                int iJ = lVar.j();
                TextView textView = je5Var.w;
                StoreOldFragment storeOldFragment = this.a;
                if (iJ > 1) {
                    textView.setText(storeOldFragment.getString(R.string.coins));
                } else {
                    textView.setText(storeOldFragment.getString(R.string.coin));
                }
                boolean zN0 = lVar.n0();
                ImageView imageView3 = je5Var.r;
                int i2 = 4;
                if (zN0) {
                    imageView3.getClass();
                    imageView3.setVisibility(8);
                    view.getClass();
                    view.setVisibility(4);
                    imageView2.getClass();
                    imageView2.setVisibility(0);
                    imageView.getClass();
                    imageView.setVisibility(0);
                    appCompatTextView.setText(storeOldFragment.getString(R.string.bonus_v2));
                } else {
                    imageView3.getClass();
                    imageView3.setVisibility(0);
                    view.getClass();
                    view.setVisibility(0);
                    imageView2.getClass();
                    imageView2.setVisibility(8);
                    imageView.getClass();
                    imageView.setVisibility(8);
                    if (lVar.g() > 1) {
                        appCompatTextView.setText(storeOldFragment.getString(R.string.bonus));
                    } else {
                        appCompatTextView.setText(storeOldFragment.getString(R.string.bonus_big));
                    }
                }
                goa.n(new vr9(i2, storeOldFragment, je5Var), je5Var.t);
            }
        }
    }
}
