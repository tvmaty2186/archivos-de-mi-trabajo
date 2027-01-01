package defpackage;

import android.content.Context;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.common.bean.UnlockMethod;
import com.crazymaple.reelshort.novel.unlock.NovelUnlockHelperFragment;
import com.jeremyliao.liveeventbus.LiveEventBus;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ia7 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NovelUnlockHelperFragment b;

    public /* synthetic */ ia7(NovelUnlockHelperFragment novelUnlockHelperFragment, int i2) {
        this.a = i2;
        this.b = novelUnlockHelperFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        NovelUnlockHelperFragment novelUnlockHelperFragment = this.b;
        switch (i2) {
            case 0:
                LiveEventBus.get("recharge_success").post("");
                BookChapterEntity bookChapterEntityK = novelUnlockHelperFragment.j().k();
                if (bookChapterEntityK != null) {
                    novelUnlockHelperFragment.j().B(bookChapterEntityK.getChapter_id(), bookChapterEntityK.getUnlock_coins(), UnlockMethod.COINS);
                }
                return Unit.a;
            case 1:
                novelUnlockHelperFragment.k();
                return Unit.a;
            default:
                try {
                    Context contextRequireContext = novelUnlockHelperFragment.requireContext();
                    contextRequireContext.getClass();
                    return new xw5(contextRequireContext);
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
        }
    }
}
