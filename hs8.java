package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class hs8 implements zh2 {
    public static boolean g = true;
    public final RenderNode a;
    public int b;
    public int c;
    public int d;
    public int e;
    public boolean f;

    public hs8(AndroidComposeView androidComposeView) {
        RenderNode renderNodeCreate = RenderNode.create("Compose", androidComposeView);
        renderNodeCreate.getClass();
        this.a = renderNodeCreate;
        if (g) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotation(renderNodeCreate.getRotation());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.isValid();
            renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            if (Build.VERSION.SDK_INT >= 28) {
                ls8 ls8Var = ls8.a;
                ls8Var.c(renderNodeCreate, ls8Var.a(renderNodeCreate));
                ls8Var.d(renderNodeCreate, ls8Var.b(renderNodeCreate));
            }
            ks8.a.a(renderNodeCreate);
            g = false;
        }
    }

    @Override // defpackage.zh2
    public final int A() {
        return this.c;
    }

    @Override // defpackage.zh2
    public final void B(float f) {
        this.a.setScaleX(f);
    }

    @Override // defpackage.zh2
    public final float C() {
        return this.a.getAlpha();
    }

    @Override // defpackage.zh2
    public final void D(float f) {
        this.a.setScaleY(f);
    }

    @Override // defpackage.zh2
    public final void E() {
        this.a.setTranslationY(0.0f);
    }

    @Override // defpackage.zh2
    public final void F(int i2) {
        if (Build.VERSION.SDK_INT >= 28) {
            ls8.a.c(this.a, i2);
        }
    }

    @Override // defpackage.zh2
    public final void G() {
        this.a.setTranslationX(0.0f);
    }

    @Override // defpackage.zh2
    public final void H(int i2) {
        if (Build.VERSION.SDK_INT >= 28) {
            ls8.a.d(this.a, i2);
        }
    }

    @Override // defpackage.zh2
    public final float I() {
        return this.a.getElevation();
    }

    @Override // defpackage.zh2
    public final void a(Canvas canvas) {
        ((DisplayListCanvas) canvas).drawRenderNode(this.a);
    }

    @Override // defpackage.zh2
    public final void b(boolean z) {
        this.f = z;
        this.a.setClipToBounds(z);
    }

    @Override // defpackage.zh2
    public final void c(float f) {
        this.a.setElevation(f);
    }

    @Override // defpackage.zh2
    public final void d(int i2) {
        this.c += i2;
        this.e += i2;
        this.a.offsetTopAndBottom(i2);
    }

    @Override // defpackage.zh2
    public final boolean e() {
        return this.a.isValid();
    }

    @Override // defpackage.zh2
    public final boolean f() {
        return this.a.setHasOverlappingRendering(true);
    }

    @Override // defpackage.zh2
    public final void g(gz6 gz6Var, vl7 vl7Var, f fVar) {
        gz6Var.getClass();
        fVar.getClass();
        Canvas canvasStart = this.a.start(getWidth(), getHeight());
        canvasStart.getClass();
        qk qkVar = (qk) gz6Var.b;
        Canvas canvas = qkVar.a;
        qkVar.a = canvasStart;
        if (vl7Var != null) {
            qkVar.o();
            qkVar.i(vl7Var);
        }
        fVar.invoke(qkVar);
        if (vl7Var != null) {
            qkVar.m();
        }
        qkVar.r(canvas);
        this.a.end(canvasStart);
    }

    @Override // defpackage.zh2
    public final int getHeight() {
        return this.e - this.c;
    }

    @Override // defpackage.zh2
    public final int getWidth() {
        return this.d - this.b;
    }

    @Override // defpackage.zh2
    public final void h() {
        this.a.setRotationX(0.0f);
    }

    @Override // defpackage.zh2
    public final void i() {
        this.a.setRotationY(0.0f);
    }

    @Override // defpackage.zh2
    public final void j() {
        this.a.setRotation(0.0f);
    }

    @Override // defpackage.zh2
    public final boolean k() {
        return this.a.getClipToOutline();
    }

    @Override // defpackage.zh2
    public final void l(float f) {
        this.a.setCameraDistance(-f);
    }

    @Override // defpackage.zh2
    public final void m(Matrix matrix) {
        matrix.getClass();
        this.a.getMatrix(matrix);
    }

    @Override // defpackage.zh2
    public final void n(int i2) {
        this.b += i2;
        this.d += i2;
        this.a.offsetLeftAndRight(i2);
    }

    @Override // defpackage.zh2
    public final int o() {
        return this.e;
    }

    @Override // defpackage.zh2
    public final void q(float f) {
        this.a.setPivotX(f);
    }

    @Override // defpackage.zh2
    public final void r(float f) {
        this.a.setPivotY(f);
    }

    @Override // defpackage.zh2
    public final void s(Outline outline) {
        this.a.setOutline(outline);
    }

    @Override // defpackage.zh2
    public final void t(float f) {
        this.a.setAlpha(f);
    }

    @Override // defpackage.zh2
    public final int u() {
        return this.d;
    }

    @Override // defpackage.zh2
    public final void v(boolean z) {
        this.a.setClipToOutline(z);
    }

    @Override // defpackage.zh2
    public final int w() {
        return this.b;
    }

    @Override // defpackage.zh2
    public final boolean x(int i2, int i3, int i4, int i5) {
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        return this.a.setLeftTopRightBottom(i2, i3, i4, i5);
    }

    @Override // defpackage.zh2
    public final void y() {
        ks8.a.a(this.a);
    }

    @Override // defpackage.zh2
    public final boolean z() {
        return this.f;
    }

    @Override // defpackage.zh2
    public final void p() {
    }
}
