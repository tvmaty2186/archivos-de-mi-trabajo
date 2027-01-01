package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.CalendarContract;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import io.bidmachine.iab.mraid.e;
import io.bidmachine.iab.utils.Logger$LogLevel;
import io.bidmachine.util.network.Method;
import io.bidmachine.util.network.Redirect;
import java.lang.ref.WeakReference;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class yyb implements x0c {
    public final /* synthetic */ int a;
    public final Object b;

    public yyb() {
        this.a = 0;
        this.b = new d2c();
    }

    @Override // defpackage.x0c
    public final void a(Context context, Uri uri, ud3 ud3Var) {
        Uri uri2;
        Context context2 = context;
        int i2 = this.a;
        bp6 bp6VarA = null;
        Object obj = this.b;
        t78 t78Var = t78.d;
        switch (i2) {
            case 0:
                d2c d2cVar = (d2c) obj;
                context2.getClass();
                String queryParameter = uri.getQueryParameter("primaryUrl");
                if (queryParameter == null || queryParameter.length() == 0) {
                    bz5 bz5Var = bi1.a;
                    bz5Var.getClass();
                    bz5Var.a(Logger$LogLevel.error, "BMDeeplinkProcessor", "processUrl (primaryUrl is null or empty)", new Object[0]);
                    yna ynaVar = fra.a;
                    fra.b(t78Var, ud3Var);
                } else {
                    try {
                        uri2 = Uri.parse(in7.t0(queryParameter));
                    } catch (Throwable unused) {
                        uri2 = null;
                    }
                    if (uri2 != null) {
                        String host = uri.getHost();
                        if (host != null) {
                            int iHashCode = host.hashCode();
                            if (iHashCode == -761251354) {
                                if (host.equals("clickproxy")) {
                                    Method method = Method.Get;
                                    method.getClass();
                                    String string = uri2.toString();
                                    string.getClass();
                                    Redirect redirect = Redirect.None;
                                    HashMap map = new HashMap();
                                    HashMap map2 = new HashMap();
                                    Redirect redirect2 = Redirect.None;
                                    redirect2.getClass();
                                    sxb sxbVar = new sxb(context2, uri, ud3Var, 0);
                                    x07 x07Var = i07.u;
                                    x07Var.getClass();
                                    new i07(string, method, map, map2, redirect2, null, null, null, null, sxbVar).e(x07Var);
                                }
                            } else if (iHashCode == 145262545 && host.equals("inlineinstalls")) {
                                sxb sxbVar2 = new sxb(context2, uri, ud3Var, 1);
                                if (!d2cVar.a(uri2)) {
                                    Method method2 = Method.Get;
                                    method2.getClass();
                                    String string2 = uri2.toString();
                                    string2.getClass();
                                    Redirect redirect3 = Redirect.Manual;
                                    HashMap map3 = new HashMap();
                                    HashMap map4 = new HashMap();
                                    rl7 rl7Var = new rl7(context2, d2cVar, sxbVar2);
                                    x07 x07Var2 = i07.u;
                                    x07Var2.getClass();
                                    new i07(string2, method2, map3, map4, redirect3, null, null, null, null, rl7Var).e(x07Var2);
                                } else {
                                    WeakReference weakReference = f94.k;
                                    Context context3 = weakReference != null ? (Activity) weakReference.get() : null;
                                    if (context3 != null) {
                                        context2 = context3;
                                    }
                                    d2cVar.a(context2, uri2, sxbVar2);
                                }
                            }
                        }
                        uwa.a(context2, uri2, new sxb(context2, uri, ud3Var, 1));
                    } else {
                        bz5 bz5Var2 = bi1.a;
                        bz5Var2.getClass();
                        bz5Var2.a(Logger$LogLevel.error, "BMDeeplinkProcessor", "processUrl (primaryUri is null)", new Object[0]);
                        yna ynaVar2 = fra.a;
                        fra.b(t78Var, ud3Var);
                    }
                }
                break;
            default:
                context2.getClass();
                ph6 ph6Var = (ph6) obj;
                try {
                    String strDecode = Uri.decode(uri.getQueryParameter("eventJson"));
                    ((u0c) ph6Var.b).getClass();
                    bp6VarA = u0c.a(strDecode);
                } catch (Exception e) {
                    e.d("MraidNativeFeatureUrlParser", e);
                }
                if (bp6VarA == null) {
                    bz5 bz5Var3 = bi1.a;
                    bz5Var3.getClass();
                    bz5Var3.a(Logger$LogLevel.error, "MraidCalendarDeeplinkProcessor", "processUrl (mraidCalendarEvent is null)", new Object[0]);
                    yna ynaVar3 = fra.a;
                    fra.b(t78Var, ud3Var);
                } else {
                    Intent intentPutExtra = new Intent("android.intent.action.INSERT").setData(CalendarContract.Events.CONTENT_URI).putExtra("title", bp6VarA.a).putExtra("beginTime", bp6VarA.b.getTime());
                    intentPutExtra.getClass();
                    Date date = bp6VarA.e;
                    if (date != null) {
                        intentPutExtra.putExtra("endTime", date.getTime());
                    }
                    String str = bp6VarA.d;
                    if (str != null) {
                        intentPutExtra.putExtra(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, str);
                    }
                    String str2 = bp6VarA.c;
                    if (str2 != null) {
                        intentPutExtra.putExtra("eventLocation", str2);
                    }
                    String str3 = bp6VarA.f;
                    if (str3 != null) {
                        intentPutExtra.putExtra("eventStatus", str3.equals("confirmed") ? 1 : str3.equals("cancelled") ? 2 : 0);
                    }
                    String str4 = bp6VarA.g;
                    if (str4 != null) {
                        intentPutExtra.putExtra("availability", str4.equals(TJAdUnitConstants.String.TRANSPARENT) ? 1 : str4.equals("opaque") ? 0 : 2);
                    }
                    String str5 = bp6VarA.f375h;
                    if (str5 != null) {
                        intentPutExtra.putExtra("rrule", str5);
                    }
                    Intent flags = Intent.createChooser(intentPutExtra, "").setFlags(268435456);
                    flags.getClass();
                    try {
                        context2.getApplicationContext().startActivity(flags);
                        yna ynaVar4 = fra.a;
                        fra.b(t78.c, ud3Var);
                    } catch (Exception e2) {
                        mq5.h(e2);
                        yna ynaVar5 = fra.a;
                        fra.b(t78Var, ud3Var);
                    }
                }
                break;
        }
    }

    public yyb(ph6 ph6Var, e1b e1bVar) {
        this.a = 1;
        this.b = ph6Var;
    }

    @Override // defpackage.x0c
    public final boolean a(Uri uri) {
        switch (this.a) {
            case 0:
                return "bmlink".equals(uri.getScheme());
            default:
                return "calendar".equals(uri.getScheme());
        }
    }
}
