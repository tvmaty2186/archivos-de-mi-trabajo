package defpackage;

import android.view.ContentInfo;
import android.view.OnReceiveContentListener;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a7b implements OnReceiveContentListener {
    public final te7 a;

    public a7b(te7 te7Var) {
        this.a = te7Var;
    }

    public final ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
        rp1 rp1Var = new rp1(new np1(contentInfo));
        rp1 rp1VarA = ((lba) this.a).a(view, rp1Var);
        if (rp1VarA == null) {
            return null;
        }
        return rp1VarA == rp1Var ? contentInfo : rp1VarA.a();
    }
}
