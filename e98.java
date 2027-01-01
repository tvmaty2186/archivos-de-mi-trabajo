package defpackage;

import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e98 extends ObservableListMultiTypeAdapter {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k88 f2667i;
    public int j;
    public boolean k;

    public e98(k88 k88Var) {
        this.f2667i = k88Var;
        register(f98.class, (ItemViewDelegate) new d98(this));
    }
}
