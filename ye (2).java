package io.adjoe.core.net;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ye implements m6 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final boolean f;

    public ye(StackTraceElement stackTraceElement) {
        stackTraceElement.getClass();
        String methodName = stackTraceElement.getMethodName();
        methodName.getClass();
        this.a = methodName;
        String className = stackTraceElement.getClassName();
        className.getClass();
        this.b = className;
        this.c = stackTraceElement.getFileName();
        this.d = stackTraceElement.getFileName();
        this.e = stackTraceElement.getLineNumber();
        this.f = !kg.a(className);
    }

    @Override // io.adjoe.core.net.m6
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("function", this.a).put("module", this.b).put("filename", this.c).put("abs_path", this.d).put("lineno", this.e).put("in_app", this.f);
        jSONObjectPut.getClass();
        return jSONObjectPut;
    }
}
