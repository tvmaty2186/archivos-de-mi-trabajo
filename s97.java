package defpackage;

import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.novel.read.fragment.NovelControlPanelFragment;
import com.newleaf.app.android.victor.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s97 implements Function1 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ NovelControlPanelFragment c;
    public final /* synthetic */ BookChapterEntity d;

    public /* synthetic */ s97(NovelControlPanelFragment novelControlPanelFragment, boolean z, BookChapterEntity bookChapterEntity) {
        this.c = novelControlPanelFragment;
        this.b = z;
        this.d = bookChapterEntity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        BookChapterEntity bookChapterEntity = this.d;
        NovelControlPanelFragment novelControlPanelFragment = this.c;
        boolean z = this.b;
        switch (i2) {
            case 0:
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(((e14) novelControlPanelFragment.k()).d.getContext(), R.anim.baner_text_anim_click_out);
                animationLoadAnimation.setDuration(120L);
                animationLoadAnimation.setAnimationListener(new hr1(new s97(z, novelControlPanelFragment, bookChapterEntity), 2));
                if (z) {
                    ((e14) novelControlPanelFragment.k()).z.startAnimation(animationLoadAnimation);
                } else {
                    ((e14) novelControlPanelFragment.k()).B.startAnimation(animationLoadAnimation);
                }
                break;
            default:
                if (z) {
                    novelControlPanelFragment.v(bookChapterEntity);
                } else {
                    novelControlPanelFragment.x(bookChapterEntity);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ s97(boolean z, NovelControlPanelFragment novelControlPanelFragment, BookChapterEntity bookChapterEntity) {
        this.b = z;
        this.c = novelControlPanelFragment;
        this.d = bookChapterEntity;
    }
}
