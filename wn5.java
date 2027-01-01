package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class wn5 extends xq1 {
    public final /* synthetic */ Context g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wn5(Context context) {
        super(context, R.style.V_Theme_AppCompat_Empty);
        this.g = context;
    }

    @Override // defpackage.xq1
    public final void a(Configuration configuration) {
        configuration.setTo(this.g.getResources().getConfiguration());
        super.a(configuration);
    }
}
