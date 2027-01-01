package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import io.bidmachine.rendering.internal.adform.a;
import io.bidmachine.rendering.internal.event.b;
import io.bidmachine.rendering.model.CacheType;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class tyb extends a {
    public final ImageView x;
    public final AtomicBoolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tyb(Context context, Object obj, hu8 hu8Var, mc mcVar, q3c q3cVar, b bVar, io.bidmachine.rendering.internal.detector.brokencreative.b bVar2) {
        super(context, obj, hu8Var, mcVar, q3cVar, bVar, bVar2);
        context.getClass();
        obj.getClass();
        hu8Var.getClass();
        this.x = new ImageView(context);
        this.y = new AtomicBoolean(false);
    }

    public final void E(bf6 bf6Var, boolean z) {
        if (bf6Var == null) {
            return;
        }
        ((io.bidmachine.rendering.internal.repository.b) this.e).i(bf6Var, this.d, new eg0(this, z));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002b  */
    @Override // defpackage.v0c
    public final void f() {
        tc0 tc0Var;
        mc mcVar = this.f;
        String str = mcVar.c;
        tc0 tc0Var2 = null;
        try {
            CacheType cacheType = i5c.a;
            String str2 = (str == null || str.length() <= 0) ? null : (String) i5c.d.get(str);
            if (str2 == null) {
                tc0Var = null;
            } else {
                if (StringsKt.V(str2)) {
                    str2 = null;
                }
                if (str2 != null) {
                    tc0Var = new tc0(str2);
                } else {
                    tc0Var = null;
                }
            }
        } catch (Throwable unused) {
        }
        E(tc0Var, false);
        this.g.c(this);
        q();
        gb6 gb6Var = mcVar.b;
        if (gb6Var != null) {
            vw8 vw8Var = (vw8) gb6Var.a;
            if (vw8Var instanceof uc0) {
                String str3 = ((uc0) vw8Var).a;
                if (str3 != null) {
                    if (StringsKt.V(str3)) {
                        str3 = null;
                    }
                    if (str3 != null) {
                        tc0Var2 = new tc0(str3);
                    }
                }
                E(tc0Var2, true);
                return;
            }
            if (vw8Var instanceof xwa) {
                E(io.bidmachine.rendering.model.b.a(((xwa) vw8Var).a), true);
                return;
            }
            mq5.b(mcVar.m, "Invalid resource type (" + vw8Var.getClass().getSimpleName() + "), it should be Base64ResourceSource or UrlResourceSource", true, new Object[0]);
        }
    }

    @Override // io.bidmachine.rendering.internal.adform.a
    public final View p() {
        return this.x;
    }
}
