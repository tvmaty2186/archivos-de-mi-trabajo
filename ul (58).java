package com.bytedance.sdk.component.ycx;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.lang.reflect.Type;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
class ul {
    private jc ycx;

    private ul(jc jcVar) {
        this.ycx = jcVar;
    }

    public <T> T ycx(String str, Type type) throws JSONException {
        ycx(str);
        return (type.equals(JSONObject.class) || ((type instanceof Class) && JSONObject.class.isAssignableFrom((Class) type))) ? (T) new JSONObject(str) : (T) this.ycx.ycx(str, type);
    }

    public static ul ycx(jc jcVar) {
        return new ul(jcVar);
    }

    public <T> String ycx(T t) {
        String string;
        if (t == null) {
            return JsonUtils.EMPTY_JSON;
        }
        if (!(t instanceof JSONObject) && !(t instanceof JSONArray)) {
            string = this.ycx.ycx(t);
        } else {
            string = t.toString();
        }
        ycx(string);
        return string;
    }

    private static void ycx(String str) {
        if (str.startsWith("{") && str.endsWith("}")) {
            return;
        }
        fby.ycx(new IllegalArgumentException("Param is not allowed to be List or JSONArray, rawString:\n ".concat(str)));
    }
}
