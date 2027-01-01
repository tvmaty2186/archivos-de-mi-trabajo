package com.crazymaple.reelshort.novel.read.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.crazymaple.common.base.AppConfig;
import com.crazymaple.reelshort.novel.manager.ThemeColor;
import com.crazymaple.reelshort.novel.read.activity.c;
import com.crazymaple.reelshort.novel.widget.FullCustomSlider;
import com.crazymaple.reelshort.novel.widget.SegmentSliderView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.util.g;
import defpackage.bbb;
import defpackage.cl2;
import defpackage.cw1;
import defpackage.du4;
import defpackage.ebb;
import defpackage.g58;
import defpackage.goa;
import defpackage.ji1;
import defpackage.jr0;
import defpackage.ltb;
import defpackage.mtb;
import defpackage.nba;
import defpackage.nm8;
import defpackage.ntb;
import defpackage.qp9;
import defpackage.rl9;
import defpackage.rv;
import defpackage.rz7;
import defpackage.si5;
import defpackage.u58;
import defpackage.u8b;
import defpackage.wq8;
import defpackage.yz7;
import defpackage.z69;
import defpackage.zab;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/crazymaple/reelshort/novel/read/dialog/ReadSettingDialog;", "Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "Lcl2;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReadSettingDialog extends BaseBottomDialog<cl2> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final zab f820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ThemeColor f821i;
    public Function0 j;

    public ReadSettingDialog() {
        final Function0 function0 = null;
        this.f820h = new zab(wq8.a(c.class), new Function0<ebb>() { // from class: com.crazymaple.reelshort.novel.read.dialog.ReadSettingDialog$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.crazymaple.reelshort.novel.read.dialog.ReadSettingDialog$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.crazymaple.reelshort.novel.read.dialog.ReadSettingDialog$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function1 = function0;
                return (function1 == null || (cw1Var = (cw1) function1.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : cw1Var;
            }
        });
        this.e = false;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
        Function0 function0 = this.j;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        FrameLayout frameLayout;
        int i2;
        Window window;
        final int i3 = 0;
        v(false);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setDimAmount(0.0f);
            u8b.l(window);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.addFlags(Integer.MIN_VALUE);
            window.clearFlags(134217728);
            window.setFlags(512, 512);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 == null || (frameLayout = (FrameLayout) dialog2.findViewById(R.id.design_bottom_sheet)) == null) {
            return;
        }
        if (frameLayout.getParent() instanceof ViewGroup) {
            ViewParent parent = frameLayout.getParent();
            parent.getClass();
            ((ViewGroup) parent).setPadding(0, 0, 0, 0);
        }
        y(nba.d());
        m(false);
        rv.Y(this, new rz7(this, 9));
        final cl2 cl2Var = (cl2) this.c;
        Object obj = null;
        final int i4 = 1;
        if (cl2Var != null) {
            FullCustomSlider fullCustomSlider = cl2Var.A;
            SegmentSliderView segmentSliderView = cl2Var.B;
            cl2Var.z.setPadding(goa.e(16.0f), goa.e(16.0f), goa.e(16.0f), goa.e(12.0f) + z69.e());
            g gVar = g.a;
            g58 g58Var = g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            int iIntValue = g58Var.b(-1, "novel_light_value").intValue();
            if (iIntValue < 0) {
                try {
                    i2 = Settings.System.getInt(AppConfig.INSTANCE.getApplication().getContentResolver(), "screen_brightness");
                } catch (Settings.SettingNotFoundException e) {
                    e.printStackTrace();
                    i2 = 0;
                }
                AppConfig appConfig = AppConfig.INSTANCE;
                int identifier = appConfig.getApplication().getResources().getIdentifier("config_screenBrightnessSettingMaximum", "integer", "android");
                int integer = identifier > 0 ? appConfig.getApplication().getResources().getInteger(identifier) : 255;
                int identifier2 = appConfig.getApplication().getResources().getIdentifier("config_screenBrightnessSettingMinimum", "integer", "android");
                int integer2 = identifier2 > 0 ? appConfig.getApplication().getResources().getInteger(identifier2) : 0;
                if (integer <= integer2) {
                    integer = integer2 + 1;
                }
                iIntValue = Math.round(Math.max(0.0f, Math.min(((i2 - integer2) * 100.0f) / (integer - integer2), 100.0f)));
            }
            fullCustomSlider.setProgress(iIntValue);
            fullCustomSlider.setOnProgressChangeListener(new si5(this, 14));
            ImageView imageView = cl2Var.s;
            imageView.getClass();
            jr0.L(new Function0() { // from class: mm8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = i3;
                    cl2 cl2Var2 = cl2Var;
                    switch (i5) {
                        case 0:
                            FullCustomSlider fullCustomSlider2 = cl2Var2.A;
                            int progress = fullCustomSlider2.getProgress() - 10;
                            fullCustomSlider2.setProgress(progress >= 0 ? progress : 0);
                            List list = nba.a;
                            nba.g(cl2Var2.A.getProgress());
                            break;
                        case 1:
                            FullCustomSlider fullCustomSlider3 = cl2Var2.A;
                            int progress2 = fullCustomSlider3.getProgress() + 10;
                            if (progress2 > 100) {
                                progress2 = 100;
                            }
                            fullCustomSlider3.setProgress(progress2);
                            List list2 = nba.a;
                            nba.g(cl2Var2.A.getProgress());
                            break;
                        case 2:
                            SegmentSliderView segmentSliderView2 = cl2Var2.B;
                            segmentSliderView2.getClass();
                            int n = cl2Var2.B.getN() - 1;
                            if (n < 0) {
                                n = 0;
                            }
                            segmentSliderView2.c(n, false, true);
                            break;
                        default:
                            SegmentSliderView segmentSliderView3 = cl2Var2.B;
                            segmentSliderView3.getClass();
                            int n2 = cl2Var2.B.getN() + 1;
                            int size = nba.c.size();
                            if (n2 > size) {
                                n2 = size;
                            }
                            segmentSliderView3.c(n2, false, true);
                            break;
                    }
                    return Unit.a;
                }
            }, imageView);
            ImageView imageView2 = cl2Var.t;
            imageView2.getClass();
            jr0.L(new Function0() { // from class: mm8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = i4;
                    cl2 cl2Var2 = cl2Var;
                    switch (i5) {
                        case 0:
                            FullCustomSlider fullCustomSlider2 = cl2Var2.A;
                            int progress = fullCustomSlider2.getProgress() - 10;
                            fullCustomSlider2.setProgress(progress >= 0 ? progress : 0);
                            List list = nba.a;
                            nba.g(cl2Var2.A.getProgress());
                            break;
                        case 1:
                            FullCustomSlider fullCustomSlider3 = cl2Var2.A;
                            int progress2 = fullCustomSlider3.getProgress() + 10;
                            if (progress2 > 100) {
                                progress2 = 100;
                            }
                            fullCustomSlider3.setProgress(progress2);
                            List list2 = nba.a;
                            nba.g(cl2Var2.A.getProgress());
                            break;
                        case 2:
                            SegmentSliderView segmentSliderView2 = cl2Var2.B;
                            segmentSliderView2.getClass();
                            int n = cl2Var2.B.getN() - 1;
                            if (n < 0) {
                                n = 0;
                            }
                            segmentSliderView2.c(n, false, true);
                            break;
                        default:
                            SegmentSliderView segmentSliderView3 = cl2Var2.B;
                            segmentSliderView3.getClass();
                            int n2 = cl2Var2.B.getN() + 1;
                            int size = nba.c.size();
                            if (n2 > size) {
                                n2 = size;
                            }
                            segmentSliderView3.c(n2, false, true);
                            break;
                    }
                    return Unit.a;
                }
            }, imageView2);
            ImageView imageView3 = cl2Var.u;
            imageView3.getClass();
            final int i5 = 2;
            jr0.L(new Function0() { // from class: mm8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i6 = i5;
                    cl2 cl2Var2 = cl2Var;
                    switch (i6) {
                        case 0:
                            FullCustomSlider fullCustomSlider2 = cl2Var2.A;
                            int progress = fullCustomSlider2.getProgress() - 10;
                            fullCustomSlider2.setProgress(progress >= 0 ? progress : 0);
                            List list = nba.a;
                            nba.g(cl2Var2.A.getProgress());
                            break;
                        case 1:
                            FullCustomSlider fullCustomSlider3 = cl2Var2.A;
                            int progress2 = fullCustomSlider3.getProgress() + 10;
                            if (progress2 > 100) {
                                progress2 = 100;
                            }
                            fullCustomSlider3.setProgress(progress2);
                            List list2 = nba.a;
                            nba.g(cl2Var2.A.getProgress());
                            break;
                        case 2:
                            SegmentSliderView segmentSliderView2 = cl2Var2.B;
                            segmentSliderView2.getClass();
                            int n = cl2Var2.B.getN() - 1;
                            if (n < 0) {
                                n = 0;
                            }
                            segmentSliderView2.c(n, false, true);
                            break;
                        default:
                            SegmentSliderView segmentSliderView3 = cl2Var2.B;
                            segmentSliderView3.getClass();
                            int n2 = cl2Var2.B.getN() + 1;
                            int size = nba.c.size();
                            if (n2 > size) {
                                n2 = size;
                            }
                            segmentSliderView3.c(n2, false, true);
                            break;
                    }
                    return Unit.a;
                }
            }, imageView3);
            ImageView imageView4 = cl2Var.v;
            imageView4.getClass();
            final int i6 = 3;
            jr0.L(new Function0() { // from class: mm8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i7 = i6;
                    cl2 cl2Var2 = cl2Var;
                    switch (i7) {
                        case 0:
                            FullCustomSlider fullCustomSlider2 = cl2Var2.A;
                            int progress = fullCustomSlider2.getProgress() - 10;
                            fullCustomSlider2.setProgress(progress >= 0 ? progress : 0);
                            List list = nba.a;
                            nba.g(cl2Var2.A.getProgress());
                            break;
                        case 1:
                            FullCustomSlider fullCustomSlider3 = cl2Var2.A;
                            int progress2 = fullCustomSlider3.getProgress() + 10;
                            if (progress2 > 100) {
                                progress2 = 100;
                            }
                            fullCustomSlider3.setProgress(progress2);
                            List list2 = nba.a;
                            nba.g(cl2Var2.A.getProgress());
                            break;
                        case 2:
                            SegmentSliderView segmentSliderView2 = cl2Var2.B;
                            segmentSliderView2.getClass();
                            int n = cl2Var2.B.getN() - 1;
                            if (n < 0) {
                                n = 0;
                            }
                            segmentSliderView2.c(n, false, true);
                            break;
                        default:
                            SegmentSliderView segmentSliderView3 = cl2Var2.B;
                            segmentSliderView3.getClass();
                            int n2 = cl2Var2.B.getN() + 1;
                            int size = nba.c.size();
                            if (n2 > size) {
                                n2 = size;
                            }
                            segmentSliderView3.c(n2, false, true);
                            break;
                    }
                    return Unit.a;
                }
            }, imageView4);
            segmentSliderView.setSegmentCount(nba.c.size());
            segmentSliderView.setOnSegmentChangeListener(new du4(this));
            ImageView imageView5 = cl2Var.r;
            imageView5.getClass();
            int i7 = 8;
            jr0.L(new u58(this, i7), imageView5);
            segmentSliderView.post(new yz7(cl2Var, i7));
        }
        for (Object obj2 : nba.a()) {
            if (((ThemeColor) obj2).getId() == nba.e()) {
                obj = obj2;
                break;
            }
        }
        ThemeColor themeColor = (ThemeColor) obj;
        if (themeColor == null) {
            themeColor = (ThemeColor) nba.a().get(0);
        }
        themeColor.setSelected(true);
        this.f821i = themeColor;
        cl2 cl2Var2 = (cl2) this.c;
        if (cl2Var2 != null) {
            RecyclerView recyclerView = cl2Var2.y;
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(nba.a());
            observableListMultiTypeAdapter.register(ThemeColor.class, (ItemViewDelegate) new nm8(this, cl2Var2, getViewLifecycleOwner()));
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
            recyclerView.setAdapter(observableListMultiTypeAdapter);
            recyclerView.addItemDecoration(ji1.x() ? new rl9(goa.e(8.0f), 0, 0, true) : new rl9(0, goa.e(8.0f), 0, true));
        }
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.dialog_novel_setting;
    }

    public final void y(ThemeColor themeColor) {
        Window window;
        rv mtbVar;
        cl2 cl2Var = (cl2) this.c;
        if (cl2Var != null) {
            ImageView imageView = cl2Var.v;
            ImageView imageView2 = cl2Var.u;
            ImageView imageView3 = cl2Var.t;
            ImageView imageView4 = cl2Var.s;
            View view = cl2Var.x;
            View view2 = cl2Var.w;
            ImageView imageView5 = cl2Var.r;
            FullCustomSlider fullCustomSlider = cl2Var.A;
            AppCompatTextView appCompatTextView = cl2Var.C;
            ConstraintLayout constraintLayout = cl2Var.q;
            SegmentSliderView segmentSliderView = cl2Var.B;
            int board_bg_type = themeColor.getBoard_bg_type();
            ConstraintLayout constraintLayout2 = cl2Var.z;
            if (board_bg_type == 0) {
                constraintLayout2.setBackgroundResource(R.drawable.bg_backgrounds_background_2_top_r16);
                constraintLayout.setBackgroundResource(R.drawable.bg_292929_corner_8);
                appCompatTextView.setTextColor(ji1.g(R.color.texticon_primary));
                fullCustomSlider.setBackgroundColor(ji1.g(R.color.tag_quaternary_normal));
                segmentSliderView.setBarColor(ji1.g(R.color.tag_quaternary_normal));
                segmentSliderView.setPointColor(ji1.g(R.color.button_secondary_normal));
                imageView5.setImageResource(R.drawable.icon_close_gray_bg);
                view2.setBackgroundColor(ji1.g(R.color.line_divider));
                view.setBackgroundColor(ji1.g(R.color.line_divider));
                imageView4.setColorFilter(0);
                imageView3.setColorFilter(0);
                imageView2.setColorFilter(0);
                imageView.setColorFilter(0);
                segmentSliderView.invalidate();
            } else {
                constraintLayout2.setBackgroundResource(R.drawable.bg_novel_background_2_top_r16);
                constraintLayout.setBackgroundResource(R.drawable.bg_novel_background_1_r8);
                appCompatTextView.setTextColor(ji1.g(R.color.novel_texticon_primary));
                fullCustomSlider.setBackgroundColor(ji1.g(R.color.novel_backgrounds_background_3));
                segmentSliderView.setBarColor(ji1.g(R.color.novel_backgrounds_background_3));
                segmentSliderView.setPointColor(ji1.g(R.color.novel_tag_primary_normal));
                imageView5.setImageResource(R.drawable.icon_close_white_bg);
                view2.setBackgroundColor(ji1.g(R.color.novel_line_divider));
                view.setBackgroundColor(ji1.g(R.color.novel_line_divider));
                imageView4.setColorFilter(ji1.g(R.color.novel_texticon_primary));
                imageView3.setColorFilter(ji1.g(R.color.novel_texticon_primary));
                imageView2.setColorFilter(ji1.g(R.color.novel_texticon_primary));
                imageView.setColorFilter(ji1.g(R.color.novel_texticon_primary));
                segmentSliderView.invalidate();
            }
            Dialog dialog = getDialog();
            if (dialog == null || (window = dialog.getWindow()) == null) {
                return;
            }
            boolean z = themeColor.getBoard_bg_type() == 0;
            qp9 qp9Var = new qp9(window.getDecorView());
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 30) {
                mtbVar = new ntb(window, qp9Var);
            } else {
                mtbVar = i2 >= 26 ? new mtb(window, qp9Var) : new ltb(window, qp9Var);
            }
            mtbVar.j0(!z);
        }
    }

    public final void z(Function0 function0) {
        this.j = function0;
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
    }
}
