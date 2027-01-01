package com.newleaf.app.android.victor.webReward.fragment;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.JumpValue;
import com.newleaf.app.android.victor.common.WebActivity;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.config.WebPageConfig;
import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.login.LoginNewActivity;
import com.newleaf.app.android.victor.profile.mylist.MyListActivity;
import com.newleaf.app.android.victor.profile.store.StoreActivity;
import com.newleaf.app.android.victor.profile.wallet.WalletActivity;
import com.newleaf.app.android.victor.rewards.BindEmailActivity;
import defpackage.ca;
import defpackage.ds5;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.p2b;
import defpackage.rea;
import defpackage.t57;
import defpackage.xj6;
import defpackage.yk5;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ WebFragment2 b;

    public /* synthetic */ a(WebFragment2 webFragment2, int i2) {
        this.a = i2;
        this.b = webFragment2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [T, java.lang.String] */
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
        String pageName;
        String pageName2;
        String pageName3;
        String pageName4;
        ds5 ds5Var;
        switch (this.a) {
            case 0:
                yk5 yk5Var = (yk5) obj;
                Regex regex = WebFragment2.M;
                WebFragment2 webFragment2 = this.b;
                FragmentActivity activity = webFragment2.getActivity();
                if (activity != null) {
                    int i2 = yk5Var.a;
                    Integer num = yk5Var.g;
                    JumpValue jumpValue = yk5Var.f4639h;
                    ?? r6 = yk5Var.b;
                    if (i2 == 100) {
                        if (r6 != 0) {
                            try {
                                if (r6.length() != 0 && num != null) {
                                    webFragment2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(r6)));
                                    webFragment2.j = new Pair(num, Long.valueOf(SystemClock.elapsedRealtime()));
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                        break;
                    } else if (i2 == 104) {
                        try {
                            if (ji1.c("com.whatsapp")) {
                                webFragment2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("whatsapp://send?phone=" + yk5Var.e + "&text=" + yk5Var.f)));
                            } else {
                                String string = webFragment2.getString(R.string.whatsapp_uninstall_tips);
                                string.getClass();
                                lt8.a.c1("main_scene", (3 & 2) != 0 ? "earn_rewards" : "discover", string);
                                rea.j(string);
                            }
                        } catch (Exception unused) {
                            String string2 = webFragment2.getString(R.string.whatsapp_uninstall_tips);
                            string2.getClass();
                            lt8.a.c1("main_scene", (3 & 2) != 0 ? "earn_rewards" : "discover", string2);
                            rea.j(string2);
                        }
                        break;
                    } else {
                        String str = "";
                        if (i2 != 105) {
                            switch (i2) {
                                case 1:
                                    ca caVar = webFragment2.D;
                                    int i3 = LoginNewActivity.L;
                                    WebPageParams webPageParams = webFragment2.l;
                                    if (webPageParams != null && (pageName2 = webPageParams.getPageName()) != null) {
                                        str = pageName2;
                                    }
                                    caVar.b(t57.j(activity, str, "earn_rewards"));
                                    break;
                                case 2:
                                    ca caVar2 = webFragment2.G;
                                    int i4 = StoreActivity.E;
                                    WebPageParams webPageParams2 = webFragment2.l;
                                    if (webPageParams2 != null && (pageName3 = webPageParams2.getPageName()) != null) {
                                        str = pageName3;
                                    }
                                    Intent intent = new Intent(activity, (Class<?>) StoreActivity.class);
                                    intent.putExtra("_pre_page_name", str);
                                    intent.putExtra("orderSrc", "main_scene_shop");
                                    caVar2.b(intent);
                                    break;
                                case 3:
                                    ca caVar3 = webFragment2.F;
                                    int i5 = WebActivity.R;
                                    WebPageConfig webPageConfig = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
                                    webPageConfig.setPageUrl(r6);
                                    Unit unit = Unit.a;
                                    Intent intent2 = new Intent(activity, (Class<?>) WebActivity.class);
                                    intent2.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig);
                                    caVar3.b(intent2);
                                    break;
                                case 4:
                                    ca caVar4 = webFragment2.I;
                                    int i6 = MyListActivity.E;
                                    WebPageParams webPageParams3 = webFragment2.l;
                                    if (webPageParams3 == null || (pageName4 = webPageParams3.getPageName()) == null) {
                                        pageName4 = "";
                                    }
                                    Intent intent3 = new Intent(activity, (Class<?>) MyListActivity.class);
                                    intent3.putExtra("_pre_page_name", pageName4);
                                    intent3.putExtra("switch_channel", "");
                                    caVar4.b(intent3);
                                    break;
                                case 5:
                                case 9:
                                    Context context = webFragment2.getContext();
                                    if (context != null) {
                                        boolean z = MainActivity.P;
                                        xj6.o(context, new p2b(22));
                                    }
                                    break;
                                case 6:
                                case 10:
                                    Context context2 = webFragment2.getContext();
                                    if (context2 != null) {
                                        boolean z2 = MainActivity.P;
                                        xj6.o(context2, new p2b(23));
                                    }
                                    break;
                                case 7:
                                    ca caVar5 = webFragment2.H;
                                    int i7 = BindEmailActivity.G;
                                    boolean z3 = yk5Var.c;
                                    String str2 = yk5Var.d;
                                    str = str2 != null ? str2 : "";
                                    Intent intent4 = new Intent(activity, (Class<?>) BindEmailActivity.class);
                                    intent4.putExtra("data", z3);
                                    intent4.putExtra("email", str);
                                    caVar5.b(intent4);
                                    break;
                                case 8:
                                    Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                                    ref$ObjectRef.element = null;
                                    Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                                    ref$ObjectRef2.element = r6;
                                    Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
                                    ref$ObjectRef3.element = null;
                                    CharSequence charSequence = (CharSequence) ref$ObjectRef2.element;
                                    if (charSequence == null || charSequence.length() == 0) {
                                        ref$ObjectRef.element = jumpValue != null ? jumpValue.getActivityId() : 0;
                                        ref$ObjectRef2.element = jumpValue != null ? jumpValue.getUrl() : 0;
                                        ref$ObjectRef3.element = jumpValue != null ? jumpValue.getVersion() : 0;
                                    }
                                    CharSequence charSequence2 = (CharSequence) ref$ObjectRef2.element;
                                    if (charSequence2 != null && charSequence2.length() != 0 && (ds5Var = (ds5) webFragment2.getViewLifecycleOwnerLiveData().getValue()) != null) {
                                        ki1.C(b.a(ds5Var), null, null, new WebFragment2$observe$6$1$5(ref$ObjectRef, ref$ObjectRef2, ref$ObjectRef3, ds5Var, webFragment2, activity, yk5Var, null), 3);
                                    }
                                    break;
                            }
                        } else {
                            ca caVar6 = webFragment2.J;
                            int i8 = WalletActivity.F;
                            WebPageParams webPageParams4 = webFragment2.l;
                            if (webPageParams4 != null && (pageName = webPageParams4.getPageName()) != null) {
                                str = pageName;
                            }
                            Intent intent5 = new Intent(activity, (Class<?>) WalletActivity.class);
                            intent5.putExtra("_pre_page_name", str);
                            caVar6.b(intent5);
                        }
                    }
                }
                break;
            default:
                String str3 = (String) obj;
                Regex regex2 = WebFragment2.M;
                str3.getClass();
                WebFragment2 webFragment3 = this.b;
                ki1.C(b.a(webFragment3), null, null, new WebFragment2$initWebView$2$4$2$1(webFragment3, str3, null), 3);
                break;
        }
        return Unit.a;
    }
}
