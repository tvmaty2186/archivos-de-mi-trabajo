package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.login.phone.dialog.CountryRegionDialog;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class lt1 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ CountryRegionDialog a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lt1(CountryRegionDialog countryRegionDialog, ds5 ds5Var) {
        super(ds5Var, 0, R.layout.item_phone_country_region);
        this.a = countryRegionDialog;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, kt1 kt1Var) {
        holder.getClass();
        kt1Var.getClass();
        cc5 cc5Var = (cc5) holder.getDataBinding();
        int adapterPosition = holder.getAdapterPosition();
        boolean z = kt1Var.d;
        if (z) {
            ImageView imageView = cc5Var.q;
            imageView.getClass();
            imageView.setVisibility(0);
        } else {
            ImageView imageView2 = cc5Var.q;
            imageView2.getClass();
            imageView2.setVisibility(4);
        }
        TextView textView = cc5Var.s;
        TextView textView2 = cc5Var.r;
        textView.setText(kt1Var.a);
        textView2.setText(kt1Var.b);
        textView.setTextColor(ji1.g(z ? R.color.texticon_primary : R.color.texticon_secondary));
        textView2.setTextColor(ji1.g(R.color.texticon_secondary));
        textView.getPaint().setFakeBoldText(z);
        View view = cc5Var.t;
        view.getClass();
        CountryRegionDialog countryRegionDialog = this.a;
        view.setVisibility(adapterPosition >= cd1.h(countryRegionDialog.f2132h) ? 8 : 0);
        goa.n(new gr1(2, countryRegionDialog, kt1Var), cc5Var.d);
    }
}
