package defpackage;

import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.crazymaple.reelshort.comic.bookdetails.ComicBookDetailFragment;
import com.crazymaple.reelshort.comic.read.activity.c;
import com.crazymaple.reelshort.novel.bookdetails.NovelBookDetailFragment;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.hall.bean.HallBannerInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.d;
import com.newleaf.app.android.victor.hall.foryou.adapterMul.a;
import com.newleaf.app.android.victor.net.exception.ErrException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ve1 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ve1(boolean z, e5b e5bVar, a aVar, HallBookBean hallBookBean) {
        this.a = 10;
        this.b = z;
        this.c = aVar;
        this.d = hallBookBean;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        d dVar;
        mr6 mr6Var;
        int i2 = 2;
        switch (this.a) {
            case 0:
                ComicBookDetailFragment comicBookDetailFragment = (ComicBookDetailFragment) this.c;
                ImageView imageView = (ImageView) this.d;
                boolean z = this.b;
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(((cz3) comicBookDetailFragment.k()).d.getContext(), R.anim.baner_text_anim_click_out);
                animationLoadAnimation.setDuration(120L);
                animationLoadAnimation.setAnimationListener(new hr1(new we1(imageView, z, 0), i2));
                break;
            case 1:
                c cVar = (c) this.c;
                boolean z2 = this.b;
                Function0 function0 = (Function0) this.d;
                ErrException errException = (ErrException) obj;
                errException.getClass();
                if (cVar.Q().isEmpty() && z2) {
                    cVar.b.setValue(11);
                }
                rv.C("RS_COMIC", "getChapterContentNet cache error:" + errException);
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            case 2:
                boolean z3 = this.b;
                RefreshScene refreshScene = (RefreshScene) this.c;
                b bVar = (b) this.d;
                int i3 = b.R;
                ((ErrException) obj).getClass();
                if (z3) {
                    if (refreshScene != RefreshScene.DROP_DOWN || bVar.f2035i.isEmpty()) {
                        bVar.f2035i.clear();
                    }
                    bVar.D.setValue(5);
                } else {
                    bVar.r.setValue(Boolean.TRUE);
                }
                bVar.w = false;
                break;
            case 3:
                boolean z4 = this.b;
                d dVar2 = (d) this.c;
                RefreshScene refreshScene2 = (RefreshScene) this.d;
                ((ErrException) obj).getClass();
                if (z4) {
                    dVar2.n.clear();
                    dVar2.q.setValue(UIStatus.STATE_REQUEST_ERROR);
                } else {
                    dVar2.q.setValue(UIStatus.STATE_HIDE_LOADING);
                    dVar2.s.setValue(UIStatus.STATE_ENABLE_LOADMORE);
                }
                if ((refreshScene2 == RefreshScene.DROP_DOWN || refreshScene2 == RefreshScene.CLICK_TAB) && (dVar = dVar2.k) != null && (mr6Var = dVar.r) != null) {
                    mr6Var.setValue(UIStatus.STATE_REQUEST_ERROR);
                }
                dVar2.B = false;
                break;
            case 4:
                boolean z5 = this.b;
                h65 h65Var = (h65) this.c;
                ImageView imageView2 = h65Var.w;
                HallBannerInfo hallBannerInfo = (HallBannerInfo) this.d;
                if (((Boolean) obj).booleanValue()) {
                    AppCompatTextView appCompatTextView = h65Var.z;
                    if (z5) {
                        appCompatTextView.setText(ji1.o(R.string.banner_button_add));
                        imageView2.setImageResource(R.drawable.icon_item_video_collect_empty);
                    } else {
                        appCompatTextView.setText(ji1.o(R.string.banner_button_added));
                        imageView2.setImageResource(R.drawable.icon_item_video_collect);
                        rea.g(R.string.added_to_library);
                    }
                    hallBannerInfo.set_collect(!z5 ? 1 : 0);
                } else {
                    rea.g(R.string.network_exception_des);
                }
                break;
            case 5:
                NovelBookDetailFragment novelBookDetailFragment = (NovelBookDetailFragment) this.c;
                ImageView imageView3 = (ImageView) this.d;
                boolean z6 = this.b;
                Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(((d14) novelBookDetailFragment.k()).d.getContext(), R.anim.baner_text_anim_click_out);
                animationLoadAnimation2.setDuration(120L);
                animationLoadAnimation2.setAnimationListener(new hr1(new we1(imageView3, z6, 1), i2));
                break;
            case 6:
                com.crazymaple.reelshort.novel.read.activity.c cVar2 = (com.crazymaple.reelshort.novel.read.activity.c) this.c;
                boolean z7 = this.b;
                Function0 function1 = (Function0) this.d;
                ErrException errException2 = (ErrException) obj;
                errException2.getClass();
                if (cVar2.X().isEmpty() && z7) {
                    cVar2.b.setValue(11);
                }
                rv.C("rs_novel", "getChapterContentNet cache error:" + errException2);
                if (function1 != null) {
                    function1.invoke();
                }
                break;
            case 7:
                boolean z8 = this.b;
                String str = (String) this.c;
                pr7 pr7Var = (pr7) this.d;
                rs7 rs7Var = (rs7) obj;
                rs7Var.getClass();
                rs7Var.a = z8;
                rs7Var.b = str;
                rs7Var.d = "watch_list_detail";
                rs7Var.e = pr7Var.a.n;
                break;
            case 8:
                boolean z9 = this.b;
                String str2 = (String) this.c;
                hr7 hr7Var = (hr7) this.d;
                rs7 rs7Var2 = (rs7) obj;
                rs7Var2.getClass();
                rs7Var2.a = z9;
                rs7Var2.b = str2;
                String str3 = hr7Var.a;
                str3.getClass();
                rs7Var2.d = str3;
                rs7Var2.c = "main_scene";
                Integer num = hr7Var.d;
                rs7Var2.e = num != null ? num.intValue() : 0;
                String str4 = hr7Var.f;
                if (str4 == null) {
                    str4 = "";
                }
                rs7Var2.f = str4;
                String str5 = hr7Var.g;
                rs7Var2.g = str5 != null ? str5 : "";
                break;
            case 9:
                boolean z10 = this.b;
                ImageView imageView4 = (ImageView) this.d;
                f89 f89Var = (f89) this.c;
                if (((Boolean) obj).booleanValue()) {
                    if (z10) {
                        imageView4.getClass();
                        lb0.p(imageView4);
                        rea.g(R.string.added_to_library);
                    } else {
                        imageView4.getClass();
                        lb0.r(imageView4);
                    }
                    f89Var.c.setCollect(z10);
                } else {
                    rea.g(R.string.network_exception_des);
                }
                break;
            case 10:
                boolean z11 = this.b;
                a aVar = (a) this.c;
                HallBookBean hallBookBean = (HallBookBean) this.d;
                if (z11) {
                    e5b.f(aVar, hallBookBean);
                } else {
                    e5b.g(aVar, hallBookBean);
                }
                break;
            default:
                Function2 function2 = (Function2) this.c;
                boolean z12 = this.b;
                zr6 zr6Var = (zr6) this.d;
                com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c cVar3 = (com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c) obj;
                cVar3.getClass();
                zr6Var.setValue(cVar3);
                function2.invoke((com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c) zr6Var.getValue(), z12 ? a$a$c$a.MUTE : a$a$c$a.UNMUTE);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ve1(Object obj, boolean z, Object obj2, int i2) {
        this.a = i2;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public /* synthetic */ ve1(BaseVMFragment baseVMFragment, ImageView imageView, boolean z, int i2) {
        this.a = i2;
        this.c = baseVMFragment;
        this.d = imageView;
        this.b = z;
    }

    public /* synthetic */ ve1(boolean z, ImageView imageView, f89 f89Var) {
        this.a = 9;
        this.b = z;
        this.d = imageView;
        this.c = f89Var;
    }

    public /* synthetic */ ve1(boolean z, Object obj, Object obj2, int i2) {
        this.a = i2;
        this.b = z;
        this.c = obj;
        this.d = obj2;
    }
}
