package com.newleaf.app.android.victor.report.entity;

import java.io.Serializable;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class PerformanceParams implements Serializable {
    private static final long serialVersionUID = 1;
    public Long id;
    public int level;
    public LinkedHashMap<String, Object> properties;
    public String reportParams;

    public PerformanceParams(Long l, String str, int i2) {
        this.id = l;
        this.reportParams = str;
        this.level = i2;
    }

    public Long getId() {
        return this.id;
    }

    public int getLevel() {
        return this.level;
    }

    public String getReportParams() {
        return this.reportParams;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setLevel(int i2) {
        this.level = i2;
    }

    public void setReportParams(String str) {
        this.reportParams = str;
    }

    public PerformanceParams() {
        this.level = 0;
    }
}
