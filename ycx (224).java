package com.bytedance.adsdk.ugeno.zb;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.fby.fby;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx<E extends ViewGroup> extends sya {
    protected List<sya<View>> ycx;

    public ycx(Context context, ycx ycxVar) {
        super(context, ycxVar);
        this.ycx = new ArrayList();
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public sya dj(String str) {
        sya<T> syaVarFby;
        if (!TextUtils.isEmpty(str) && ok(str) != null) {
            return this;
        }
        for (sya<View> syaVar : this.ycx) {
            if (syaVar != null && (syaVarFby = syaVar.fby(str)) != 0) {
                return syaVarFby;
            }
        }
        return null;
    }

    public C0057ycx jc() {
        return new C0057ycx(this);
    }

    public List<sya<View>> jw() {
        return this.ycx;
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public sya sya(String str) {
        sya<T> syaVarUl;
        if (!TextUtils.isEmpty(str) && TextUtils.equals(str, this.ok) && this.iq == 0) {
            return this;
        }
        if (this.iq != 0) {
            return null;
        }
        for (sya<View> syaVar : this.ycx) {
            if (syaVar != null && (syaVarUl = syaVar.ul(str)) != 0) {
                return syaVarUl;
            }
        }
        return null;
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public sya ycx(String str) {
        sya<T> syaVarLud;
        if (!TextUtils.isEmpty(str) && TextUtils.equals(str, this.ea)) {
            return this;
        }
        for (sya<View> syaVar : this.ycx) {
            if (syaVar != null && (syaVarLud = syaVar.lud(str)) != 0) {
                return syaVarLud;
            }
        }
        return null;
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public sya zb(String str) {
        sya<T> syaVarLt;
        if (!TextUtils.isEmpty(str) && TextUtils.equals(str, this.ok)) {
            return this;
        }
        for (sya<View> syaVar : this.ycx) {
            if (syaVar != null && (syaVarLt = syaVar.lt(str)) != 0) {
                return syaVarLt;
            }
        }
        return null;
    }

    public ycx(Context context) {
        this(context, null);
    }

    public void ycx(sya syaVar, ViewGroup.LayoutParams layoutParams) {
        if (syaVar == null) {
            return;
        }
        this.ycx.add(syaVar);
        View viewEa = syaVar.ea();
        if (viewEa != null) {
            ((ViewGroup) this.lud).addView(viewEa, layoutParams);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public void zb() {
        super.zb();
    }

    public void ycx(sya syaVar) {
        if (syaVar == null) {
            return;
        }
        this.ycx.add(syaVar);
        View viewEa = syaVar.ea();
        if (viewEa != null) {
            ((ViewGroup) this.lud).addView(viewEa);
        }
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.zb.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class C0057ycx {
        protected ViewGroup.LayoutParams dv;
        protected boolean dy;
        protected float ea;
        protected float fby;
        protected boolean htf;
        protected float jc;
        protected float jw;
        protected float lt;
        protected float lud;
        protected float ok;
        protected ycx oty;
        protected boolean pmi;
        protected float ry;
        protected boolean syc;
        protected boolean thx;
        protected boolean tn;
        protected boolean uh;
        protected float ul;
        protected boolean wie;
        protected boolean wwx;
        protected float xkz;
        protected float ycx = -2.0f;
        protected float zb = -2.0f;
        protected float sya = 0.0f;
        protected float dj = 0.0f;

        public C0057ycx(ycx ycxVar) {
            this.oty = ycxVar;
        }

        public String toString() {
            return "LayoutParams{mWidth=" + this.ycx + ", mHeight=" + this.zb + ", mMargin=" + this.lud + ", mMarginLeft=" + this.lt + ", mMarginRight=" + this.ul + ", mMarginTop=" + this.fby + ", mMarginBottom=" + this.jw + ", mParams=" + this.dv + '}';
        }

        public void ycx(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            str.getClass();
            switch (str) {
                case "paddingLeft":
                    this.ea = fby.ycx(context, str2);
                    this.dy = true;
                    break;
                case "minWidth":
                    this.sya = fby.ycx(context, str2);
                    break;
                case "height":
                    if (!TextUtils.equals(str2, "match_parent")) {
                        if (!TextUtils.equals(str2, "wrap_content")) {
                            this.zb = fby.ycx(context, str2);
                            break;
                        } else {
                            this.zb = -2.0f;
                            break;
                        }
                    } else {
                        this.zb = -1.0f;
                        break;
                    }
                    break;
                case "margin":
                    this.lud = fby.ycx(context, str2);
                    break;
                case "marginTop":
                    this.fby = fby.ycx(context, str2);
                    this.wwx = true;
                    break;
                case "padding":
                    this.jc = fby.ycx(context, str2);
                    this.syc = true;
                    break;
                case "marginBottom":
                    this.jw = fby.ycx(context, str2);
                    this.tn = true;
                    break;
                case "minHeight":
                    this.dj = fby.ycx(context, str2);
                    break;
                case "paddingTop":
                    this.ok = fby.ycx(context, str2);
                    this.pmi = true;
                    break;
                case "width":
                    if (!TextUtils.equals(str2, "match_parent")) {
                        if (!TextUtils.equals(str2, "wrap_content")) {
                            this.ycx = fby.ycx(context, str2);
                            break;
                        } else {
                            this.ycx = -2.0f;
                            break;
                        }
                    } else {
                        this.ycx = -1.0f;
                        break;
                    }
                    break;
                case "paddingBottom":
                    this.xkz = fby.ycx(context, str2);
                    this.uh = true;
                    break;
                case "paddingRight":
                    this.ry = fby.ycx(context, str2);
                    this.wie = true;
                    break;
                case "marginRight":
                    this.ul = fby.ycx(context, str2);
                    this.thx = true;
                    break;
                case "marginLeft":
                    this.lt = fby.ycx(context, str2);
                    this.htf = true;
                    break;
            }
        }

        public ViewGroup.LayoutParams ycx() {
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams((int) this.ycx, (int) this.zb);
            marginLayoutParams.leftMargin = (int) (this.htf ? this.lt : this.lud);
            marginLayoutParams.rightMargin = (int) (this.thx ? this.ul : this.lud);
            marginLayoutParams.topMargin = (int) (this.wwx ? this.fby : this.lud);
            marginLayoutParams.bottomMargin = (int) (this.tn ? this.jw : this.lud);
            return marginLayoutParams;
        }
    }
}
