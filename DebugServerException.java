package com.facebook.react.common;

import com.tiktok.appevents.contents.TTContentsEventConstants;
import defpackage.jl5;
import defpackage.q32;
import defpackage.xi3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\t\b\u0000\u0018\u0000 \u00142\u00060\u0001j\u0002`\u0002:\u0001\u0015B)\b\u0012\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\u000bB\u001b\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/facebook/react/common/DebugServerException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "", TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, "fileName", "", "lineNumber", "column", "<init>", "(Ljava/lang/String;Ljava/lang/String;II)V", "(Ljava/lang/String;)V", "detailMessage", "", "throwable", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "originalMessage", "Ljava/lang/String;", "getOriginalMessage", "()Ljava/lang/String;", "Companion", "q32", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DebugServerException extends RuntimeException {

    @NotNull
    public static final q32 Companion = new q32();

    @NotNull
    private static final String GENERIC_ERROR_MESSAGE = "\n\nTry the following to fix the issue:\n\\u2022 Ensure that Metro is running\n\\u2022 Ensure that your device/emulator is connected to your machine and has USB debugging enabled - run 'adb devices' to see a list of connected devices\n\\u2022 Ensure Airplane Mode is disabled\n\\u2022 If you're on a physical device connected to the same machine, run 'adb reverse tcp:<PORT> tcp:<PORT> to forward requests from your device\n\\u2022 If your device is on the same Wi-Fi network, set 'Debug server host & port for device' in 'Dev settings' to your machine's IP address and the port of the local dev server - e.g. 10.0.1.1:<PORT>\n\n";

    @NotNull
    private final String originalMessage;

    private DebugServerException(String str, String str2, int i2, int i3) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("\n  at ");
        sb.append(str2);
        sb.append(":");
        sb.append(i2);
        super(jl5.j(sb, ":", i3));
        this.originalMessage = str;
    }

    @NotNull
    public static final DebugServerException makeGeneric(@NotNull String str, @NotNull String str2, @Nullable Throwable th) {
        Companion.getClass();
        str.getClass();
        str2.getClass();
        return q32.a(str, str2, "", th);
    }

    @Nullable
    public static final DebugServerException parse(@Nullable String str, @Nullable String str2) {
        Companion.getClass();
        if (str2 == null || str2.length() == 0) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            String string = jSONObject.getString("filename");
            String string2 = jSONObject.getString("message");
            string2.getClass();
            string.getClass();
            return new DebugServerException(string2, q32.b(string), jSONObject.getInt("lineNumber"), jSONObject.getInt("column"), null);
        } catch (JSONException e) {
            xi3.m(e, "ReactNative", "Could not parse DebugServerException from: ".concat(str2));
            return null;
        }
    }

    @NotNull
    public final String getOriginalMessage() {
        return this.originalMessage;
    }

    @NotNull
    public static final DebugServerException makeGeneric(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable Throwable th) {
        Companion.getClass();
        return q32.a(str, str2, str3, th);
    }

    public /* synthetic */ DebugServerException(String str, String str2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i2, i3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DebugServerException(@NotNull String str) {
        super(str);
        str.getClass();
        this.originalMessage = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DebugServerException(@NotNull String str, @Nullable Throwable th) {
        super(str, th);
        str.getClass();
        this.originalMessage = str;
    }
}
