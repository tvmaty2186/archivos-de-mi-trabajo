package com.bytedance.sdk.component.lud.ycx;

import com.bytedance.sdk.component.lud.lt;
import com.bytedance.sdk.component.lud.ul;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya<T> implements lt {
    private String dj;
    private ul lud;
    private T sya;
    Map<String, String> ycx;
    private int zb;

    public sya(int i2, T t, String str) {
        this.zb = i2;
        this.sya = t;
        this.dj = str;
    }

    @Override // com.bytedance.sdk.component.lud.lt
    public String sya() {
        return this.dj;
    }

    public void ycx(ul ulVar) {
        this.lud = ulVar;
    }

    @Override // com.bytedance.sdk.component.lud.lt
    public T zb() {
        return this.sya;
    }

    @Override // com.bytedance.sdk.component.lud.lt
    public int ycx() {
        return this.zb;
    }

    public sya(int i2, T t, String str, Map<String, String> map) {
        this(i2, t, str);
        this.ycx = map;
    }
}
