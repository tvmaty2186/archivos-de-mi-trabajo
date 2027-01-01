package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.c0;
import com.crazymaple.reelshort.common.bean.VipOffButtonInfo;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.player.bean.ButtonBean;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class tua extends QuickMultiTypeViewHolder2 {
    public eeb a;
    public final /* synthetic */ Function0 b;
    public final /* synthetic */ VipOffButtonInfo c;
    public final /* synthetic */ String d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Integer f;
    public final /* synthetic */ boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f4231h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Function0 f4232i;
    public final /* synthetic */ Function0 j;
    public final /* synthetic */ Function0 k;
    public final /* synthetic */ hc l;
    public final /* synthetic */ Function0 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tua(ds5 ds5Var, Function0 function0, VipOffButtonInfo vipOffButtonInfo, String str, int i2, Integer num, boolean z, boolean z2, Function0 function1, Function0 function2, Function0 function3, hc hcVar, Function0 function4) {
        super(ds5Var, 0, R.layout.item_unlock_button_layout);
        this.b = function0;
        this.c = vipOffButtonInfo;
        this.d = str;
        this.e = i2;
        this.f = num;
        this.g = z;
        this.f4231h = z2;
        this.f4232i = function1;
        this.j = function2;
        this.k = function3;
        this.l = hcVar;
        this.m = function4;
    }

    /* JADX WARN: Code duplicated, block: B:202:0x0459  */
    /* JADX WARN: Code duplicated, block: B:207:0x0468  */
    /* JADX WARN: Code duplicated, block: B:222:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:223:0x04de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:224:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:225:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:239:0x0568  */
    /* JADX WARN: Code duplicated, block: B:241:0x056e  */
    /* JADX WARN: Code duplicated, block: B:264:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:273:0x0644 A[Catch: Exception -> 0x0674, TryCatch #3 {Exception -> 0x0674, blocks: (B:271:0x063e, B:273:0x0644, B:276:0x0676), top: B:290:0x063e }] */
    /* JADX WARN: Code duplicated, block: B:276:0x0676 A[Catch: Exception -> 0x0674, TRY_LEAVE, TryCatch #3 {Exception -> 0x0674, blocks: (B:271:0x063e, B:273:0x0644, B:276:0x0676), top: B:290:0x063e }] */
    /* JADX WARN: Code duplicated, block: B:70:0x015a  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, ButtonBean buttonBean) {
        String str;
        eeb eebVar;
        int i2;
        eeb eebVar2;
        AppCompatTextView appCompatTextView;
        TextView textView;
        bt1 bt1Var;
        bt1 bt1Var2;
        bt1 bt1Var3;
        String title;
        String subtitle;
        String subtitle2;
        TextView textView2;
        TextView textView3;
        LinearLayout linearLayout;
        AppCompatTextView appCompatTextView2;
        View view;
        String vipOffDiscountText;
        String title2;
        TextView textView4;
        TextView textView5;
        String vipOffDiscountText2;
        LinearLayout linearLayout2;
        AppCompatTextView appCompatTextView3;
        View view2;
        holder.getClass();
        buttonBean.getClass();
        super.onBindViewHolder(holder, buttonBean);
        Function0 function0 = this.b;
        bua buaVar = function0 != null ? (bua) function0.invoke() : null;
        int type = buttonBean.getType();
        if (type == 1) {
            ((gf5) holder.getDataBinding()).r.setImageResource(R.drawable.icon_unlock_button_ad);
            b(holder, buttonBean);
            return;
        }
        boolean z = this.g;
        if (type != 2) {
            if (type != 4) {
                return;
            }
            ((gf5) holder.getDataBinding()).t.setText(buttonBean.getTitle());
            ((gf5) holder.getDataBinding()).t.setTextColor(ji1.g(R.color.color_white90));
            if (buttonBean.getHighlight()) {
                ((gf5) holder.getDataBinding()).d.setBackgroundResource(R.drawable.bg_e52e2e_corner_4);
            } else if (z) {
                ((gf5) holder.getDataBinding()).d.setBackgroundResource(R.drawable.bg_white90_stroke_corner_4);
            } else {
                ((gf5) holder.getDataBinding()).d.setBackgroundResource(R.drawable.bg_white10_corner_4);
            }
            ((gf5) holder.getDataBinding()).t.setTextSize(16.0f);
            AppCompatTextView appCompatTextView4 = ((gf5) holder.getDataBinding()).t;
            appCompatTextView4.getClass();
            try {
                r34.H(appCompatTextView4, goa.e(8.0f), goa.e(16.0f));
            } catch (Exception e) {
                yz0.p("UnlockUIHelper.setTextViewAutoSize error=", e);
            }
            AppCompatTextView appCompatTextView5 = ((gf5) holder.getDataBinding()).s;
            appCompatTextView5.getClass();
            appCompatTextView5.setVisibility(8);
            ImageView imageView = ((gf5) holder.getDataBinding()).r;
            imageView.getClass();
            imageView.setVisibility(8);
            goa.n(this.j, ((gf5) holder.getDataBinding()).d);
            return;
        }
        int i3 = this.e;
        String str2 = this.d;
        VipOffButtonInfo vipOffButtonInfo = this.c;
        if (vipOffButtonInfo == null || (vipOffDiscountText = vipOffButtonInfo.getVipOffDiscountText()) == null || vipOffDiscountText.length() <= 0) {
            try {
                if (str2 == null || str2.length() == 0) {
                    if (buaVar != null) {
                        long j = buaVar.b;
                        if (buaVar.a == 2) {
                            if (this.a == null) {
                                ViewStub viewStub = (ViewStub) ((gf5) holder.getDataBinding()).u.a;
                                View viewInflate = viewStub != null ? viewStub.inflate() : null;
                                if (viewInflate != null) {
                                    this.a = (eeb) z02.a(viewInflate);
                                }
                            }
                            eeb eebVar3 = this.a;
                            if (eebVar3 != null) {
                                TextView textView6 = eebVar3.s;
                                textView6.getClass();
                                textView6.setVisibility(0);
                                eeb eebVar4 = this.a;
                                eebVar4.getClass();
                                eebVar4.s.setText(buaVar.c);
                                long jElapsedRealtime = (j - SystemClock.elapsedRealtime()) / 1000;
                                str = "-F_P-";
                                if (jElapsedRealtime < 0) {
                                    jElapsedRealtime = 0;
                                }
                                eeb eebVar5 = this.a;
                                if (jElapsedRealtime <= 0) {
                                    eebVar5.getClass();
                                    AppCompatTextView appCompatTextView6 = eebVar5.r;
                                    appCompatTextView6.getClass();
                                    appCompatTextView6.setVisibility(8);
                                    eeb eebVar6 = this.a;
                                    eebVar6.getClass();
                                    View view3 = eebVar6.t;
                                    view3.getClass();
                                    view3.setVisibility(8);
                                } else {
                                    eebVar5.getClass();
                                    AppCompatTextView appCompatTextView7 = eebVar5.r;
                                    appCompatTextView7.getClass();
                                    appCompatTextView7.setVisibility(0);
                                    eeb eebVar7 = this.a;
                                    eebVar7.getClass();
                                    View view4 = eebVar7.t;
                                    view4.getClass();
                                    view4.setVisibility(0);
                                    eeb eebVar8 = this.a;
                                    eebVar8.getClass();
                                    AppCompatTextView appCompatTextView8 = eebVar8.r;
                                    appCompatTextView8.getClass();
                                    Context context = appCompatTextView8.getContext();
                                    AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
                                    if (appCompatActivity != null) {
                                        Object tag = appCompatTextView8.getTag(R.id.key_tag_one);
                                        jc7 jc7Var = tag instanceof jc7 ? (jc7) tag : null;
                                        long jElapsedRealtime2 = (j - SystemClock.elapsedRealtime()) / 1000;
                                        if (jElapsedRealtime2 < 0) {
                                            jElapsedRealtime2 = 0;
                                        }
                                        appCompatTextView8.setText(mq5.f(jElapsedRealtime2));
                                        if (jc7Var != null) {
                                            ab6 ab6Var = ct1.a;
                                            if (ab6Var.B().containsKey(1000)) {
                                                Object obj = ab6Var.B().get(1000);
                                                obj.getClass();
                                                bt1Var3 = (bt1) obj;
                                            } else {
                                                bt1Var3 = new bt1(1000);
                                                ab6Var.B().put(1000, bt1Var3);
                                            }
                                            bt1Var3.d(jc7Var);
                                        }
                                        ec ecVar = new ec(3, buaVar, appCompatTextView8);
                                        if (appCompatTextView8.isAttachedToWindow()) {
                                            appCompatTextView8.addOnAttachStateChangeListener(new mq7(1, appCompatTextView8));
                                        } else {
                                            Object tag2 = appCompatTextView8.getTag(R.id.key_tag_one);
                                            jc7 jc7Var2 = tag2 instanceof jc7 ? (jc7) tag2 : null;
                                            if (jc7Var2 != null) {
                                                appCompatTextView8.setTag(R.id.key_tag_one, null);
                                                ab6 ab6Var2 = ct1.a;
                                                if (ab6Var2.B().containsKey(1000)) {
                                                    Object obj2 = ab6Var2.B().get(1000);
                                                    obj2.getClass();
                                                    bt1Var2 = (bt1) obj2;
                                                } else {
                                                    bt1Var2 = new bt1(1000);
                                                    ab6Var2.B().put(1000, bt1Var2);
                                                }
                                                bt1Var2.d(jc7Var2);
                                            }
                                        }
                                        appCompatTextView8.setTag(R.id.key_tag_one, ecVar);
                                        ab6 ab6Var3 = ct1.a;
                                        if (ab6Var3.B().containsKey(1000)) {
                                            Object obj3 = ab6Var3.B().get(1000);
                                            obj3.getClass();
                                            bt1Var = (bt1) obj3;
                                        } else {
                                            bt1Var = new bt1(1000);
                                            ab6Var3.B().put(1000, bt1Var);
                                        }
                                        bt1Var.b(appCompatActivity, 0L, ecVar);
                                    }
                                }
                            }
                        } else {
                            str = "-F_P-";
                            eebVar = this.a;
                            if (eebVar != null || (textView = eebVar.s) == null) {
                                i2 = 8;
                            } else {
                                i2 = 8;
                                textView.setVisibility(8);
                            }
                            eebVar2 = this.a;
                            if (eebVar2 != null && (appCompatTextView = eebVar2.r) != null) {
                                appCompatTextView.setVisibility(i2);
                            }
                        }
                    } else {
                        str = "-F_P-";
                        eebVar = this.a;
                        if (eebVar != null) {
                            i2 = 8;
                        } else {
                            i2 = 8;
                        }
                        eebVar2 = this.a;
                        if (eebVar2 != null) {
                            appCompatTextView.setVisibility(i2);
                        }
                    }
                    AppCompatTextView appCompatTextView9 = ((gf5) holder.getDataBinding()).t;
                    title = (buttonBean.getBalancePriceSwitch() == 1 && StringsKt.M(buttonBean.getTitle(), str, false)) ? d.u(buttonBean.getTitle(), str, String.valueOf(i3), false) : buttonBean.getTitle();
                    appCompatTextView9.setText(title);
                    ((gf5) holder.getDataBinding()).t.setTextColor(ji1.g(R.color.color_white90));
                    if (buttonBean.getHighlight()) {
                        ((gf5) holder.getDataBinding()).d.setBackgroundResource(R.drawable.bg_e52e2e_corner_4);
                        ((gf5) holder.getDataBinding()).s.setTextColor(ji1.g(R.color.color_white70));
                    } else {
                        if (z) {
                            ((gf5) holder.getDataBinding()).d.setBackgroundResource(R.drawable.bg_white90_stroke_corner_4);
                        } else {
                            ((gf5) holder.getDataBinding()).d.setBackgroundResource(R.drawable.bg_white10_corner_4);
                        }
                        ((gf5) holder.getDataBinding()).s.setTextColor(ji1.g(R.color.color_white70));
                    }
                    if (buaVar == null && buaVar.a == 2 && buttonBean.getBalancePriceSwitch() == 1) {
                        ((gf5) holder.getDataBinding()).t.setTextSize(14.0f);
                        AppCompatTextView appCompatTextView10 = ((gf5) holder.getDataBinding()).t;
                        appCompatTextView10.getClass();
                        try {
                            r34.H(appCompatTextView10, goa.e(8.0f), goa.e(14.0f));
                        } catch (Exception e2) {
                            yz0.p("UnlockUIHelper.setTextViewAutoSize error=", e2);
                        }
                        AppCompatTextView appCompatTextView11 = ((gf5) holder.getDataBinding()).s;
                        appCompatTextView11.getClass();
                        appCompatTextView11.setVisibility(0);
                        AppCompatTextView appCompatTextView12 = ((gf5) holder.getDataBinding()).s;
                        appCompatTextView12.getClass();
                        w34.k(appCompatTextView12, new l7a(buaVar, 8));
                    } else {
                        subtitle = buttonBean.getSubtitle();
                        if (subtitle != null || subtitle.length() == 0) {
                            ((gf5) holder.getDataBinding()).t.setTextSize(16.0f);
                            AppCompatTextView appCompatTextView13 = ((gf5) holder.getDataBinding()).t;
                            appCompatTextView13.getClass();
                            try {
                                r34.H(appCompatTextView13, goa.e(8.0f), goa.e(16.0f));
                            } catch (Exception e3) {
                                yz0.p("UnlockUIHelper.setTextViewAutoSize error=", e3);
                            }
                            AppCompatTextView appCompatTextView14 = ((gf5) holder.getDataBinding()).s;
                            appCompatTextView14.getClass();
                            appCompatTextView14.setVisibility(8);
                        } else {
                            l lVar = xxa.a;
                            if (lVar.n0()) {
                                ((gf5) holder.getDataBinding()).t.setTextSize(16.0f);
                                AppCompatTextView appCompatTextView15 = ((gf5) holder.getDataBinding()).t;
                                appCompatTextView15.getClass();
                                r34.H(appCompatTextView15, goa.e(8.0f), goa.e(16.0f));
                                AppCompatTextView appCompatTextView16 = ((gf5) holder.getDataBinding()).s;
                                appCompatTextView16.getClass();
                                appCompatTextView16.setVisibility(8);
                            } else {
                                ((gf5) holder.getDataBinding()).t.setTextSize(14.0f);
                                AppCompatTextView appCompatTextView17 = ((gf5) holder.getDataBinding()).t;
                                appCompatTextView17.getClass();
                                try {
                                    r34.H(appCompatTextView17, goa.e(8.0f), goa.e(14.0f));
                                } catch (Exception e4) {
                                    yz0.p("UnlockUIHelper.setTextViewAutoSize error=", e4);
                                }
                                AppCompatTextView appCompatTextView18 = ((gf5) holder.getDataBinding()).s;
                                appCompatTextView18.getClass();
                                appCompatTextView18.setVisibility(0);
                                AppCompatTextView appCompatTextView19 = ((gf5) holder.getDataBinding()).s;
                                if (buttonBean.getBalancePriceSwitch() == 1 && StringsKt.M(buttonBean.getSubtitle(), str, false)) {
                                    subtitle2 = d.u(buttonBean.getSubtitle(), str, this.f4231h ? String.valueOf(lVar.j()) : String.valueOf(lVar.y()), false);
                                } else {
                                    subtitle2 = buttonBean.getSubtitle();
                                }
                                appCompatTextView19.setText(subtitle2);
                            }
                        }
                    }
                    ((gf5) holder.getDataBinding()).r.setAlpha(1.0f);
                    if (buttonBean.getIconRes() > 0) {
                        ((gf5) holder.getDataBinding()).r.setImageResource(buttonBean.getIconRes());
                        ImageView imageView2 = ((gf5) holder.getDataBinding()).r;
                        imageView2.getClass();
                        u8b.a(imageView2, Integer.valueOf(goa.e(16.0f)), Integer.valueOf(goa.e(16.0f)));
                    } else {
                        ((gf5) holder.getDataBinding()).r.setImageResource(R.drawable.icon_unlock_button);
                        ImageView imageView3 = ((gf5) holder.getDataBinding()).r;
                        imageView3.getClass();
                        u8b.a(imageView3, Integer.valueOf(goa.e(20.0f)), Integer.valueOf(goa.e(20.0f)));
                    }
                } else {
                    if (this.a == null) {
                        ViewStub viewStub2 = (ViewStub) ((gf5) holder.getDataBinding()).u.a;
                        View viewInflate2 = viewStub2 != null ? viewStub2.inflate() : null;
                        if (viewInflate2 != null) {
                            this.a = (eeb) z02.a(viewInflate2);
                        }
                    }
                    eeb eebVar9 = this.a;
                    if (eebVar9 != null) {
                        TextView textView7 = eebVar9.s;
                        if (textView7 != null) {
                            textView7.setVisibility(0);
                        }
                        eeb eebVar10 = this.a;
                        if (eebVar10 != null && (view = eebVar10.t) != null) {
                            view.setVisibility(8);
                        }
                        eeb eebVar11 = this.a;
                        if (eebVar11 != null && (appCompatTextView2 = eebVar11.r) != null) {
                            appCompatTextView2.setVisibility(8);
                        }
                        eeb eebVar12 = this.a;
                        if (eebVar12 != null && (linearLayout = eebVar12.q) != null) {
                            linearLayout.setBackgroundResource(R.drawable.bg_yellow_r4_unlock_mark);
                        }
                        eeb eebVar13 = this.a;
                        if (eebVar13 != null && (textView3 = eebVar13.s) != null) {
                            textView3.setText(str2);
                        }
                        eeb eebVar14 = this.a;
                        if (eebVar14 != null && (textView2 = eebVar14.s) != null) {
                            textView2.setTextColor(ji1.g(R.color.texticon_black_normal));
                        }
                    }
                }
                if (buttonBean.getIconRes() > 0) {
                    ((gf5) holder.getDataBinding()).r.setImageResource(buttonBean.getIconRes());
                    ImageView imageView4 = ((gf5) holder.getDataBinding()).r;
                    imageView4.getClass();
                    u8b.a(imageView4, Integer.valueOf(goa.e(16.0f)), Integer.valueOf(goa.e(16.0f)));
                } else {
                    ((gf5) holder.getDataBinding()).r.setImageResource(R.drawable.icon_unlock_button);
                    ImageView imageView5 = ((gf5) holder.getDataBinding()).r;
                    imageView5.getClass();
                    u8b.a(imageView5, Integer.valueOf(goa.e(20.0f)), Integer.valueOf(goa.e(20.0f)));
                }
            } catch (Exception e5) {
                e5.printStackTrace();
            }
            str = "-F_P-";
            AppCompatTextView appCompatTextView20 = ((gf5) holder.getDataBinding()).t;
            if (buttonBean.getBalancePriceSwitch() == 1) {
                title = buttonBean.getTitle();
            }
            appCompatTextView20.setText(title);
            ((gf5) holder.getDataBinding()).t.setTextColor(ji1.g(R.color.color_white90));
            if (buttonBean.getHighlight()) {
                ((gf5) holder.getDataBinding()).d.setBackgroundResource(R.drawable.bg_e52e2e_corner_4);
                ((gf5) holder.getDataBinding()).s.setTextColor(ji1.g(R.color.color_white70));
            } else {
                if (z) {
                    ((gf5) holder.getDataBinding()).d.setBackgroundResource(R.drawable.bg_white90_stroke_corner_4);
                } else {
                    ((gf5) holder.getDataBinding()).d.setBackgroundResource(R.drawable.bg_white10_corner_4);
                }
                ((gf5) holder.getDataBinding()).s.setTextColor(ji1.g(R.color.color_white70));
            }
            if (buaVar == null) {
                subtitle = buttonBean.getSubtitle();
                if (subtitle != null) {
                    ((gf5) holder.getDataBinding()).t.setTextSize(16.0f);
                    AppCompatTextView appCompatTextView110 = ((gf5) holder.getDataBinding()).t;
                    appCompatTextView110.getClass();
                    r34.H(appCompatTextView110, goa.e(8.0f), goa.e(16.0f));
                    AppCompatTextView appCompatTextView111 = ((gf5) holder.getDataBinding()).s;
                    appCompatTextView111.getClass();
                    appCompatTextView111.setVisibility(8);
                } else {
                    ((gf5) holder.getDataBinding()).t.setTextSize(16.0f);
                    AppCompatTextView appCompatTextView112 = ((gf5) holder.getDataBinding()).t;
                    appCompatTextView112.getClass();
                    r34.H(appCompatTextView112, goa.e(8.0f), goa.e(16.0f));
                    AppCompatTextView appCompatTextView113 = ((gf5) holder.getDataBinding()).s;
                    appCompatTextView113.getClass();
                    appCompatTextView113.setVisibility(8);
                }
            } else {
                subtitle = buttonBean.getSubtitle();
                if (subtitle != null) {
                    ((gf5) holder.getDataBinding()).t.setTextSize(16.0f);
                    AppCompatTextView appCompatTextView114 = ((gf5) holder.getDataBinding()).t;
                    appCompatTextView114.getClass();
                    r34.H(appCompatTextView114, goa.e(8.0f), goa.e(16.0f));
                    AppCompatTextView appCompatTextView115 = ((gf5) holder.getDataBinding()).s;
                    appCompatTextView115.getClass();
                    appCompatTextView115.setVisibility(8);
                } else {
                    ((gf5) holder.getDataBinding()).t.setTextSize(16.0f);
                    AppCompatTextView appCompatTextView116 = ((gf5) holder.getDataBinding()).t;
                    appCompatTextView116.getClass();
                    r34.H(appCompatTextView116, goa.e(8.0f), goa.e(16.0f));
                    AppCompatTextView appCompatTextView117 = ((gf5) holder.getDataBinding()).s;
                    appCompatTextView117.getClass();
                    appCompatTextView117.setVisibility(8);
                }
            }
            ((gf5) holder.getDataBinding()).r.setAlpha(1.0f);
        } else {
            if (this.a == null) {
                ViewStub viewStub3 = (ViewStub) ((gf5) holder.getDataBinding()).u.a;
                View viewInflate3 = viewStub3 != null ? viewStub3.inflate() : null;
                if (viewInflate3 != null) {
                    this.a = (eeb) z02.a(viewInflate3);
                }
            }
            eeb eebVar15 = this.a;
            if (eebVar15 != null) {
                TextView textView8 = eebVar15.s;
                if (textView8 != null) {
                    textView8.setVisibility(0);
                }
                eeb eebVar16 = this.a;
                if (eebVar16 != null && (view2 = eebVar16.t) != null) {
                    view2.setVisibility(8);
                }
                eeb eebVar17 = this.a;
                if (eebVar17 != null && (appCompatTextView3 = eebVar17.r) != null) {
                    appCompatTextView3.setVisibility(8);
                }
                eeb eebVar18 = this.a;
                if (eebVar18 != null && (linearLayout2 = eebVar18.q) != null) {
                    linearLayout2.setBackgroundResource(R.drawable.bg_yellow_r4_unlock_mark);
                }
                eeb eebVar19 = this.a;
                if (eebVar19 != null && (textView5 = eebVar19.s) != null) {
                    if (str2 == null) {
                        vipOffDiscountText2 = vipOffButtonInfo.getVipOffDiscountText();
                    } else {
                        vipOffDiscountText2 = str2.length() > 0 ? str2 : null;
                        if (vipOffDiscountText2 == null) {
                            vipOffDiscountText2 = vipOffButtonInfo.getVipOffDiscountText();
                        }
                    }
                    textView5.setText(vipOffDiscountText2);
                }
                eeb eebVar20 = this.a;
                if (eebVar20 != null && (textView4 = eebVar20.s) != null) {
                    textView4.setTextColor(ji1.g(R.color.texticon_black_normal));
                }
            }
            if (buttonBean.getHighlight()) {
                ((gf5) holder.getDataBinding()).d.setBackgroundResource(R.drawable.bg_e52e2e_corner_4);
            } else {
                ((gf5) holder.getDataBinding()).d.setBackgroundResource(R.drawable.bg_white90_stroke_corner_4);
            }
            ((gf5) holder.getDataBinding()).r.setImageResource(R.drawable.icon_coins_16);
            ImageView imageView6 = ((gf5) holder.getDataBinding()).r;
            imageView6.getClass();
            u8b.a(imageView6, Integer.valueOf(goa.e(16.0f)), Integer.valueOf(goa.e(16.0f)));
            ((gf5) holder.getDataBinding()).t.setTextColor(ji1.g(R.color.white_white_2));
            ((gf5) holder.getDataBinding()).s.setTextColor(ji1.g(R.color.texticon_secondary));
            AppCompatTextView appCompatTextView21 = ((gf5) holder.getDataBinding()).t;
            String title3 = vipOffButtonInfo.getTitle();
            String strU = "";
            if (title3 == null || !StringsKt.M(title3, "-F_P-", false)) {
                title2 = vipOffButtonInfo.getTitle();
                if (title2 == null) {
                    title2 = "";
                }
            } else {
                title2 = d.u(vipOffButtonInfo.getTitle(), "-F_P-", String.valueOf(i3), false);
            }
            appCompatTextView21.setText(title2);
            String subTitle = vipOffButtonInfo.getSubTitle();
            if (subTitle == null || !StringsKt.M(subTitle, "-F_P-", false)) {
                String subTitle2 = vipOffButtonInfo.getSubTitle();
                if (subTitle2 != null) {
                    strU = subTitle2;
                }
            } else {
                strU = d.u(vipOffButtonInfo.getSubTitle(), "-F_P-", String.valueOf(this.f), false);
            }
            if (strU.length() > 0) {
                AppCompatTextView appCompatTextView22 = ((gf5) holder.getDataBinding()).s;
                appCompatTextView22.getClass();
                v23 v23Var = new v23();
                v23Var.a(strU, new s8a(29));
                Unit unit = Unit.a;
                appCompatTextView22.setText(v23Var.a);
            } else {
                AppCompatTextView appCompatTextView23 = ((gf5) holder.getDataBinding()).s;
                appCompatTextView23.getClass();
                appCompatTextView23.setVisibility(8);
            }
        }
        goa.n(this.f4232i, ((gf5) holder.getDataBinding()).d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(QuickMultiTypeViewHolder2.Holder holder, ButtonBean buttonBean) {
        AdvUnlockEntity advUnlockEntity = (AdvUnlockEntity) this.k.invoke();
        if (advUnlockEntity != null) {
            AppCompatTextView appCompatTextView = ((gf5) holder.getDataBinding()).t;
            appCompatTextView.getClass();
            AppCompatTextView appCompatTextView2 = ((gf5) holder.getDataBinding()).s;
            appCompatTextView2.getClass();
            boolean zB = this.l.b(advUnlockEntity, appCompatTextView, appCompatTextView2);
            boolean z = this.g;
            if (zB) {
                ((gf5) holder.getDataBinding()).r.setAlpha(0.3f);
                ((gf5) holder.getDataBinding()).t.setTextColor(ji1.g(R.color.color_white30));
                ((gf5) holder.getDataBinding()).s.setTextColor(ji1.g(R.color.color_white30));
                if (z) {
                    ((gf5) holder.getDataBinding()).d.setBackgroundResource(R.drawable.bg_292929_corner_4);
                } else {
                    ((gf5) holder.getDataBinding()).d.setBackgroundResource(R.drawable.bg_white10_corner_4);
                }
                ((gf5) holder.getDataBinding()).d.setOnClickListener(null);
                return;
            }
            ((gf5) holder.getDataBinding()).r.setAlpha(1.0f);
            ((gf5) holder.getDataBinding()).t.setTextColor(ji1.g(R.color.color_white90));
            if (buttonBean.getHighlight()) {
                ((gf5) holder.getDataBinding()).d.setBackgroundResource(R.drawable.bg_e52e2e_corner_4);
                ((gf5) holder.getDataBinding()).s.setTextColor(ji1.g(R.color.color_white70));
            } else {
                if (z) {
                    ((gf5) holder.getDataBinding()).d.setBackgroundResource(R.drawable.bg_white90_stroke_corner_4);
                } else {
                    ((gf5) holder.getDataBinding()).d.setBackgroundResource(R.drawable.bg_white10_corner_4);
                }
                ((gf5) holder.getDataBinding()).s.setTextColor(ji1.g(R.color.color_white70));
            }
            goa.n(this.m, ((gf5) holder.getDataBinding()).d);
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj, List list) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        ButtonBean buttonBean = (ButtonBean) obj;
        holder.getClass();
        buttonBean.getClass();
        list.getClass();
        if (list.isEmpty()) {
            super.onBindViewHolder(holder, buttonBean, list);
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.b(it.next(), 1) && buttonBean.getType() == 1) {
                b(holder, buttonBean);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        AppCompatTextView appCompatTextView = ((gf5) holderOnCreateViewHolder.getDataBinding()).s;
        appCompatTextView.getClass();
        w34.P(appCompatTextView, null);
        return holderOnCreateViewHolder;
    }
}
