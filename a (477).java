package com.facebook.appevents.gps.ara;

import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.facebook.appevents.AppEvent;
import com.facebook.j0;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.my5;
import defpackage.st1;
import defpackage.tb9;
import defpackage.va4;
import defpackage.wa4;
import defpackage.xa4;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static final a a = new a();
    public static final String b;
    public static boolean c;
    public static xa4 d;
    public static String e;

    static {
        String string = a.class.toString();
        string.getClass();
        b = string;
    }

    public final boolean a() {
        String str = b;
        if (st1.a.contains(this)) {
            return false;
        }
        try {
            if (!c) {
                return false;
            }
            try {
                try {
                    Class.forName("android.adservices.measurement.MeasurementManager");
                    return true;
                } catch (Exception e2) {
                    Log.i(str, "FAILURE_NO_MEASUREMENT_MANAGER_CLASS");
                    xa4 xa4Var = d;
                    if (xa4Var == null) {
                        Intrinsics.h("gpsDebugLogger");
                        throw null;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("gps_ara_failed_reason", e2.toString());
                    Unit unit = Unit.a;
                    xa4Var.a(bundle, "gps_ara_failed");
                    return false;
                }
            } catch (Error e3) {
                Log.i(str, "FAILURE_NO_MEASUREMENT_MANAGER_CLASS");
                xa4 xa4Var2 = d;
                if (xa4Var2 == null) {
                    Intrinsics.h("gpsDebugLogger");
                    throw null;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("gps_ara_failed_reason", e3.toString());
                Unit unit2 = Unit.a;
                xa4Var2.a(bundle2, "gps_ara_failed");
                return false;
            }
        } catch (Throwable th) {
            st1.a(this, th);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.String] */
    public final String b(AppEvent appEvent) {
        if (st1.a.contains(this)) {
            return null;
        }
        try {
            final JSONObject jsonObject = appEvent.getJsonObject();
            if (jsonObject != null && jsonObject.length() != 0) {
                Iterator<String> itKeys = jsonObject.keys();
                itKeys.getClass();
                this = kotlin.sequences.a.i("&", kotlin.sequences.a.k(tb9.c(itKeys), new Function1<String, String>() { // from class: com.facebook.appevents.gps.ara.GpsAraTriggersManager$getEventParameters$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @Nullable
                    public final String invoke(String str) {
                        Object objOpt = jsonObject.opt(str);
                        if (objOpt == null) {
                            return null;
                        }
                        try {
                            return URLEncoder.encode(str, C.UTF8_NAME) + '=' + URLEncoder.encode(objOpt.toString(), C.UTF8_NAME);
                        } catch (Exception unused) {
                            return null;
                        }
                    }
                }));
                return this;
            }
            return "";
        } catch (Throwable th) {
            st1.a(this, th);
            return null;
        }
    }

    public final void c(String str, AppEvent appEvent) {
        Set set = st1.a;
        if (set.contains(this)) {
            return;
        }
        try {
            str.getClass();
            if (set.contains(this)) {
                return;
            }
            try {
                String string = appEvent.getJsonObject().getString("_eventName");
                if (Intrinsics.b(string, "_removed_")) {
                    return;
                }
                string.getClass();
                if (!StringsKt.M(string, "gps", false) && a()) {
                    Context contextA = j0.a();
                    try {
                        MeasurementManager measurementManagerE = my5.e(contextA.getSystemService(my5.g()));
                        if (measurementManagerE == null) {
                            measurementManagerE = MeasurementManager.get(contextA.getApplicationContext());
                        }
                        if (measurementManagerE == null) {
                            xa4 xa4Var = d;
                            if (xa4Var == null) {
                                Intrinsics.h("gpsDebugLogger");
                                throw null;
                            }
                            Bundle bundle = new Bundle();
                            bundle.putString("gps_ara_failed_reason", "Failed to get measurement manager");
                            Unit unit = Unit.a;
                            xa4Var.a(bundle, "gps_ara_failed");
                            return;
                        }
                        String strB = b(appEvent);
                        StringBuilder sb = new StringBuilder();
                        String str2 = e;
                        if (str2 == null) {
                            Intrinsics.h("serverUri");
                            throw null;
                        }
                        sb.append(str2);
                        sb.append("?app_id=");
                        sb.append(str);
                        sb.append('&');
                        sb.append(strB);
                        Uri uri = Uri.parse(sb.toString());
                        uri.getClass();
                        measurementManagerE.registerTrigger(uri, j0.d(), new wa4(0));
                    } catch (Error e2) {
                        xa4 xa4Var2 = d;
                        if (xa4Var2 == null) {
                            Intrinsics.h("gpsDebugLogger");
                            throw null;
                        }
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("gps_ara_failed_reason", e2.toString());
                        Unit unit2 = Unit.a;
                        xa4Var2.a(bundle2, "gps_ara_failed");
                    } catch (Exception e3) {
                        xa4 xa4Var3 = d;
                        if (xa4Var3 == null) {
                            Intrinsics.h("gpsDebugLogger");
                            throw null;
                        }
                        Bundle bundle3 = new Bundle();
                        bundle3.putString("gps_ara_failed_reason", e3.toString());
                        Unit unit3 = Unit.a;
                        xa4Var3.a(bundle3, "gps_ara_failed");
                    }
                }
            } catch (Throwable th) {
                st1.a(this, th);
            }
        } catch (Throwable th2) {
            st1.a(this, th2);
        }
    }

    public final void d(String str, AppEvent appEvent) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            str.getClass();
            j0.d().execute(new va4(str, appEvent, 0));
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }
}
