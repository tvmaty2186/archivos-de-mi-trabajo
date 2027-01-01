package defpackage;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.RoundImageView;
import com.newleaf.app.android.victor.view.SLoadingIndicatorView2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a5b extends c0 {
    public final RoundImageView c;
    public final ImageView d;
    public final SLoadingIndicatorView2 e;
    public final View f;
    public final View g;

    public a5b(View view) {
        super(view);
        this.c = (RoundImageView) view.findViewById(R.id.img_cover);
        this.d = (ImageView) view.findViewById(R.id.img_bg);
        this.e = (SLoadingIndicatorView2) view.findViewById(R.id.lottie_view);
        this.f = view.findViewById(R.id.view_unselected_mask);
        this.g = view.findViewById(R.id.view_selected_border);
    }
}
