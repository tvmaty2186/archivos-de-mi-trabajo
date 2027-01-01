package com.bykv.vk.openvk.ycx.ycx.ycx.sya;

import android.os.Build;
import android.text.TextUtils;
import java.io.File;
import java.io.Serializable;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya implements Serializable {
    private int av;
    private int dv;
    private String dy;
    private boolean ea;
    private String fby;
    private long htf;
    private boolean jc;
    private boolean jw;
    private zb lt;
    private final int ok;
    private int pmi;
    public int sya;
    private boolean thx;
    private int tn;
    private String uh;
    private zb ul;
    private int wie;
    private boolean wwx;
    public String zb;
    private int ry = 204800;
    private int xkz = 0;
    private int syc = 0;
    protected float ycx = -1.0f;
    public final HashMap<String, Object> dj = new HashMap<>();
    private int oty = 10000;
    private int hf = 10000;
    private int tru = 10000;
    private int bhi = 0;
    public int lud = 1;
    private JSONObject rmf = new JSONObject();

    public sya(String str, zb zbVar, zb zbVar2, int i2, int i3, int i4) {
        this.tn = 0;
        this.dv = 0;
        this.fby = str;
        this.lt = zbVar;
        this.ul = zbVar2;
        this.tn = i2;
        this.dv = i3;
        this.ok = i4;
    }

    public int av() {
        return this.ok;
    }

    public boolean bhi() {
        return this.ea;
    }

    public int dj() {
        return this.rmf.optInt("pitaya_cache_size", 0);
    }

    public zb dv() {
        return this.ul;
    }

    public String dy() {
        if (xkz()) {
            return this.ul.ea();
        }
        zb zbVar = this.lt;
        if (zbVar != null) {
            return zbVar.ea();
        }
        return null;
    }

    public boolean ea() {
        return this.thx;
    }

    public int fby() {
        return this.wie;
    }

    public boolean hf() {
        return this.jc;
    }

    public int htf() {
        return this.hf;
    }

    public long jc() {
        return this.htf;
    }

    public int jw() {
        return this.pmi;
    }

    public int lt() {
        if (xkz()) {
            return this.ul.syc();
        }
        zb zbVar = this.lt;
        if (zbVar != null) {
            return zbVar.syc();
        }
        return 0;
    }

    public synchronized Object lud(String str) {
        return this.dj.get(str);
    }

    public long ok() {
        if (xkz()) {
            return this.ul.lud();
        }
        zb zbVar = this.lt;
        if (zbVar != null) {
            return zbVar.lud();
        }
        return 0L;
    }

    public boolean oty() {
        return this.jw;
    }

    public int pmi() {
        return this.tn;
    }

    public boolean ry() {
        if (xkz()) {
            return this.ul.thx();
        }
        zb zbVar = this.lt;
        if (zbVar != null) {
            return zbVar.thx();
        }
        return true;
    }

    public JSONObject sya() {
        return this.rmf;
    }

    public float syc() {
        float f = this.ycx;
        if (f != -1.0f) {
            return f;
        }
        if (xkz()) {
            return this.ul.fby();
        }
        zb zbVar = this.lt;
        if (zbVar != null) {
            return zbVar.fby();
        }
        return -1.0f;
    }

    public int thx() {
        return this.tru;
    }

    public zb tn() {
        return this.lt;
    }

    public File tru() {
        String strWie = wie();
        if (this.fby == null || strWie == null) {
            return null;
        }
        return new File(this.fby, strWie);
    }

    public int uh() {
        return this.oty;
    }

    public boolean ul() {
        return this.wwx;
    }

    public String wie() {
        if (xkz()) {
            return this.ul.xkz();
        }
        zb zbVar = this.lt;
        if (zbVar != null) {
            return zbVar.xkz();
        }
        return null;
    }

    public int wwx() {
        return this.bhi;
    }

    public boolean xkz() {
        zb zbVar;
        return this.dv == 1 && (zbVar = this.ul) != null && !TextUtils.isEmpty(zbVar.ea()) && Build.VERSION.SDK_INT >= 26;
    }

    public boolean ycx() {
        int i2 = this.av;
        return i2 == 1 || i2 == 2;
    }

    public boolean zb() {
        return this.av == 2;
    }

    public void fby(int i2) {
        this.bhi = i2;
    }

    public void sya(int i2) {
        this.pmi = i2;
    }

    public void ul(int i2) {
        this.tru = i2;
    }

    public void sya(String str) {
        this.uh = str;
    }

    public void sya(boolean z) {
        this.jc = z;
    }

    public void zb(String str) {
        this.dy = str;
    }

    public void dj(String str) {
        this.zb = str;
    }

    public void zb(int i2) {
        this.wie = i2;
    }

    public void dj(int i2) {
        this.sya = i2;
    }

    public void zb(boolean z) {
        this.jw = z;
    }

    public void dj(boolean z) {
        this.ea = z;
    }

    public String lud() {
        return this.fby;
    }

    public void ycx(int i2) {
        this.av = i2;
    }

    public void lud(int i2) {
        this.oty = i2;
    }

    public void ycx(String str) {
        this.fby = str;
    }

    public void ycx(long j) {
        this.htf = j;
    }

    public void ycx(boolean z) {
        this.thx = z;
    }

    public synchronized void ycx(String str, Object obj) {
        this.dj.put(str, obj);
    }

    public void lt(int i2) {
        this.hf = i2;
    }
}
