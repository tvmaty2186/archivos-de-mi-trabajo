package com.bytedance.sdk.component.lud.zb.sya;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.sdk.component.lud.htf;
import com.bytedance.sdk.component.lud.pmi;
import com.bytedance.sdk.component.lud.ry;
import com.bytedance.sdk.component.lud.thx;
import com.bytedance.sdk.component.lud.wie;
import java.io.File;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lt {
    private volatile pmi dj;
    private ExecutorService fby;
    private Context jw;
    private com.bytedance.sdk.component.lud.dj lt;
    private volatile wie sya;
    private ExecutorService ul;
    private final ry zb;
    private Map<String, List<sya>> ycx = new ConcurrentHashMap();
    private Map<String, com.bytedance.sdk.component.lud.sya> lud = new ConcurrentHashMap();

    public lt(Context context, ry ryVar) {
        this.zb = (ry) ul.ycx(ryVar);
        this.jw = context;
        com.bytedance.sdk.component.lud.zb.sya.ycx.zb.ycx(context, ryVar.lud());
    }

    private com.bytedance.sdk.component.lud.sya dj(com.bytedance.sdk.component.lud.zb zbVar) {
        com.bytedance.sdk.component.lud.sya syaVarDj = this.zb.dj();
        return syaVarDj != null ? syaVarDj : new com.bytedance.sdk.component.lud.zb.sya.ycx.ycx.zb(zbVar.fby(), zbVar.ycx());
    }

    private ExecutorService ea() {
        ExecutorService executorServiceYcx = this.zb.ycx();
        return executorServiceYcx != null ? executorServiceYcx : com.bytedance.sdk.component.lud.zb.ycx.zb.ycx();
    }

    private com.bytedance.sdk.component.lud.dj jc() {
        com.bytedance.sdk.component.lud.dj djVarSya = this.zb.sya();
        return djVarSya == null ? new com.bytedance.sdk.component.lud.ycx.ycx() : djVarSya;
    }

    public ExecutorService fby() {
        ExecutorService executorServiceZb;
        htf htfVarZb = this.zb.zb();
        if (htfVarZb != null && (executorServiceZb = htfVarZb.zb()) != null) {
            return executorServiceZb;
        }
        if (this.fby == null) {
            this.fby = com.bytedance.sdk.component.lud.zb.ycx.zb.ycx();
        }
        return this.fby;
    }

    public Map<String, List<sya>> jw() {
        return this.ycx;
    }

    public ExecutorService lt() {
        ExecutorService executorServiceYcx;
        htf htfVarZb = this.zb.zb();
        if (htfVarZb != null && (executorServiceYcx = htfVarZb.ycx()) != null) {
            return executorServiceYcx;
        }
        if (this.ul == null) {
            this.ul = ea();
        }
        return this.ul;
    }

    public com.bytedance.sdk.component.lud.dj lud() {
        if (this.lt == null) {
            this.lt = jc();
        }
        return this.lt;
    }

    public com.bytedance.sdk.component.lud.sya sya(com.bytedance.sdk.component.lud.zb zbVar) {
        if (zbVar == null) {
            zbVar = com.bytedance.sdk.component.lud.zb.sya.ycx.zb.jw();
        }
        String string = zbVar.fby().toString();
        com.bytedance.sdk.component.lud.sya syaVar = this.lud.get(string);
        if (syaVar != null) {
            return syaVar;
        }
        com.bytedance.sdk.component.lud.sya syaVarDj = dj(zbVar);
        this.lud.put(string, syaVarDj);
        return syaVarDj;
    }

    public thx ul() {
        ry ryVar = this.zb;
        if (ryVar != null) {
            return ryVar.lt();
        }
        return null;
    }

    public wie ycx(com.bytedance.sdk.component.lud.zb zbVar) {
        if (zbVar == null) {
            zbVar = com.bytedance.sdk.component.lud.zb.sya.ycx.zb.jw();
        }
        if (this.sya == null) {
            synchronized (com.bytedance.sdk.component.lud.zb.sya.ycx.zb.sya.class) {
                try {
                    if (this.sya == null) {
                        this.sya = new com.bytedance.sdk.component.lud.zb.sya.ycx.zb.sya(new com.bytedance.sdk.component.lud.zb.sya.ycx.zb.ycx(zbVar.zb(), zbVar.sya()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.sya;
    }

    public pmi zb(com.bytedance.sdk.component.lud.zb zbVar) {
        if (zbVar == null) {
            zbVar = com.bytedance.sdk.component.lud.zb.sya.ycx.zb.jw();
        }
        if (this.dj == null) {
            synchronized (com.bytedance.sdk.component.lud.zb.sya.ycx.zb.zb.class) {
                try {
                    if (this.dj == null) {
                        this.dj = new com.bytedance.sdk.component.lud.zb.sya.ycx.zb.zb(zbVar.zb(), zbVar.dj());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.dj;
    }

    public Collection<com.bytedance.sdk.component.lud.sya> dj() {
        return this.lud.values();
    }

    public pmi sya() {
        return this.dj;
    }

    public boolean zb() {
        return this.zb.ul();
    }

    public Context ycx() {
        return this.jw;
    }

    public com.bytedance.sdk.component.lud.sya ycx(String str) {
        return sya(com.bytedance.sdk.component.lud.zb.sya.ycx.zb.ycx(new File(str)));
    }

    public com.bytedance.sdk.component.lud.zb.sya.zb.zb ycx(sya syaVar) {
        ImageView.ScaleType scaleTypeJw = syaVar.jw();
        if (scaleTypeJw == null) {
            scaleTypeJw = com.bytedance.sdk.component.lud.zb.sya.zb.zb.ycx;
        }
        ImageView.ScaleType scaleType = scaleTypeJw;
        Bitmap.Config configJc = syaVar.jc();
        if (configJc == null) {
            configJc = com.bytedance.sdk.component.lud.zb.sya.zb.zb.zb;
        }
        return new com.bytedance.sdk.component.lud.zb.sya.zb.zb(syaVar.zb(), syaVar.sya(), scaleType, configJc, syaVar.dj(), syaVar.lud());
    }
}
