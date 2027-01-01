package defpackage;

import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.d;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.ad.c;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.view.roundview.RoundFrameLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class gf implements qq4 {
    public final ny7 a;

    public gf(ny7 ny7Var) {
        this.a = ny7Var;
    }

    public static void b(boolean z, EpisodeEntity episodeEntity, h hVar) {
        hVar.getClass();
        if (episodeEntity == null) {
            return;
        }
        c cVarI = hVar.W().i();
        String nativeAdId = episodeEntity.getNativeAdId();
        cVarI.getClass();
        nativeAdId.getClass();
        zu6 zu6Var = (zu6) cVarI.d().get(nativeAdId);
        kbb kbbVar = zu6Var != null ? zu6Var.b : null;
        if (kbbVar == null) {
            return;
        }
        LinearLayout linearLayout = kbbVar.w;
        RoundFrameLayout roundFrameLayout = kbbVar.z;
        TextView textView = kbbVar.u;
        ConstraintLayout constraintLayout = kbbVar.y;
        TextView textView2 = kbbVar.r;
        ConstraintLayout constraintLayout2 = kbbVar.t;
        AppCompatButton appCompatButton = kbbVar.s;
        if (z) {
            ViewGroup.LayoutParams layoutParams = constraintLayout2.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(goa.e(0.0f));
                marginLayoutParams.setMarginEnd(goa.e(0.0f));
                marginLayoutParams.bottomMargin = goa.e(0.0f);
                constraintLayout2.setLayoutParams(marginLayoutParams);
            }
            constraintLayout2.setPadding(goa.e(84.0f), goa.e(12.0f), goa.e(84.0f), goa.e(12.0f));
            ViewGroup.LayoutParams layoutParams2 = constraintLayout.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.height = goa.e(32.0f);
                marginLayoutParams2.setMarginStart(goa.e(84.0f));
                marginLayoutParams2.setMarginEnd(goa.e(84.0f));
                constraintLayout.setLayoutParams(marginLayoutParams2);
            }
            appCompatButton.getClass();
            u8b.a(appCompatButton, -2, Integer.valueOf(goa.e(32.0f)));
            d dVar = new d();
            dVar.f(constraintLayout2);
            dVar.e(appCompatButton.getId(), 3);
            dVar.e(appCompatButton.getId(), 6);
            dVar.e(textView.getId(), 7);
            dVar.e(textView2.getId(), 7);
            dVar.g(appCompatButton.getId(), 3, 0, 3);
            dVar.h(textView.getId(), 7, appCompatButton.getId(), 6, goa.e(8.0f));
            dVar.h(textView2.getId(), 7, appCompatButton.getId(), 6, goa.e(8.0f));
            dVar.k(appCompatButton.getId()).e.a0 = goa.e(200.0f);
            dVar.k(appCompatButton.getId()).e.c0 = goa.e(100.0f);
            dVar.b(constraintLayout2);
            roundFrameLayout.setRadiusBottom(0.0f);
            constraintLayout2.setBackgroundColor(ji1.g(R.color.mask_toast));
            linearLayout.setPadding(goa.e(12.0f), 0, goa.e(12.0f), 0);
            return;
        }
        ViewGroup.LayoutParams layoutParams3 = constraintLayout2.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        if (marginLayoutParams3 != null) {
            marginLayoutParams3.setMarginStart(goa.e(16.0f));
            marginLayoutParams3.setMarginEnd(goa.e(16.0f));
            marginLayoutParams3.bottomMargin = goa.e(16.0f);
            constraintLayout2.setLayoutParams(marginLayoutParams3);
        }
        constraintLayout2.setPadding(goa.e(12.0f), goa.e(12.0f), goa.e(12.0f), goa.e(12.0f));
        ViewGroup.LayoutParams layoutParams4 = constraintLayout.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
        if (marginLayoutParams4 != null) {
            marginLayoutParams4.height = goa.e(40.0f);
            marginLayoutParams4.setMarginStart(goa.e(16.0f));
            marginLayoutParams4.setMarginEnd(goa.e(16.0f));
            constraintLayout.setLayoutParams(marginLayoutParams4);
        }
        appCompatButton.getClass();
        u8b.a(appCompatButton, -1, Integer.valueOf(goa.e(32.0f)));
        d dVar2 = new d();
        dVar2.f(constraintLayout2);
        dVar2.e(appCompatButton.getId(), 3);
        dVar2.e(appCompatButton.getId(), 6);
        dVar2.e(textView.getId(), 7);
        dVar2.e(textView2.getId(), 7);
        dVar2.h(appCompatButton.getId(), 3, textView2.getId(), 4, goa.e(10.5f));
        dVar2.g(appCompatButton.getId(), 6, 0, 6);
        dVar2.g(textView.getId(), 7, 0, 7);
        dVar2.g(textView2.getId(), 7, 0, 7);
        dVar2.k(appCompatButton.getId()).e.a0 = 0;
        dVar2.k(appCompatButton.getId()).e.c0 = 0;
        dVar2.b(constraintLayout2);
        roundFrameLayout.setRadiusBottom(goa.e(6.0f));
        constraintLayout2.setBackgroundResource(R.drawable.bg_mask_toast_r4);
        linearLayout.setPadding(goa.e(26.0f), 0, goa.e(26.0f), 0);
    }

    @Override // defpackage.qq4
    public final a6b a() {
        return this.a;
    }
}
