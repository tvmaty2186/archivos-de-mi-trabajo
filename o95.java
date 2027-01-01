package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.RoundImageView;
import com.newleaf.app.android.victor.view.bannertextview.TextBannerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class o95 extends w7b {
    public static final /* synthetic */ int z = 0;
    public final BookMarkView q;
    public final FrameLayout r;
    public final RoundImageView s;
    public final View t;
    public final TextView u;
    public final TextView v;
    public final TextBannerView w;
    public final View x;
    public HallBookBean y;

    public o95(x02 x02Var, View view, BookMarkView bookMarkView, FrameLayout frameLayout, RoundImageView roundImageView, View view2, TextView textView, TextView textView2, TextBannerView textBannerView, View view3) {
        super(view, 0, x02Var);
        this.q = bookMarkView;
        this.r = frameLayout;
        this.s = roundImageView;
        this.t = view2;
        this.u = textView;
        this.v = textView2;
        this.w = textBannerView;
        this.x = view3;
    }
}
