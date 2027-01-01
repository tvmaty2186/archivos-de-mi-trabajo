package com.tapjoy;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tapjoy.TJSetUserIDListener;
import com.tapjoy.TJUser;
import com.tapjoy.internal.e2;
import com.tapjoy.internal.l1;
import defpackage.do3;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.w3c.dom.Document;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u00042\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u0011¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b \u0010\u0016J\u000f\u0010!\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b#\u0010\"J\u000f\u0010$\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b$\u0010\u0016J\u000f\u0010%\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b%\u0010\"J!\u0010)\u001a\u00020\u00042\b\u0010&\u001a\u0004\u0018\u00010\u00022\b\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/tapjoy/TJUser;", "", "", "userId", "", "setUserId", "(Ljava/lang/String;)V", "", AppLovinEventTypes.USER_COMPLETED_LEVEL, "setUserLevel", "(I)V", "maxLevel", "setUserMaxLevel", "Lcom/tapjoy/TJSegment;", "userSegment", "setUserSegment", "(Lcom/tapjoy/TJSegment;)V", "", "tags", "setUserTags", "(Ljava/util/Set;)V", "getUserID", "()Ljava/lang/String;", "getUserLevel", "()I", "getUserMaxLevel", "getUserSegment", "()Lcom/tapjoy/TJSegment;", "getUserTags", "()Ljava/util/Set;", "checkIfMaxLevelRequired", "()V", "getUserSegmentString", "getUserSegmentInt", "()Ljava/lang/Integer;", "getUserLevelIfNeeded", "getUserIdIfNotEmpty", "getMaxLevelParam", "id", "Lcom/tapjoy/TJSetUserIDListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setUserIdRequest", "(Ljava/lang/String;Lcom/tapjoy/TJSetUserIDListener;)V", "TapjoySDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TJUser {

    @NotNull
    public static final TJUser INSTANCE = new TJUser();
    public static String a = null;
    public static int b = -1;
    public static int c = -1;
    public static int d = -1;
    public static TJSegment e;
    public static final HashSet f;
    public static final TJKeyValueStorage g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Lazy f2468h;

    static {
        TJKeyValueStorage tJKeyValueStorage;
        TJKeyValueStorage tJKeyValueStorage2;
        TJKeyValueStorage tJKeyValueStorage3;
        String string;
        HashSet hashSet = new HashSet();
        f = hashSet;
        f2468h = kotlin.a.b(l1.a);
        Context context = TapjoyConnectCore.getInstance().getContext();
        if (context != null) {
            TJKeyValueStorage tJKeyValueStorage4 = new TJKeyValueStorage(context, TapjoyConstants.TJC_PREFERENCE);
            g = tJKeyValueStorage4;
            SharedPreferences sharedPreferences = context.getSharedPreferences("fiverocks", 0);
            sharedPreferences.getClass();
            new TJPreferencesMigration(tJKeyValueStorage4, sharedPreferences, kotlin.collections.b.h(new Pair("ui", "pref_user_id"), new Pair("ul", "pref_user_level"), new Pair("utags", "pref_user_tags")), EmptyList.INSTANCE).migrateAllKeysIfExists();
            if (c < 0 && tJKeyValueStorage4.contains("pref_max_level")) {
                c = tJKeyValueStorage4.getInt("pref_max_level", -1);
            }
            if (e == null && tJKeyValueStorage4.contains("pref_user_segment")) {
                e = TJSegment.valueOf(tJKeyValueStorage4.getInt("pref_user_segment", TJSegment.UNKNOWN.getValue()));
            }
            String str = a;
            if ((str == null || str.length() == 0) && tJKeyValueStorage4.contains("pref_user_id")) {
                a = tJKeyValueStorage4.getString("pref_user_id", null);
            }
            if (tJKeyValueStorage4.contains("pref_user_level")) {
                b = tJKeyValueStorage4.getInt("pref_user_level", -1);
            }
            if (hashSet.isEmpty() && tJKeyValueStorage4.contains("pref_user_tags") && (string = tJKeyValueStorage4.getString("pref_user_tags", null)) != null && string.length() != 0) {
                try {
                    byte[] bArrDecode = Base64.decode(string, 2);
                    bArrDecode.getClass();
                    JSONArray jSONArray = new JSONArray(new String(bArrDecode, Charsets.UTF_8));
                    ArrayList arrayList = new ArrayList();
                    int length = jSONArray.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        String string2 = jSONArray.getString(i2);
                        string2.getClass();
                        arrayList.add(string2);
                    }
                    HashSet hashSet2 = f;
                    hashSet2.clear();
                    hashSet2.addAll(CollectionsKt.q0(arrayList));
                } catch (IOException unused) {
                    tJKeyValueStorage4.remove("pref_user_tags");
                } catch (IllegalArgumentException unused2) {
                    tJKeyValueStorage4.remove("pref_user_tags");
                } catch (JSONException unused3) {
                }
            }
            INSTANCE.getClass();
            int i3 = c;
            if (i3 >= -1 && (tJKeyValueStorage3 = g) != null) {
                tJKeyValueStorage3.setValue("pref_max_level", Integer.valueOf(i3));
            }
            TJSegment tJSegment = e;
            if (tJSegment != null) {
                if (tJSegment == TJSegment.UNKNOWN) {
                    TJKeyValueStorage tJKeyValueStorage5 = g;
                    if (tJKeyValueStorage5 != null) {
                        tJKeyValueStorage5.remove("pref_user_segment");
                    }
                } else {
                    TJKeyValueStorage tJKeyValueStorage6 = g;
                    if (tJKeyValueStorage6 != null) {
                        tJKeyValueStorage6.setValue("pref_user_segment", Integer.valueOf(tJSegment.getValue()));
                    }
                }
            }
            int i4 = b;
            if (i4 >= -1 && (tJKeyValueStorage2 = g) != null) {
                tJKeyValueStorage2.setValue("pref_user_level", Integer.valueOf(i4));
            }
            String str2 = a;
            if (str2 != null && str2.length() != 0 && (tJKeyValueStorage = g) != null) {
                tJKeyValueStorage.setValue("pref_user_id", a);
            }
            a();
        }
    }

    public static void a() {
        HashSet hashSet = f;
        if (hashSet.isEmpty()) {
            TJKeyValueStorage tJKeyValueStorage = g;
            if (tJKeyValueStorage != null) {
                tJKeyValueStorage.remove("pref_user_tags");
            }
            hashSet.clear();
            return;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator it = CollectionsKt.q0(hashSet).iterator();
            while (it.hasNext()) {
                jSONArray.put((String) it.next());
            }
        } catch (JSONException unused) {
        }
        String string = jSONArray.toString();
        string.getClass();
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        bytes.getClass();
        String strEncodeToString = Base64.encodeToString(bytes, 2);
        TJKeyValueStorage tJKeyValueStorage2 = g;
        if (tJKeyValueStorage2 != null) {
            tJKeyValueStorage2.setValue("pref_user_tags", strEncodeToString);
        }
    }

    public static final void b(TJSetUserIDListener tJSetUserIDListener) {
        if (tJSetUserIDListener != null) {
            tJSetUserIDListener.onSetUserIDSuccess();
        }
    }

    public static final void c(TJSetUserIDListener tJSetUserIDListener) {
        if (tJSetUserIDListener != null) {
            tJSetUserIDListener.onSetUserIDFailure("Failed to set userID");
        }
        if (tJSetUserIDListener != null) {
            tJSetUserIDListener.onSetUserIDFailure(-1, "Failed to set userID");
        }
    }

    public static final void d(TJSetUserIDListener tJSetUserIDListener) {
        if (tJSetUserIDListener != null) {
            tJSetUserIDListener.onSetUserIDSuccess();
        }
    }

    public static final void e(TJSetUserIDListener tJSetUserIDListener) {
        if (tJSetUserIDListener != null) {
            tJSetUserIDListener.onSetUserIDFailure(TJUserKt.USER_ID_FAILED_ERROR);
        }
        if (tJSetUserIDListener != null) {
            tJSetUserIDListener.onSetUserIDFailure(-1, TJUserKt.USER_ID_FAILED_ERROR);
        }
    }

    public final void checkIfMaxLevelRequired() {
        String string;
        String appVersion = TJAppInfo.INSTANCE.getAppVersion();
        if (appVersion != null && c >= 0) {
            TJKeyValueStorage tJKeyValueStorage = g;
            Integer numValueOf = tJKeyValueStorage != null ? Integer.valueOf(tJKeyValueStorage.getInt("pref_max_level_cache", -1)) : null;
            if (tJKeyValueStorage == null || !tJKeyValueStorage.contains("pref_app_version")) {
                if (tJKeyValueStorage != null) {
                    tJKeyValueStorage.setValue("pref_app_version", appVersion);
                }
                string = appVersion;
            } else {
                string = tJKeyValueStorage.getString("pref_app_version", null);
            }
            if (appVersion.equals(string)) {
                int i2 = c;
                if (numValueOf != null && numValueOf.intValue() == i2) {
                    return;
                }
            }
            if (c <= -1 || appVersion.length() <= 0) {
                return;
            }
            if (tJKeyValueStorage != null) {
                tJKeyValueStorage.setValue("pref_max_level_cache", Integer.valueOf(c));
            }
            if (tJKeyValueStorage != null) {
                tJKeyValueStorage.setValue("pref_app_version", appVersion);
            }
            d = c;
        }
    }

    @Nullable
    public final Integer getMaxLevelParam() {
        int i2 = d;
        if (i2 > 0) {
            return Integer.valueOf(i2);
        }
        return null;
    }

    @Nullable
    public final String getUserID() {
        return a;
    }

    @Nullable
    public final String getUserIdIfNotEmpty() {
        String string;
        String str = a;
        if (str == null || (string = StringsKt.x0(str).toString()) == null || string.length() <= 0) {
            return null;
        }
        return a;
    }

    public final int getUserLevel() {
        return b;
    }

    @Nullable
    public final Integer getUserLevelIfNeeded() {
        int i2 = b;
        if (i2 > -1) {
            return Integer.valueOf(i2);
        }
        return null;
    }

    public final int getUserMaxLevel() {
        return c;
    }

    @Nullable
    public final TJSegment getUserSegment() {
        TJSegment tJSegment = e;
        return tJSegment == null ? TJSegment.UNKNOWN : tJSegment;
    }

    @Nullable
    public final Integer getUserSegmentInt() {
        TJSegment tJSegment = e;
        if (tJSegment == null || tJSegment == TJSegment.UNKNOWN) {
            return null;
        }
        return Integer.valueOf(tJSegment.getValue());
    }

    @Nullable
    public final String getUserSegmentString() {
        TJSegment tJSegment = e;
        if (tJSegment == null || tJSegment == TJSegment.UNKNOWN) {
            return null;
        }
        return String.valueOf(tJSegment);
    }

    @NotNull
    public final Set<String> getUserTags() {
        return f;
    }

    public final void setUserId(@Nullable String userId) {
        TJKeyValueStorage tJKeyValueStorage;
        if (userId == null) {
            a = null;
            TJKeyValueStorage tJKeyValueStorage2 = g;
            if (tJKeyValueStorage2 != null) {
                tJKeyValueStorage2.remove("pref_user_id");
                return;
            }
            return;
        }
        String string = StringsKt.x0(userId).toString();
        a = string;
        if (string == null || string.length() == 0 || (tJKeyValueStorage = g) == null) {
            return;
        }
        tJKeyValueStorage.setValue("pref_user_id", a);
    }

    public final void setUserIdRequest(@Nullable String id, @Nullable final TJSetUserIDListener listener) {
        Document documentBuildDocument;
        String nodeTrimValue;
        final int i2 = 0;
        if (id != null && id.length() > 200) {
            setUserId(null);
            TapjoyLog.e(TJUserKt.USER_ID_MAX_LENGTH_ERROR);
            TapjoyUtil.runOnMainThread(new Runnable() { // from class: c6a
                @Override // java.lang.Runnable
                public final void run() {
                    int i3 = i2;
                    TJSetUserIDListener tJSetUserIDListener = listener;
                    switch (i3) {
                        case 0:
                            TJUser.a(tJSetUserIDListener);
                            break;
                        case 1:
                            TJUser.b(tJSetUserIDListener);
                            break;
                        case 2:
                            TJUser.d(tJSetUserIDListener);
                            break;
                        case 3:
                            TJUser.e(tJSetUserIDListener);
                            break;
                        default:
                            TJUser.c(tJSetUserIDListener);
                            break;
                    }
                }
            });
            return;
        }
        final int i3 = 1;
        if (id != null && id.length() != 0 && id.equals(a)) {
            TapjoyUtil.runOnMainThread(new Runnable() { // from class: c6a
                @Override // java.lang.Runnable
                public final void run() {
                    int i4 = i3;
                    TJSetUserIDListener tJSetUserIDListener = listener;
                    switch (i4) {
                        case 0:
                            TJUser.a(tJSetUserIDListener);
                            break;
                        case 1:
                            TJUser.b(tJSetUserIDListener);
                            break;
                        case 2:
                            TJUser.d(tJSetUserIDListener);
                            break;
                        case 3:
                            TJUser.e(tJSetUserIDListener);
                            break;
                        default:
                            TJUser.c(tJSetUserIDListener);
                            break;
                    }
                }
            });
            return;
        }
        if (id == null || id.length() == 0) {
            setUserId(null);
            TapjoyLog.e("Failed to set userID");
            final int i4 = 4;
            TapjoyUtil.runOnMainThread(new Runnable() { // from class: c6a
                @Override // java.lang.Runnable
                public final void run() {
                    int i5 = i4;
                    TJSetUserIDListener tJSetUserIDListener = listener;
                    switch (i5) {
                        case 0:
                            TJUser.a(tJSetUserIDListener);
                            break;
                        case 1:
                            TJUser.b(tJSetUserIDListener);
                            break;
                        case 2:
                            TJUser.d(tJSetUserIDListener);
                            break;
                        case 3:
                            TJUser.e(tJSetUserIDListener);
                            break;
                        default:
                            TJUser.c(tJSetUserIDListener);
                            break;
                    }
                }
            });
            return;
        }
        setUserId(id);
        TapjoyLog.d("URL parameters: " + TapjoyConnectCore.getInstance().getBaseURLParams());
        TapjoyLog.i("Setting userID to ".concat(id));
        String hostURL = TapjoyConnectCore.getInstance().getHostURL();
        e2 e2Var = (e2) f2468h.getValue();
        String strI = do3.i(hostURL, TapjoyConstants.TJC_USER_ID_URL_PATH);
        Map<String, String> baseURLParams = TapjoyConnectCore.getInstance().getBaseURLParams();
        e2Var.getClass();
        String str = e2.a(strI, e2.a(baseURLParams), null, null, null).b;
        if (str != null && (documentBuildDocument = TapjoyUtil.buildDocument(str)) != null && (nodeTrimValue = TapjoyUtil.getNodeTrimValue(documentBuildDocument.getElementsByTagName("Success"))) != null && nodeTrimValue.equals("true")) {
            i2 = 1;
        }
        if (i2 == 0 && !kotlin.text.d.q(hostURL, TapjoyConnectCore.getInstance().getHostURL(), true)) {
            setUserIdRequest(id, listener);
            return;
        }
        if (i2 != 0) {
            TapjoyLog.i("Set userID is successful");
            final int i5 = 2;
            TapjoyUtil.runOnMainThread(new Runnable() { // from class: c6a
                @Override // java.lang.Runnable
                public final void run() {
                    int i6 = i5;
                    TJSetUserIDListener tJSetUserIDListener = listener;
                    switch (i6) {
                        case 0:
                            TJUser.a(tJSetUserIDListener);
                            break;
                        case 1:
                            TJUser.b(tJSetUserIDListener);
                            break;
                        case 2:
                            TJUser.d(tJSetUserIDListener);
                            break;
                        case 3:
                            TJUser.e(tJSetUserIDListener);
                            break;
                        default:
                            TJUser.c(tJSetUserIDListener);
                            break;
                    }
                }
            });
        } else {
            setUserId(null);
            TapjoyLog.e("Failed to set userID");
            final int i6 = 3;
            TapjoyUtil.runOnMainThread(new Runnable() { // from class: c6a
                @Override // java.lang.Runnable
                public final void run() {
                    int i7 = i6;
                    TJSetUserIDListener tJSetUserIDListener = listener;
                    switch (i7) {
                        case 0:
                            TJUser.a(tJSetUserIDListener);
                            break;
                        case 1:
                            TJUser.b(tJSetUserIDListener);
                            break;
                        case 2:
                            TJUser.d(tJSetUserIDListener);
                            break;
                        case 3:
                            TJUser.e(tJSetUserIDListener);
                            break;
                        default:
                            TJUser.c(tJSetUserIDListener);
                            break;
                    }
                }
            });
        }
    }

    public final void setUserLevel(int level) {
        TJKeyValueStorage tJKeyValueStorage;
        b = level;
        if (level >= -1 && (tJKeyValueStorage = g) != null) {
            tJKeyValueStorage.setValue("pref_user_level", Integer.valueOf(level));
        }
    }

    public final void setUserMaxLevel(int maxLevel) {
        TJKeyValueStorage tJKeyValueStorage;
        c = maxLevel;
        if (maxLevel >= -1 && (tJKeyValueStorage = g) != null) {
            tJKeyValueStorage.setValue("pref_max_level", Integer.valueOf(maxLevel));
        }
    }

    public final void setUserSegment(@Nullable TJSegment userSegment) {
        e = userSegment;
        if (userSegment == null) {
            return;
        }
        if (userSegment == TJSegment.UNKNOWN) {
            TJKeyValueStorage tJKeyValueStorage = g;
            if (tJKeyValueStorage != null) {
                tJKeyValueStorage.remove("pref_user_segment");
                return;
            }
            return;
        }
        TJKeyValueStorage tJKeyValueStorage2 = g;
        if (tJKeyValueStorage2 != null) {
            tJKeyValueStorage2.setValue("pref_user_segment", Integer.valueOf(userSegment.getValue()));
        }
    }

    public final void setUserTags(@Nullable Set<String> tags) {
        HashSet hashSet = new HashSet();
        if (tags != null) {
            Iterator<T> it = tags.iterator();
            while (it.hasNext()) {
                String string = StringsKt.x0((String) it.next()).toString();
                if (string.length() > 0 && string.length() <= 200) {
                    hashSet.add(string);
                    hashSet.size();
                }
            }
        }
        HashSet hashSet2 = f;
        hashSet2.clear();
        hashSet2.addAll(hashSet);
        a();
    }

    public static final void a(TJSetUserIDListener tJSetUserIDListener) {
        if (tJSetUserIDListener != null) {
            tJSetUserIDListener.onSetUserIDFailure(TJUserKt.USER_ID_MAX_LENGTH_ERROR);
        }
        if (tJSetUserIDListener != null) {
            tJSetUserIDListener.onSetUserIDFailure(-1, TJUserKt.USER_ID_MAX_LENGTH_ERROR);
        }
    }
}
