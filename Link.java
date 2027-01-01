package com.aliyun.sls.android.ot;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class Link {
    private String spanId;
    private String traceId;
    private final Object lock = new Object();
    private final List<Attribute> attributes = new ArrayList();

    private Link(String str, String str2) {
        this.traceId = str;
        this.spanId = str2;
    }

    public static Link create(String str, String str2) {
        return new Link(str, str2);
    }

    public Link addAttribute(List<Attribute> list) {
        if (list == null) {
            return this;
        }
        synchronized (this.lock) {
            this.attributes.addAll(list);
        }
        return this;
    }

    public List<Attribute> getAttributes() {
        List<Attribute> list;
        synchronized (this.lock) {
            list = this.attributes;
        }
        return list;
    }

    public String getSpanId() {
        String str;
        synchronized (this.lock) {
            str = this.spanId;
        }
        return str;
    }

    public String getTraceId() {
        String str;
        synchronized (this.lock) {
            str = this.traceId;
        }
        return str;
    }

    public void setSpanId(String str) {
        synchronized (this.lock) {
            this.spanId = str;
        }
    }

    public void setTraceId(String str) {
        synchronized (this.lock) {
            this.traceId = str;
        }
    }

    public Link addAttribute(Attribute... attributeArr) {
        if (attributeArr == null) {
            return this;
        }
        addAttribute(Arrays.asList(attributeArr));
        return this;
    }
}
