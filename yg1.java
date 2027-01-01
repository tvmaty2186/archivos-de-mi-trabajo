package defpackage;

import com.crazymaple.reelshort.comic.read.activity.c;
import com.crazymaple.reelshort.common.base.a;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.common.bean.UnlockMethod;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class yg1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ eh1 b;
    public final /* synthetic */ wg1 c;

    public /* synthetic */ yg1(eh1 eh1Var, wg1 wg1Var, int i2) {
        this.a = i2;
        this.b = eh1Var;
        this.c = wg1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        wg1 wg1Var = this.c;
        eh1 eh1Var = this.b;
        switch (i2) {
            case 0:
                c cVar = eh1Var.e;
                cVar.t().postValue(Boolean.FALSE);
                BookChapterEntity bookChapterEntity = wg1Var.f;
                cVar.B(bookChapterEntity.getChapter_id(), bookChapterEntity.getUnlock_coins(), UnlockMethod.COINS);
                break;
            case 1:
                BookChapterEntity bookChapterEntity2 = wg1Var.f;
                if (!ji1.t()) {
                    c cVar2 = eh1Var.e;
                    cVar2.getClass();
                    bookChapterEntity2.getClass();
                    ((mr6) cVar2.O.getValue()).postValue(bookChapterEntity2);
                    eh1Var.f("ad_unlock_click", bookChapterEntity2);
                }
                break;
            default:
                if (!ji1.t()) {
                    BookChapterEntity bookChapterEntity3 = wg1Var.f;
                    eh1Var.f("click", bookChapterEntity3);
                    c cVar3 = eh1Var.e;
                    if (cVar3.D.isServiceData()) {
                        cVar3.B(bookChapterEntity3.getChapter_id(), bookChapterEntity3.getUnlock_coins(), UnlockMethod.COINS);
                    } else {
                        cVar3.t().postValue(Boolean.TRUE);
                        a.y(eh1Var.e, bookChapterEntity3.getBook_id(), false, new hb(20, eh1Var, wg1Var), new yg1(eh1Var, wg1Var, 0), 2);
                    }
                }
                break;
        }
        return Unit.a;
    }
}
