package com.vungle.ads.internal;

import android.content.Context;
import android.view.MotionEvent;
import com.vungle.ads.TpatError;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class p0 {
    public static final String d = Pattern.quote("{{{req_width}}}");
    public static final String e = Pattern.quote("{{{req_height}}}");
    public static final String f = Pattern.quote("{{{width}}}");
    public static final String g = Pattern.quote("{{{height}}}");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f2534h = Pattern.quote("{{{down_x}}}");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f2535i = Pattern.quote("{{{down_y}}}");
    public static final String j = Pattern.quote("{{{up_x}}}");
    public static final String k = Pattern.quote("{{{up_y}}}");
    public final Context a;
    public final com.vungle.ads.internal.model.i0 b;
    public final l0 c;

    public p0(Context context, com.vungle.ads.internal.model.i0 i0Var) {
        context.getClass();
        i0Var.getClass();
        this.a = context;
        this.b = i0Var;
        this.c = new l0(new m0(Integer.MIN_VALUE, Integer.MIN_VALUE), new m0(Integer.MIN_VALUE, Integer.MIN_VALUE));
    }

    public final void a(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (this.b.z()) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.c.a(new m0((int) motionEvent.getX(), (int) motionEvent.getY()));
                return;
            }
            if (action != 1) {
                return;
            }
            this.c.b(new m0((int) motionEvent.getX(), (int) motionEvent.getY()));
            if (this.c.c()) {
                List<String> listA = com.vungle.ads.internal.model.i0.a(this.b, "video.clickCoordinates", (String) null, 6);
                if (listA == null || listA.isEmpty()) {
                    new TpatError(Sdk.SDKError.Reason.EMPTY_TPAT_ERROR, "Empty urls for tpat: video.clickCoordinates").setLogEntry$vungle_ads_release(this.b.q()).logErrorNoReturnValue$vungle_ads_release();
                    return;
                }
                int iD = this.b.d();
                Context context = this.a;
                int iA = iD == 0 ? new n0(context).b.widthPixels : com.vungle.ads.internal.util.a0.a(context, iD);
                int iA2 = this.b.a();
                Context context2 = this.a;
                int iA3 = iA2 == 0 ? new n0(context2).b.heightPixels : com.vungle.ads.internal.util.a0.a(context2, iA2);
                int iD2 = this.b.d();
                Context context3 = this.a;
                int iA4 = iD2 == 0 ? new n0(context3).b.widthPixels : com.vungle.ads.internal.util.a0.a(context3, iD2);
                int iA5 = this.b.a();
                Context context4 = this.a;
                int iA6 = iA5 == 0 ? new n0(context4).b.heightPixels : com.vungle.ads.internal.util.a0.a(context4, iA5);
                Lazy lazyA = kotlin.a.a(LazyThreadSafetyMode.SYNCHRONIZED, new o0(this.a));
                for (String str : listA) {
                    String str2 = d;
                    str2.getClass();
                    String strReplace = new Regex(str2).replace(str, String.valueOf(iA));
                    String str3 = e;
                    str3.getClass();
                    String strReplace2 = new Regex(str3).replace(strReplace, String.valueOf(iA3));
                    String str4 = f;
                    str4.getClass();
                    String strReplace3 = new Regex(str4).replace(strReplace2, String.valueOf(iA4));
                    String str5 = g;
                    str5.getClass();
                    String strReplace4 = new Regex(str5).replace(strReplace3, String.valueOf(iA6));
                    String str6 = f2534h;
                    str6.getClass();
                    String strReplace5 = new Regex(str6).replace(strReplace4, String.valueOf(this.c.a().a()));
                    String str7 = f2535i;
                    str7.getClass();
                    String strReplace6 = new Regex(str7).replace(strReplace5, String.valueOf(this.c.a().b()));
                    String str8 = j;
                    str8.getClass();
                    String strReplace7 = new Regex(str8).replace(strReplace6, String.valueOf(this.c.b().a()));
                    String str9 = k;
                    str9.getClass();
                    ((com.vungle.ads.internal.network.r) lazyA.getValue()).a(new com.vungle.ads.internal.network.p(new Regex(str9).replace(strReplace7, String.valueOf(this.c.b().b()))).b("coordinate").a(), false);
                }
            }
        }
    }
}
