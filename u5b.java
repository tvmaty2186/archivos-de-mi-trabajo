package defpackage;

import android.view.View;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.ViewAdObject;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class u5b extends ve implements rra {
    public final WeakReference c;

    public u5b(ViewAdObject viewAdObject, AdProcessCallback adProcessCallback) {
        super(adProcessCallback);
        this.c = new WeakReference(viewAdObject);
    }

    public final void J(View view) {
        AdProcessCallback adProcessCallback = (AdProcessCallback) this.b;
        ViewAdObject viewAdObject = (ViewAdObject) this.c.get();
        if (viewAdObject == null) {
            adProcessCallback.processLoadFail(eb0.c("ViewAdObject is null"));
        } else {
            viewAdObject.setAdView(view);
            adProcessCallback.processLoadSuccess();
        }
    }
}
