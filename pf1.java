package defpackage;

import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.crazymaple.reelshort.comic.read.fragment.ComicControlPanelFragment;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.newleaf.app.android.victor.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class pf1 implements Function1 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ComicControlPanelFragment c;
    public final /* synthetic */ BookChapterEntity d;

    public /* synthetic */ pf1(ComicControlPanelFragment comicControlPanelFragment, boolean z, BookChapterEntity bookChapterEntity) {
        this.c = comicControlPanelFragment;
        this.b = z;
        this.d = bookChapterEntity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        BookChapterEntity bookChapterEntity = this.d;
        ComicControlPanelFragment comicControlPanelFragment = this.c;
        boolean z = this.b;
        switch (i2) {
            case 0:
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(((ez3) comicControlPanelFragment.k()).d.getContext(), R.anim.baner_text_anim_click_out);
                animationLoadAnimation.setDuration(120L);
                animationLoadAnimation.setAnimationListener(new hr1(new pf1(z, comicControlPanelFragment, bookChapterEntity), 2));
                if (z) {
                    ((ez3) comicControlPanelFragment.k()).y.startAnimation(animationLoadAnimation);
                } else {
                    ((ez3) comicControlPanelFragment.k()).A.startAnimation(animationLoadAnimation);
                }
                break;
            default:
                if (z) {
                    comicControlPanelFragment.v(bookChapterEntity);
                } else {
                    comicControlPanelFragment.x(bookChapterEntity);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ pf1(boolean z, ComicControlPanelFragment comicControlPanelFragment, BookChapterEntity bookChapterEntity) {
        this.b = z;
        this.c = comicControlPanelFragment;
        this.d = bookChapterEntity;
    }
}
