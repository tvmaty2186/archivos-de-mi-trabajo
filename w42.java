package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.crazymaple.common.base.AppConfig;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.SimpleBookInfo;
import com.newleaf.app.android.victor.deeplink.b;
import com.newleaf.app.android.victor.deeplink.d;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class w42 extends xe0 {
    public final Context l;
    public final SimpleBookInfo m;
    public final Function1 n;
    public final Lazy o;
    public String p;
    public boolean q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w42(Context context, SimpleBookInfo simpleBookInfo, Function1 function1) {
        super(context);
        context.getClass();
        simpleBookInfo.getClass();
        this.l = context;
        this.m = simpleBookInfo;
        this.n = function1;
        this.o = a.b(new a5(this, 22));
        this.p = "";
    }

    @Override // defpackage.qk2
    public final String b() {
        return "DeeplinkCacheDialog";
    }

    @Override // defpackage.td0, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        boolean z = this.q;
        Function1 function1 = this.n;
        if (!z) {
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
            c cVar = lt8.a;
            c.i0(cVar, "close", "goto_story", "main_scene", cVar.a, qc4.a.toJson(this.m), 32);
        } else if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        b.I.k = null;
        super.dismiss();
    }

    @Override // defpackage.td0
    public final void h() {
        Lazy lazy = this.o;
        n(((dm2) lazy.getValue()).s, ((dm2) lazy.getValue()).q, 60);
    }

    @Override // defpackage.xe0, defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Lazy lazy = this.o;
        dm2 dm2Var = (dm2) lazy.getValue();
        ImageView imageView = dm2Var.s;
        ImageView imageView2 = dm2Var.t;
        imageView.setOnClickListener(new kg(this, 19));
        n(((dm2) lazy.getValue()).s, ((dm2) lazy.getValue()).q, 60);
        TextView textView = dm2Var.w;
        SimpleBookInfo simpleBookInfo = this.m;
        textView.setText(simpleBookInfo.getPop_title());
        dm2Var.u.setText(simpleBookInfo.getPop_copywriting());
        dm2Var.v.setText(simpleBookInfo.getButton_title());
        Integer is_collect = simpleBookInfo.getIs_collect();
        if (is_collect != null && is_collect.intValue() == 1) {
            imageView2.setImageResource(R.drawable.icon_item_video_collect_40);
        } else {
            imageView2.setImageResource(R.drawable.icon_item_video_collect_empty);
        }
        goa.n(new jx1(this, 1), dm2Var.q);
        goa.n(new gr1(3, this, dm2Var), dm2Var.x);
        Set set = x94.a;
        String book_pic = simpleBookInfo.getBook_pic();
        RoundImageView roundImageView = dm2Var.r;
        roundImageView.getClass();
        x94.g(book_pic, roundImageView, Integer.valueOf(R.drawable.icon_poster_default), null, null, new Pair(Integer.valueOf(z69.a(150.0f)), Integer.valueOf(z69.a(200.0f))), false, false, false, new ImageProcessOptions(Integer.valueOf(goa.e(150.0f)), null, null, 6, null), 3992);
        this.p = ji1.j(-1, 90009, -1);
    }

    public final void r(String str) {
        s42 appLinkParams;
        String str2;
        String str3;
        String str4;
        String str5;
        SimpleBookInfo simpleBookInfo = this.m;
        if (simpleBookInfo.getClipboardLinkParams() != null) {
            com.newleaf.app.android.victor.deeplink.a.a(b.I.h(), str, 1, qc4.a.toJson(simpleBookInfo.getClipboardLinkParams()), null, 0L, 0, 56);
            return;
        }
        if (simpleBookInfo.getCustomLinkParams() != null) {
            com.newleaf.app.android.victor.deeplink.a.b(b.I.h(), str);
            return;
        }
        if (simpleBookInfo.getGoogleUacLinkParams() != null) {
            d.d(b.I.j(), str, null, null, 6);
            return;
        }
        String str6 = "";
        if (simpleBookInfo.getDeepLinkParams() == null) {
            if (simpleBookInfo.getApplovinParams() != null) {
                b.I.C(simpleBookInfo.getApplovinParams(), str, -1);
                return;
            }
            if (simpleBookInfo.getAppLinkParams() == null || (appLinkParams = simpleBookInfo.getAppLinkParams()) == null) {
                return;
            }
            c cVar = lt8.a;
            String str7 = appLinkParams.f4092i;
            if (str7 == null) {
                str7 = "";
            }
            String strA = appLinkParams.a();
            String str8 = appLinkParams.c;
            if (str8 == null) {
                str8 = "";
            }
            String str9 = appLinkParams.e;
            if (str9 == null) {
                str9 = "";
            }
            String str10 = appLinkParams.f4091h;
            c.o(cVar, str, str7, strA, str8, str9, str10 != null ? str10 : "", 0L, 0, false, 896);
            return;
        }
        if (str.equals(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE)) {
            s42 deepLinkParams = simpleBookInfo.getDeepLinkParams();
            deepLinkParams.getClass();
            if (TextUtils.equals(deepLinkParams.f4092i, "af")) {
                s42 deepLinkParams2 = simpleBookInfo.getDeepLinkParams();
                deepLinkParams2.getClass();
                if (deepLinkParams2.j) {
                    c cVar2 = lt8.a;
                    s42 deepLinkParams3 = simpleBookInfo.getDeepLinkParams();
                    c.m1(cVar2, str, deepLinkParams3 != null ? deepLinkParams3.f4091h : null, b.I.z);
                }
            }
        }
        c cVar3 = lt8.a;
        s42 deepLinkParams4 = simpleBookInfo.getDeepLinkParams();
        if (deepLinkParams4 == null || (str2 = deepLinkParams4.f4092i) == null) {
            str2 = "";
        }
        s42 deepLinkParams5 = simpleBookInfo.getDeepLinkParams();
        String strA2 = deepLinkParams5 != null ? deepLinkParams5.a() : "";
        s42 deepLinkParams6 = simpleBookInfo.getDeepLinkParams();
        if (deepLinkParams6 == null || (str3 = deepLinkParams6.c) == null) {
            str3 = "";
        }
        s42 deepLinkParams7 = simpleBookInfo.getDeepLinkParams();
        if (deepLinkParams7 == null || (str4 = deepLinkParams7.e) == null) {
            str4 = "";
        }
        s42 deepLinkParams8 = simpleBookInfo.getDeepLinkParams();
        if (deepLinkParams8 != null && (str5 = deepLinkParams8.f4091h) != null) {
            str6 = str5;
        }
        c.o(cVar3, str, str2, strA2, str3, str4, str6, 0L, 0, b.I.z, 384);
    }

    @Override // defpackage.xe0, defpackage.td0, android.app.Dialog
    public final void show() {
        super.show();
        Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
        if (mainHandler != null) {
            mainHandler.postDelayed(new u81(this, 14), 200L);
        }
        r("story_popup_show");
    }
}
