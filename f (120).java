package com.newleaf.app.android.victor.player.opening;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.do3;
import defpackage.g58;
import defpackage.xxa;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f extends AnimatorListenerAdapter {
    public final /* synthetic */ h a;
    public final /* synthetic */ String b;

    public f(h hVar, String str) {
        this.a = hVar;
        this.b = str;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        final h hVar = this.a;
        if (hVar.g != OpeningAnimInterceptor$State.PLAYING) {
            return;
        }
        hVar.g = OpeningAnimInterceptor$State.RELEASED;
        hVar.h();
        LottieAnimationView lottieAnimationView = hVar.m;
        if (lottieAnimationView == null) {
            if (hVar.g == OpeningAnimInterceptor$State.CANCELED) {
                return;
            }
            hVar.b(true);
            hVar.g = OpeningAnimInterceptor$State.FINISHED;
            hVar.i(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, null);
            return;
        }
        View view = hVar.l;
        if (view != null) {
            view.animate().cancel();
            view.animate().alpha(0.0f).setDuration(500L).start();
        }
        lottieAnimationView.animate().cancel();
        lottieAnimationView.animate().alpha(0.0f).setDuration(850L).withEndAction(new Runnable() { // from class: com.newleaf.app.android.victor.player.opening.b
            @Override // java.lang.Runnable
            public final void run() {
                h hVar2 = hVar;
                if (hVar2.g == OpeningAnimInterceptor$State.CANCELED) {
                    return;
                }
                hVar2.b(true);
                hVar2.g = OpeningAnimInterceptor$State.FINISHED;
                hVar2.i(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, null);
            }
        }).start();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        animator.getClass();
        com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
        Pair pairQ = com.newleaf.app.android.victor.util.g.q();
        int iIntValue = ((Number) pairQ.component1()).intValue();
        List listC0 = (List) pairQ.component2();
        String str = this.b;
        if (str.length() > 0 && !listC0.contains(str)) {
            listC0 = CollectionsKt.c0(listC0, str);
        }
        String strI = do3.i(xxa.a.A(), "_opening_anim_shown_by_day");
        g58 g58Var = com.newleaf.app.android.victor.util.g.b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        g58Var.j(strI, com.newleaf.app.android.victor.util.g.f() + SubSlotAdStatusManager.SPLIT_S + (iIntValue + 1) + SubSlotAdStatusManager.SPLIT_S + CollectionsKt.U(listC0, ",", null, null, null, 62));
    }
}
