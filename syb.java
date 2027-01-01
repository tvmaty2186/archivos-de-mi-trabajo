package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.mbridge.msdk.MBridgeConstans;
import io.bidmachine.iab.mraid.MraidAdView;
import io.bidmachine.iab.mraid.MraidPlacementType;
import io.bidmachine.rendering.internal.adform.a;
import io.bidmachine.rendering.internal.event.b;
import io.bidmachine.util.SystemComponent;
import java.net.URL;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class syb extends a {
    public String A;
    public wwa B;
    public final nl1 x;
    public final List y;
    public MraidAdView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public syb(Context context, Object obj, hu8 hu8Var, mc mcVar, q3c q3cVar, b bVar, io.bidmachine.rendering.internal.detector.brokencreative.b bVar2, nl1 nl1Var, List list) {
        super(context, obj, hu8Var, mcVar, q3cVar, bVar, bVar2);
        context.getClass();
        obj.getClass();
        hu8Var.getClass();
        this.x = nl1Var;
        this.y = list;
    }

    @Override // io.bidmachine.rendering.internal.adform.a
    public final void A(boolean z) {
        if (z) {
            gra.a(new exb(this, 0));
        } else {
            gra.a(new exb(this, 2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.List] */
    public final void E() {
        ?? R0;
        boolean zB;
        Boolean bool;
        mc mcVar = this.f;
        Map map = mcVar.g;
        Map map2 = mcVar.g;
        String str = (String) map.get("placement_type");
        String str2 = null;
        MraidPlacementType mraidPlacementType = Intrinsics.b(str, "fullscreen") ? MraidPlacementType.INTERSTITIAL : Intrinsics.b(str, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW) ? MraidPlacementType.INLINE : null;
        if (map2.containsKey("base_url")) {
            String str3 = (String) map2.get("base_url");
            if (str3 == null || str3.length() == 0) {
                zB = false;
            } else {
                try {
                    new URL(str3);
                    bool = Boolean.TRUE;
                } catch (Throwable unused) {
                    bool = null;
                }
                zB = Intrinsics.b(bool, Boolean.TRUE);
            }
            if (zB) {
                str2 = str3;
            }
        } else {
            str2 = "https://localhost";
        }
        try {
            String str4 = (String) map2.get("features");
            if (str4 == null || str4.length() == 0) {
                Unit unit = Unit.a;
                R0 = EmptyList.INSTANCE;
            } else {
                R0 = CollectionsKt.r0(StringsKt__StringsKt.split$default(str4, new String[]{","}, false, 0, 6, null));
                int size = R0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    String str5 = (String) R0.get(i2);
                    int length = str5.length() - 1;
                    int i3 = 0;
                    boolean z = false;
                    while (i3 <= length) {
                        boolean z2 = Intrinsics.c(str5.charAt(!z ? i3 : length), 32) <= 0;
                        if (z) {
                            if (!z2) {
                                break;
                            } else {
                                length--;
                            }
                        } else if (z2) {
                            i3++;
                        } else {
                            z = true;
                        }
                    }
                    R0.set(i2, str5.subSequence(i3, length + 1).toString());
                }
            }
        } catch (Throwable unused2) {
        }
        this.z = new MraidAdView(this.f3234i, mraidPlacementType, str2, null, R0, 1000L, this.y, mcVar.j, new rl7(this, this.g, this.a), this.x, new qxb(this));
    }

    public final void F(String str) {
        if (str != null && str.length() != 0) {
            gra.a(new pxb(this, str, 1));
        } else {
            this.g.b(this, new eb3("Adm is null or empty"));
        }
    }

    @Override // defpackage.v0c
    public final void a(ViewGroup viewGroup) {
        gra.a(new af(5, this, viewGroup));
    }

    @Override // defpackage.v0c
    public final void b() {
        gra.a(new exb(this, 7));
    }

    @Override // io.bidmachine.rendering.internal.adform.a, defpackage.v0c
    public final void e(z81 z81Var) {
        Unit unit;
        z81Var.getClass();
        MraidAdView mraidAdView = this.z;
        if (mraidAdView != null) {
            mraidAdView.g(z81Var);
            unit = Unit.a;
        } else {
            unit = null;
        }
        if (unit == null) {
            x(null);
        }
    }

    @Override // defpackage.v0c
    public final void f() {
        mc mcVar = this.f;
        gb6 gb6Var = mcVar.b;
        vw8 vw8Var = gb6Var != null ? (vw8) gb6Var.a : null;
        q3c q3cVar = this.g;
        if (vw8Var == null) {
            q3cVar.b(this, new eb3("Resource is missing"));
            return;
        }
        if (vw8Var instanceof hl4) {
            F(((hl4) vw8Var).a);
            return;
        }
        if (!(vw8Var instanceof xwa)) {
            q3cVar.b(this, new eb3("Invalid resource type (" + vw8Var.getClass().getSimpleName() + "), it should be HtmlResourceSource or UrlResourceSource"));
            return;
        }
        String str = (String) CollectionsKt.firstOrNull(((xwa) vw8Var).a);
        wwa wwaVarA = str != null ? io.bidmachine.rendering.model.b.a(kotlin.collections.a.b(str)) : null;
        if (wwaVarA == null) {
            q3cVar.b(this, new eb3(ij6.h(')', "Invalid adm url (", str)));
        } else if (mcVar.l) {
            ((io.bidmachine.rendering.internal.repository.b) this.e).l(wwaVarA, this.d, new qxb(this));
        } else {
            gra.a(new yrb(4, this, wwaVarA));
        }
    }

    @Override // defpackage.i54
    public final void g(SystemComponent systemComponent, a91 a91Var) {
        gra.a(new exb(this, 3));
        super.g(systemComponent, a91Var);
    }

    @Override // defpackage.v0c
    public final void i() {
        gra.a(new exb(this, 5));
    }

    @Override // io.bidmachine.rendering.internal.adform.a
    public final View p() {
        return this.z;
    }

    @Override // io.bidmachine.rendering.internal.adform.a
    public final void r() {
        gra.a(new exb(this, 1));
    }

    @Override // io.bidmachine.rendering.internal.adform.a
    public final void s() {
        super.s();
        gra.a(new exb(this, 6));
    }

    @Override // io.bidmachine.rendering.internal.adform.a
    public final void t() {
        super.t();
        h(false);
    }

    @Override // io.bidmachine.rendering.internal.adform.a
    public final void u() {
        h(true);
        gra.a(new exb(this, 4));
    }

    @Override // io.bidmachine.rendering.internal.adform.a
    public final void v() {
        String str = this.A;
        if (str != null) {
            gra.a(new pxb(this, str, 0));
            return;
        }
        wwa wwaVar = this.B;
        if (wwaVar == null) {
            return;
        }
        ((io.bidmachine.rendering.internal.repository.b) this.e).l(wwaVar, this.d, new iqb(this, 2));
    }
}
