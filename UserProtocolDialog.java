package com.newleaf.app.android.victor.dialog;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import androidx.appcompat.widget.AppCompatTextView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment;
import com.newleaf.app.android.victor.common.WebActivity;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.config.WebPageConfig;
import com.newleaf.app.android.victor.dialog.UserProtocolDialog;
import com.newleaf.app.android.victor.util.g;
import defpackage.bh7;
import defpackage.goa;
import defpackage.gy1;
import defpackage.ji1;
import defpackage.lg3;
import defpackage.lt8;
import defpackage.ok2;
import defpackage.vm2;
import defpackage.x57;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/dialog/UserProtocolDialog;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMDialogFragment;", "Lvm2;", "Lx57;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UserProtocolDialog extends BaseVMDialogFragment<vm2, x57> {
    public ok2 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f1963h = "discover";

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int k() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int m() {
        return 17;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int n() {
        return -2;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ok2 ok2Var = this.g;
        if (ok2Var != null) {
            ok2Var.invoke();
        }
        this.g = null;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int q() {
        return R.layout.dialog_user_protocol;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int s() {
        return R.style.commonDialog;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int t() {
        return -1;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void u() {
        String string;
        setCancelable(false);
        Bundle arguments = getArguments();
        String str = "discover";
        if (arguments != null && (string = arguments.getString("params_key_from_page", "discover")) != null) {
            str = string;
        }
        this.f1963h = str;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void v() {
        String str = this.f1963h;
        str.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_action", "show");
        linkedHashMap.put("_scene_name", str.equals("discover") ? "main_scene" : "main_play_scene");
        linkedHashMap.put("_page_name", str);
        lt8.a.I("m_custom_event", "privacy_policy_popup", linkedHashMap);
        int iG = ji1.g(R.color.rs_texticon_link_default);
        String string = getString(R.string.user_protocol_content);
        string.getClass();
        String string2 = getString(R.string.user_protocol1);
        string2.getClass();
        String string3 = getString(R.string.user_protocol2);
        string3.getClass();
        String string4 = getString(R.string.user_protocol1);
        string4.getClass();
        final int i2 = 0;
        int iT = StringsKt.T(string, string4, 0, false, 6);
        String string5 = getString(R.string.user_protocol2);
        string5.getClass();
        int iT2 = StringsKt.T(string, string5, 0, false, 6);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getString(R.string.user_protocol_content));
        final int i3 = 1;
        if (iT != -1) {
            final int i4 = 2;
            spannableStringBuilder.setSpan(new lg3(iG, new Function0(this) { // from class: aya
                public final /* synthetic */ UserProtocolDialog b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = i4;
                    UserProtocolDialog userProtocolDialog = this.b;
                    switch (i5) {
                        case 0:
                            String str2 = userProtocolDialog.f1963h;
                            str2.getClass();
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            linkedHashMap2.put("_action", "agree_click");
                            linkedHashMap2.put("_scene_name", str2.equals("discover") ? "main_scene" : "main_play_scene");
                            linkedHashMap2.put("_page_name", str2);
                            lt8.a.I("m_custom_event", "privacy_policy_popup", linkedHashMap2);
                            g gVar = g.a;
                            g.w0();
                            userProtocolDialog.dismiss();
                            break;
                        case 1:
                            String str3 = userProtocolDialog.f1963h;
                            str3.getClass();
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                            linkedHashMap3.put("_action", "read_later_click");
                            linkedHashMap3.put("_scene_name", str3.equals("discover") ? "main_scene" : "main_play_scene");
                            linkedHashMap3.put("_page_name", str3);
                            lt8.a.I("m_custom_event", "privacy_policy_popup", linkedHashMap3);
                            g gVar2 = g.a;
                            g.w0();
                            userProtocolDialog.dismiss();
                            break;
                        case 2:
                            int i6 = WebActivity.R;
                            Context contextRequireContext = userProtocolDialog.requireContext();
                            contextRequireContext.getClass();
                            WebPageConfig webPageConfig = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
                            webPageConfig.setPageTitle(userProtocolDialog.getString(R.string.terms_of_service));
                            webPageConfig.setPageUrl(AppConstants.INSTANCE.getTERMS_SERVICE_URL());
                            Unit unit = Unit.a;
                            Intent intent = new Intent(contextRequireContext, (Class<?>) WebActivity.class);
                            intent.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig);
                            contextRequireContext.startActivity(intent);
                            break;
                        default:
                            int i7 = WebActivity.R;
                            Context contextRequireContext2 = userProtocolDialog.requireContext();
                            contextRequireContext2.getClass();
                            WebPageConfig webPageConfig2 = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
                            webPageConfig2.setPageTitle(userProtocolDialog.getString(R.string.privacy_policy));
                            webPageConfig2.setPageUrl(AppConstants.INSTANCE.getPRIVACY_POLICY_URL());
                            Unit unit2 = Unit.a;
                            Intent intent2 = new Intent(contextRequireContext2, (Class<?>) WebActivity.class);
                            intent2.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig2);
                            contextRequireContext2.startActivity(intent2);
                            break;
                    }
                    return Unit.a;
                }
            }, true), iT, string2.length() + iT, 33);
        }
        if (iT2 != -1) {
            final int i5 = 3;
            spannableStringBuilder.setSpan(new lg3(iG, new Function0(this) { // from class: aya
                public final /* synthetic */ UserProtocolDialog b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i6 = i5;
                    UserProtocolDialog userProtocolDialog = this.b;
                    switch (i6) {
                        case 0:
                            String str2 = userProtocolDialog.f1963h;
                            str2.getClass();
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            linkedHashMap2.put("_action", "agree_click");
                            linkedHashMap2.put("_scene_name", str2.equals("discover") ? "main_scene" : "main_play_scene");
                            linkedHashMap2.put("_page_name", str2);
                            lt8.a.I("m_custom_event", "privacy_policy_popup", linkedHashMap2);
                            g gVar = g.a;
                            g.w0();
                            userProtocolDialog.dismiss();
                            break;
                        case 1:
                            String str3 = userProtocolDialog.f1963h;
                            str3.getClass();
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                            linkedHashMap3.put("_action", "read_later_click");
                            linkedHashMap3.put("_scene_name", str3.equals("discover") ? "main_scene" : "main_play_scene");
                            linkedHashMap3.put("_page_name", str3);
                            lt8.a.I("m_custom_event", "privacy_policy_popup", linkedHashMap3);
                            g gVar2 = g.a;
                            g.w0();
                            userProtocolDialog.dismiss();
                            break;
                        case 2:
                            int i7 = WebActivity.R;
                            Context contextRequireContext = userProtocolDialog.requireContext();
                            contextRequireContext.getClass();
                            WebPageConfig webPageConfig = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
                            webPageConfig.setPageTitle(userProtocolDialog.getString(R.string.terms_of_service));
                            webPageConfig.setPageUrl(AppConstants.INSTANCE.getTERMS_SERVICE_URL());
                            Unit unit = Unit.a;
                            Intent intent = new Intent(contextRequireContext, (Class<?>) WebActivity.class);
                            intent.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig);
                            contextRequireContext.startActivity(intent);
                            break;
                        default:
                            int i8 = WebActivity.R;
                            Context contextRequireContext2 = userProtocolDialog.requireContext();
                            contextRequireContext2.getClass();
                            WebPageConfig webPageConfig2 = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
                            webPageConfig2.setPageTitle(userProtocolDialog.getString(R.string.privacy_policy));
                            webPageConfig2.setPageUrl(AppConstants.INSTANCE.getPRIVACY_POLICY_URL());
                            Unit unit2 = Unit.a;
                            Intent intent2 = new Intent(contextRequireContext2, (Class<?>) WebActivity.class);
                            intent2.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig2);
                            contextRequireContext2.startActivity(intent2);
                            break;
                    }
                    return Unit.a;
                }
            }, true), iT2, string3.length() + iT2, 33);
        }
        AppCompatTextView appCompatTextView = ((vm2) o()).r;
        gy1 gy1Var = gy1.b;
        appCompatTextView.setMovementMethod(bh7.t());
        ((vm2) o()).r.setHighlightColor(0);
        ((vm2) o()).r.setFocusable(false);
        ((vm2) o()).r.setFocusableInTouchMode(false);
        ((vm2) o()).r.setText(spannableStringBuilder);
        goa.n(new Function0(this) { // from class: aya
            public final /* synthetic */ UserProtocolDialog b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i2;
                UserProtocolDialog userProtocolDialog = this.b;
                switch (i6) {
                    case 0:
                        String str2 = userProtocolDialog.f1963h;
                        str2.getClass();
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap2.put("_action", "agree_click");
                        linkedHashMap2.put("_scene_name", str2.equals("discover") ? "main_scene" : "main_play_scene");
                        linkedHashMap2.put("_page_name", str2);
                        lt8.a.I("m_custom_event", "privacy_policy_popup", linkedHashMap2);
                        g gVar = g.a;
                        g.w0();
                        userProtocolDialog.dismiss();
                        break;
                    case 1:
                        String str3 = userProtocolDialog.f1963h;
                        str3.getClass();
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        linkedHashMap3.put("_action", "read_later_click");
                        linkedHashMap3.put("_scene_name", str3.equals("discover") ? "main_scene" : "main_play_scene");
                        linkedHashMap3.put("_page_name", str3);
                        lt8.a.I("m_custom_event", "privacy_policy_popup", linkedHashMap3);
                        g gVar2 = g.a;
                        g.w0();
                        userProtocolDialog.dismiss();
                        break;
                    case 2:
                        int i7 = WebActivity.R;
                        Context contextRequireContext = userProtocolDialog.requireContext();
                        contextRequireContext.getClass();
                        WebPageConfig webPageConfig = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
                        webPageConfig.setPageTitle(userProtocolDialog.getString(R.string.terms_of_service));
                        webPageConfig.setPageUrl(AppConstants.INSTANCE.getTERMS_SERVICE_URL());
                        Unit unit = Unit.a;
                        Intent intent = new Intent(contextRequireContext, (Class<?>) WebActivity.class);
                        intent.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig);
                        contextRequireContext.startActivity(intent);
                        break;
                    default:
                        int i8 = WebActivity.R;
                        Context contextRequireContext2 = userProtocolDialog.requireContext();
                        contextRequireContext2.getClass();
                        WebPageConfig webPageConfig2 = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
                        webPageConfig2.setPageTitle(userProtocolDialog.getString(R.string.privacy_policy));
                        webPageConfig2.setPageUrl(AppConstants.INSTANCE.getPRIVACY_POLICY_URL());
                        Unit unit2 = Unit.a;
                        Intent intent2 = new Intent(contextRequireContext2, (Class<?>) WebActivity.class);
                        intent2.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig2);
                        contextRequireContext2.startActivity(intent2);
                        break;
                }
                return Unit.a;
            }
        }, ((vm2) o()).q);
        goa.n(new Function0(this) { // from class: aya
            public final /* synthetic */ UserProtocolDialog b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i3;
                UserProtocolDialog userProtocolDialog = this.b;
                switch (i6) {
                    case 0:
                        String str2 = userProtocolDialog.f1963h;
                        str2.getClass();
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap2.put("_action", "agree_click");
                        linkedHashMap2.put("_scene_name", str2.equals("discover") ? "main_scene" : "main_play_scene");
                        linkedHashMap2.put("_page_name", str2);
                        lt8.a.I("m_custom_event", "privacy_policy_popup", linkedHashMap2);
                        g gVar = g.a;
                        g.w0();
                        userProtocolDialog.dismiss();
                        break;
                    case 1:
                        String str3 = userProtocolDialog.f1963h;
                        str3.getClass();
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        linkedHashMap3.put("_action", "read_later_click");
                        linkedHashMap3.put("_scene_name", str3.equals("discover") ? "main_scene" : "main_play_scene");
                        linkedHashMap3.put("_page_name", str3);
                        lt8.a.I("m_custom_event", "privacy_policy_popup", linkedHashMap3);
                        g gVar2 = g.a;
                        g.w0();
                        userProtocolDialog.dismiss();
                        break;
                    case 2:
                        int i7 = WebActivity.R;
                        Context contextRequireContext = userProtocolDialog.requireContext();
                        contextRequireContext.getClass();
                        WebPageConfig webPageConfig = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
                        webPageConfig.setPageTitle(userProtocolDialog.getString(R.string.terms_of_service));
                        webPageConfig.setPageUrl(AppConstants.INSTANCE.getTERMS_SERVICE_URL());
                        Unit unit = Unit.a;
                        Intent intent = new Intent(contextRequireContext, (Class<?>) WebActivity.class);
                        intent.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig);
                        contextRequireContext.startActivity(intent);
                        break;
                    default:
                        int i8 = WebActivity.R;
                        Context contextRequireContext2 = userProtocolDialog.requireContext();
                        contextRequireContext2.getClass();
                        WebPageConfig webPageConfig2 = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
                        webPageConfig2.setPageTitle(userProtocolDialog.getString(R.string.privacy_policy));
                        webPageConfig2.setPageUrl(AppConstants.INSTANCE.getPRIVACY_POLICY_URL());
                        Unit unit2 = Unit.a;
                        Intent intent2 = new Intent(contextRequireContext2, (Class<?>) WebActivity.class);
                        intent2.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig2);
                        contextRequireContext2.startActivity(intent2);
                        break;
                }
                return Unit.a;
            }
        }, ((vm2) o()).s);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final Class w() {
        return x57.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final boolean x() {
        return false;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void C() {
    }
}
