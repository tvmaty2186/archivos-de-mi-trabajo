package com.crazymaple.apm.crash.internal.engine.ndk;

import defpackage.lf7;
import java.util.Collection;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0000\u0018\u0000 \t2\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/crazymaple/apm/crash/internal/engine/ndk/OpaqueValue;", "", "", "json", "<init>", "(Ljava/lang/String;)V", "Ljava/lang/String;", "getJson", "()Ljava/lang/String;", "Companion", "lf7", "observability-crash"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OpaqueValue {

    @NotNull
    public static final lf7 Companion = new lf7();

    @NotNull
    private final String json;

    public OpaqueValue(@NotNull String str) {
        str.getClass();
        this.json = str;
    }

    @Nullable
    public static final Object makeSafe(@Nullable Object obj) {
        String string;
        Companion.getClass();
        if ((obj instanceof Boolean) || (obj instanceof Number)) {
            return obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            bytes.getClass();
            if (bytes.length < 64) {
                return obj;
            }
            String strQuote = JSONObject.quote(str);
            strQuote.getClass();
            return new OpaqueValue(strQuote);
        }
        if (!(obj instanceof Map) && !(obj instanceof Collection) && !(obj instanceof Object[])) {
            return null;
        }
        Object objWrap = JSONObject.wrap(obj);
        if (objWrap == null || (string = objWrap.toString()) == null) {
            string = "null";
        }
        return new OpaqueValue(string);
    }

    @NotNull
    public final String getJson() {
        return this.json;
    }
}
