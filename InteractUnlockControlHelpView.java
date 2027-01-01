package com.newleaf.app.android.victor.interackPlayer.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.w;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewAdAndSubUnlockDialog;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewRechargeDialog;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewSubscribeUnlockDialog;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewWatchAdDialog;
import com.newleaf.app.android.victor.interackPlayer.view.InteractUnlockControlHelpView;
import com.newleaf.app.android.victor.interackPlayer.viewmodel.a;
import com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$DialogShowScene;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.player.bean.UnlockModelBean;
import com.newleaf.app.android.victor.util.g;
import defpackage.ee1;
import defpackage.fea;
import defpackage.fo8;
import defpackage.ke1;
import defpackage.mq5;
import defpackage.mr6;
import defpackage.rv;
import defpackage.t25;
import defpackage.xl0;
import defpackage.xxa;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/newleaf/app/android/victor/interackPlayer/view/InteractUnlockControlHelpView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "a", "Landroid/util/AttributeSet;", "getAttrs", "()Landroid/util/AttributeSet;", "setAttrs", "(Landroid/util/AttributeSet;)V", "b", "I", "getStyle", "()I", "setStyle", "(I)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InteractUnlockControlHelpView extends FrameLayout {
    public static final /* synthetic */ int j = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public AttributeSet attrs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int style;
    public a c;
    public InteractNewRechargeDialog d;
    public InteractNewWatchAdDialog e;
    public InteractNewSubscribeUnlockDialog f;
    public InteractNewAdAndSubUnlockDialog g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public fea f2095h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2096i;

    public /* synthetic */ InteractUnlockControlHelpView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    public static void f(InteractUnlockControlHelpView interactUnlockControlHelpView, InteractEntity interactEntity, int i2) {
        a aVar;
        mr6 mr6Var;
        Integer num;
        if ((i2 & 2) == 0) {
            interactUnlockControlHelpView.e(interactEntity, true, true);
            return;
        }
        a aVar2 = interactUnlockControlHelpView.c;
        if (aVar2 != null) {
            aVar2.u = interactEntity.getChapter_id();
        }
        if (xxa.a.y() >= interactEntity.getUnlock_cost() && (aVar = interactUnlockControlHelpView.c) != null) {
            String chapter_id = interactEntity.getChapter_id();
            a aVar3 = interactUnlockControlHelpView.c;
            a.G(aVar, null, chapter_id, 1, (aVar3 == null || (mr6Var = aVar3.m) == null || (num = (Integer) mr6Var.getValue()) == null) ? 0 : num.intValue(), 113);
        }
        interactUnlockControlHelpView.e(interactEntity, false, true);
    }

    public final void a() {
        this.f2096i = false;
        removeAllViews();
        setVisibility(8);
    }

    public final void b(a aVar) {
        UnlockModelBean unlockModelBean;
        Integer numValueOf = (aVar == null || (unlockModelBean = aVar.R) == null) ? null : Integer.valueOf(unlockModelBean.getUnlock_process());
        if (numValueOf != null && numValueOf.intValue() == 1) {
            VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
            i();
            Unit unit = Unit.a;
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 2) {
            VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene2 = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
            InteractEntity interactEntity = aVar.s;
            if (interactEntity != null) {
                LiveEventBus.get("hide_new_unlock").post("");
                if (xxa.a.y() < interactEntity.getUnlock_cost()) {
                    h(interactEntity);
                } else if (interactEntity.is_auto() != 0) {
                    rv.S("interact_Player", "showNewChargeDialogModel do auto unlock");
                    f(this, interactEntity, 6);
                } else if (this.c != null) {
                    i();
                }
            }
            Unit unit2 = Unit.a;
        }
    }

    public final void c(a aVar) {
        aVar.getClass();
        final int i2 = 0;
        setVisibility(0);
        this.c = aVar;
        UnlockModelBean unlockModelBean = aVar.R;
        Integer numValueOf = unlockModelBean != null ? Integer.valueOf(unlockModelBean.getPay_mode()) : null;
        UnlockModelBean unlockModelBean2 = aVar.R;
        rv.S("interact_player", "dealNewPayMode payMode=" + numValueOf + "unlockProcess=" + (unlockModelBean2 != null ? Integer.valueOf(unlockModelBean2.getUnlock_process()) : null));
        UnlockModelBean unlockModelBean3 = aVar.R;
        Integer numValueOf2 = unlockModelBean3 != null ? Integer.valueOf(unlockModelBean3.getPay_mode()) : null;
        final int i3 = 1;
        if (numValueOf2 != null && numValueOf2.intValue() == 4) {
            VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
            InteractNewSubscribeUnlockDialog interactNewSubscribeUnlockDialog = this.f;
            if (interactNewSubscribeUnlockDialog == null || !interactNewSubscribeUnlockDialog.d) {
                InteractNewSubscribeUnlockDialog interactNewSubscribeUnlockDialog2 = new InteractNewSubscribeUnlockDialog();
                interactNewSubscribeUnlockDialog2.f2092i = new Function1(this) { // from class: s25
                    public final /* synthetic */ InteractUnlockControlHelpView b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i4 = i2;
                        InteractUnlockControlHelpView interactUnlockControlHelpView = this.b;
                        ((Boolean) obj).getClass();
                        switch (i4) {
                            case 0:
                                interactUnlockControlHelpView.f = null;
                                VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene2 = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                                int i5 = InteractUnlockControlHelpView.j;
                                interactUnlockControlHelpView.a();
                                Unit unit = Unit.a;
                                break;
                            default:
                                int i6 = InteractUnlockControlHelpView.j;
                                VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene3 = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                                interactUnlockControlHelpView.getClass();
                                int i7 = InteractUnlockControlHelpView.j;
                                interactUnlockControlHelpView.a();
                                Unit unit2 = Unit.a;
                                break;
                        }
                        return Unit.a;
                    }
                };
                interactNewSubscribeUnlockDialog2.j = new t25(this, 0);
                this.f = interactNewSubscribeUnlockDialog2;
                Context context = getContext();
                context.getClass();
                w supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
                supportFragmentManager.getClass();
                interactNewSubscribeUnlockDialog2.x(supportFragmentManager);
            }
            Unit unit = Unit.a;
            return;
        }
        if (numValueOf2 == null || numValueOf2.intValue() != 5) {
            b(aVar);
            return;
        }
        VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene2 = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
        InteractNewAdAndSubUnlockDialog interactNewAdAndSubUnlockDialog = new InteractNewAdAndSubUnlockDialog();
        interactNewAdAndSubUnlockDialog.f2085h = new Function1(this) { // from class: s25
            public final /* synthetic */ InteractUnlockControlHelpView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i3;
                InteractUnlockControlHelpView interactUnlockControlHelpView = this.b;
                ((Boolean) obj).getClass();
                switch (i4) {
                    case 0:
                        interactUnlockControlHelpView.f = null;
                        VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene3 = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                        int i5 = InteractUnlockControlHelpView.j;
                        interactUnlockControlHelpView.a();
                        Unit unit2 = Unit.a;
                        break;
                    default:
                        int i6 = InteractUnlockControlHelpView.j;
                        VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene4 = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                        interactUnlockControlHelpView.getClass();
                        int i7 = InteractUnlockControlHelpView.j;
                        interactUnlockControlHelpView.a();
                        Unit unit3 = Unit.a;
                        break;
                }
                return Unit.a;
            }
        };
        interactNewAdAndSubUnlockDialog.f2086i = new t25(this, 1);
        this.g = interactNewAdAndSubUnlockDialog;
        Context context2 = getContext();
        context2.getClass();
        w supportFragmentManager2 = ((AppCompatActivity) context2).getSupportFragmentManager();
        supportFragmentManager2.getClass();
        interactNewAdAndSubUnlockDialog.x(supportFragmentManager2);
        Unit unit2 = Unit.a;
    }

    public final void d() {
        if (this.f2096i) {
            return;
        }
        this.f2096i = true;
        InteractNewWatchAdDialog interactNewWatchAdDialog = this.e;
        if (interactNewWatchAdDialog != null && interactNewWatchAdDialog.isAdded()) {
            InteractNewWatchAdDialog interactNewWatchAdDialog2 = this.e;
            if (interactNewWatchAdDialog2 != null) {
                interactNewWatchAdDialog2.f2093h = false;
                interactNewWatchAdDialog2.dismissAllowingStateLoss();
            }
            this.e = null;
        }
        InteractNewRechargeDialog interactNewRechargeDialog = this.d;
        if (interactNewRechargeDialog != null && interactNewRechargeDialog.isAdded()) {
            InteractNewRechargeDialog interactNewRechargeDialog2 = this.d;
            if (interactNewRechargeDialog2 != null) {
                interactNewRechargeDialog2.B = false;
                interactNewRechargeDialog2.dismissAllowingStateLoss();
            }
            this.d = null;
        }
        InteractNewSubscribeUnlockDialog interactNewSubscribeUnlockDialog = this.f;
        if (interactNewSubscribeUnlockDialog != null && interactNewSubscribeUnlockDialog.isAdded()) {
            InteractNewSubscribeUnlockDialog interactNewSubscribeUnlockDialog2 = this.f;
            if (interactNewSubscribeUnlockDialog2 != null) {
                interactNewSubscribeUnlockDialog2.o = false;
                interactNewSubscribeUnlockDialog2.dismissAllowingStateLoss();
            }
            this.f = null;
        }
        InteractNewAdAndSubUnlockDialog interactNewAdAndSubUnlockDialog = this.g;
        if (interactNewAdAndSubUnlockDialog != null && interactNewAdAndSubUnlockDialog.isAdded()) {
            InteractNewAdAndSubUnlockDialog interactNewAdAndSubUnlockDialog2 = this.g;
            if (interactNewAdAndSubUnlockDialog2 != null) {
                interactNewAdAndSubUnlockDialog2.p = false;
                interactNewAdAndSubUnlockDialog2.dismissAllowingStateLoss();
            }
            this.g = null;
        }
        fea feaVar = this.f2095h;
        if (feaVar != null && feaVar.isShowing()) {
            fea feaVar2 = this.f2095h;
            if (feaVar2 != null) {
                feaVar2.dismiss();
            }
            this.f2095h = null;
        }
        LiveEventBus.get("hide_new_unlock").post("");
        a();
    }

    public final void e(InteractEntity interactEntity, boolean z, boolean z2) {
        InteractPlayletEntity interactPlayletEntity;
        if (!z) {
            LiveEventBus.get("recharge_success").post("");
            return;
        }
        a aVar = this.c;
        if (aVar != null && (interactPlayletEntity = aVar.r) != null) {
            interactPlayletEntity.setVip_status(1);
        }
        String book_id = interactEntity.getBook_id();
        String chapter_id = interactEntity.getChapter_id();
        LiveEventBus.get("recharge_success").post(new fo8(book_id == null ? "" : book_id, chapter_id == null ? "" : chapter_id, "player_dialog", interactEntity.getSerial_number(), z2, "interact"));
    }

    public final void g(a aVar) {
        a aVar2;
        InteractEntity interactEntity;
        InteractEntity interactEntity2;
        g gVar = g.a;
        String strD0 = mq5.d0(System.currentTimeMillis());
        strD0.getClass();
        if (g.D(strD0) < aVar.R.getRewardsGuideLimitCount() && (aVar2 = this.c) != null && (interactEntity = aVar2.s) != null && interactEntity.getIs_lock() == 1) {
            l lVar = xxa.a;
            if (!lVar.p0()) {
                int iY = lVar.y();
                a aVar3 = this.c;
                if (iY < ((aVar3 == null || (interactEntity2 = aVar3.s) == null) ? 0 : interactEntity2.getUnlock_cost())) {
                    a aVar4 = this.c;
                    if (aVar4 != null ? aVar4.y : false) {
                        fea feaVar = this.f2095h;
                        if (feaVar == null || !feaVar.isShowing()) {
                            Context context = getContext();
                            context.getClass();
                            fea feaVar2 = new fea(context, aVar.s, new t25(this, aVar), new t25(this, 3));
                            this.f2095h = feaVar2;
                            feaVar2.show();
                            String strD1 = mq5.d0(System.currentTimeMillis());
                            strD1.getClass();
                            String strD2 = mq5.d0(System.currentTimeMillis());
                            strD2.getClass();
                            g.u0(g.D(strD2) + 1, strD1);
                            LiveEventBus.get("hide_new_unlock").post("");
                            return;
                        }
                        return;
                    }
                }
            }
        }
        i();
    }

    @Nullable
    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    public final int getStyle() {
        return this.style;
    }

    public final void h(InteractEntity interactEntity) {
        a aVar;
        InteractNewRechargeDialog interactNewRechargeDialog = this.d;
        if ((interactNewRechargeDialog == null || !interactNewRechargeDialog.d) && (aVar = this.c) != null) {
            InteractNewRechargeDialog interactNewRechargeDialog2 = new InteractNewRechargeDialog();
            this.d = interactNewRechargeDialog2;
            interactNewRechargeDialog2.l = new ke1(this, 2, aVar, interactEntity);
            Context context = getContext();
            context.getClass();
            w supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
            supportFragmentManager.getClass();
            interactNewRechargeDialog2.x(supportFragmentManager);
        }
    }

    public final void i() {
        LiveEventBus.get("hide_new_unlock").post("");
        LiveEventBus.get("show_new_unlock").post("");
        a();
    }

    public final void j(InteractEntity interactEntity) {
        UnlockModelBean unlockModelBean;
        Context context = getContext();
        context.getClass();
        xl0 xl0Var = new xl0((AppCompatActivity) context);
        Context context2 = getContext();
        context2.getClass();
        a aVar = this.c;
        xl0.b(xl0Var, context2, "play_scene_", (aVar == null || (unlockModelBean = aVar.R) == null) ? 1 : unlockModelBean.getUnlock_flow(), false, null, new ee1(7, this, interactEntity), 184);
    }

    public final void setAttrs(@Nullable AttributeSet attributeSet) {
        this.attrs = attributeSet;
    }

    public final void setStyle(int i2) {
        this.style = i2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InteractUnlockControlHelpView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractUnlockControlHelpView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.attrs = attributeSet;
        this.style = i2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InteractUnlockControlHelpView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
