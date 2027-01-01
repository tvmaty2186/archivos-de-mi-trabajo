package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class is8 implements zh2 {
    public final RenderNode a = tn0.b();

    public is8(AndroidComposeView androidComposeView) {
    }

    @Override // defpackage.zh2
    public final int A() {
        return this.a.getTop();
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
        this.a.setAmbientShadowColor(i2);
    }

    @Override // defpackage.zh2
    public final void G() {
        this.a.setTranslationX(0.0f);
    }

    @Override // defpackage.zh2
    public final void H(int i2) {
        this.a.setSpotShadowColor(i2);
    }

    @Override // defpackage.zh2
    public final float I() {
        return this.a.getElevation();
    }

    @Override // defpackage.zh2
    public final void a(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // defpackage.zh2
    public final void b(boolean z) {
        this.a.setClipToBounds(z);
    }

    @Override // defpackage.zh2
    public final void c(float f) {
        this.a.setElevation(f);
    }

    @Override // defpackage.zh2
    public final void d(int i2) {
        this.a.offsetTopAndBottom(i2);
    }

    @Override // defpackage.zh2
    public final boolean e() {
        return this.a.hasDisplayList();
    }

    @Override // defpackage.zh2
    public final boolean f() {
        return this.a.setHasOverlappingRendering(true);
    }

    @Override // defpackage.zh2
    public final void g(gz6 gz6Var, vl7 vl7Var, f fVar) {
        gz6Var.getClass();
        fVar.getClass();
        RecordingCanvas recordingCanvasBeginRecording = this.a.beginRecording();
        recordingCanvasBeginRecording.getClass();
        qk qkVar = (qk) gz6Var.b;
        Canvas canvas = qkVar.a;
        qkVar.a = recordingCanvasBeginRecording;
        if (vl7Var != null) {
            qkVar.o();
            qkVar.i(vl7Var);
        }
        fVar.invoke(qkVar);
        if (vl7Var != null) {
            qkVar.m();
        }
        qkVar.r(canvas);
        this.a.endRecording();
    }

    @Override // defpackage.zh2
    public final int getHeight() {
        return this.a.getHeight();
    }

    @Override // defpackage.zh2
    public final int getWidth() {
        return this.a.getWidth();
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
        this.a.setRotationZ(0.0f);
    }

    @Override // defpackage.zh2
    public final boolean k() {
        return this.a.getClipToOutline();
    }

    @Override // defpackage.zh2
    public final void l(float f) {
        this.a.setCameraDistance(f);
    }

    @Override // defpackage.zh2
    public final void m(Matrix matrix) {
        matrix.getClass();
        this.a.getMatrix(matrix);
    }

    @Override // defpackage.zh2
    public final void n(int i2) {
        this.a.offsetLeftAndRight(i2);
    }

    @Override // defpackage.zh2
    public final int o() {
        return this.a.getBottom();
    }

    @Override // defpackage.zh2
    public final void p() {
        if (Build.VERSION.SDK_INT >= 31) {
            js8.a.a(this.a, null);
        }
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
        return this.a.getRight();
    }

    @Override // defpackage.zh2
    public final void v(boolean z) {
        this.a.setClipToOutline(z);
    }

    @Override // defpackage.zh2
    public final int w() {
        return this.a.getLeft();
    }

    @Override // defpackage.zh2
    public final boolean x(int i2, int i3, int i4, int i5) {
        return this.a.setPosition(i2, i3, i4, i5);
    }

    @Override // defpackage.zh2
    public final void y() {
        this.a.discardDisplayList();
    }

    @Override // defpackage.zh2
    public final boolean z() {
        return this.a.getClipToBounds();
    }
}
