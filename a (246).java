package androidx.core.view;

import android.view.View;
import defpackage.nz;
import defpackage.tb9;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static final nz a(View view) {
        return new nz(new ViewKt$allViews$1(view, null), 2);
    }

    public static final Sequence b(View view) {
        return tb9.d(view.getParent(), ViewKt$ancestors$1.INSTANCE);
    }
}
