package defpackage;

import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.profile.preference.PreferencesActivity;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f58 extends x3 {
    public final /* synthetic */ PreferencesActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f58(PreferencesActivity preferencesActivity) {
        super(5, false);
        this.c = preferencesActivity;
    }

    @Override // defpackage.x3
    public final int o(int i2) {
        int i3 = PreferencesActivity.H;
        Object objR = CollectionsKt.R(i2, ((ObservableListMultiTypeAdapter) this.c.F.getValue()).getItems());
        return ((objR instanceof i58) || (objR instanceof s58)) ? 2 : 1;
    }
}
