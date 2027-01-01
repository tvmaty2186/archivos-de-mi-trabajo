package defpackage;

import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.novel.read.activity.c;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.net.exception.ErrException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ta7 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;

    public /* synthetic */ ta7(c cVar, int i2) {
        this.a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                ((ErrException) obj).getClass();
                cVar.t().setValue(Boolean.FALSE);
                rea.g(R.string.network_exception_des);
                break;
            case 1:
                BookChapterEntity bookChapterEntity = (BookChapterEntity) obj;
                bookChapterEntity.getClass();
                cVar.w0 = false;
                mr6 mr6VarV = cVar.v();
                Boolean bool = Boolean.TRUE;
                mr6VarV.setValue(bool);
                cVar.d0 = "";
                c.L(cVar, bookChapterEntity);
                cVar.r().setValue(bool);
                break;
            case 2:
                BookChapterEntity bookChapterEntity2 = (BookChapterEntity) obj;
                bookChapterEntity2.getClass();
                c.L(cVar, bookChapterEntity2);
                break;
            case 3:
                BookChapterEntity bookChapterEntity3 = (BookChapterEntity) obj;
                bookChapterEntity3.getClass();
                c.L(cVar, bookChapterEntity3);
                cVar.Z();
                break;
            default:
                c.L(cVar, (BookChapterEntity) obj);
                break;
        }
        return Unit.a;
    }
}
