package com.aliyun.sls.android.ot.logs;

import android.util.Pair;
import com.aliyun.sls.android.ot.Attribute;
import com.aliyun.sls.android.ot.utils.JSONUtils;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class Record {
    protected String severityNumber;
    protected String severityText;
    protected String spanId;
    protected Long timeUnixNano;
    protected String traceId;
    protected Body body = new Body();
    protected List<Attribute> attributes = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Body {
        protected String stringValue;

        public String getStringValue() {
            return this.stringValue;
        }

        public void setStringValue(String str) {
            this.stringValue = str;
        }
    }

    public Record addAttribute(Attribute... attributeArr) {
        if (attributeArr == null) {
            return this;
        }
        this.attributes.addAll(Arrays.asList(attributeArr));
        return this;
    }

    public String getSpanId() {
        return this.spanId;
    }

    public String getTraceId() {
        return this.traceId;
    }

    public void setSpanId(String str) {
        this.spanId = str;
    }

    public void setTraceId(String str) {
        this.traceId = str;
    }

    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        JSONUtils.put(jSONObject, "timeUnixNano", Long.valueOf(this.timeUnixNano.longValue() / 1000));
        JSONUtils.put(jSONObject, "severityNumber", this.severityNumber);
        JSONUtils.put(jSONObject, "severityText", this.severityText);
        JSONUtils.put(jSONObject, TtmlNode.TAG_BODY, JSONUtils.object(Pair.create("stringValue", this.body.stringValue)));
        JSONUtils.put(jSONObject, "severityText", this.severityText);
        JSONUtils.put(jSONObject, "attributes", Attribute.toJsonArray(this.attributes));
        JSONUtils.put(jSONObject, "traceId", this.traceId);
        JSONUtils.put(jSONObject, "spanId", this.spanId);
        return jSONObject;
    }

    public Record addAttribute(List<Attribute> list) {
        if (list == null) {
            return this;
        }
        this.attributes.addAll(list);
        return this;
    }

    public static JSONArray toJson(Record... recordArr) {
        if (recordArr == null) {
            return null;
        }
        return toJson((List<Record>) Arrays.asList(recordArr));
    }

    public static JSONArray toJson(List<Record> list) {
        if (list == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<Record> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().toJson());
        }
        return jSONArray;
    }
}
