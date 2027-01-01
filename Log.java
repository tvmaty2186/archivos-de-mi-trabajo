package com.aliyun.sls.android.producer;

import android.text.TextUtils;
import com.aliyun.sls.android.producer.utils.TimeUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class Log {
    private final Map<String, String> content = new LinkedHashMap();
    private final Object lock = new Object();
    private long logTime = TimeUtils.getInstance().getTimeInMillis();

    public Map<String, String> getContent() {
        Map<String, String> map;
        synchronized (this.lock) {
            map = this.content;
        }
        return map;
    }

    public long getLogTime() {
        return this.logTime;
    }

    public String numberToString(Number number) {
        try {
            return JSONObject.numberToString(number);
        } catch (JSONException unused) {
            return "";
        }
    }

    public void putContent(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        try {
            jSONObject2 = new JSONObject(jSONObject.toString());
        } catch (JSONException unused) {
            jSONObject2 = null;
        }
        if (jSONObject2 == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject2.keys();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.isEmpty(next)) {
                Object objOpt = jSONObject2.opt(next);
                if (objOpt == null || JSONObject.NULL == objOpt || (objOpt instanceof Boolean)) {
                    linkedHashMap.put(next, String.valueOf(objOpt));
                } else if (objOpt instanceof JSONObject) {
                    linkedHashMap.put(next, ((JSONObject) objOpt).toString());
                } else if (objOpt instanceof JSONArray) {
                    linkedHashMap.put(next, ((JSONArray) objOpt).toString());
                } else if (objOpt instanceof Number) {
                    linkedHashMap.put(next, numberToString((Number) objOpt));
                } else {
                    linkedHashMap.put(next, objOpt.toString());
                }
            }
        }
        putContents(linkedHashMap);
    }

    public void putContents(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        synchronized (this.lock) {
            this.content.putAll(new LinkedHashMap(map));
        }
    }

    @Deprecated
    public void setLogTime(long j) {
        this.logTime = j;
    }

    public void putContent(String str, int i2) {
        synchronized (this.lock) {
            this.content.put(str, String.valueOf(i2));
        }
    }

    public void putContent(String str, long j) {
        synchronized (this.lock) {
            this.content.put(str, String.valueOf(j));
        }
    }

    public void putContent(String str, boolean z) {
        synchronized (this.lock) {
            this.content.put(str, String.valueOf(z));
        }
    }

    public void putContent(String str, float f) {
        synchronized (this.lock) {
            this.content.put(str, String.valueOf(f));
        }
    }

    public void putContent(String str, double d) {
        synchronized (this.lock) {
            this.content.put(str, String.valueOf(d));
        }
    }

    public void putContent(String str, JSONObject jSONObject) {
        synchronized (this.lock) {
            Map<String, String> map = this.content;
            try {
                if (jSONObject != null) {
                    map.put(str, jSONObject.toString());
                } else {
                    map.put(str, "null");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void putContent(String str, JSONArray jSONArray) {
        synchronized (this.lock) {
            Map<String, String> map = this.content;
            try {
                if (jSONArray != null) {
                    map.put(str, jSONArray.toString());
                } else {
                    map.put(str, "null");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void putContent(String str, String str2) {
        synchronized (this.lock) {
            this.content.put(str, str2);
        }
    }
}
