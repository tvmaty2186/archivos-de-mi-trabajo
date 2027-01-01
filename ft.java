package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.appchannel.AppChannelActivity;
import com.newleaf.app.android.victor.appchannel.AppDescImageDetailView;
import com.newleaf.app.android.victor.appchannel.AppInfoBean;
import com.newleaf.app.android.victor.view.ObservableScrollView;
import java.util.Arrays;
import java.util.Locale;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ft implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ AppChannelActivity b;

    public /* synthetic */ ft(AppChannelActivity appChannelActivity, int i2) {
        this.a = i2;
        this.b = appChannelActivity;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AppInfoBean.AppLinkBean.AndroidBean android2;
        String open;
        int i2 = this.a;
        String str = "";
        AppChannelActivity appChannelActivity = this.b;
        switch (i2) {
            case 0:
                AppInfoBean appInfoBean = (AppInfoBean) obj;
                int i3 = AppChannelActivity.L;
                appChannelActivity.E = appInfoBean.getApp_id();
                AppInfoBean.AppLinkBean app_link = appInfoBean.getApp_link();
                if (app_link != null && (android2 = app_link.getAndroid()) != null && (open = android2.getOpen()) != null) {
                    str = open;
                }
                appChannelActivity.I = str;
                appChannelActivity.G = appInfoBean.getApp_name();
                Set set = x94.a;
                String app_bg = appInfoBean.getApp_bg();
                ImageView imageView = ((m6) appChannelActivity.C()).y;
                imageView.getClass();
                x94.m(app_bg, imageView, z69.a(0.0f), Integer.valueOf(R.color.black), null, null, null, new Pair(Integer.valueOf(z69.i()), Integer.valueOf(z69.a(500.0f))), false, false, false, null, 16240);
                String app_logo = appInfoBean.getApp_logo();
                ImageView imageView2 = ((m6) appChannelActivity.C()).u;
                imageView2.getClass();
                x94.m(app_logo, imageView2, z69.a(26.0f), Integer.valueOf(R.drawable.img_place_width90_height90_corner10), null, null, null, new Pair(Integer.valueOf(z69.a(90.0f)), Integer.valueOf(z69.a(90.0f))), false, false, false, null, 16240);
                ((m6) appChannelActivity.C()).u.setContentDescription(appInfoBean.getApp_name());
                ((m6) appChannelActivity.C()).J.setText(appInfoBean.getApp_name());
                RecyclerView recyclerView = ((m6) appChannelActivity.C()).D;
                recyclerView.getClass();
                recyclerView.setVisibility(appInfoBean.is_hide_reward_list() != 1 ? 0 : 8);
                if (appInfoBean.is_show_reward() == 1) {
                    ConstraintLayout constraintLayout = ((m6) appChannelActivity.C()).r;
                    constraintLayout.getClass();
                    constraintLayout.setVisibility(0);
                    TextView textView = ((m6) appChannelActivity.C()).U;
                    textView.getClass();
                    textView.setVisibility(8);
                } else {
                    ConstraintLayout constraintLayout2 = ((m6) appChannelActivity.C()).r;
                    constraintLayout2.getClass();
                    constraintLayout2.setVisibility(8);
                    TextView textView2 = ((m6) appChannelActivity.C()).U;
                    textView2.getClass();
                    textView2.setVisibility(0);
                }
                if (!appInfoBean.getTask_list().isEmpty()) {
                    appChannelActivity.J = appInfoBean.getTask_list().get(0).getDay();
                    ((m6) appChannelActivity.C()).w.setImageResource(xxa.a.n0() ? R.drawable.icon_bonus_16 : R.drawable.icon_new_coin_24);
                    TextView textView3 = ((m6) appChannelActivity.C()).e0;
                    Locale locale = Locale.ENGLISH;
                    String string = appChannelActivity.getString(R.string.bonus_total);
                    string.getClass();
                    AppInfoBean.TaskDetailBean taskDetailBean = (AppInfoBean.TaskDetailBean) CollectionsKt.R(0, appInfoBean.getTask_list());
                    textView3.setText(String.format(locale, string, Arrays.copyOf(new Object[]{String.valueOf(taskDetailBean != null ? taskDetailBean.getTotal_bonus() : 0)}, 1)));
                    ((m6) appChannelActivity.C()).X.setText(appInfoBean.getTask_list().get(0).getTask_name());
                    if (ji1.c(appChannelActivity.I) || appInfoBean.getTask_list().get(0).getButton_status() == 1) {
                        int button_status = appInfoBean.getTask_list().get(0).getButton_status();
                        if (button_status == 0) {
                            ((m6) appChannelActivity.C()).d0.setEnabled(true);
                            ((m6) appChannelActivity.C()).d0.setText(appChannelActivity.getString(R.string.app_open_now));
                        } else if (button_status == 1) {
                            ((m6) appChannelActivity.C()).d0.setEnabled(true);
                            ((m6) appChannelActivity.C()).d0.setText(appChannelActivity.getString(R.string.claim_the_bonus));
                        } else if (button_status == 2) {
                            if (appChannelActivity.J == appInfoBean.getTask_list().get(0).getReward_list().size()) {
                                ((m6) appChannelActivity.C()).d0.setEnabled(true);
                                ((m6) appChannelActivity.C()).d0.setText(appChannelActivity.getString(R.string.app_open_now));
                            } else {
                                ((m6) appChannelActivity.C()).d0.setEnabled(false);
                                ((m6) appChannelActivity.C()).d0.setText(appChannelActivity.getString(R.string.app_come_back_tomorrow));
                            }
                        }
                    } else {
                        ((m6) appChannelActivity.C()).d0.setEnabled(true);
                        ((m6) appChannelActivity.C()).d0.setText(appChannelActivity.getString(R.string.download_now));
                    }
                }
                ((m6) appChannelActivity.C()).I.setText(appInfoBean.getApp_desc());
                ((m6) appChannelActivity.C()).L.setText(appInfoBean.getApp_cate());
                ((m6) appChannelActivity.C()).W.setText(appInfoBean.getApp_rating());
                ((m6) appChannelActivity.C()).c0.setText(appInfoBean.getApp_size());
                ((m6) appChannelActivity.C()).P.setText(appInfoBean.getApp_net());
                ((m6) appChannelActivity.C()).a0.setText(appInfoBean.getApp_seller());
                if (!appInfoBean.getApp_lang().isEmpty()) {
                    if (appInfoBean.getApp_lang().size() == 1) {
                        ((m6) appChannelActivity.C()).R.setText(String.valueOf(appInfoBean.getApp_lang().get(0)));
                    } else if (appInfoBean.getApp_lang().size() == 2) {
                        ((m6) appChannelActivity.C()).R.setText(((Object) appInfoBean.getApp_lang().get(0)) + "," + ((Object) appInfoBean.getApp_lang().get(1)));
                    } else {
                        TextView textView4 = ((m6) appChannelActivity.C()).R;
                        String str2 = appInfoBean.getApp_lang().get(0);
                        textView4.setText(((Object) str2) + " and " + (appInfoBean.getApp_lang().size() - 1) + " more");
                    }
                }
                break;
            case 1:
                Integer num = (Integer) obj;
                int i4 = AppChannelActivity.L;
                if (num != null && num.intValue() == 1) {
                    ((m6) appChannelActivity.C()).z.k();
                } else if (num != null && num.intValue() == -1) {
                    ((m6) appChannelActivity.C()).z.f();
                } else if (num != null && num.intValue() == 4) {
                    ObservableScrollView observableScrollView = ((m6) appChannelActivity.C()).F;
                    observableScrollView.getClass();
                    observableScrollView.setVisibility(8);
                    ConstraintLayout constraintLayout3 = ((m6) appChannelActivity.C()).q;
                    constraintLayout3.getClass();
                    constraintLayout3.setVisibility(8);
                    View view = ((m6) appChannelActivity.C()).f0;
                    view.getClass();
                    view.setVisibility(8);
                    ((m6) appChannelActivity.C()).z.h();
                } else if (num != null && num.intValue() == 11) {
                    ((m6) appChannelActivity.C()).z.i();
                }
                break;
            case 2:
                vd7 vd7Var = (vd7) obj;
                int i5 = AppChannelActivity.L;
                vd7Var.getClass();
                AppDescImageDetailView appDescImageDetailView = ((m6) appChannelActivity.C()).t;
                appDescImageDetailView.getClass();
                if (appDescImageDetailView.getVisibility() == 0) {
                    AppDescImageDetailView appDescImageDetailView2 = ((m6) appChannelActivity.C()).t;
                    appDescImageDetailView2.c(appDescImageDetailView2);
                } else {
                    vd7Var.f(false);
                    appChannelActivity.getOnBackPressedDispatcher().d();
                    vd7Var.f(true);
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i6 = AppChannelActivity.L;
                ((m6) appChannelActivity.C()).d0.setText(zBooleanValue ? "" : appChannelActivity.getString(R.string.claim_the_bonus));
                ProgressBar progressBar = ((m6) appChannelActivity.C()).A;
                progressBar.getClass();
                progressBar.setVisibility(zBooleanValue ? 0 : 8);
                ((m6) appChannelActivity.C()).A.setContentDescription(ji1.o(R.string.description_episode_progress_bar));
                break;
        }
        return Unit.a;
    }
}
