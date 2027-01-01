package defpackage;

import com.crazymaple.reelshort.comic.read.activity.c;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gh1 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;

    public /* synthetic */ gh1(c cVar, int i2) {
        this.a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        c cVar = this.b;
        BookChapterEntity bookChapterEntity = (BookChapterEntity) obj;
        switch (i2) {
            case 0:
                bookChapterEntity.getClass();
                cVar.b0 = "";
                c.K(cVar, bookChapterEntity);
                cVar.r().setValue(Boolean.TRUE);
                break;
            case 1:
                bookChapterEntity.getClass();
                cVar.l().postValue(bookChapterEntity);
                cVar.Y();
                break;
            default:
                c.K(cVar, bookChapterEntity);
                break;
        }
        return Unit.a;
    }
}
