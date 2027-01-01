package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.CommonActivity;
import com.newleaf.app.android.victor.common.vote.PreviousWinsResultPop;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable2$Angle;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable2$RoundType;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class w71 extends td0 {
    public static final /* synthetic */ int k = 0;
    public static final /* synthetic */ int l = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4459h = 4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f4460i;
    public Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w71(Context context, x71 x71Var) {
        super(context, R.style.commonDialog);
        context.getClass();
        this.j = x71Var;
        this.f4460i = a.b(new a5(this, 8));
    }

    @Override // defpackage.td0
    public final void h() {
        switch (this.f4459h) {
            case 0:
                o(0, 0);
                break;
            case 1:
                Lazy lazy = this.f4460i;
                n(((yk2) lazy.getValue()).r, ((yk2) lazy.getValue()).q, 0);
                break;
            case 2:
                q();
                break;
            case 3:
                o(0, 0);
                Window window = getWindow();
                if (window != null) {
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.gravity = 49;
                    attributes.y = goa.e(188.0f);
                    window.setAttributes(attributes);
                }
                break;
            default:
                o(0, 0);
                break;
        }
    }

    @Override // defpackage.td0
    public void k() {
        switch (this.f4459h) {
            case 1:
                break;
            default:
                super.k();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x033a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0350  */
    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        final int i2;
        String str;
        String str2;
        final int i3 = 0;
        switch (this.f4459h) {
            case 0:
                super.onCreate(bundle);
                setCanceledOnTouchOutside(false);
                final boolean z = xxa.a.I() == 1;
                kj2 kj2Var = (kj2) this.f4460i.getValue();
                if (kj2Var != null) {
                    ConstraintLayout constraintLayout = kj2Var.r;
                    constraintLayout.getClass();
                    bh7.U(constraintLayout);
                    AppCompatTextView appCompatTextView = kj2Var.w;
                    appCompatTextView.getClass();
                    w34.J(appCompatTextView, new String[]{"#FFF1D9", "#FF9350"}, 1);
                    AppCompatTextView appCompatTextView2 = kj2Var.u;
                    appCompatTextView2.getClass();
                    jr0.O(appCompatTextView2, goa.e(3.0f));
                    AppCompatTextView appCompatTextView3 = kj2Var.u;
                    Context context = kj2Var.u.getContext();
                    context.getClass();
                    appCompatTextView3.setBackground(new djb(context, djb.f2625i, R.drawable.btn_vote_light, 3));
                    AppCompatTextView appCompatTextView4 = kj2Var.u;
                    Context context2 = this.d;
                    appCompatTextView4.setText(z ? context2.getString(R.string.redeem_character) : context2.getString(R.string.vip_list_title));
                    AppCompatTextView appCompatTextView5 = kj2Var.t;
                    appCompatTextView5.getClass();
                    jr0.O(appCompatTextView5, goa.e(3.0f));
                    AppCompatTextView appCompatTextView6 = kj2Var.t;
                    Context context3 = kj2Var.t.getContext();
                    context3.getClass();
                    appCompatTextView6.setBackground(new djb(context3, djb.j, R.drawable.btn_vote_campaign, 3));
                    AppCompatTextView appCompatTextView7 = kj2Var.w;
                    x71 x71Var = (x71) this.j;
                    if (z) {
                        if (x71Var != null) {
                            str = "This is title";
                        } else {
                            str = "";
                        }
                    } else if (x71Var != null) {
                        str = "guide_subscribe_title";
                    } else {
                        str = "";
                    }
                    appCompatTextView7.setText(str);
                    AppCompatTextView appCompatTextView8 = kj2Var.v;
                    x71 x71Var2 = (x71) this.j;
                    if (z) {
                        if (x71Var2 != null) {
                            str2 = "guide_gems_subtitle";
                        } else {
                            str2 = "";
                        }
                    } else if (x71Var2 != null) {
                        str2 = "guide_subscribe_subtitle";
                    } else {
                        str2 = "";
                    }
                    appCompatTextView8.setText(str2);
                    kj2Var.s.setImageResource(z ? R.drawable.img_vote : R.drawable.img_vip_crown);
                    goa.n(new Function0() { // from class: u71
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (i3) {
                                case 0:
                                    boolean z2 = z;
                                    w71 w71Var = this;
                                    if (!z2) {
                                        Context context4 = w71Var.getContext();
                                        context4.getClass();
                                        ql4.D(context4, lt8.a.a, null, null, null, null, null, 0, "story_vote", null, 1532);
                                    }
                                    String str3 = z2 ? "gems_click" : "sub_click";
                                    c cVar = lt8.a;
                                    String str4 = Intrinsics.b(cVar.a, "player") ? "chap_play_scene" : "main_scene";
                                    String str5 = cVar.a;
                                    x71 x71Var3 = (x71) w71Var.j;
                                    p57.p(str3, str4, str5, x71Var3 != null ? "66cfff26996a9ed8b1032b1a" : "", x71Var3 != null ? "1" : "", x71Var3 != null ? 1 : -1, 0, 0, 0, 0, 0, null, null, null, 0, 32704);
                                    w71Var.dismiss();
                                    break;
                                default:
                                    boolean z3 = z;
                                    w71 w71Var2 = this;
                                    String str6 = z3 ? "gems_close" : "sub_close";
                                    c cVar2 = lt8.a;
                                    String str7 = Intrinsics.b(cVar2.a, "player") ? "chap_play_scene" : "main_scene";
                                    String str8 = cVar2.a;
                                    x71 x71Var4 = (x71) w71Var2.j;
                                    p57.p(str6, str7, str8, x71Var4 != null ? "66cfff26996a9ed8b1032b1a" : "", x71Var4 != null ? "1" : "", x71Var4 != null ? 1 : -1, 0, 0, 0, 0, 0, null, null, null, 0, 32704);
                                    w71Var2.dismiss();
                                    break;
                            }
                            return Unit.a;
                        }
                    }, kj2Var.u);
                    AppCompatTextView appCompatTextView9 = kj2Var.t;
                    i2 = 1;
                    goa.n(new Function0() { // from class: u71
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (i2) {
                                case 0:
                                    boolean z2 = z;
                                    w71 w71Var = this;
                                    if (!z2) {
                                        Context context4 = w71Var.getContext();
                                        context4.getClass();
                                        ql4.D(context4, lt8.a.a, null, null, null, null, null, 0, "story_vote", null, 1532);
                                    }
                                    String str3 = z2 ? "gems_click" : "sub_click";
                                    c cVar = lt8.a;
                                    String str4 = Intrinsics.b(cVar.a, "player") ? "chap_play_scene" : "main_scene";
                                    String str5 = cVar.a;
                                    x71 x71Var3 = (x71) w71Var.j;
                                    p57.p(str3, str4, str5, x71Var3 != null ? "66cfff26996a9ed8b1032b1a" : "", x71Var3 != null ? "1" : "", x71Var3 != null ? 1 : -1, 0, 0, 0, 0, 0, null, null, null, 0, 32704);
                                    w71Var.dismiss();
                                    break;
                                default:
                                    boolean z3 = z;
                                    w71 w71Var2 = this;
                                    String str6 = z3 ? "gems_close" : "sub_close";
                                    c cVar2 = lt8.a;
                                    String str7 = Intrinsics.b(cVar2.a, "player") ? "chap_play_scene" : "main_scene";
                                    String str8 = cVar2.a;
                                    x71 x71Var4 = (x71) w71Var2.j;
                                    p57.p(str6, str7, str8, x71Var4 != null ? "66cfff26996a9ed8b1032b1a" : "", x71Var4 != null ? "1" : "", x71Var4 != null ? 1 : -1, 0, 0, 0, 0, 0, null, null, null, 0, 32704);
                                    w71Var2.dismiss();
                                    break;
                            }
                            return Unit.a;
                        }
                    }, appCompatTextView9);
                } else {
                    i2 = 1;
                }
                o(0, 0);
                setOnDismissListener(new v71(this, 0));
                String str3 = z ? "gems_show" : "sub_show";
                c cVar = lt8.a;
                String str4 = Intrinsics.b(cVar.a, "player") ? "chap_play_scene" : "main_scene";
                String str5 = cVar.a;
                x71 x71Var3 = (x71) this.j;
                String str6 = x71Var3 != null ? "66cfff26996a9ed8b1032b1a" : "";
                String str7 = x71Var3 != null ? "1" : "";
                if (x71Var3 == null) {
                    i2 = -1;
                }
                p57.p(str3, str4, str5, str6, str7, i2, 0, 0, 0, 0, 0, null, null, null, 0, 32704);
                break;
            case 1:
                super.onCreate(bundle);
                Lazy lazy = this.f4460i;
                yk2 yk2Var = (yk2) lazy.getValue();
                goa.n(new Function0(this) { // from class: e67
                    public final /* synthetic */ w71 b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i4 = i3;
                        w71 w71Var = this.b;
                        switch (i4) {
                            case 0:
                                w71Var.dismiss();
                                c.O0(lt8.a, "close", 2, 2);
                                break;
                            default:
                                c.O0(lt8.a, "click", 2, 2);
                                Context context4 = (Context) w71Var.j;
                                context4.getClass();
                                so7 so7VarE0 = tv.E((AppCompatActivity) context4).e0("android.permission.POST_NOTIFICATIONS");
                                if (Build.VERSION.SDK_INT >= 33) {
                                    so7VarE0.p = new f67(w71Var);
                                } else {
                                    so7VarE0.o = new f67(w71Var);
                                }
                                so7VarE0.f(new f67(w71Var));
                                break;
                        }
                        return Unit.a;
                    }
                }, yk2Var.r);
                final int i4 = 1;
                goa.n(new Function0(this) { // from class: e67
                    public final /* synthetic */ w71 b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i5 = i4;
                        w71 w71Var = this.b;
                        switch (i5) {
                            case 0:
                                w71Var.dismiss();
                                c.O0(lt8.a, "close", 2, 2);
                                break;
                            default:
                                c.O0(lt8.a, "click", 2, 2);
                                Context context4 = (Context) w71Var.j;
                                context4.getClass();
                                so7 so7VarE0 = tv.E((AppCompatActivity) context4).e0("android.permission.POST_NOTIFICATIONS");
                                if (Build.VERSION.SDK_INT >= 33) {
                                    so7VarE0.p = new f67(w71Var);
                                } else {
                                    so7VarE0.o = new f67(w71Var);
                                }
                                so7VarE0.f(new f67(w71Var));
                                break;
                        }
                        return Unit.a;
                    }
                }, yk2Var.u);
                n(((yk2) lazy.getValue()).r, ((yk2) lazy.getValue()).q, 0);
                break;
            case 2:
                super.onCreate(bundle);
                xm2 xm2Var = (xm2) this.f4460i.getValue();
                ConstraintLayout constraintLayout2 = xm2Var.s;
                LinearLayout linearLayout = xm2Var.q;
                List listI = cd1.i(new tx1(Color.parseColor("#2E1303"), 0.0f), new tx1(Color.parseColor("#1B120C"), 0.2f), new tx1(Color.parseColor("#1B120C"), 1.0f));
                CustomBackgroundLinearDrawable2$Angle customBackgroundLinearDrawable2$Angle = CustomBackgroundLinearDrawable2$Angle.TOP_BOTTOM;
                constraintLayout2.setBackground(new wx1(kotlin.collections.a.b(new ux1(listI, customBackgroundLinearDrawable2$Angle)), goa.e(32.0f), CustomBackgroundLinearDrawable2$RoundType.ROUND_TOP, new ux1(cd1.i(new tx1(Color.parseColor("#FFEFEE"), 0.0f), new tx1(Color.parseColor("#33FFF7EE"), 0.05f), new tx1(Color.parseColor("#00281A0A"), 1.0f)), customBackgroundLinearDrawable2$Angle), goa.e(1.0f) * 0.5f, 32));
                TextView textView = xm2Var.w;
                cgb cgbVar = (cgb) this.j;
                textView.setText(cgbVar.a);
                AppCompatTextView appCompatTextView10 = xm2Var.v;
                appCompatTextView10.setText(cgbVar.b);
                xm2Var.u.setText(cgbVar.c);
                String str8 = cgbVar.d;
                if (str8.length() > 0) {
                    xm2Var.t.setText(str8);
                }
                lb0.d(appCompatTextView10, 14.0f, 5.0f, 2);
                linearLayout.getClass();
                jr0.O(linearLayout, goa.e(24.0f));
                goa.n(new Function0(this) { // from class: bgb
                    public final /* synthetic */ w71 b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i5 = i3;
                        w71 w71Var = this.b;
                        switch (i5) {
                            case 0:
                                ((cgb) w71Var.j).e.invoke();
                                w71Var.dismiss();
                                break;
                            default:
                                ((cgb) w71Var.j).f.invoke();
                                w71Var.dismiss();
                                break;
                        }
                        return Unit.a;
                    }
                }, linearLayout);
                final int i5 = 1;
                goa.n(new Function0(this) { // from class: bgb
                    public final /* synthetic */ w71 b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i6 = i5;
                        w71 w71Var = this.b;
                        switch (i6) {
                            case 0:
                                ((cgb) w71Var.j).e.invoke();
                                w71Var.dismiss();
                                break;
                            default:
                                ((cgb) w71Var.j).f.invoke();
                                w71Var.dismiss();
                                break;
                        }
                        return Unit.a;
                    }
                }, xm2Var.r);
                setOnDismissListener(new y4(this, 14));
                q();
                break;
            case 3:
                Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
                super.onCreate(bundle);
                setCanceledOnTouchOutside(false);
                cn2 cn2Var = (cn2) this.f4460i.getValue();
                if (cn2Var != null) {
                    ImageView imageView = cn2Var.r;
                    AppCompatTextView appCompatTextView11 = cn2Var.s;
                    ConstraintLayout constraintLayout3 = cn2Var.q;
                    constraintLayout3.getClass();
                    bh7.U(constraintLayout3);
                    imageView.getClass();
                    jr0.O(imageView, goa.e(6.0f));
                    PreviousWinsResultPop previousWinsResultPop = (PreviousWinsResultPop) this.j;
                    if (previousWinsResultPop != null) {
                        AppCompatTextView appCompatTextView12 = cn2Var.u;
                        String title = previousWinsResultPop.getTitle();
                        if (title == null) {
                            title = "";
                        }
                        appCompatTextView12.setText(title);
                        AppCompatTextView appCompatTextView13 = cn2Var.t;
                        String subtitle = previousWinsResultPop.getSubtitle();
                        if (subtitle == null) {
                            subtitle = "";
                        }
                        appCompatTextView13.setText(subtitle);
                        String btn_text = previousWinsResultPop.getBtn_text();
                        appCompatTextView11.setText(btn_text != null ? btn_text : "");
                        imageView.setBackground(null);
                        Set set = x94.a;
                        String book_pic = previousWinsResultPop.getBook_pic();
                        imageView.getClass();
                        x94.g(book_pic, imageView, numValueOf, numValueOf, null, new Pair(Integer.valueOf(goa.e(123.0f)), Integer.valueOf(goa.e(164.0f))), false, false, false, new ImageProcessOptions(Integer.valueOf(goa.e(123.0f)), null, null, 6, null), 3920);
                    }
                    appCompatTextView11.getClass();
                    jr0.O(appCompatTextView11, goa.e(4.0f));
                    Context context4 = appCompatTextView11.getContext();
                    context4.getClass();
                    appCompatTextView11.setBackground(new djb(context4, djb.f2625i, R.drawable.btn_vote_light, 4));
                    goa.n(new pr9(this, 25), appCompatTextView11);
                }
                o(0, 0);
                Window window = getWindow();
                if (window != null) {
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.gravity = 49;
                    attributes.y = goa.e(188.0f);
                    window.setAttributes(attributes);
                }
                break;
            default:
                super.onCreate(bundle);
                setCanceledOnTouchOutside(false);
                en2 en2Var = (en2) this.f4460i.getValue();
                if (en2Var != null) {
                    AppCompatTextView appCompatTextView14 = en2Var.r;
                    ConstraintLayout constraintLayout4 = en2Var.q;
                    constraintLayout4.getClass();
                    bh7.U(constraintLayout4);
                    appCompatTextView14.getClass();
                    jr0.O(appCompatTextView14, goa.e(3.0f));
                    Context context5 = appCompatTextView14.getContext();
                    context5.getClass();
                    appCompatTextView14.setBackground(new djb(context5, djb.f2625i, R.drawable.btn_vote_light, 3));
                    en2Var.t.setText(getContext().getString(R.string.vote_ranking_data_empty_title));
                    en2Var.s.setText(getContext().getString(R.string.vote_ranking_data_empty_subtitle));
                    appCompatTextView14.setText(getContext().getString(R.string.ok));
                    goa.n(new pr9(this, 28), appCompatTextView14);
                }
                o(0, 0);
                setOnDismissListener(new y4(this, 18));
                break;
        }
    }

    @Override // defpackage.pk1, android.app.Dialog
    public void onStart() {
        switch (this.f4459h) {
            case 2:
                super.onStart();
                q();
                break;
            default:
                super.onStart();
                break;
        }
    }

    public void q() {
        Window window;
        Context context = this.d;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || (window = getWindow()) == null) {
            return;
        }
        window.setGravity(80);
        window.setLayout((z69.m(activity) || u8b.n(activity)) ? goa.e(375.0f) : -1, -2);
    }

    @Override // defpackage.td0, android.app.Dialog
    public void show() {
        switch (this.f4459h) {
            case 1:
                super.show();
                c.O0(lt8.a, "show", 2, 2);
                break;
            default:
                super.show();
                break;
        }
    }

    private final void p() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w71(Context context) {
        super(context, R.style.commonDialog);
        context.getClass();
        this.f4460i = a.b(new nw7(this, 27));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w71(Context context, PreviousWinsResultPop previousWinsResultPop) {
        super(context, R.style.commonDialog);
        previousWinsResultPop.getClass();
        this.j = previousWinsResultPop;
        this.f4460i = a.b(new nw7(this, 26));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w71(FragmentActivity fragmentActivity) {
        super(fragmentActivity, R.style.commonDialog);
        fragmentActivity.getClass();
        this.j = fragmentActivity;
        this.f4460i = a.b(new xr2(this, 23));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w71(CommonActivity commonActivity, cgb cgbVar) {
        super(commonActivity, R.style.commonDialog);
        commonActivity.getClass();
        this.j = cgbVar;
        this.f4460i = a.b(new nw7(this, 19));
    }
}
