package com.crazymaple.im.token;

import android.content.Context;
import android.content.SharedPreferences;
import com.tapjoy.TJKeyValueStorageKt;
import defpackage.jl5;
import defpackage.js1;
import defpackage.zg0;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003B\u000f\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010\f\u001a\u00020\tH\u0002J\u0010\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000eJ\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/crazymaple/im/token/CmImTokenStore;", "", "context", "(Ljava/lang/Object;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "(Landroid/content/SharedPreferences;)V", "prefs", "clear", "", "userKey", "", "discardLegacyTokens", "load", "Lcom/crazymaple/im/token/CmImTokens;", "save", "tokens", "storageKey", "Companion", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CmImTokenStore {

    @NotNull
    private static final String ACCESS_EXP_UNIX = "access_exp_unix";

    @NotNull
    private static final String ACCESS_TOKEN = "access_token";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String PREFS = "cm_im_tokens";

    @NotNull
    private static final String SESSION_EXP_UNIX = "session_exp_unix";

    @NotNull
    private static final String SESSION_TOKEN = "session_token";

    @NotNull
    private static final String TOKENS_JSON = "tokens_json";

    @NotNull
    private static final String TOKENS_JSON_PREFIX = "tokens_json:";

    @NotNull
    private final SharedPreferences prefs;

    /* JADX WARN: Illegal instructions before constructor call */
    public CmImTokenStore(@NotNull Object obj) {
        obj.getClass();
        Context context = obj instanceof Context ? (Context) obj : null;
        if (context == null) {
            zg0.p("context must be android.content.Context");
            throw null;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS, 0);
        sharedPreferences.getClass();
        this(sharedPreferences);
    }

    private final void discardLegacyTokens() {
        if (this.prefs.contains(TOKENS_JSON) || this.prefs.contains("access_token") || this.prefs.contains(SESSION_TOKEN) || this.prefs.contains(ACCESS_EXP_UNIX) || this.prefs.contains(SESSION_EXP_UNIX)) {
            this.prefs.edit().remove(TOKENS_JSON).remove("access_token").remove(SESSION_TOKEN).remove(ACCESS_EXP_UNIX).remove(SESSION_EXP_UNIX).apply();
        }
    }

    private final String storageKey(String userKey) {
        return jl5.h(TOKENS_JSON_PREFIX, userKey);
    }

    public final void clear(@NotNull String userKey) {
        userKey.getClass();
        this.prefs.edit().remove(storageKey(userKey)).remove(TOKENS_JSON).remove("access_token").remove(SESSION_TOKEN).remove(ACCESS_EXP_UNIX).remove(SESSION_EXP_UNIX).apply();
    }

    @Nullable
    public final CmImTokens load(@NotNull String userKey) {
        userKey.getClass();
        discardLegacyTokens();
        String string = this.prefs.getString(storageKey(userKey), "");
        if (string == null || string.length() == 0) {
            return null;
        }
        return INSTANCE.toTokens(string);
    }

    public final void save(@NotNull String userKey, @NotNull CmImTokens tokens) {
        userKey.getClass();
        tokens.getClass();
        this.prefs.edit().remove(TOKENS_JSON).remove("access_token").remove(SESSION_TOKEN).remove(ACCESS_EXP_UNIX).remove(SESSION_EXP_UNIX).putString(storageKey(userKey), INSTANCE.toJson(tokens)).apply();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\f\u0010\u000b\u001a\u00020\u0004*\u00020\u0004H\u0002J\u0014\u0010\f\u001a\u00020\r*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002J\u0014\u0010\u000f\u001a\u00020\u0010*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002J\u0014\u0010\u0011\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002J\f\u0010\u0012\u001a\u00020\u0004*\u00020\u0013H\u0002J\f\u0010\u0014\u001a\u00020\u0013*\u00020\u0004H\u0002J\f\u0010\u0015\u001a\u00020\u0004*\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/crazymaple/im/token/CmImTokenStore$Companion;", "", "()V", "ACCESS_EXP_UNIX", "", "ACCESS_TOKEN", "PREFS", "SESSION_EXP_UNIX", "SESSION_TOKEN", "TOKENS_JSON", "TOKENS_JSON_PREFIX", "escapeJson", "jsonBoolean", "", TJKeyValueStorageKt.KEY, "jsonLong", "", "jsonString", "toJson", "Lcom/crazymaple/im/token/CmImTokens;", "toTokens", "unescapeJson", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String escapeJson(String str) {
            return d.u(d.u(str, "\\", "\\\\", false), "\"", "\\\"", false);
        }

        private final boolean jsonBoolean(String str, String str2) {
            String str3;
            Boolean boolV0;
            StringBuilder sb = new StringBuilder("\"");
            Regex.Companion.getClass();
            str2.getClass();
            String strQuote = Pattern.quote(str2);
            strQuote.getClass();
            sb.append(strQuote);
            sb.append("\"\\s*:\\s*(true|false)");
            MatchResult matchResultFind$default = Regex.find$default(new Regex(sb.toString()), str, 0, 2, null);
            if (matchResultFind$default == null || (str3 = (String) matchResultFind$default.c().get(1)) == null || (boolV0 = StringsKt.v0(str3)) == null) {
                return false;
            }
            return boolV0.booleanValue();
        }

        private final long jsonLong(String str, String str2) {
            String str3;
            Long lW0;
            StringBuilder sb = new StringBuilder("\"");
            Regex.Companion.getClass();
            str2.getClass();
            String strQuote = Pattern.quote(str2);
            strQuote.getClass();
            sb.append(strQuote);
            sb.append("\"\\s*:\\s*(-?\\d+)");
            MatchResult matchResultFind$default = Regex.find$default(new Regex(sb.toString()), str, 0, 2, null);
            if (matchResultFind$default == null || (str3 = (String) matchResultFind$default.c().get(1)) == null || (lW0 = StringsKt.w0(str3)) == null) {
                return 0L;
            }
            return lW0.longValue();
        }

        private final String jsonString(String str, String str2) {
            String str3;
            StringBuilder sb = new StringBuilder("\"");
            Regex.Companion.getClass();
            str2.getClass();
            String strQuote = Pattern.quote(str2);
            strQuote.getClass();
            sb.append(strQuote);
            sb.append("\"\\s*:\\s*\"((?:\\\\.|[^\"\\\\])*)\"");
            String strUnescapeJson = null;
            MatchResult matchResultFind$default = Regex.find$default(new Regex(sb.toString()), str, 0, 2, null);
            if (matchResultFind$default != null && (str3 = (String) matchResultFind$default.c().get(1)) != null) {
                strUnescapeJson = unescapeJson(str3);
            }
            return strUnescapeJson == null ? "" : strUnescapeJson;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String toJson(CmImTokens cmImTokens) {
            StringBuilder sb = new StringBuilder("{\"access_token\":\"");
            sb.append(escapeJson(cmImTokens.accessToken));
            sb.append("\",\"session_token\":\"");
            sb.append(escapeJson(cmImTokens.sessionToken));
            sb.append("\",\"access_exp_unix\":");
            sb.append(cmImTokens.accessExpUnix);
            sb.append(",\"session_exp_unix\":");
            sb.append(cmImTokens.sessionExpUnix);
            sb.append(",\"endpoint\":\"");
            sb.append(escapeJson(cmImTokens.endpoint));
            sb.append("\",\"tracking_report_enabled\":");
            sb.append(cmImTokens.trackingReportEnabled);
            sb.append(",\"max_reconnect_interval_ms\":");
            return js1.j(sb, cmImTokens.maxReconnectIntervalMs, '}');
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final CmImTokens toTokens(String str) {
            return new CmImTokens(jsonString(str, "access_token"), jsonString(str, CmImTokenStore.SESSION_TOKEN), jsonLong(str, CmImTokenStore.ACCESS_EXP_UNIX), jsonLong(str, CmImTokenStore.SESSION_EXP_UNIX), jsonString(str, "endpoint"), jsonBoolean(str, "tracking_report_enabled"), jsonLong(str, "max_reconnect_interval_ms"));
        }

        private final String unescapeJson(String str) {
            return d.u(d.u(str, "\\\"", "\"", false), "\\\\", "\\", false);
        }

        private Companion() {
        }
    }

    public CmImTokenStore(@NotNull SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        this.prefs = sharedPreferences;
    }
}
