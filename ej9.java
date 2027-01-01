package defpackage;

import com.facebook.share.model.SharePhoto;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ej9 extends nf0 {
    public final ArrayList g = new ArrayList();

    public final void i(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                SharePhoto sharePhoto = (SharePhoto) it.next();
                if (sharePhoto != null) {
                    cj9 cj9Var = new cj9(7);
                    cj9Var.J(sharePhoto);
                    this.g.add(new SharePhoto(cj9Var, null));
                }
            }
        }
    }
}
