package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import io.bidmachine.rendering.internal.adform.a;
import io.bidmachine.rendering.internal.event.b;
import io.bidmachine.rendering.measurer.CompositeVideoMeasurer;
import io.bidmachine.rendering.measurer.VideoMeasurer;
import io.bidmachine.rendering.model.MediaSource$DeliveryType;
import io.bidmachine.util.SystemComponent;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class uyb extends a {
    public final VideoMeasurer x;
    public vyb y;
    public wwa z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uyb(Context context, Object obj, hu8 hu8Var, mc mcVar, q3c q3cVar, b bVar, io.bidmachine.rendering.internal.detector.brokencreative.b bVar2, CompositeVideoMeasurer compositeVideoMeasurer) {
        super(context, obj, hu8Var, mcVar, q3cVar, bVar, bVar2);
        context.getClass();
        obj.getClass();
        hu8Var.getClass();
        this.x = compositeVideoMeasurer;
    }

    @Override // io.bidmachine.rendering.internal.adform.a
    public final void A(boolean z) {
        if (z) {
            play();
        } else {
            pause();
        }
    }

    public final void E(eb3 eb3Var) {
        VideoMeasurer videoMeasurer = this.x;
        if (videoMeasurer != null) {
            videoMeasurer.onError(eb3Var);
        }
        this.g.b(this, eb3Var);
    }

    @Override // defpackage.v0c
    public final void a(ViewGroup viewGroup) {
        gra.a(new af(6, this, viewGroup));
    }

    @Override // defpackage.i54, defpackage.z4c
    public final void c() {
        n();
    }

    @Override // defpackage.i54, defpackage.j7c
    public final void d(Integer num) {
        gra.a(new mxb(this, num, 0));
    }

    @Override // defpackage.v0c
    public final void f() {
        mc mcVar = this.f;
        gb6 gb6Var = mcVar.b;
        vw8 vw8Var = gb6Var != null ? (vw8) gb6Var.a : null;
        if (vw8Var == null) {
            E(new eb3("Resource is missing"));
            return;
        }
        if (!(vw8Var instanceof xwa)) {
            E(new eb3("Invalid resource type (" + vw8Var.getClass().getSimpleName() + "), it should be UrlResourceSource"));
            return;
        }
        List list = ((xwa) vw8Var).a;
        wwa wwaVarA = io.bidmachine.rendering.model.b.a(list);
        if (wwaVarA != null) {
            gra.a(new shb(this, 4, wwaVarA.b == MediaSource$DeliveryType.STREAM ? "exo" : (String) mcVar.g.get("player"), wwaVarA));
            return;
        }
        E(new eb3("Invalid adm url (" + list + ')'));
    }

    @Override // defpackage.i54
    public final void g(SystemComponent systemComponent, a91 a91Var) {
        VideoMeasurer videoMeasurer = this.x;
        if (videoMeasurer != null) {
            videoMeasurer.onClicked();
        }
        super.g(systemComponent, a91Var);
    }

    @Override // defpackage.i54, defpackage.o
    public final void l() {
        gra.a(new fxb(this, 0));
    }

    @Override // defpackage.i54, defpackage.s43
    public final void n() {
        gra.a(new fxb(this, 5));
    }

    @Override // io.bidmachine.rendering.internal.adform.a
    public final View p() {
        vyb vybVar = this.y;
        if (vybVar != null) {
            return vybVar.u();
        }
        return null;
    }

    @Override // defpackage.i54, defpackage.d8c
    public final void pause() {
        gra.a(new fxb(this, 1));
    }

    @Override // defpackage.i54, defpackage.d8c
    public final void play() {
        gra.a(new fxb(this, 2));
    }

    @Override // io.bidmachine.rendering.internal.adform.a
    public final void r() {
        Unit unit;
        VideoMeasurer videoMeasurer = this.x;
        if (videoMeasurer != null) {
            videoMeasurer.destroy(new fxb(this, 3));
            unit = Unit.a;
        } else {
            unit = null;
        }
        if (unit == null) {
            gra.a(new fxb(this, 4));
        }
    }

    @Override // io.bidmachine.rendering.internal.adform.a
    public final void s() {
        super.s();
        VideoMeasurer videoMeasurer = this.x;
        if (videoMeasurer != null) {
            videoMeasurer.onShown();
        }
    }

    @Override // io.bidmachine.rendering.internal.adform.a
    public final void t() {
        super.t();
        h(false);
    }

    @Override // io.bidmachine.rendering.internal.adform.a
    public final void u() {
        h(true);
    }

    @Override // io.bidmachine.rendering.internal.adform.a
    public final void v() {
        wwa wwaVar = this.z;
        if (wwaVar == null) {
            return;
        }
        ((io.bidmachine.rendering.internal.repository.b) this.e).m(wwaVar, this.d, new qza(this));
    }

    @Override // defpackage.i54, defpackage.j7c
    public final void a(Integer num) {
        gra.a(new mxb(this, num, 1));
    }
}
