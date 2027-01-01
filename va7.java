package defpackage;

import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.novel.read.activity.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class va7 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;

    public /* synthetic */ va7(c cVar, int i2) {
        this.a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                BookChapterEntity bookChapterEntity = (BookChapterEntity) obj;
                bookChapterEntity.getClass();
                c.L(cVar, bookChapterEntity);
                break;
            case 1:
                BookChapterEntity bookChapterEntity2 = (BookChapterEntity) obj;
                bookChapterEntity2.getClass();
                c.L(cVar, bookChapterEntity2);
                cVar.Z();
                break;
            default:
                BookChapterEntity bookChapterEntity3 = (BookChapterEntity) obj;
                bookChapterEntity3.getClass();
                c.L(cVar, bookChapterEntity3);
                cVar.v0.setValue(Boolean.TRUE);
                break;
        }
        return Unit.a;
    }
}
