package com.facebook;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.core.app.NotificationCompat;
import com.facebook.internal.f1;
import com.facebook.soloader.SoLoader;
import com.moloco.sdk.acm.db.MetricsDb;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity;
import com.tapjoy.TJAdUnitConstants;
import defpackage.dd1;
import defpackage.hc7;
import defpackage.hd1;
import defpackage.jw6;
import defpackage.kc1;
import defpackage.kc7;
import defpackage.l8c;
import defpackage.st1;
import defpackage.xz8;
import defpackage.yt9;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.GZIPOutputStream;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements f1, jw6 {
    public final /* synthetic */ int a;

    public /* synthetic */ l(int i2) {
        this.a = i2;
    }

    public static FrameLayout a(Context context, WebView webView) {
        context.getClass();
        webView.getClass();
        ViewParent parent = webView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(webView);
        }
        webView.setBackgroundColor(0);
        webView.setVisibility(0);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(webView, new ViewGroup.LayoutParams(-1, -1));
        return frameLayout;
    }

    public static ArrayList c(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            hd1.s(list, arrayList);
        }
        if (list2 != null) {
            hd1.s(list2, arrayList);
        }
        return arrayList;
    }

    public static List d(LinkedHashMap linkedHashMap, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v vVar) {
        List list = (List) linkedHashMap.get(vVar);
        if (list == null) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.d0) it.next()).b);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0090 A[PHI: r11
      0x0090: PHI (r11v7 com.moloco.sdk.internal.publisher.nativead.model.e) = (r11v3 com.moloco.sdk.internal.publisher.nativead.model.e), (r11v5 com.moloco.sdk.internal.publisher.nativead.model.e) binds: [B:35:0x008e, B:41:0x00aa] A[DONT_GENERATE, DONT_INLINE]] */
    public static List e(JSONArray jSONArray) throws JSONException {
        com.moloco.sdk.internal.publisher.nativead.model.e cVar;
        com.moloco.sdk.internal.publisher.nativead.model.e bVar;
        if (jSONArray == null) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i2);
            if (jSONObject.has("id")) {
                int i3 = jSONObject.getInt("id");
                boolean z = jSONObject.optInt("required", 0) == 1;
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("title");
                com.moloco.sdk.internal.publisher.nativead.model.e aVar = null;
                if (jSONObjectOptJSONObject == null) {
                    cVar = null;
                } else {
                    String string = jSONObjectOptJSONObject.getString("text");
                    string.getClass();
                    if (jSONObjectOptJSONObject.has("len")) {
                        jSONObjectOptJSONObject.getInt("len");
                    }
                    cVar = new com.moloco.sdk.internal.publisher.nativead.model.c(i3, string, z);
                }
                if (cVar == null) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("img");
                    if (jSONObjectOptJSONObject2 == null) {
                        bVar = null;
                    } else {
                        if (jSONObjectOptJSONObject2.has("type")) {
                            jSONObjectOptJSONObject2.getInt("type");
                        }
                        String string2 = jSONObjectOptJSONObject2.getString("url");
                        string2.getClass();
                        if (jSONObjectOptJSONObject2.has("w")) {
                            jSONObjectOptJSONObject2.getInt("w");
                        }
                        if (jSONObjectOptJSONObject2.has("h")) {
                            jSONObjectOptJSONObject2.getInt("h");
                        }
                        bVar = new com.moloco.sdk.internal.publisher.nativead.model.b(i3, string2, z);
                    }
                    if (bVar == null) {
                        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("video");
                        if (jSONObjectOptJSONObject3 == null) {
                            bVar = null;
                        } else {
                            String string3 = jSONObjectOptJSONObject3.getString("vasttag");
                            string3.getClass();
                            bVar = new com.moloco.sdk.internal.publisher.nativead.model.d(i3, string3, z);
                        }
                        if (bVar != null) {
                            cVar = bVar;
                        } else {
                            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("data");
                            if (jSONObjectOptJSONObject4 != null) {
                                if (jSONObjectOptJSONObject4.has("type")) {
                                    jSONObjectOptJSONObject4.getInt("type");
                                }
                                if (jSONObjectOptJSONObject4.has("len")) {
                                    jSONObjectOptJSONObject4.getInt("len");
                                }
                                String string4 = jSONObjectOptJSONObject4.getString("value");
                                string4.getClass();
                                aVar = new com.moloco.sdk.internal.publisher.nativead.model.a(i3, string4, z);
                            }
                            cVar = aVar;
                        }
                    } else {
                        cVar = bVar;
                    }
                }
                if (cVar != null) {
                    arrayList.add(cVar);
                }
            }
        }
        return arrayList;
    }

    public static final byte[] h(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                gZIPOutputStream.write(bArr);
                Unit unit = Unit.a;
                gZIPOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                byteArray.getClass();
                return byteArray;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(gZIPOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                l8c.b(byteArrayOutputStream, th3);
                throw th4;
            }
        }
    }

    public static void i() {
        yt9 yt9Var = VastActivity.F;
        if (yt9Var == null || !yt9Var.isActive()) {
            return;
        }
        yt9 yt9Var2 = VastActivity.F;
        if (yt9Var2 != null) {
            yt9Var2.h(null);
        }
        VastActivity.F = null;
    }

    public static List k(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i2);
            arrayList.add(new com.moloco.sdk.internal.publisher.nativead.model.f(jSONObject.getInt(NotificationCompat.CATEGORY_EVENT), jSONObject.getInt(TJAdUnitConstants.String.METHOD), jSONObject.has("url") ? jSONObject.getString("url") : null));
        }
        return arrayList;
    }

    @Override // com.facebook.internal.f1
    public void b(JSONObject jSONObject) {
        String strOptString = jSONObject != null ? jSONObject.optString("id") : null;
        if (strOptString == null) {
            String unused = Profile.TAG;
            return;
        }
        String strOptString2 = jSONObject.optString("link");
        String strOptString3 = jSONObject.optString("profile_picture", null);
        Profile profile = new Profile(strOptString, jSONObject.optString("first_name"), jSONObject.optString(AuthenticationTokenClaims.JSON_KEY_MIDDLE_NAME), jSONObject.optString("last_name"), jSONObject.optString("name"), strOptString2 != null ? Uri.parse(strOptString2) : null, strOptString3 != null ? Uri.parse(strOptString3) : null);
        Profile.Companion.getClass();
        v0.d.k().a(profile, true);
    }

    @Override // defpackage.jw6
    public boolean f(String str) {
        return SoLoader.j(0, str);
    }

    @Override // com.facebook.internal.f1
    public void g(FacebookException facebookException) {
        Log.e(Profile.TAG, "Got unexpected exception: " + facebookException);
    }

    public MetricsDb j(Context context) {
        MetricsDb metricsDb;
        context.getClass();
        MetricsDb metricsDb2 = MetricsDb.b;
        if (metricsDb2 != null) {
            return metricsDb2;
        }
        synchronized (this) {
            try {
                metricsDb = MetricsDb.b;
                if (metricsDb == null) {
                    try {
                        Context applicationContext = context.getApplicationContext();
                        applicationContext.getClass();
                        metricsDb = (MetricsDb) xz8.y(applicationContext, MetricsDb.class, "metrics-db").b();
                        MetricsDb.b = metricsDb;
                    } catch (Exception e) {
                        throw new IllegalStateException("Database creation failed", e);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return metricsDb;
    }

    public String l() {
        switch (this.a) {
            case 0:
                return "fb_extend_sso_token";
            default:
                return "ig_refresh_token";
        }
    }

    public String m() {
        switch (this.a) {
            case 0:
                return "oauth/access_token";
            default:
                return "refresh_access_token";
        }
    }

    public t n() {
        t tVar;
        t tVar2 = t.e;
        if (tVar2 != null) {
            return tVar2;
        }
        synchronized (this) {
            tVar = t.e;
            if (tVar == null) {
                kc1 kc1VarC = kc1.c(j0.a());
                kc1VarC.getClass();
                t tVar3 = new t(kc1VarC, new q(0));
                t.e = tVar3;
                tVar = tVar3;
            }
        }
        return tVar;
    }

    public void o(int i2, String str) {
        AtomicReference atomicReference = kc7.a;
        hc7[] hc7VarArr = (hc7[]) atomicReference.get();
        if (hc7VarArr != null && hc7VarArr.length > 0) {
            hc7 hc7Var = hc7VarArr[0];
            throw null;
        }
        try {
            System.load(str);
            hc7[] hc7VarArr2 = (hc7[]) atomicReference.get();
            if (hc7VarArr2 == null || hc7VarArr2.length <= 0) {
                return;
            }
            hc7 hc7Var2 = hc7VarArr2[0];
            throw null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                hc7[] hc7VarArr3 = (hc7[]) kc7.a.get();
                if (hc7VarArr3 == null || hc7VarArr3.length <= 0) {
                    throw th2;
                }
                hc7 hc7Var3 = hc7VarArr3[0];
                throw null;
            }
        }
    }

    public synchronized void p(int i2, com.facebook.internal.g gVar) {
        HashMap map = com.facebook.internal.h.c;
        if (map.containsKey(Integer.valueOf(i2))) {
            return;
        }
        map.put(Integer.valueOf(i2), gVar);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0028  */
    /* JADX WARN: Code duplicated, block: B:20:0x002a  */
    /* JADX WARN: Code duplicated, block: B:29:0x001f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public synchronized boolean q(com.facebook.internal.a aVar) {
        boolean z;
        com.facebook.internal.a aVar2 = null;
        if (st1.a.contains(com.facebook.internal.a.class)) {
            if (!st1.a.contains(com.facebook.internal.a.class)) {
                try {
                    com.facebook.internal.a.e = aVar;
                } catch (Throwable th) {
                    st1.a(com.facebook.internal.a.class, th);
                }
            }
            if (aVar2 != null) {
                z = true;
            } else {
                z = false;
            }
        } else {
            try {
                aVar2 = com.facebook.internal.a.e;
            } catch (Throwable th2) {
                st1.a(com.facebook.internal.a.class, th2);
            }
            if (!st1.a.contains(com.facebook.internal.a.class)) {
                com.facebook.internal.a.e = aVar;
            }
            if (aVar2 != null) {
                z = true;
            } else {
                z = false;
            }
        }
        throw th;
        return z;
    }

    public /* synthetic */ l(Object obj, int i2) {
        this.a = i2;
    }
}
