package defpackage;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.bean.SubScribeSuccessPopupInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.player.view.UnlockControlHelpView;
import com.newleaf.app.android.victor.player.view.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class gta implements Function2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ UnlockControlHelpView b;

    public /* synthetic */ gta(UnlockControlHelpView unlockControlHelpView, int i2) {
        this.a = i2;
        this.b = unlockControlHelpView;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        EpisodeEntity episodeEntity;
        EpisodeEntity episodeEntity2;
        int i2 = this.a;
        int i3 = 1;
        UnlockControlHelpView unlockControlHelpView = this.b;
        switch (i2) {
            case 0:
                ((Boolean) obj2).getClass();
                int i4 = UnlockControlHelpView.q;
                unlockControlHelpView.B();
                break;
            case 1:
                ((Boolean) obj2).getClass();
                int i5 = UnlockControlHelpView.q;
                unlockControlHelpView.y();
                break;
            case 2:
                VipSkuDetail vipSkuDetail = (VipSkuDetail) obj;
                String str = (String) obj2;
                h hVar = unlockControlHelpView.d;
                if (hVar != null && (episodeEntity = hVar.F) != null) {
                    Context context = unlockControlHelpView.getContext();
                    context.getClass();
                    String book_id = episodeEntity.getBook_id();
                    String chapter_id = episodeEntity.getChapter_id();
                    Integer numValueOf = Integer.valueOf(episodeEntity.getSerial_number());
                    String value = PopPosition.VIP_DISCOUNT.getValue();
                    SubScribeSuccessPopupInfo subSuccessPopup = vipSkuDetail != null ? vipSkuDetail.getSubSuccessPopup() : null;
                    Context context2 = unlockControlHelpView.getContext();
                    AppCompatActivity appCompatActivity = context2 instanceof AppCompatActivity ? (AppCompatActivity) context2 : null;
                    t57.l(context, "chap_play_scene", "player", book_id, chapter_id, numValueOf, value, str, subSuccessPopup, appCompatActivity != null ? appCompatActivity.getSupportFragmentManager() : null, new nta(unlockControlHelpView, episodeEntity, 0));
                }
                break;
            case 3:
                ((Boolean) obj2).getClass();
                int i6 = UnlockControlHelpView.q;
                unlockControlHelpView.C();
                break;
            case 4:
                VipSkuDetail vipSkuDetail2 = (VipSkuDetail) obj;
                String str2 = (String) obj2;
                h hVar2 = unlockControlHelpView.d;
                if (hVar2 != null && (episodeEntity2 = hVar2.F) != null) {
                    Context context3 = unlockControlHelpView.getContext();
                    context3.getClass();
                    String book_id2 = episodeEntity2.getBook_id();
                    String chapter_id2 = episodeEntity2.getChapter_id();
                    Integer numValueOf2 = Integer.valueOf(episodeEntity2.getSerial_number());
                    String value2 = PopPosition.VIP_DISCOUNT.getValue();
                    SubScribeSuccessPopupInfo subSuccessPopup2 = vipSkuDetail2 != null ? vipSkuDetail2.getSubSuccessPopup() : null;
                    Context context4 = unlockControlHelpView.getContext();
                    AppCompatActivity appCompatActivity2 = context4 instanceof AppCompatActivity ? (AppCompatActivity) context4 : null;
                    t57.l(context3, "chap_play_scene", "player", book_id2, chapter_id2, numValueOf2, value2, str2, subSuccessPopup2, appCompatActivity2 != null ? appCompatActivity2.getSupportFragmentManager() : null, new nta(unlockControlHelpView, episodeEntity2, i3));
                }
                break;
            case 5:
                ((Boolean) obj2).getClass();
                int i7 = UnlockControlHelpView.q;
                unlockControlHelpView.j(true);
                break;
            default:
                ((Boolean) obj2).getClass();
                int i8 = UnlockControlHelpView.q;
                unlockControlHelpView.j(true);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ gta(UnlockControlHelpView unlockControlHelpView, Object obj, int i2) {
        this.a = i2;
        this.b = unlockControlHelpView;
    }
}
