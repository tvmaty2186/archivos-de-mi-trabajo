package com.facebook.react;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.react.modules.permissions.PermissionsModule;
import defpackage.cl8;
import defpackage.d12;
import defpackage.j2b;
import defpackage.qo7;
import defpackage.yh2;
import defpackage.zg0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/facebook/react/ReactFragment;", "Landroidx/fragment/app/Fragment;", "Lqo7;", "<init>", "()V", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class ReactFragment extends Fragment implements qo7 {
    public yh2 a;
    public boolean b;
    public PermissionsModule c;

    public final yh2 h() {
        yh2 yh2Var = this.a;
        if (yh2Var != null) {
            return yh2Var;
        }
        Intrinsics.h("reactDelegate");
        throw null;
    }

    @Override // defpackage.qo7
    public final void i(String[] strArr, int i2, PermissionsModule permissionsModule) {
        strArr.getClass();
        this.c = permissionsModule;
        requestPermissions(strArr, i2);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        h().b(i2, i3, intent, false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        boolean z;
        String string;
        Bundle bundle2;
        yh2 yh2Var;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("arg_component_name");
            bundle2 = arguments.getBundle("arg_launch_options");
            z = arguments.getBoolean("arg_fabric_enabled");
            this.b = arguments.getBoolean("arg_disable_host_lifecycle_events");
        } else {
            z = false;
            string = null;
            bundle2 = null;
        }
        if (string == null) {
            j2b.h("Cannot loadApp if component name is null");
            return;
        }
        if (d12.c.enableBridgelessArchitecture()) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            fragmentActivityRequireActivity.getClass();
            FragmentActivity activity = getActivity();
            if ((activity != null ? activity.getApplication() : null) != null) {
                j2b.c();
                return;
            }
            yh2Var = new yh2(fragmentActivityRequireActivity, (f) null, string, bundle2);
        } else {
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            fragmentActivityRequireActivity2.getClass();
            FragmentActivity activity2 = getActivity();
            if ((activity2 != null ? activity2.getApplication() : null) != null) {
                j2b.c();
                return;
            }
            yh2Var = new yh2(fragmentActivityRequireActivity2, string, bundle2, z);
        }
        this.a = yh2Var;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        yh2 yh2VarH = h();
        String str = (String) yh2VarH.g;
        if (str == null) {
            zg0.p("Cannot loadApp without a main component name.");
            return null;
        }
        yh2VarH.a(str);
        yh2 yh2VarH2 = h();
        if (!d12.c.enableBridgelessArchitecture()) {
            return (ReactRootView) yh2VarH2.c;
        }
        cl8 cl8Var = (cl8) yh2VarH2.f4631h;
        if (cl8Var != null) {
            return cl8Var.d();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        if (this.b) {
            h().h();
        } else {
            h().c();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        if (this.b) {
            return;
        }
        h().d();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        super.onRequestPermissionsResult(i2, strArr, iArr);
        PermissionsModule permissionsModule = this.c;
        if (permissionsModule == null || !permissionsModule.onRequestPermissionsResult(i2, strArr, iArr)) {
            return;
        }
        this.c = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.b) {
            return;
        }
        h().e();
    }
}
