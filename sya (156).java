package com.bytedance.adsdk.ugeno.ycx;

import defpackage.dv9;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class sya {
    private String dj;
    private String fby;
    private JSONObject jc;
    private int jw = 1;
    private ycx lt;
    private long lud;
    private int sya;
    private String ul;
    private Map<String, TreeMap<Float, String>> ycx;
    private long zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        public String ycx;
        public String zb;
    }

    public int dj() {
        return this.sya;
    }

    public String fby() {
        return this.ul;
    }

    public int jc() {
        return this.jw;
    }

    public String jw() {
        return this.fby;
    }

    public long lt() {
        return this.lud;
    }

    public String lud() {
        return this.dj;
    }

    public long sya() {
        return this.zb;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AnimationModel{mKeyFramesMap=");
        sb.append(this.ycx);
        sb.append(", mDuration=");
        sb.append(this.zb);
        sb.append(", mPlayCount=");
        sb.append(this.sya);
        sb.append(", mPlayDirection=");
        sb.append(this.dj);
        sb.append(", mDelay=");
        sb.append(this.lud);
        sb.append(", mName=");
        sb.append(this.fby);
        sb.append(", mPlayState=");
        sb.append(this.jw);
        sb.append(", mTransformOrigin='");
        sb.append(this.lt);
        sb.append("', mTimingFunction='");
        return dv9.l(sb, this.ul, "'}");
    }

    public ycx ul() {
        return this.lt;
    }

    public JSONObject ycx() {
        return this.jc;
    }

    public Map<String, TreeMap<Float, String>> zb() {
        return this.ycx;
    }

    public void sya(String str) {
        this.fby = str;
    }

    public void ycx(JSONObject jSONObject) {
        this.jc = jSONObject;
    }

    public void zb(long j) {
        this.lud = j;
    }

    public void ycx(Map<String, TreeMap<Float, String>> map) {
        this.ycx = map;
    }

    public void zb(String str) {
        this.ul = str;
    }

    public void ycx(long j) {
        this.zb = j;
    }

    public void zb(int i2) {
        this.jw = i2;
    }

    public void ycx(int i2) {
        this.sya = i2;
    }

    public void ycx(String str) {
        this.dj = str;
    }

    public void ycx(ycx ycxVar) {
        this.lt = ycxVar;
    }
}
