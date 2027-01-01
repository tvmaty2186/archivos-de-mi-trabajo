package com.bytedance.adsdk.ugeno.lud.dj;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lud extends sya {
    private AtomicBoolean dy;
    private float ea;
    private float ok;
    private String pmi;
    private int ry;
    private int syc;
    private com.bytedance.adsdk.ugeno.lud.ry uh;
    private int wie;
    private AtomicInteger xkz;

    public lud(Context context) {
        super(context);
        this.ry = 0;
        this.xkz = new AtomicInteger(Integer.MAX_VALUE);
        this.syc = Integer.MAX_VALUE;
        this.dy = new AtomicBoolean(true);
        this.wie = 0;
        this.pmi = "up";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x001f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
    /* JADX WARN: Code duplicated, block: B:25:0x005b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    /* JADX WARN: Code duplicated, block: B:28:0x0065  */
    /* JADX WARN: Code duplicated, block: B:30:0x006d  */
    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0076  */
    /* JADX WARN: Code duplicated, block: B:34:0x007e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0080  */
    /* JADX WARN: Code duplicated, block: B:38:0x009a  */
    /* JADX WARN: Code duplicated, block: B:40:0x009e  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a7 A[RETURN] */
    private boolean ycx(com.bytedance.adsdk.ugeno.zb.sya syaVar, MotionEvent motionEvent) {
        float x;
        float y;
        int iZb;
        int iZb2;
        String str;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.ea = motionEvent.getX();
            this.ok = motionEvent.getY();
        } else if (action == 1) {
            x = motionEvent.getX();
            y = motionEvent.getY();
            if (this.ry != 0 && this.ycx != null) {
                return ycx(syaVar, x, y);
            }
            iZb = com.bytedance.adsdk.ugeno.fby.fby.zb(this.jc, x - this.ea);
            iZb2 = com.bytedance.adsdk.ugeno.fby.fby.zb(this.jc, y - this.ok);
            str = this.pmi;
            switch (str.hashCode()) {
                case 3739:
                    if (str.equals("up")) {
                        iZb = (int) Math.abs(Math.sqrt(Math.pow(iZb2, 2.0d) + Math.pow(iZb, 2.0d)));
                    } else {
                        iZb = -iZb2;
                    }
                    break;
                case 96673:
                    str.equals("all");
                    iZb = (int) Math.abs(Math.sqrt(Math.pow(iZb2, 2.0d) + Math.pow(iZb, 2.0d)));
                    break;
                case 3089570:
                    if (str.equals("down")) {
                        iZb = (int) Math.abs(Math.sqrt(Math.pow(iZb2, 2.0d) + Math.pow(iZb, 2.0d)));
                    } else {
                        iZb = iZb2;
                    }
                    break;
                case 3317767:
                    if (str.equals(TtmlNode.LEFT)) {
                        iZb = (int) Math.abs(Math.sqrt(Math.pow(iZb2, 2.0d) + Math.pow(iZb, 2.0d)));
                    } else {
                        iZb = -iZb;
                    }
                    break;
                case 108511772:
                    if (!str.equals(TtmlNode.RIGHT)) {
                        iZb = (int) Math.abs(Math.sqrt(Math.pow(iZb2, 2.0d) + Math.pow(iZb, 2.0d)));
                    }
                    break;
                default:
                    iZb = (int) Math.abs(Math.sqrt(Math.pow(iZb2, 2.0d) + Math.pow(iZb, 2.0d)));
                    break;
            }
            if (iZb >= this.ry) {
                return false;
            }
            if (this.ycx != null) {
                this.ea = 0.0f;
                this.ok = 0.0f;
                return ycx(syaVar, x, y);
            }
        } else if (action == 3) {
            float rawX = motionEvent.getRawX();
            if (motionEvent.getRawY() != 0.0f || rawX != 0.0f) {
                x = motionEvent.getX();
                y = motionEvent.getY();
                if (this.ry != 0) {
                }
                iZb = com.bytedance.adsdk.ugeno.fby.fby.zb(this.jc, x - this.ea);
                iZb2 = com.bytedance.adsdk.ugeno.fby.fby.zb(this.jc, y - this.ok);
                str = this.pmi;
                switch (str.hashCode()) {
                    case 3739:
                        if (str.equals("up")) {
                            iZb = (int) Math.abs(Math.sqrt(Math.pow(iZb2, 2.0d) + Math.pow(iZb, 2.0d)));
                        } else {
                            iZb = -iZb2;
                        }
                        break;
                    case 96673:
                        str.equals("all");
                        iZb = (int) Math.abs(Math.sqrt(Math.pow(iZb2, 2.0d) + Math.pow(iZb, 2.0d)));
                        break;
                    case 3089570:
                        if (str.equals("down")) {
                            iZb = (int) Math.abs(Math.sqrt(Math.pow(iZb2, 2.0d) + Math.pow(iZb, 2.0d)));
                        } else {
                            iZb = iZb2;
                        }
                        break;
                    case 3317767:
                        if (str.equals(TtmlNode.LEFT)) {
                            iZb = (int) Math.abs(Math.sqrt(Math.pow(iZb2, 2.0d) + Math.pow(iZb, 2.0d)));
                        } else {
                            iZb = -iZb;
                        }
                        break;
                    case 108511772:
                        if (!str.equals(TtmlNode.RIGHT)) {
                            iZb = (int) Math.abs(Math.sqrt(Math.pow(iZb2, 2.0d) + Math.pow(iZb, 2.0d)));
                        }
                        break;
                    default:
                        iZb = (int) Math.abs(Math.sqrt(Math.pow(iZb2, 2.0d) + Math.pow(iZb, 2.0d)));
                        break;
                }
                if (iZb >= this.ry) {
                    return false;
                }
                if (this.ycx != null) {
                    this.ea = 0.0f;
                    this.ok = 0.0f;
                    return ycx(syaVar, x, y);
                }
            }
        }
        return true;
    }

    private void ycx() {
        if (this.syc == Integer.MAX_VALUE || this.zb == null || System.currentTimeMillis() - this.zb.oty() < this.syc) {
            return;
        }
        this.dy.set(false);
    }

    @Override // com.bytedance.adsdk.ugeno.lud.dj.sya
    public boolean ycx(Object... objArr) {
        Object obj;
        Object obj2;
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        Map<String, Object> map = this.lud;
        if (map != null) {
            Object obj3 = map.get("direction");
            String strValueOf = "all";
            if (obj3 != null && !TextUtils.isEmpty(String.valueOf(obj3))) {
                strValueOf = String.valueOf(obj3);
            }
            this.pmi = strValueOf;
            Object obj4 = this.lud.get("distance");
            if (obj4 == null) {
                this.ry = 0;
            } else {
                this.ry = com.bytedance.adsdk.ugeno.fby.sya.ycx(String.valueOf(obj4), 0);
            }
            if (this.xkz.get() == Integer.MAX_VALUE && (obj2 = this.lud.get("frequency")) != null) {
                this.xkz.set(com.bytedance.adsdk.ugeno.fby.sya.ycx(String.valueOf(obj2), Integer.MAX_VALUE));
            }
            if (this.syc == Integer.MAX_VALUE && (obj = this.lud.get("effectiveDuration")) != null) {
                this.syc = com.bytedance.adsdk.ugeno.fby.sya.ycx(String.valueOf(obj), Integer.MAX_VALUE);
            }
            Object obj5 = this.lud.get("inView");
            if (obj5 != null) {
                this.wie = com.bytedance.adsdk.ugeno.fby.sya.ycx(String.valueOf(obj5), 0);
            }
            Objects.toString(this.xkz);
            this.dy.get();
        }
        MotionEvent motionEvent = (MotionEvent) objArr[0];
        ycx();
        com.bytedance.adsdk.ugeno.lud.ry ryVar = this.uh;
        com.bytedance.adsdk.ugeno.zb.sya syaVar = this.zb;
        if (ryVar != null) {
            return ryVar.ycx(syaVar, motionEvent, this.ycx, this, this.pmi, this.ry, this.xkz, this.wie, this.dy.get());
        }
        return ycx(syaVar, motionEvent);
    }

    private boolean ycx(com.bytedance.adsdk.ugeno.zb.sya syaVar, float f, float f2) {
        if (this.xkz.get() <= 0 || !this.dy.get()) {
            return false;
        }
        if (this.wie == 1 && !ycx(syaVar.ea(), f, f2)) {
            return false;
        }
        this.ycx.ycx(syaVar, this.lt, this.sya.zb(), this.sya);
        if (this.xkz.get() != Integer.MAX_VALUE) {
            this.xkz.decrementAndGet();
        }
        return true;
    }

    private boolean ycx(View view, float f, float f2) {
        return f >= 0.0f && f < ((float) view.getWidth()) && f2 >= 0.0f && f2 < ((float) view.getHeight());
    }

    public void ycx(com.bytedance.adsdk.ugeno.lud.ry ryVar) {
        this.uh = ryVar;
    }
}
