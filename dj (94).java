package com.bytedance.sdk.component.lud.zb.sya;

import com.bytedance.sdk.component.lud.ea;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class dj<T> implements ea {
    private T dj;
    private int ea;
    private boolean fby;
    private com.bytedance.sdk.component.lud.ul jc;
    private boolean jw;
    private int lt;
    private int lud;
    private T sya;
    private Map<String, String> ul;
    private String ycx;
    private String zb;

    @Override // com.bytedance.sdk.component.lud.ea
    public Map<String, String> dj() {
        return this.ul;
    }

    @Override // com.bytedance.sdk.component.lud.ea
    public boolean lt() {
        return this.jw;
    }

    @Override // com.bytedance.sdk.component.lud.ea
    public boolean lud() {
        return this.fby;
    }

    @Override // com.bytedance.sdk.component.lud.ea
    public T sya() {
        return this.dj;
    }

    @Override // com.bytedance.sdk.component.lud.ea
    public int ul() {
        return this.ea;
    }

    public dj ycx(sya syaVar, T t) {
        this.sya = t;
        this.ycx = syaVar.fby();
        this.zb = syaVar.ycx();
        this.lud = syaVar.zb();
        this.lt = syaVar.sya();
        this.jw = syaVar.ok();
        this.jc = syaVar.xkz();
        this.ea = syaVar.syc();
        return this;
    }

    @Override // com.bytedance.sdk.component.lud.ea
    public T zb() {
        return this.sya;
    }

    public dj ycx(sya syaVar, T t, Map<String, String> map, boolean z) {
        this.ul = map;
        this.fby = z;
        return ycx(syaVar, t);
    }

    @Override // com.bytedance.sdk.component.lud.ea
    public String ycx() {
        return this.zb;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.component.lud.ea
    public void ycx(Object obj) {
        this.dj = this.sya;
        this.sya = obj;
    }
}
