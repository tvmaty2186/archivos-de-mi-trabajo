package defpackage;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.interackPlayer.InteractPlayerActivity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractCatalogBean;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import com.newleaf.app.android.victor.interackPlayer.viewmodel.a;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b25 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ InteractPlayerActivity b;

    public /* synthetic */ b25(InteractPlayerActivity interactPlayerActivity, int i2) {
        this.a = i2;
        this.b = interactPlayerActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        InteractPlayerActivity interactPlayerActivity = this.b;
        switch (i2) {
            case 0:
                Regex regex = InteractPlayerActivity.X;
                InteractPlayletEntity interactPlayletEntity = ((a) interactPlayerActivity.D()).r;
                if (interactPlayletEntity != null) {
                    interactPlayletEntity.setAdult_content_remind(0);
                }
                Observable<Object> observable = LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_ADULT_CHANGE);
                InteractPlayletEntity interactPlayletEntity2 = ((a) interactPlayerActivity.D()).r;
                String book_id = interactPlayletEntity2 != null ? interactPlayletEntity2.getBook_id() : null;
                InteractPlayletEntity interactPlayletEntity3 = ((a) interactPlayerActivity.D()).r;
                observable.post(new Pair(book_id, interactPlayletEntity3 != null ? Integer.valueOf(interactPlayletEntity3.getAdult_content_remind()) : null));
                if (interactPlayerActivity.G != null) {
                }
                interactPlayerActivity.O();
                interactPlayerActivity.W = null;
                return Unit.a;
            case 1:
                interactPlayerActivity.W = null;
                interactPlayerActivity.finish();
                return Unit.a;
            case 2:
                Regex regex2 = InteractPlayerActivity.X;
                return new xw5(interactPlayerActivity);
            case 3:
                Regex regex3 = InteractPlayerActivity.X;
                a aVar = (a) interactPlayerActivity.D();
                String str = interactPlayerActivity.G;
                str.getClass();
                aVar.E(str, true, false);
                return Unit.a;
            case 4:
                Regex regex4 = InteractPlayerActivity.X;
                a aVar2 = (a) interactPlayerActivity.D();
                String str2 = interactPlayerActivity.G;
                str2.getClass();
                String chapter_id = interactPlayerActivity.H;
                if (chapter_id == null) {
                    chapter_id = ((InteractCatalogBean) ((a) interactPlayerActivity.D()).j.get(interactPlayerActivity.I)).getChapter_id();
                    chapter_id.getClass();
                }
                a.G(aVar2, str2, chapter_id, 0, 0, 108);
                return Unit.a;
            default:
                Regex regex5 = InteractPlayerActivity.X;
                a aVar3 = (a) interactPlayerActivity.D();
                String str3 = interactPlayerActivity.G;
                str3.getClass();
                aVar3.E(str3, true, false);
                return Unit.a;
        }
    }
}
