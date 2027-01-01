package com.facebook.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.login.DefaultAudience;
import com.facebook.login.LoginTargetApp;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.cd1;
import defpackage.m10;
import defpackage.oz;
import defpackage.st1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class z0 {
    public static final z0 a;
    public static final ArrayList b;
    public static final HashMap c;
    public static final AtomicBoolean d;
    public static final Integer[] e;

    static {
        ArrayList arrayListE;
        z0 z0Var = new z0();
        a = z0Var;
        b = z0Var.a();
        int i2 = 0;
        HashMap map = null;
        if (st1.a.contains(z0Var)) {
            arrayListE = null;
        } else {
            try {
                arrayListE = cd1.e(new w0(i2));
                arrayListE.addAll(z0Var.a());
            } catch (Throwable th) {
                st1.a(z0Var, th);
                arrayListE = null;
            }
        }
        z0 z0Var2 = a;
        if (!st1.a.contains(z0Var2)) {
            try {
                HashMap map2 = new HashMap();
                ArrayList arrayList = new ArrayList();
                arrayList.add(new w0(2));
                ArrayList arrayList2 = b;
                map2.put("com.facebook.platform.action.request.OGACTIONPUBLISH_DIALOG", arrayList2);
                map2.put("com.facebook.platform.action.request.FEED_DIALOG", arrayList2);
                map2.put("com.facebook.platform.action.request.LIKE_DIALOG", arrayList2);
                map2.put("com.facebook.platform.action.request.APPINVITES_DIALOG", arrayList2);
                map2.put("com.facebook.platform.action.request.MESSAGE_DIALOG", arrayList);
                map2.put("com.facebook.platform.action.request.OGMESSAGEPUBLISH_DIALOG", arrayList);
                map2.put("com.facebook.platform.action.request.CAMERA_EFFECT", arrayListE);
                map2.put("com.facebook.platform.action.request.SHARE_STORY", arrayList2);
                map = map2;
            } catch (Throwable th2) {
                st1.a(z0Var2, th2);
            }
        }
        c = map;
        d = new AtomicBoolean(false);
        e = new Integer[]{20210906, 20171115, 20170417, 20170411, 20170213, 20161017, 20160327, 20150702, 20150401, 20141218, 20141107, 20141028, 20141001, 20140701, 20140324, 20140313, 20140204, 20131107, 20131024, 20130618, 20130502, 20121101};
    }

    public static final int b(TreeSet treeSet, int i2, int[] iArr) {
        if (st1.a.contains(z0.class)) {
            return 0;
        }
        if (treeSet != null) {
            try {
                int length = iArr.length - 1;
                Iterator itDescendingIterator = treeSet.descendingIterator();
                int iMax = -1;
                while (itDescendingIterator.hasNext()) {
                    Integer num = (Integer) itDescendingIterator.next();
                    num.getClass();
                    iMax = Math.max(iMax, num.intValue());
                    while (length >= 0 && iArr[length] > num.intValue()) {
                        length--;
                    }
                    if (length < 0) {
                        break;
                    }
                    if (iArr[length] == num.intValue()) {
                        if (length % 2 != 0) {
                            break;
                        }
                        return Math.min(iMax, i2);
                    }
                }
            } catch (Throwable th) {
                st1.a(z0.class, th);
                return 0;
            }
        }
        return -1;
    }

    public static final Bundle c(FacebookException facebookException) {
        if (st1.a.contains(z0.class) || facebookException == null) {
            return null;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString(Keys.WebAuth.REDIRECT_QUERY_ERROR_DESCRIPTION, facebookException.toString());
            if (!(facebookException instanceof FacebookOperationCanceledException)) {
                return bundle;
            }
            bundle.putString("error_type", "UserCanceled");
            return bundle;
        } catch (Throwable th) {
            st1.a(z0.class, th);
            return null;
        }
    }

    public static final Intent e(Context context) {
        if (!st1.a.contains(z0.class)) {
            try {
                context.getClass();
                ArrayList arrayList = b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    Intent intentAddCategory = new Intent("com.facebook.platform.PLATFORM_SERVICE").setPackage(((y0) obj).c()).addCategory("android.intent.category.DEFAULT");
                    if (st1.a.contains(z0.class) || intentAddCategory == null) {
                        intentAddCategory = null;
                    } else {
                        try {
                            ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(intentAddCategory, 0);
                            if (resolveInfoResolveService != null) {
                                String str = resolveInfoResolveService.serviceInfo.packageName;
                                str.getClass();
                                if (!p.a(context, str)) {
                                }
                            }
                        } catch (Throwable th) {
                            st1.a(z0.class, th);
                        }
                        intentAddCategory = null;
                    }
                    if (intentAddCategory != null) {
                        return intentAddCategory;
                    }
                }
            } catch (Throwable th2) {
                st1.a(z0.class, th2);
                return null;
            }
        }
        return null;
    }

    public static final Intent f(Intent intent, Bundle bundle, FacebookException facebookException) {
        if (st1.a.contains(z0.class)) {
            return null;
        }
        try {
            intent.getClass();
            UUID uuidI = i(intent);
            if (uuidI == null) {
                return null;
            }
            Intent intent2 = new Intent();
            intent2.putExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", n(intent));
            Bundle bundle2 = new Bundle();
            bundle2.putString("action_id", uuidI.toString());
            if (facebookException != null) {
                bundle2.putBundle("error", c(facebookException));
            }
            intent2.putExtra("com.facebook.platform.protocol.BRIDGE_ARGS", bundle2);
            if (bundle != null) {
                intent2.putExtra("com.facebook.platform.protocol.RESULT_ARGS", bundle);
            }
            return intent2;
        } catch (Throwable th) {
            st1.a(z0.class, th);
            return null;
        }
    }

    public static final Bundle h(Intent intent) {
        if (st1.a.contains(z0.class)) {
            return null;
        }
        try {
            intent.getClass();
            if (p(n(intent))) {
                return intent.getBundleExtra("com.facebook.platform.protocol.BRIDGE_ARGS");
            }
            return null;
        } catch (Throwable th) {
            st1.a(z0.class, th);
            return null;
        }
    }

    public static final UUID i(Intent intent) {
        String stringExtra;
        if (st1.a.contains(z0.class) || intent == null) {
            return null;
        }
        try {
            if (p(n(intent))) {
                Bundle bundleExtra = intent.getBundleExtra("com.facebook.platform.protocol.BRIDGE_ARGS");
                stringExtra = bundleExtra != null ? bundleExtra.getString("action_id") : null;
            } else {
                stringExtra = intent.getStringExtra("com.facebook.platform.protocol.CALL_ID");
            }
            if (stringExtra != null) {
                try {
                    return UUID.fromString(stringExtra);
                } catch (IllegalArgumentException unused) {
                }
            }
            return null;
        } catch (Throwable th) {
            st1.a(z0.class, th);
            return null;
        }
    }

    public static final FacebookException j(Bundle bundle) {
        if (st1.a.contains(z0.class) || bundle == null) {
            return null;
        }
        try {
            String string = bundle.getString("error_type");
            if (string == null) {
                string = bundle.getString("com.facebook.platform.status.ERROR_TYPE");
            }
            String string2 = bundle.getString(Keys.WebAuth.REDIRECT_QUERY_ERROR_DESCRIPTION);
            if (string2 == null) {
                string2 = bundle.getString("com.facebook.platform.status.ERROR_DESCRIPTION");
            }
            return (string == null || !string.equalsIgnoreCase("UserCanceled")) ? new FacebookException(string2) : new FacebookOperationCanceledException(string2);
        } catch (Throwable th) {
            st1.a(z0.class, th);
            return null;
        }
    }

    public static final int l() {
        if (st1.a.contains(z0.class)) {
            return 0;
        }
        try {
            return e[0].intValue();
        } catch (Throwable th) {
            st1.a(z0.class, th);
            return 0;
        }
    }

    public static final Bundle m(Intent intent) {
        if (st1.a.contains(z0.class)) {
            return null;
        }
        try {
            intent.getClass();
            return !p(n(intent)) ? intent.getExtras() : intent.getBundleExtra("com.facebook.platform.protocol.METHOD_ARGS");
        } catch (Throwable th) {
            st1.a(z0.class, th);
            return null;
        }
    }

    public static final int n(Intent intent) {
        if (st1.a.contains(z0.class)) {
            return 0;
        }
        try {
            intent.getClass();
            return intent.getIntExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", 0);
        } catch (Throwable th) {
            st1.a(z0.class, th);
            return 0;
        }
    }

    public static final boolean o(Intent intent) {
        if (st1.a.contains(z0.class)) {
            return false;
        }
        try {
            intent.getClass();
            Bundle bundleH = h(intent);
            return bundleH != null ? bundleH.containsKey("error") : intent.hasExtra("com.facebook.platform.status.ERROR_TYPE");
        } catch (Throwable th) {
            st1.a(z0.class, th);
            return false;
        }
    }

    public static final boolean p(int i2) {
        if (st1.a.contains(z0.class)) {
            return false;
        }
        try {
            return oz.u(e, Integer.valueOf(i2)) && i2 >= 20140701;
        } catch (Throwable th) {
            st1.a(z0.class, th);
            return false;
        }
    }

    public static final void q(Intent intent, String str, String str2, int i2, Bundle bundle) {
        if (st1.a.contains(z0.class)) {
            return;
        }
        try {
            String strB = com.facebook.j0.b();
            com.facebook.appevents.g.r();
            String str3 = com.facebook.j0.e;
            intent.putExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", i2).putExtra("com.facebook.platform.protocol.PROTOCOL_ACTION", str2).putExtra("com.facebook.platform.extra.APPLICATION_ID", strB);
            if (!p(i2)) {
                intent.putExtra("com.facebook.platform.protocol.CALL_ID", str);
                if (!g1.y(str3)) {
                    intent.putExtra("com.facebook.platform.extra.APPLICATION_NAME", str3);
                }
                if (bundle != null) {
                    intent.putExtras(bundle);
                    return;
                }
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("action_id", str);
            g1.G(bundle2, "app_name", str3);
            intent.putExtra("com.facebook.platform.protocol.BRIDGE_ARGS", bundle2);
            if (bundle == null) {
                bundle = new Bundle();
            }
            intent.putExtra("com.facebook.platform.protocol.METHOD_ARGS", bundle);
        } catch (Throwable th) {
            st1.a(z0.class, th);
        }
    }

    public static final void r() {
        if (st1.a.contains(z0.class)) {
            return;
        }
        try {
            if (d.compareAndSet(false, true)) {
                com.facebook.j0.d().execute(new com.appsflyer.internal.n(5));
            }
        } catch (Throwable th) {
            st1.a(z0.class, th);
        }
    }

    public static final Intent s(Context context, Intent intent) {
        if (!st1.a.contains(z0.class) && intent != null) {
            try {
                ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 0);
                if (resolveInfoResolveActivity != null) {
                    String str = resolveInfoResolveActivity.activityInfo.packageName;
                    str.getClass();
                    if (p.a(context, str)) {
                        return intent;
                    }
                }
            } catch (Throwable th) {
                st1.a(z0.class, th);
                return null;
            }
        }
        return null;
    }

    public final ArrayList a() {
        if (st1.a.contains(this)) {
            return null;
        }
        try {
            return cd1.e(new w0(1), new w0(3));
        } catch (Throwable th) {
            st1.a(this, th);
            return null;
        }
    }

    public final Intent d(y0 y0Var, String str, Collection collection, String str2, boolean z, DefaultAudience defaultAudience, String str3, String str4, boolean z2, String str5, boolean z3, LoginTargetApp loginTargetApp, boolean z4, boolean z5, String str6) {
        if (!st1.a.contains(this)) {
            try {
                String strB = y0Var.b();
                if (strB != null) {
                    Intent intentPutExtra = new Intent().setClassName(y0Var.c(), strB).putExtra("client_id", str);
                    intentPutExtra.getClass();
                    com.facebook.j0 j0Var = com.facebook.j0.a;
                    intentPutExtra.putExtra("facebook_sdk_version", "18.0.3");
                    if (!collection.isEmpty()) {
                        intentPutExtra.putExtra(Keys.WebAuth.QUERY_SCOPE, TextUtils.join(",", collection));
                    }
                    if (!g1.y(str2)) {
                        intentPutExtra.putExtra("e2e", str2);
                    }
                    intentPutExtra.putExtra("state", str3);
                    intentPutExtra.putExtra(Keys.WebAuth.QUERY_RESPONSE_TYPE, y0Var.d());
                    intentPutExtra.putExtra(AuthenticationTokenClaims.JSON_KEY_NONCE, str6);
                    intentPutExtra.putExtra("return_scopes", "true");
                    if (z) {
                        intentPutExtra.putExtra("default_audience", defaultAudience.getNativeProtocolAudience());
                    }
                    intentPutExtra.putExtra("legacy_override", com.facebook.j0.e());
                    intentPutExtra.putExtra("auth_type", str4);
                    if (z2) {
                        intentPutExtra.putExtra("fail_on_logged_out", true);
                    }
                    intentPutExtra.putExtra("messenger_page_id", str5);
                    intentPutExtra.putExtra("reset_messenger_state", z3);
                    if (z4) {
                        intentPutExtra.putExtra("fx_app", loginTargetApp.getTargetApp());
                    }
                    if (z5) {
                        intentPutExtra.putExtra("skip_dedupe", true);
                    }
                    return intentPutExtra;
                }
            } catch (Throwable th) {
                st1.a(this, th);
                return null;
            }
        }
        return null;
    }

    public final TreeSet g(y0 y0Var) {
        Uri uri;
        Cursor cursorQuery;
        ProviderInfo providerInfoResolveContentProvider;
        Set set = st1.a;
        if (set.contains(this)) {
            return null;
        }
        try {
            TreeSet treeSet = new TreeSet();
            ContentResolver contentResolver = com.facebook.j0.a().getContentResolver();
            String[] strArr = {"version"};
            if (set.contains(this)) {
                uri = null;
            } else {
                try {
                    Uri uri2 = Uri.parse("content://" + y0Var.c() + ".provider.PlatformProvider/versions");
                    uri2.getClass();
                    uri = uri2;
                } catch (Throwable th) {
                    st1.a(this, th);
                    uri = null;
                }
            }
            try {
                try {
                    providerInfoResolveContentProvider = com.facebook.j0.a().getPackageManager().resolveContentProvider(y0Var.c().concat(".provider.PlatformProvider"), 0);
                } catch (RuntimeException e2) {
                    Log.e("com.facebook.internal.z0", "Failed to query content resolver.", e2);
                    providerInfoResolveContentProvider = null;
                }
                if (providerInfoResolveContentProvider != null) {
                    try {
                        try {
                            cursorQuery = contentResolver.query(uri, strArr, null, null, null);
                        } catch (IllegalArgumentException unused) {
                            Log.e("com.facebook.internal.z0", "Failed to query content resolver.");
                            cursorQuery = null;
                        }
                    } catch (NullPointerException unused2) {
                        Log.e("com.facebook.internal.z0", "Failed to query content resolver.");
                        cursorQuery = null;
                    } catch (SecurityException unused3) {
                        Log.e("com.facebook.internal.z0", "Failed to query content resolver.");
                        cursorQuery = null;
                    }
                    if (cursorQuery != null) {
                        while (cursorQuery.moveToNext()) {
                            try {
                                treeSet.add(Integer.valueOf(cursorQuery.getInt(cursorQuery.getColumnIndex("version"))));
                            } catch (Throwable th2) {
                                th = th2;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                throw th;
                            }
                        }
                    }
                } else {
                    cursorQuery = null;
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return treeSet;
            } catch (Throwable th3) {
                th = th3;
                cursorQuery = null;
            }
        } catch (Throwable th4) {
            st1.a(this, th4);
            return null;
        }
    }

    public final m10 k(List list, int[] iArr) {
        if (st1.a.contains(this)) {
            return null;
        }
        try {
            r();
            if (list == null) {
                return v0.e();
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                y0 y0Var = (y0) it.next();
                TreeSet treeSet = y0Var.a;
                if (treeSet == null || treeSet.isEmpty()) {
                    y0Var.a(false);
                }
                int iB = b(y0Var.a, l(), iArr);
                if (iB != -1) {
                    return v0.b(y0Var, iB);
                }
            }
            return v0.e();
        } catch (Throwable th) {
            st1.a(this, th);
            return null;
        }
    }
}
