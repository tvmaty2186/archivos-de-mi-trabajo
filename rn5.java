package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.hall.LandingPageActivity;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.newleaf.app.android.victor.view.RoundImageView;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rn5 extends QuickMultiTypeViewHolder {
    public final /* synthetic */ LandingPageActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rn5(LandingPageActivity landingPageActivity) {
        super(landingPageActivity, 4, R.layout.item_landing_layout);
        this.a = landingPageActivity;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, HallBookBean hallBookBean) {
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        holder.getClass();
        hallBookBean.getClass();
        super.onBindViewHolder(holder, hallBookBean);
        w7b dataBinding = holder.getDataBinding();
        dataBinding.getClass();
        w95 w95Var = (w95) dataBinding;
        AppCompatTextView appCompatTextView = w95Var.r;
        boolean zS = ji1.s(hallBookBean.getTheme());
        TextView textView = w95Var.s;
        if (zS) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            List<String> theme = hallBookBean.getTheme();
            theme.getClass();
            textView.setText(theme.get(0));
        }
        w95Var.t.setText(hallBookBean.getBook_title());
        if (TextUtils.isEmpty(hallBookBean.getMark())) {
            appCompatTextView.setVisibility(8);
        } else {
            appCompatTextView.setVisibility(0);
            appCompatTextView.setText(hallBookBean.getMark());
        }
        int i2 = LandingPageActivity.N;
        int i3 = z69.c ? 1 : 2;
        int iA = z69.a(11.0f) * 2;
        boolean z = z69.c;
        LandingPageActivity landingPageActivity = this.a;
        int i4 = (((z69.i() - iA) * i3) / landingPageActivity.H) - (z ? z69.a(landingPageActivity.J) : 2 * z69.a(landingPageActivity.I));
        int i5 = i4 >= 1 ? i4 : 1;
        Pair pair = new Pair(Integer.valueOf(i5), Integer.valueOf((i5 * Sdk.SDKError.Reason.DEEPLINK_OPEN_FAILED_VALUE) / 234));
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        Set set = x94.a;
        String book_pic = hallBookBean.getBook_pic();
        RoundImageView roundImageView = w95Var.q;
        roundImageView.getClass();
        x94.m(book_pic, roundImageView, 0, numValueOf, numValueOf, null, null, new Pair(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)), false, true, hallBookBean.needLoadImageForARGB8888(), new ImageProcessOptions(Integer.valueOf(iIntValue), null, null, 6, null), 1632);
        goa.n(new pe(hallBookBean, this, holder, landingPageActivity, 11), w95Var.d);
        int position = getPosition(holder);
        ExecutorService executorService = od8.a;
        od8.b(PvPage.LandingPage, 0, null, getMLifecycleOwner(), new mw3(hallBookBean, position), 22);
    }
}
