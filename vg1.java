package defpackage;

import android.graphics.Rect;
import android.view.View;
import com.crazymaple.reelshort.comic.read.activity.c;
import com.crazymaple.reelshort.comic.unlock.ComicUnlockHelperFragment;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.newleaf.app.android.victor.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class vg1 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vg1(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((Boolean) obj).getClass();
                ComicUnlockHelperFragment comicUnlockHelperFragment = (ComicUnlockHelperFragment) obj2;
                Object value = comicUnlockHelperFragment.h().v().getValue();
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.b(value, bool)) {
                    comicUnlockHelperFragment.h().v().postValue(bool);
                }
                break;
            case 1:
                BookChapterEntity bookChapterEntity = (BookChapterEntity) obj;
                bookChapterEntity.getClass();
                c.K((c) obj2, bookChapterEntity);
                break;
            default:
                Rect rect = (Rect) obj;
                rect.getClass();
                View viewFindViewById = ((View) obj2).findViewById(R.id.iv_red_point);
                if (viewFindViewById != null) {
                    viewFindViewById.getGlobalVisibleRect(rect);
                }
                break;
        }
        return Unit.a;
    }
}
