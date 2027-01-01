package defpackage;

import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.EditText;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import com.facebook.yoga.YogaDirection;
import com.facebook.yoga.YogaMeasureMode;
import com.facebook.yoga.YogaNodeJNIBase;
import com.facebook.yoga.c;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h1;
import com.newleaf.app.android.victor.R;
import java.util.WeakHashMap;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class nl8 extends ch8 implements c {
    public int a0;
    public EditText b0;
    public jl8 c0;
    public String d0;
    public String e0;

    static {
        LegacyArchitectureLogLevel.ERROR.getClass();
    }

    public nl8(xl8 xl8Var) {
        super(xl8Var);
        this.a0 = -1;
        this.I = 1;
        C(this);
    }

    @Override // com.facebook.yoga.c
    public final long a(YogaNodeJNIBase yogaNodeJNIBase, float f, YogaMeasureMode yogaMeasureMode, float f2, YogaMeasureMode yogaMeasureMode2) {
        yogaMeasureMode.getClass();
        yogaMeasureMode2.getClass();
        EditText editText = this.b0;
        if (editText == null) {
            j2b.h("Required value was null.");
            return 0L;
        }
        jl8 jl8Var = this.c0;
        if (jl8Var != null) {
            editText.setText(jl8Var.a);
            editText.setTextSize(0, jl8Var.b);
            editText.setMinLines(jl8Var.c);
            editText.setMaxLines(jl8Var.d);
            editText.setInputType(jl8Var.e);
            editText.setHint(jl8Var.g);
            editText.setBreakStrategy(jl8Var.f);
        } else {
            editText.setTextSize(0, this.A.a());
            int i2 = this.H;
            if (i2 != -1) {
                editText.setLines(i2);
            }
            int breakStrategy = editText.getBreakStrategy();
            int i3 = this.I;
            if (breakStrategy != i3) {
                editText.setBreakStrategy(i3);
            }
        }
        editText.setHint(this.e0);
        editText.measure(l55.F(f, yogaMeasureMode), l55.F(f2, yogaMeasureMode2));
        return h1.u(editText.getMeasuredWidth(), editText.getMeasuredHeight());
    }

    @Override // defpackage.zk8, defpackage.yk8
    public final void b(qba qbaVar) {
        qbaVar.getClass();
        this.d = qbaVar;
        qba qbaVar2 = this.d;
        yzb.f(qbaVar2);
        EditText editText = new EditText(new xq1(qbaVar2, R.style.Theme_ReactNative_TextInput_DefaultBackground));
        WeakHashMap weakHashMap = d7b.a;
        float paddingStart = editText.getPaddingStart();
        rq9 rq9Var = this.r;
        rq9Var.d(paddingStart, 4);
        F();
        rq9Var.d(editText.getPaddingTop(), 1);
        F();
        rq9Var.d(editText.getPaddingEnd(), 5);
        F();
        rq9Var.d(editText.getPaddingBottom(), 3);
        F();
        this.b0 = editText;
        editText.setPadding(0, 0, 0, 0);
        EditText editText2 = this.b0;
        if (editText2 != null) {
            editText2.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        }
    }

    @Override // defpackage.zk8, defpackage.yk8
    public final void c(float f, int i2) {
        super.c(f, i2);
        r();
    }

    @Override // defpackage.zk8, defpackage.yk8
    public final void f(Object obj) {
        obj.getClass();
        yzb.d(obj instanceof jl8);
        this.c0 = (jl8) obj;
        i();
    }

    @Override // defpackage.zk8
    public final boolean q() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003d  */
    @Override // defpackage.zk8
    public final void s(zoa zoaVar) {
        int i2;
        zoaVar.getClass();
        if (this.a0 != -1) {
            SpannableStringBuilder spannableStringBuilderI = I(this, this.d0, false, null);
            int i3 = this.a0;
            boolean z = this.Y;
            float fN = n(0);
            float fN2 = n(1);
            float fN3 = n(2);
            float fN4 = n(3);
            YogaDirection yogaDirectionA = this.u.a();
            YogaDirection yogaDirection = YogaDirection.RTL;
            int i4 = this.K;
            if (yogaDirectionA == yogaDirection) {
                i2 = 5;
                if (i4 != 3) {
                    if (i4 != 5) {
                        i2 = i4;
                    } else {
                        i2 = 3;
                    }
                }
            } else {
                i2 = i4;
            }
            zoaVar.f4751h.add(new xoa(zoaVar, this.a, new sl8(spannableStringBuilderI, i3, z, fN, fN2, fN3, fN4, i2, this.I, this.J), 1));
        }
    }

    @dk8(name = "mostRecentEventCount")
    public final void setMostRecentEventCount(int i2) {
        this.a0 = i2;
    }

    @dk8(name = "placeholder")
    public final void setPlaceholder(@Nullable String str) {
        this.e0 = str;
        r();
    }

    @dk8(name = "text")
    public final void setText(@Nullable String str) {
        this.d0 = str;
        r();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002a, code lost:
    
        if (r4.equals("simple") == false) goto L21;
     */
    @Override // defpackage.ch8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setTextBreakStrategy(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L47
            int r1 = r4.hashCode()
            r2 = -1924829944(0xffffffff8d456d08, float:-6.0836553E-31)
            if (r1 == r2) goto L2d
            r2 = -902286926(0xffffffffca3831b2, float:-3017836.5)
            if (r1 == r2) goto L24
            r2 = 336871677(0x141440fd, float:7.484907E-27)
            if (r1 == r2) goto L17
            goto L35
        L17:
            java.lang.String r1 = "highQuality"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L20
            goto L35
        L20:
            r4 = 1
            r3.I = r4
            return
        L24:
            java.lang.String r1 = "simple"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L47
            goto L35
        L2d:
            java.lang.String r1 = "balanced"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L43
        L35:
            java.lang.String r1 = "Invalid textBreakStrategy: "
            java.lang.String r4 = r1.concat(r4)
            java.lang.String r1 = "ReactNative"
            defpackage.xi3.o(r1, r4)
            r3.I = r0
            return
        L43:
            r4 = 2
            r3.I = r4
            return
        L47:
            r3.I = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nl8.setTextBreakStrategy(java.lang.String):void");
    }
}
