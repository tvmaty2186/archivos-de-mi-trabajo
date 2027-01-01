package com.bytedance.adsdk.ugeno.ycx.ycx;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lud extends ycx {
    private float dj;
    private Path ea;
    private boolean fby;
    private Path jc;
    private boolean jw;
    private float lt;
    private Paint lud;
    private Path ok;
    private PorterDuffXfermode ry;
    private float sya;
    private String ul;

    public lud(com.bytedance.adsdk.ugeno.zb.sya syaVar, JSONObject jSONObject) {
        super(syaVar, jSONObject);
        this.fby = true;
        this.jw = true;
        Paint paint = new Paint();
        this.lud = paint;
        paint.setAntiAlias(true);
        this.zb.ea().setLayerType(2, null);
        this.ry = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.jc = new Path();
        this.ea = new Path();
        this.ok = new Path();
        this.lud.setXfermode(this.ry);
    }

    private void sya(Canvas canvas) {
        if (this.zb.zr() <= 0.0f) {
            this.lud.setXfermode(this.ry);
            canvas.drawRect(0.0f, 0.0f, this.sya, this.dj, this.lud);
            return;
        }
        int iZr = (int) (this.zb.zr() * this.sya);
        int iZr2 = (int) (this.zb.zr() * this.dj);
        this.lud.setXfermode(this.ry);
        String str = this.ul;
        str.getClass();
        switch (str) {
            case "bottom":
                canvas.drawRect(0.0f, iZr2, this.sya, this.dj, this.lud);
                break;
            case "center":
                this.jc.reset();
                this.ea.reset();
                this.ok.reset();
                Path.Direction direction = Path.Direction.CW;
                this.jc.addCircle(this.sya / 2.0f, this.dj / 2.0f, iZr, direction);
                Path path = this.ea;
                float f = this.sya;
                path.addRect(f / 2.0f, 0.0f, f, this.dj, direction);
                Path path2 = this.ea;
                Path path3 = this.jc;
                Path.Op op = Path.Op.DIFFERENCE;
                path2.op(path3, op);
                this.ok.addRect(0.0f, 0.0f, this.sya / 2.0f, this.dj, direction);
                this.ok.op(this.jc, op);
                canvas.drawPath(this.ea, this.lud);
                canvas.drawPath(this.ok, this.lud);
                break;
            case "top":
                canvas.drawRect(0.0f, 0.0f, this.sya, this.dj - iZr2, this.lud);
                break;
            case "left":
                canvas.drawRect(0.0f, 0.0f, this.sya - iZr, this.dj, this.lud);
                break;
            case "right":
                canvas.drawRect(iZr, 0.0f, this.sya, this.dj, this.lud);
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ycx.ycx.ycx
    public void ycx(int i2, int i3) {
        if (i2 > 0 && this.fby) {
            this.sya = i2;
            this.fby = false;
        }
        if (i3 <= 0 || !this.jw) {
            return;
        }
        this.dj = i3;
        this.jw = false;
    }

    @Override // com.bytedance.adsdk.ugeno.ycx.ycx.ycx
    public void zb() {
        this.lt = (float) this.ycx.optDouble("start", 0.0d);
        this.ul = this.ycx.optString("direction", TtmlNode.CENTER);
    }

    @Override // com.bytedance.adsdk.ugeno.ycx.ycx.ycx
    public void ycx(Canvas canvas) {
        sya(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.ycx.ycx.ycx
    public void zb(Canvas canvas) {
        sya(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.ycx.ycx.ycx
    public List<PropertyValuesHolder> sya() {
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(dj(), this.lt, 1.0f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(propertyValuesHolderOfFloat);
        return arrayList;
    }
}
