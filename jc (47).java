package com.bytedance.adsdk.ugeno.lud.dj;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class jc extends sya implements com.bytedance.adsdk.ugeno.fby.jw.ycx {
    private boolean dv;
    private int dy;
    private int ea;
    private boolean htf;
    private int ok;
    private final List<ea> oty;
    private int pmi;
    private String ry;
    private int syc;
    private boolean thx;
    private int tn;
    private boolean uh;
    private Handler wie;
    private long wwx;
    private int xkz;

    public jc(Context context) {
        super(context);
        this.ok = 0;
        this.ry = "";
        this.xkz = 0;
        this.syc = 0;
        this.dy = 0;
        this.wie = new com.bytedance.adsdk.ugeno.fby.jw(Looper.getMainLooper(), this);
        this.pmi = 0;
        this.uh = false;
        this.htf = false;
        this.thx = false;
        this.wwx = 0L;
        this.tn = 0;
        this.dv = false;
        this.oty = new ArrayList();
    }

    private void ea() {
        if (this.thx) {
            this.thx = false;
            int i2 = this.tn;
            this.tn = 0;
            zb(i2);
        }
    }

    private void fby() {
        if (this.htf) {
            return;
        }
        this.htf = true;
        this.uh = false;
        this.thx = false;
        this.tn = 0;
        this.dv = false;
        this.dy = 0;
        ok();
        zb(this.ok);
        jw();
    }

    private void jc() {
        if (this.thx) {
            return;
        }
        this.tn = (int) Math.max(0L, this.wwx - SystemClock.uptimeMillis());
        this.wie.removeMessages(1001);
        this.thx = true;
    }

    private void jw() {
        if (this.htf) {
            com.bytedance.adsdk.ugeno.zb.sya syaVar = this.zb;
            View viewEa = syaVar != null ? syaVar.ea() : null;
            if ((this.syc & 2) != 0 && viewEa != null && viewEa.getVisibility() != 0) {
                this.dy |= 2;
            }
            if ((this.syc & 1) != 0 && viewEa != null && !viewEa.hasWindowFocus()) {
                this.dy |= 1;
            }
            if (this.dy != 0) {
                jc();
            } else {
                ea();
            }
        }
    }

    private void ok() {
        if (this.oty.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.oty);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((ea) obj).ycx(this.ry);
        }
    }

    private void ry() {
        if (this.oty.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.oty);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((ea) obj).zb(this.ry);
        }
    }

    private void zb(int i2) {
        this.wie.removeMessages(1001);
        long jMax = Math.max(0, i2);
        this.wwx = SystemClock.uptimeMillis() + jMax;
        this.wie.sendEmptyMessageDelayed(1001, jMax);
    }

    @Override // com.bytedance.adsdk.ugeno.lud.dj.sya
    public void sya() {
        super.sya();
        Map<String, Object> map = this.lud;
        if (map == null) {
            this.ry = "";
            return;
        }
        Object obj = map.get("name");
        if (obj != null) {
            this.ry = String.valueOf(obj);
        } else {
            this.ry = "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a4  */
    @Override // com.bytedance.adsdk.ugeno.lud.dj.sya
    public boolean ycx(Object... objArr) {
        Map<String, Object> map = this.lud;
        if (map != null) {
            Object obj = map.get("name");
            if (obj != null) {
                this.ry = String.valueOf(obj);
            } else {
                this.ry = "";
            }
            Object obj2 = this.lud.get("condition");
            if (obj2 != null) {
                this.xkz = com.bytedance.adsdk.ugeno.fby.sya.ycx(String.valueOf(obj2), 0);
            } else {
                this.xkz = 0;
            }
            Object obj3 = this.lud.get("pauseMode");
            if (obj3 != null) {
                this.syc = com.bytedance.adsdk.ugeno.fby.sya.ycx(String.valueOf(obj3), 0);
            } else {
                this.syc = 0;
            }
            Object obj4 = this.lud.get("loop");
            if (obj4 != null) {
                this.ea = com.bytedance.adsdk.ugeno.fby.sya.ycx(String.valueOf(obj4), 1);
            } else {
                this.ea = 1;
            }
            int i2 = this.ea;
            if (i2 <= 0) {
                this.pmi = -1;
            } else {
                this.pmi = i2;
            }
            Object obj5 = this.lud.get("duration");
            if (obj5 == null) {
                this.ok = 0;
            } else {
                this.ok = com.bytedance.adsdk.ugeno.fby.sya.ycx(String.valueOf(obj5), 0);
            }
        }
        int i3 = this.xkz;
        if (i3 == 0) {
            fby();
        } else if (i3 == 1) {
            com.bytedance.adsdk.ugeno.zb.sya syaVar = this.zb;
            if (syaVar == null || syaVar.ea() == null || this.zb.ea().getVisibility() != 0) {
                this.uh = true;
            } else {
                fby();
            }
        } else if (i3 == 2) {
            this.uh = true;
        } else {
            fby();
        }
        return true;
    }

    public String zb() {
        return this.ry;
    }

    public void ycx(int i2) {
        if (this.xkz == 1 && this.uh && i2 == 0) {
            fby();
        }
        if (!this.htf || (this.syc & 2) == 0) {
            return;
        }
        int i3 = this.dy;
        if (i2 == 0) {
            this.dy = i3 & (-3);
        } else {
            this.dy = i3 | 2;
        }
        jw();
    }

    public void ycx() {
        if (this.xkz == 2 && this.uh) {
            fby();
        }
    }

    public void ycx(boolean z) {
        if (!this.htf || (this.syc & 1) == 0) {
            return;
        }
        int i2 = this.dy;
        if (z) {
            this.dy = i2 & (-2);
        } else {
            this.dy = i2 | 1;
        }
        jw();
    }

    @Override // com.bytedance.adsdk.ugeno.fby.jw.ycx
    public void ycx(Message message) {
        int i2;
        int i3;
        if (message.what != 1001) {
            return;
        }
        this.ycx.ycx(this.zb, this.lt, this.sya.zb(), this.sya);
        int i4 = this.pmi - 1;
        this.pmi = i4;
        if (i4 < 0 && (i3 = this.ok) != 0) {
            zb(i3);
            return;
        }
        if (i4 > 0 && (i2 = this.ok) != 0) {
            zb(i2);
            return;
        }
        this.wie.removeMessages(1001);
        this.wwx = 0L;
        if (this.dv) {
            return;
        }
        this.dv = true;
        ry();
    }

    public void ycx(ea eaVar) {
        if (eaVar == null || this.oty.contains(eaVar)) {
            return;
        }
        this.oty.add(eaVar);
    }
}
