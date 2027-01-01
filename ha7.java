package defpackage;

import androidx.lifecycle.b;
import com.crazymaple.reelshort.common.base.a;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.common.pay.BookRechargeDialog;
import com.crazymaple.reelshort.novel.unlock.NovelUnlockHelperFragment;
import com.crazymaple.reelshort.novel.unlock.NovelUnlockHelperFragment$showRechargeDialog$$inlined$withOnResumedTryCatch$1;
import com.crazymaple.reelshort.novel.unlock.NovelWatchAdDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ha7 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NovelUnlockHelperFragment b;

    public /* synthetic */ ha7(NovelUnlockHelperFragment novelUnlockHelperFragment, int i2) {
        this.a = i2;
        this.b = novelUnlockHelperFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        int i3 = 4;
        NovelUnlockHelperFragment novelUnlockHelperFragment = this.b;
        switch (i2) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                if (bool.booleanValue()) {
                    novelUnlockHelperFragment.h(true, new ha7(novelUnlockHelperFragment, i3));
                } else {
                    BookRechargeDialog bookRechargeDialog = novelUnlockHelperFragment.b;
                    if (bookRechargeDialog != null) {
                        bookRechargeDialog.dismissAllowingStateLoss();
                    }
                }
                break;
            case 1:
                BookChapterEntity bookChapterEntity = (BookChapterEntity) obj;
                bookChapterEntity.getClass();
                if (novelUnlockHelperFragment.j().a0(bookChapterEntity)) {
                    novelUnlockHelperFragment.h(true, new ha7(novelUnlockHelperFragment, i3));
                }
                break;
            case 2:
                novelUnlockHelperFragment.j().u().setValue(Boolean.FALSE);
                NovelWatchAdDialog novelWatchAdDialog = novelUnlockHelperFragment.c;
                if (novelWatchAdDialog != null) {
                    novelWatchAdDialog.dismissAllowingStateLoss();
                }
                break;
            case 3:
                Function0 function0 = (Function0) obj;
                String strS = novelUnlockHelperFragment.j().S();
                if (strS.length() > 0) {
                    a.y(novelUnlockHelperFragment.j(), strS, false, new ih1(4, function0), new nr(3, function0), 4);
                } else if (function0 != null) {
                    function0.invoke();
                }
                break;
            default:
                ((Boolean) obj).getClass();
                novelUnlockHelperFragment.l();
                ki1.C(b.a(novelUnlockHelperFragment), null, null, new NovelUnlockHelperFragment$showRechargeDialog$$inlined$withOnResumedTryCatch$1(novelUnlockHelperFragment, null, novelUnlockHelperFragment), 3);
                break;
        }
        return Unit.a;
    }
}
