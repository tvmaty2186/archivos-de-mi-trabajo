package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.SubScribeSuccessPopupInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.dialog.bean.ComebackInfo;
import com.newleaf.app.android.victor.manager.c;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.view.UnlockControlHelpView;
import com.newleaf.app.android.victor.player.view.h;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ota implements Function2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ KeyEvent.Callback c;

    public /* synthetic */ ota(KeyEvent.Callback callback, int i2, int i3) {
        this.a = i3;
        this.c = callback;
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        EpisodeEntity episodeEntity;
        List<SkuDetail> iap_list;
        int i2 = this.a;
        int i3 = 1;
        int i4 = this.b;
        KeyEvent.Callback callback = this.c;
        switch (i2) {
            case 0:
                UnlockControlHelpView unlockControlHelpView = (UnlockControlHelpView) callback;
                SkuDetail skuDetail = (SkuDetail) obj;
                String str = (String) obj2;
                h hVar = unlockControlHelpView.d;
                if (hVar != null && (episodeEntity = hVar.F) != null) {
                    if ((skuDetail != null ? skuDetail.getVip_type() : 0) > 0) {
                        Context context = unlockControlHelpView.getContext();
                        context.getClass();
                        String book_id = episodeEntity.getBook_id();
                        String chapter_id = episodeEntity.getChapter_id();
                        Integer numValueOf = Integer.valueOf(episodeEntity.getSerial_number());
                        String strValueOf = String.valueOf(i4);
                        VipSkuDetail vipSkuDetail = skuDetail instanceof VipSkuDetail ? (VipSkuDetail) skuDetail : null;
                        SubScribeSuccessPopupInfo subSuccessPopup = vipSkuDetail != null ? vipSkuDetail.getSubSuccessPopup() : null;
                        Context context2 = unlockControlHelpView.getContext();
                        AppCompatActivity appCompatActivity = context2 instanceof AppCompatActivity ? (AppCompatActivity) context2 : null;
                        t57.l(context, "chap_play_scene", "player", book_id, chapter_id, numValueOf, strValueOf, str, subSuccessPopup, appCompatActivity != null ? appCompatActivity.getSupportFragmentManager() : null, new nta(unlockControlHelpView, episodeEntity, 2));
                    } else {
                        ComebackInfo comebackInfo = (ComebackInfo) c.f2142h.getValue();
                        if (comebackInfo != null && (iap_list = comebackInfo.getIap_list()) != null) {
                            hd1.w(new me1(skuDetail, i3), iap_list);
                        }
                        unlockControlHelpView.E(episodeEntity, false, false);
                    }
                }
                break;
            default:
                ((Integer) obj2).getClass();
                a.m((Activity) callback, (al1) obj, 1 | i4);
                break;
        }
        return Unit.a;
    }
}
