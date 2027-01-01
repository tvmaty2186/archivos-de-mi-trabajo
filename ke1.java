package defpackage;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapters.MolocoMediationAdapter;
import com.crazymaple.reelshort.common.bean.BookInfoEntity;
import com.facebook.appevents.i;
import com.moloco.sdk.publisher.InterstitialAd;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.RewardedInterstitialAd;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.g;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.dialog.bean.ComebackInfo;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewRechargeDialog;
import com.newleaf.app.android.victor.interackPlayer.view.InteractUnlockControlHelpView;
import com.newleaf.app.android.victor.interackPlayer.viewmodel.a;
import com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$DialogShowScene;
import com.newleaf.app.android.victor.manager.c;
import com.newleaf.app.android.victor.player.report.PopPosition;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ke1 implements Function2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ke1(g gVar, Function0 function0, bm6 bm6Var, int i2) {
        this.a = 6;
        this.b = gVar;
        this.c = function0;
        this.d = bm6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.a;
        Object[] objArr = 0;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (i2) {
            case 0:
                ((Boolean) obj2).getClass();
                HashMap map = nk2.a;
                TabType tabType = TabType.HOME;
                nk2.a(tabType).o();
                nk2.a(tabType).s();
                c cVar = c.a;
                c.j((Fragment) obj5, (ComebackInfo) obj4, (ConstraintLayout) obj3);
                return Unit.a;
            case 1:
                InteractNewRechargeDialog interactNewRechargeDialog = (InteractNewRechargeDialog) obj5;
                AppCompatActivity appCompatActivity = (AppCompatActivity) obj4;
                InteractEntity interactEntity = (InteractEntity) obj3;
                VipSkuDetail vipSkuDetail = (VipSkuDetail) obj;
                String str = (String) obj2;
                InteractPlayletEntity interactPlayletEntity = interactNewRechargeDialog.B().r;
                if (interactPlayletEntity != null) {
                    interactPlayletEntity.setVip_status(1);
                }
                t57.l(appCompatActivity, "chap_play_scene", "player", interactEntity.getBook_id(), interactEntity.getChapter_id(), Integer.valueOf(interactEntity.getSerial_number()), PopPosition.FAST_PAY.getValue(), str, vipSkuDetail != null ? vipSkuDetail.getSubSuccessPopup() : null, interactNewRechargeDialog.getChildFragmentManager(), new n15(interactNewRechargeDialog, objArr == true ? 1 : 0));
                return Unit.a;
            case 2:
                InteractUnlockControlHelpView interactUnlockControlHelpView = (InteractUnlockControlHelpView) obj5;
                a aVar = (a) obj4;
                InteractEntity interactEntity2 = (InteractEntity) obj3;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                int i3 = InteractUnlockControlHelpView.j;
                if (zBooleanValue2) {
                    interactUnlockControlHelpView.b(aVar);
                } else if (zBooleanValue || interactEntity2.getIs_lock() != 1) {
                    interactUnlockControlHelpView.a();
                } else {
                    if (aVar.R.getUnlock_process() == 2) {
                        VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                    } else {
                        VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene2 = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                    }
                    new h63(12, aVar, interactUnlockControlHelpView).invoke(null);
                }
                return Unit.a;
            case 3:
                return ((MolocoMediationAdapter) obj5).lambda$loadInterstitialAd$2((MaxInterstitialAdapterListener) obj4, (MaxAdapterResponseParameters) obj3, (InterstitialAd) obj, (MolocoAdError.AdCreateError) obj2);
            case 4:
                return ((MolocoMediationAdapter) obj5).lambda$loadRewardedAd$3((MaxRewardedAdapterListener) obj4, (MaxAdapterResponseParameters) obj3, (RewardedInterstitialAd) obj, (MolocoAdError.AdCreateError) obj2);
            case 5:
                Integer num = (Integer) obj5;
                BookInfoEntity bookInfoEntity = (BookInfoEntity) obj;
                ((if1) obj3).invoke(Integer.valueOf(bookInfoEntity != null ? bookInfoEntity.getCurrentPage() : num.intValue()), (List) obj2, Boolean.valueOf(bookInfoEntity != null ? bookInfoEntity.isLoadFinished(num.intValue(), ((Integer) obj4).intValue()) : false));
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                i.h((g) obj5, (Function0) obj4, (bm6) obj3, (al1) obj, 385);
                return Unit.a;
        }
    }

    public /* synthetic */ ke1(Object obj, int i2, Object obj2, Object obj3) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
