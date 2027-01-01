package com.mbridge.msdk.config.component.animation;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class i {
    private float a;
    private float b;
    private float c;
    private float d;
    private float e;
    private float f;
    private float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f1196h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f1197i;

    public static i a(View view) {
        i iVar = new i();
        if (view == null) {
            return iVar;
        }
        iVar.a = view.getTranslationX();
        iVar.b = view.getTranslationY();
        iVar.d = view.getScaleX();
        iVar.e = view.getScaleY();
        iVar.f = view.getRotation();
        iVar.g = view.getRotationX();
        iVar.f1196h = view.getRotationY();
        iVar.f1197i = view.getAlpha();
        iVar.c = view.getTranslationZ();
        return iVar;
    }

    public void b(View view) {
        if (view == null) {
            return;
        }
        view.setTranslationX(this.a);
        view.setTranslationY(this.b);
        view.setScaleX(this.d);
        view.setScaleY(this.e);
        view.setRotation(this.f);
        view.setRotationX(this.g);
        view.setRotationY(this.f1196h);
        view.setAlpha(this.f1197i);
        view.setTranslationZ(this.c);
    }
}
