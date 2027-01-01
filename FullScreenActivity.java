package io.bidmachine.rendering.ad.fullscreen;

import android.os.Bundle;
import defpackage.a44;
import defpackage.c44;
import defpackage.f2c;
import defpackage.f94;
import defpackage.fra;
import defpackage.lp;
import defpackage.y34;
import io.bidmachine.rendering.ad.view.AdView;
import io.bidmachine.rendering.internal.AdActivity;
import io.bidmachine.rendering.internal.state.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/bidmachine/rendering/ad/fullscreen/FullScreenActivity;", "Lio/bidmachine/rendering/internal/AdActivity;", "<init>", "()V", "bidmachine-android-sdk_bb_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FullScreenActivity extends AdActivity {
    public c44 b;

    @Override // io.bidmachine.rendering.internal.AdActivity
    public final void a() {
        c44 c44Var = this.b;
        if (c44Var == null || c44Var.b.f.f.get()) {
            lp.f(this);
            c44 c44Var2 = this.b;
            if (c44Var2 != null) {
                c44Var2.b.e();
                f2c f2cVar = c44Var2.a;
                if (f2cVar.d(false)) {
                    fra.a(new y34(c44Var2));
                }
                boolean zCompareAndSet = f2cVar.l.compareAndSet(false, true);
                if (zCompareAndSet) {
                    f2cVar.a(a.EnumC0481a.Finished);
                }
                if (zCompareAndSet) {
                    fra.a(new a44(c44Var2, 0));
                }
            }
            this.b = null;
        }
    }

    @Override // io.bidmachine.rendering.internal.AdActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        c44 c44Var = f94.f2748i;
        this.b = c44Var;
        if (c44Var != null) {
            AdView adView = c44Var.b;
            if (!adView.f.f.get()) {
                adView.l(this, null, null);
                return;
            }
        }
        lp.f(this);
        c44 c44Var2 = this.b;
        if (c44Var2 != null) {
            c44Var2.b.e();
            f2c f2cVar = c44Var2.a;
            if (f2cVar.d(false)) {
                fra.a(new y34(c44Var2));
            }
            boolean zCompareAndSet = f2cVar.l.compareAndSet(false, true);
            if (zCompareAndSet) {
                f2cVar.a(a.EnumC0481a.Finished);
            }
            if (zCompareAndSet) {
                fra.a(new a44(c44Var2, 0));
            }
        }
        this.b = null;
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (isChangingConfigurations()) {
            return;
        }
        if (Intrinsics.b(f94.f2748i, this.b)) {
            f94.f2748i = null;
        }
        lp.f(this);
        c44 c44Var = this.b;
        if (c44Var != null) {
            c44Var.b.e();
            f2c f2cVar = c44Var.a;
            if (f2cVar.d(false)) {
                fra.a(new y34(c44Var));
            }
            boolean zCompareAndSet = f2cVar.l.compareAndSet(false, true);
            if (zCompareAndSet) {
                f2cVar.a(a.EnumC0481a.Finished);
            }
            if (zCompareAndSet) {
                fra.a(new a44(c44Var, 0));
            }
        }
        this.b = null;
    }
}
