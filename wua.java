package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class wua extends rp8 {
    public final /* synthetic */ Function0 a;

    public wua(Function0 function0) {
        this.a = function0;
    }

    @Override // defpackage.rp8
    public final void onScrollStateChanged(RecyclerView recyclerView, int i2) {
        Function0 function0;
        if (i2 != 0 || (function0 = this.a) == null) {
            return;
        }
        function0.invoke();
    }
}
