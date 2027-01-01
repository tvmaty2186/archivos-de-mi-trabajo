package defpackage;

import androidx.lifecycle.b;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.novel.unlock.NovelUnlockHelperFragment;
import com.crazymaple.reelshort.novel.unlock.NovelUnlockHelperFragment$showAdDialog$$inlined$withOnResumedTryCatch$1;
import com.newleaf.app.android.victor.manager.a;
import com.newleaf.app.android.victor.player.bean.AdUnlockGuidePopBean;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ja7 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NovelUnlockHelperFragment b;

    public /* synthetic */ ja7(NovelUnlockHelperFragment novelUnlockHelperFragment, int i2) {
        this.a = i2;
        this.b = novelUnlockHelperFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AdUnlockGuidePopBean adUnlockPop;
        int i2 = this.a;
        NovelUnlockHelperFragment novelUnlockHelperFragment = this.b;
        switch (i2) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    novelUnlockHelperFragment.l();
                } else {
                    BookChapterEntity bookChapterEntityK = novelUnlockHelperFragment.j().k();
                    AdvUnlockEntity advUnlock = bookChapterEntityK != null ? bookChapterEntityK.getAdvUnlock() : null;
                    if (advUnlock != null && advUnlock.getAdv_chapters() > 0 && advUnlock.getAdv_used_times() < advUnlock.getAdv_limit_times() && (adUnlockPop = novelUnlockHelperFragment.j().D.getAdUnlockPop()) != null && adUnlockPop.getPop_switch()) {
                        ki1.C(b.a(novelUnlockHelperFragment), null, null, new NovelUnlockHelperFragment$showAdDialog$$inlined$withOnResumedTryCatch$1(novelUnlockHelperFragment, null, novelUnlockHelperFragment), 3);
                    } else {
                        novelUnlockHelperFragment.l();
                    }
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                a.b(novelUnlockHelperFragment.j().D);
                if (zBooleanValue) {
                    novelUnlockHelperFragment.l();
                } else {
                    novelUnlockHelperFragment.h(false, new ja7(novelUnlockHelperFragment, 0));
                }
                break;
        }
        return Unit.a;
    }
}
