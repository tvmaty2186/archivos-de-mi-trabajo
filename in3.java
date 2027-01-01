package defpackage;

import com.newleaf.app.android.victor.hall.tag.FilterTagBookActivity;
import com.newleaf.app.android.victor.hall.tag.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class in3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ FilterTagBookActivity b;

    public /* synthetic */ in3(FilterTagBookActivity filterTagBookActivity, int i2) {
        this.a = i2;
        this.b = filterTagBookActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        FilterTagBookActivity filterTagBookActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = FilterTagBookActivity.H;
                ((a) filterTagBookActivity.D()).j(true);
                break;
            default:
                int i4 = FilterTagBookActivity.H;
                ((a8) filterTagBookActivity.C()).s.r(true);
                break;
        }
    }
}
