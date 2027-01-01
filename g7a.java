package defpackage;

import android.view.View;
import com.newleaf.app.android.victor.view.TagMarqueeRowsView;
import com.newleaf.app.android.victor.view.WrapperSVGAImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class g7a implements e92 {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;

    public /* synthetic */ g7a(int i2, View view) {
        this.a = i2;
        this.b = view;
    }

    @Override // defpackage.e92
    public final void onPause(ds5 ds5Var) {
        int i2 = this.a;
        View view = this.b;
        ds5Var.getClass();
        switch (i2) {
            case 0:
                ((TagMarqueeRowsView) view).p();
                break;
            default:
                WrapperSVGAImageView wrapperSVGAImageView = (WrapperSVGAImageView) view;
                if (wrapperSVGAImageView.o) {
                    wrapperSVGAImageView.e(wrapperSVGAImageView.clearsAfterStop);
                }
                break;
        }
    }

    @Override // defpackage.e92
    public final void onResume(ds5 ds5Var) {
        int i2 = this.a;
        View view = this.b;
        ds5Var.getClass();
        switch (i2) {
            case 0:
                int i3 = TagMarqueeRowsView.I;
                ((TagMarqueeRowsView) view).n();
                break;
            default:
                WrapperSVGAImageView wrapperSVGAImageView = (WrapperSVGAImageView) view;
                if (wrapperSVGAImageView.o) {
                    wrapperSVGAImageView.d();
                }
                break;
        }
    }
}
