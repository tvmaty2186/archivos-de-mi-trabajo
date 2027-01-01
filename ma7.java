package defpackage;

import com.crazymaple.reelshort.common.base.a;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.common.bean.UnlockMethod;
import com.crazymaple.reelshort.novel.read.activity.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ma7 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ra7 b;
    public final /* synthetic */ ka7 c;

    public /* synthetic */ ma7(ra7 ra7Var, ka7 ka7Var, int i2) {
        this.a = i2;
        this.b = ra7Var;
        this.c = ka7Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        ka7 ka7Var = this.c;
        ra7 ra7Var = this.b;
        switch (i2) {
            case 0:
                c cVar = ra7Var.e;
                cVar.t().postValue(Boolean.FALSE);
                BookChapterEntity bookChapterEntity = ka7Var.d;
                cVar.B(bookChapterEntity.getChapter_id(), bookChapterEntity.getUnlock_coins(), UnlockMethod.COINS);
                break;
            case 1:
                BookChapterEntity bookChapterEntity2 = ka7Var.d;
                if (!ji1.t()) {
                    c cVar2 = ra7Var.e;
                    cVar2.getClass();
                    bookChapterEntity2.getClass();
                    ((mr6) cVar2.O.getValue()).postValue(bookChapterEntity2);
                    ra7Var.d("ad_unlock_click", bookChapterEntity2);
                }
                break;
            default:
                if (!ji1.t()) {
                    BookChapterEntity bookChapterEntity3 = ka7Var.d;
                    ra7Var.d("click", bookChapterEntity3);
                    c cVar3 = ra7Var.e;
                    if (cVar3.D.isServiceData()) {
                        cVar3.B(bookChapterEntity3.getChapter_id(), bookChapterEntity3.getUnlock_coins(), UnlockMethod.COINS);
                    } else {
                        cVar3.t().postValue(Boolean.TRUE);
                        a.y(ra7Var.e, bookChapterEntity3.getBook_id(), false, new t97(1, ra7Var, ka7Var), new ma7(ra7Var, ka7Var, 0), 2);
                    }
                }
                break;
        }
        return Unit.a;
    }
}
