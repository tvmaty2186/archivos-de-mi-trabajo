package defpackage;

import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.novel.read.activity.c;
import com.crazymaple.reelshort.novel.unlock.NovelWatchAdDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class wa7 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NovelWatchAdDialog b;

    public /* synthetic */ wa7(NovelWatchAdDialog novelWatchAdDialog, int i2) {
        this.a = i2;
        this.b = novelWatchAdDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        NovelWatchAdDialog novelWatchAdDialog = this.b;
        switch (i2) {
            case 0:
                ds5 viewLifecycleOwner = novelWatchAdDialog.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                return new hc(viewLifecycleOwner);
            default:
                novelWatchAdDialog.H("click");
                BookChapterEntity bookChapterEntityF = novelWatchAdDialog.F();
                if (bookChapterEntityF != null) {
                    ((mr6) ((c) novelWatchAdDialog.g.getValue()).O.getValue()).postValue(bookChapterEntityF);
                }
                return Unit.a;
        }
    }
}
