package androidx.fragment.app;

import android.view.View;
import android.view.Window;
import defpackage.ap1;
import defpackage.ce7;
import defpackage.cf7;
import defpackage.di6;
import defpackage.ebb;
import defpackage.f04;
import defpackage.fbb;
import defpackage.h14;
import defpackage.ha;
import defpackage.jh6;
import defpackage.n59;
import defpackage.pe7;
import defpackage.q59;
import defpackage.qe7;
import defpackage.qr5;
import defpackage.zd7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class p extends f04 implements ce7, cf7, pe7, qe7, fbb, zd7, ha, q59, h14, jh6 {
    public final /* synthetic */ FragmentActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.e = fragmentActivity;
    }

    @Override // defpackage.h14
    public final void a(Fragment fragment) {
        this.e.onAttachFragment(fragment);
    }

    @Override // defpackage.jh6
    public final void addMenuProvider(di6 di6Var) {
        this.e.addMenuProvider(di6Var);
    }

    @Override // defpackage.ce7
    public final void addOnConfigurationChangedListener(ap1 ap1Var) {
        this.e.addOnConfigurationChangedListener(ap1Var);
    }

    @Override // defpackage.pe7
    public final void addOnMultiWindowModeChangedListener(ap1 ap1Var) {
        this.e.addOnMultiWindowModeChangedListener(ap1Var);
    }

    @Override // defpackage.qe7
    public final void addOnPictureInPictureModeChangedListener(ap1 ap1Var) {
        this.e.addOnPictureInPictureModeChangedListener(ap1Var);
    }

    @Override // defpackage.cf7
    public final void addOnTrimMemoryListener(ap1 ap1Var) {
        this.e.addOnTrimMemoryListener(ap1Var);
    }

    @Override // defpackage.gz3
    public final View b(int i2) {
        return this.e.findViewById(i2);
    }

    @Override // defpackage.gz3
    public final boolean c() {
        Window window = this.e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // defpackage.ha
    public final androidx.activity.result.a getActivityResultRegistry() {
        return this.e.getActivityResultRegistry();
    }

    @Override // defpackage.ds5
    public final qr5 getLifecycle() {
        return this.e.mFragmentLifecycleRegistry;
    }

    @Override // defpackage.zd7
    public final androidx.activity.b getOnBackPressedDispatcher() {
        return this.e.getOnBackPressedDispatcher();
    }

    @Override // defpackage.q59
    public final n59 getSavedStateRegistry() {
        return this.e.getSavedStateRegistry();
    }

    @Override // defpackage.fbb
    public final ebb getViewModelStore() {
        return this.e.getViewModelStore();
    }

    @Override // defpackage.jh6
    public final void removeMenuProvider(di6 di6Var) {
        this.e.removeMenuProvider(di6Var);
    }

    @Override // defpackage.ce7
    public final void removeOnConfigurationChangedListener(ap1 ap1Var) {
        this.e.removeOnConfigurationChangedListener(ap1Var);
    }

    @Override // defpackage.pe7
    public final void removeOnMultiWindowModeChangedListener(ap1 ap1Var) {
        this.e.removeOnMultiWindowModeChangedListener(ap1Var);
    }

    @Override // defpackage.qe7
    public final void removeOnPictureInPictureModeChangedListener(ap1 ap1Var) {
        this.e.removeOnPictureInPictureModeChangedListener(ap1Var);
    }

    @Override // defpackage.cf7
    public final void removeOnTrimMemoryListener(ap1 ap1Var) {
        this.e.removeOnTrimMemoryListener(ap1Var);
    }
}
