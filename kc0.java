package defpackage;

import android.view.View;
import com.newleaf.app.android.victor.view.BannerRecyclerView;
import java.util.Iterator;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class kc0 implements op8 {
    public final /* synthetic */ BannerRecyclerView a;
    public final /* synthetic */ Ref$IntRef b;
    public final /* synthetic */ Ref$IntRef c;

    public kc0(BannerRecyclerView bannerRecyclerView, Ref$IntRef ref$IntRef, Ref$IntRef ref$IntRef2) {
        this.a = bannerRecyclerView;
        this.b = ref$IntRef;
        this.c = ref$IntRef2;
    }

    @Override // defpackage.op8
    public final void b(View view) {
        view.getClass();
    }

    @Override // defpackage.op8
    public final void d(View view) {
        view.getClass();
        BannerRecyclerView bannerRecyclerView = this.a;
        Iterator it = bannerRecyclerView.f2341i.iterator();
        while (it.hasNext()) {
            ((nq2) it.next()).a(this.c.element, view);
        }
        if (bannerRecyclerView.getAutoSwitchEnable()) {
            bannerRecyclerView.e(this.b.element);
        }
        bannerRecyclerView.removeOnChildAttachStateChangeListener(this);
    }
}
