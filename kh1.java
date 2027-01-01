package defpackage;

import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class kh1 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ kh1(int i2, Function0 function0) {
        this.a = i2;
        this.b = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                ((BookChapterEntity) obj).getClass();
                this.b.invoke();
                break;
            default:
                ((BookChapterEntity) obj).getClass();
                this.b.invoke();
                break;
        }
        return Unit.a;
    }
}
