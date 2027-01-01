package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import defpackage.ap1;
import defpackage.ee7;
import defpackage.fs5;
import defpackage.hz3;
import defpackage.i7;
import defpackage.m59;
import defpackage.pj9;
import defpackage.rw5;
import defpackage.s04;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class FragmentActivity extends ComponentActivity {
    static final String LIFECYCLE_TAG = "android:support:lifecycle";
    boolean mCreated;
    final fs5 mFragmentLifecycleRegistry;
    final hz3 mFragments;
    boolean mResumed;
    boolean mStopped;

    public FragmentActivity() {
        this.mFragments = new hz3(new p(this));
        this.mFragmentLifecycleRegistry = new fs5(this);
        this.mStopped = true;
        m();
    }

    public static boolean o(w wVar, Lifecycle$State lifecycle$State) {
        boolean zO = false;
        for (Fragment fragment : wVar.c.f()) {
            if (fragment != null) {
                if (fragment.getHost() != null) {
                    zO |= o(fragment.getChildFragmentManager(), lifecycle$State);
                }
                b0 b0Var = fragment.mViewLifecycleOwner;
                if (b0Var != null) {
                    b0Var.b();
                    if (b0Var.e.d.isAtLeast(Lifecycle$State.STARTED)) {
                        fragment.mViewLifecycleOwner.e.h(lifecycle$State);
                        zO = true;
                    }
                }
                if (fragment.mLifecycleRegistry.d.isAtLeast(Lifecycle$State.STARTED)) {
                    fragment.mLifecycleRegistry.h(lifecycle$State);
                    zO = true;
                }
            }
        }
        return zO;
    }

    @Nullable
    public final View dispatchFragmentsOnCreateView(@Nullable View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        return this.mFragments.a.d.f.onCreateView(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.mCreated);
            printWriter.print(" mResumed=");
            printWriter.print(this.mResumed);
            printWriter.print(" mStopped=");
            printWriter.print(this.mStopped);
            if (getApplication() != null) {
                rw5.a(this).b(str2, printWriter);
            }
            this.mFragments.a.d.v(str, fileDescriptor, printWriter, strArr);
        }
    }

    @NonNull
    public w getSupportFragmentManager() {
        return this.mFragments.a.d;
    }

    @NonNull
    @Deprecated
    public rw5 getSupportLoaderManager() {
        return rw5.a(this);
    }

    public final void m() {
        getSavedStateRegistry().c("android:support:lifecycle", new m59() { // from class: androidx.fragment.app.m
            @Override // defpackage.m59
            public final Bundle a() {
                String str = FragmentActivity.LIFECYCLE_TAG;
                FragmentActivity fragmentActivity = this.a;
                fragmentActivity.markFragmentsCreated();
                fragmentActivity.mFragmentLifecycleRegistry.f(Lifecycle$Event.ON_STOP);
                return new Bundle();
            }
        });
        final int i2 = 0;
        addOnConfigurationChangedListener(new ap1(this) { // from class: androidx.fragment.app.n
            public final /* synthetic */ FragmentActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.ap1
            public final void accept(Object obj) {
                int i3 = i2;
                FragmentActivity fragmentActivity = this.b;
                switch (i3) {
                    case 0:
                        fragmentActivity.mFragments.a();
                        break;
                    default:
                        fragmentActivity.mFragments.a();
                        break;
                }
            }
        });
        final int i3 = 1;
        addOnNewIntentListener(new ap1(this) { // from class: androidx.fragment.app.n
            public final /* synthetic */ FragmentActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.ap1
            public final void accept(Object obj) {
                int i4 = i3;
                FragmentActivity fragmentActivity = this.b;
                switch (i4) {
                    case 0:
                        fragmentActivity.mFragments.a();
                        break;
                    default:
                        fragmentActivity.mFragments.a();
                        break;
                }
            }
        });
        addOnContextAvailableListener(new ee7() { // from class: androidx.fragment.app.o
            @Override // defpackage.ee7
            public final void a(ComponentActivity componentActivity) {
                p pVar = this.a.mFragments.a;
                pVar.d.b(pVar, pVar, null);
            }
        });
    }

    public void markFragmentsCreated() {
        while (o(getSupportFragmentManager(), Lifecycle$State.CREATED)) {
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        this.mFragments.a();
        super.onActivityResult(i2, i3, intent);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.f(Lifecycle$Event.ON_CREATE);
        s04 s04Var = this.mFragments.a.d;
        s04Var.H = false;
        s04Var.I = false;
        s04Var.O.g = false;
        s04Var.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    @Nullable
    public View onCreateView(@NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mFragments.a.d.l();
        this.mFragmentLifecycleRegistry.f(Lifecycle$Event.ON_DESTROY);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i2, @NonNull MenuItem menuItem) {
        if (super.onMenuItemSelected(i2, menuItem)) {
            return true;
        }
        if (i2 == 6) {
            return this.mFragments.a.d.j(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.a.d.u(5);
        this.mFragmentLifecycleRegistry.f(Lifecycle$Event.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i2, @NonNull String[] strArr, @NonNull int[] iArr) {
        this.mFragments.a();
        super.onRequestPermissionsResult(i2, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.mFragments.a();
        super.onResume();
        this.mResumed = true;
        this.mFragments.a.d.z(true);
    }

    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.f(Lifecycle$Event.ON_RESUME);
        s04 s04Var = this.mFragments.a.d;
        s04Var.H = false;
        s04Var.I = false;
        s04Var.O.g = false;
        s04Var.u(7);
    }

    @Override // android.app.Activity
    public void onStart() {
        this.mFragments.a();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            s04 s04Var = this.mFragments.a.d;
            s04Var.H = false;
            s04Var.I = false;
            s04Var.O.g = false;
            s04Var.u(4);
        }
        this.mFragments.a.d.z(true);
        this.mFragmentLifecycleRegistry.f(Lifecycle$Event.ON_START);
        s04 s04Var2 = this.mFragments.a.d;
        s04Var2.H = false;
        s04Var2.I = false;
        s04Var2.O.g = false;
        s04Var2.u(5);
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.a();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        s04 s04Var = this.mFragments.a.d;
        s04Var.I = true;
        s04Var.O.g = true;
        s04Var.u(4);
        this.mFragmentLifecycleRegistry.f(Lifecycle$Event.ON_STOP);
    }

    public void setEnterSharedElementCallback(@Nullable pj9 pj9Var) {
        i7.f(this);
    }

    public void setExitSharedElementCallback(@Nullable pj9 pj9Var) {
        i7.g(this);
    }

    public void startActivityFromFragment(@NonNull Fragment fragment, @NonNull Intent intent, int i2, @Nullable Bundle bundle) {
        if (i2 == -1) {
            i7.i(this, intent, -1, bundle);
        } else {
            fragment.startActivityForResult(intent, i2, bundle);
        }
    }

    @Deprecated
    public void startIntentSenderFromFragment(@NonNull Fragment fragment, @NonNull IntentSender intentSender, int i2, @Nullable Intent intent, int i3, int i4, int i5, @Nullable Bundle bundle) throws IntentSender.SendIntentException {
        if (i2 == -1) {
            i7.j(this, intentSender, i2, intent, i3, i4, i5, bundle);
        } else {
            fragment.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5, bundle);
        }
    }

    public void supportFinishAfterTransition() {
        i7.b(this);
    }

    @Deprecated
    public void supportInvalidateOptionsMenu() {
        invalidateMenu();
    }

    public void supportPostponeEnterTransition() {
        i7.c(this);
    }

    public void supportStartPostponedEnterTransition() {
        i7.k(this);
    }

    public void startActivityFromFragment(@NonNull Fragment fragment, @NonNull Intent intent, int i2) {
        startActivityFromFragment(fragment, intent, i2, (Bundle) null);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    @Nullable
    public View onCreateView(@Nullable View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    public FragmentActivity(int i2) {
        super(i2);
        this.mFragments = new hz3(new p(this));
        this.mFragmentLifecycleRegistry = new fs5(this);
        this.mStopped = true;
        m();
    }

    @Deprecated
    public void onAttachFragment(@NonNull Fragment fragment) {
    }

    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i2) {
    }
}
