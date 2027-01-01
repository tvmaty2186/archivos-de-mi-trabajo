package com.facebook.applinks;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.facebook.FacebookException;
import com.facebook.appevents.g;
import com.facebook.g0;
import com.facebook.internal.g1;
import com.facebook.j0;
import com.facebook.q0;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ij3;
import defpackage.lt8;
import defpackage.s42;
import defpackage.st1;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class c {
    public static final /* synthetic */ int d = 0;
    public Uri a;
    public JSONObject b;
    public Bundle c;

    /* JADX WARN: Code duplicated, block: B:22:0x0087 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x008f A[Catch: JSONException -> 0x009a, Exception -> 0x00b6, TRY_ENTER, TryCatch #1 {JSONException -> 0x009a, blocks: (B:23:0x0089, B:26:0x008f, B:27:0x0092, B:29:0x0096), top: B:60:0x0089, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0096 A[Catch: JSONException -> 0x009a, Exception -> 0x00b6, TRY_LEAVE, TryCatch #1 {JSONException -> 0x009a, blocks: (B:23:0x0089, B:26:0x008f, B:27:0x0092, B:29:0x0096), top: B:60:0x0089, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a4 A[Catch: JSONException -> 0x00af, Exception -> 0x00b6, TRY_ENTER, TryCatch #4 {JSONException -> 0x00af, blocks: (B:33:0x009e, B:36:0x00a4, B:37:0x00a7, B:39:0x00ab), top: B:64:0x009e, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ab A[Catch: JSONException -> 0x00af, Exception -> 0x00b6, TRY_LEAVE, TryCatch #4 {JSONException -> 0x00af, blocks: (B:33:0x009e, B:36:0x00a4, B:37:0x00a7, B:39:0x00ab), top: B:64:0x009e, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:60:0x0089 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void a(Context context, String str, ij3 ij3Var) {
        c cVarB;
        JSONObject jSONObject;
        Bundle bundle;
        JSONObject jSONObject2;
        Bundle bundle2;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put(NotificationCompat.CATEGORY_EVENT, "DEFERRED_APP_LINK");
            g1.J(jSONObject3, g.e(context), g.d(context), j0.g(context), context);
            g1.K(j0.a(), jSONObject3);
            jSONObject3.put("application_package_name", context.getPackageName());
            String strConcat = str.concat("/activities");
            s42 s42Var = null;
            try {
                String str2 = q0.j;
                JSONObject jSONObject4 = com.facebook.g.t(null, strConcat, jSONObject3, null).c().b;
                if (jSONObject4 != null) {
                    String strOptString = jSONObject4.optString("applink_args");
                    long jOptLong = jSONObject4.optLong("click_time", -1L);
                    String strOptString2 = jSONObject4.optString("applink_class");
                    String strOptString3 = jSONObject4.optString("applink_url");
                    if (TextUtils.isEmpty(strOptString)) {
                        cVarB = null;
                    } else {
                        cVarB = b(strOptString);
                        if (cVarB != null) {
                            if (jOptLong != -1) {
                                try {
                                    try {
                                        JSONObject jSONObject5 = cVarB.b;
                                        if (jSONObject5 != null) {
                                            jSONObject5.put("com.facebook.platform.APPLINK_TAP_TIME_UTC", jOptLong);
                                        }
                                        Bundle bundle3 = cVarB.c;
                                        if (bundle3 != null) {
                                            bundle3.putString("com.facebook.platform.APPLINK_TAP_TIME_UTC", Long.toString(jOptLong));
                                            if (strOptString2 != null) {
                                                try {
                                                    jSONObject = cVarB.b;
                                                    if (jSONObject != null) {
                                                        jSONObject.put("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                                    }
                                                    bundle = cVarB.c;
                                                    if (bundle != null) {
                                                        bundle.putString("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                                        if (strOptString3 != null) {
                                                            try {
                                                                jSONObject2 = cVarB.b;
                                                                if (jSONObject2 != null) {
                                                                    jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                                }
                                                                bundle2 = cVarB.c;
                                                                if (bundle2 != null) {
                                                                    bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                                }
                                                            } catch (JSONException unused) {
                                                                j0 j0Var = j0.a;
                                                            }
                                                        }
                                                    } else if (strOptString3 != null) {
                                                        jSONObject2 = cVarB.b;
                                                        if (jSONObject2 != null) {
                                                            jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                        }
                                                        bundle2 = cVarB.c;
                                                        if (bundle2 != null) {
                                                            bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                        }
                                                    }
                                                } catch (JSONException unused2) {
                                                    j0 j0Var2 = j0.a;
                                                }
                                            } else if (strOptString3 != null) {
                                                jSONObject2 = cVarB.b;
                                                if (jSONObject2 != null) {
                                                    jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                }
                                                bundle2 = cVarB.c;
                                                if (bundle2 != null) {
                                                    bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                }
                                            }
                                        } else if (strOptString2 != null) {
                                            jSONObject = cVarB.b;
                                            if (jSONObject != null) {
                                                jSONObject.put("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                            }
                                            bundle = cVarB.c;
                                            if (bundle != null) {
                                                bundle.putString("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                                if (strOptString3 != null) {
                                                    jSONObject2 = cVarB.b;
                                                    if (jSONObject2 != null) {
                                                        jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                    }
                                                    bundle2 = cVarB.c;
                                                    if (bundle2 != null) {
                                                        bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                    }
                                                }
                                            } else if (strOptString3 != null) {
                                                jSONObject2 = cVarB.b;
                                                if (jSONObject2 != null) {
                                                    jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                }
                                                bundle2 = cVarB.c;
                                                if (bundle2 != null) {
                                                    bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                }
                                            }
                                        } else if (strOptString3 != null) {
                                            jSONObject2 = cVarB.b;
                                            if (jSONObject2 != null) {
                                                jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                            }
                                            bundle2 = cVarB.c;
                                            if (bundle2 != null) {
                                                bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                            }
                                        }
                                    } catch (JSONException unused3) {
                                        j0 j0Var3 = j0.a;
                                    }
                                } catch (Exception unused4) {
                                    j0 j0Var4 = j0.a;
                                }
                            } else if (strOptString2 != null) {
                                jSONObject = cVarB.b;
                                if (jSONObject != null) {
                                    jSONObject.put("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                }
                                bundle = cVarB.c;
                                if (bundle != null) {
                                    bundle.putString("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                    if (strOptString3 != null) {
                                        jSONObject2 = cVarB.b;
                                        if (jSONObject2 != null) {
                                            jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                        }
                                        bundle2 = cVarB.c;
                                        if (bundle2 != null) {
                                            bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                        }
                                    }
                                } else if (strOptString3 != null) {
                                    jSONObject2 = cVarB.b;
                                    if (jSONObject2 != null) {
                                        jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                    }
                                    bundle2 = cVarB.c;
                                    if (bundle2 != null) {
                                        bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                    }
                                }
                            } else if (strOptString3 != null) {
                                jSONObject2 = cVarB.b;
                                if (jSONObject2 != null) {
                                    jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                }
                                bundle2 = cVarB.c;
                                if (bundle2 != null) {
                                    bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                }
                            }
                        }
                    }
                } else {
                    cVarB = null;
                }
            } catch (Exception unused5) {
                cVarB = null;
            }
            com.newleaf.app.android.victor.deeplink.b bVar = ij3Var.a;
            if (cVarB != null) {
                s42 s42VarZ = bVar.z(cVarB.a, "fb", false);
                if (s42VarZ != null) {
                    ij3Var.b = s42VarZ;
                    com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                    String strK = s42VarZ.k();
                    String strM = s42VarZ.m();
                    String strI = s42VarZ.i();
                    String strL = s42VarZ.l();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    com.newleaf.app.android.victor.deeplink.b bVar2 = com.newleaf.app.android.victor.deeplink.b.I;
                    com.newleaf.app.android.victor.report.kissreport.c.o(cVar, "recive_data", strK, "normal", strM, strI, strL, jElapsedRealtime - bVar2.B, 0, bVar2.z, Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE);
                    bVar.J(s42VarZ);
                    bVar.o();
                    s42Var = s42VarZ;
                }
                if (s42Var == null) {
                    ij3.a(ij3Var, "error", 0, String.valueOf(cVarB.a), 2);
                }
            }
        } catch (JSONException e) {
            throw new FacebookException("An error occurred while preparing deferred app link", e);
        }
    }

    public static c b(String str) {
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("version");
            if (!jSONObject.getJSONObject("bridge_args").getString(TJAdUnitConstants.String.METHOD).equals("applink") || !string.equals("2")) {
                return null;
            }
            c cVar = new c();
            JSONObject jSONObject2 = jSONObject.getJSONObject("method_args");
            cVar.b = jSONObject2;
            boolean zHas = jSONObject2.has("ref");
            JSONObject jSONObject3 = cVar.b;
            if (zHas) {
                jSONObject3.getString("ref");
            } else if (jSONObject3.has("referer_data")) {
                JSONObject jSONObject4 = cVar.b.getJSONObject("referer_data");
                if (jSONObject4.has("fb_ref")) {
                    jSONObject4.getString("fb_ref");
                }
            }
            if (cVar.b.has("target_url")) {
                Uri uri = Uri.parse(cVar.b.getString("target_url"));
                cVar.a = uri;
                c(uri);
            }
            if (cVar.b.has(HandleInvocationsFromAdViewer.KEY_EXTRAS)) {
                JSONObject jSONObject5 = cVar.b.getJSONObject(HandleInvocationsFromAdViewer.KEY_EXTRAS);
                if (jSONObject5.has("deeplink_context")) {
                    JSONObject jSONObject6 = jSONObject5.getJSONObject("deeplink_context");
                    if (jSONObject6.has("promo_code")) {
                        jSONObject6.getString("promo_code");
                    }
                }
            }
            cVar.c = d(cVar.b);
            return cVar;
        } catch (FacebookException unused) {
            j0 j0Var = j0.a;
            return null;
        } catch (JSONException unused2) {
            j0 j0Var2 = j0.a;
            return null;
        }
    }

    public static void c(Uri uri) {
        if (st1.a.contains(c.class) || uri == null) {
            return;
        }
        try {
            String queryParameter = uri.getQueryParameter("al_applink_data");
            if (queryParameter == null) {
                return;
            }
            try {
                new JSONObject(queryParameter);
            } catch (JSONException unused) {
            }
        } catch (Throwable th) {
            st1.a(c.class, th);
        }
    }

    public static Bundle d(JSONObject jSONObject) throws JSONException {
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof JSONObject) {
                bundle.putBundle(next, d((JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                int i2 = 0;
                if (jSONArray.length() == 0) {
                    bundle.putStringArray(next, new String[0]);
                } else {
                    Object obj2 = jSONArray.get(0);
                    if (obj2 instanceof JSONObject) {
                        Bundle[] bundleArr = new Bundle[jSONArray.length()];
                        while (i2 < jSONArray.length()) {
                            bundleArr[i2] = d(jSONArray.getJSONObject(i2));
                            i2++;
                        }
                        bundle.putParcelableArray(next, bundleArr);
                    } else {
                        if (obj2 instanceof JSONArray) {
                            g0.f("Nested arrays are not supported.");
                            return null;
                        }
                        String[] strArr = new String[jSONArray.length()];
                        while (i2 < jSONArray.length()) {
                            strArr[i2] = jSONArray.get(i2).toString();
                            i2++;
                        }
                        bundle.putStringArray(next, strArr);
                    }
                }
            } else {
                bundle.putString(next, obj.toString());
            }
        }
        return bundle;
    }
}
