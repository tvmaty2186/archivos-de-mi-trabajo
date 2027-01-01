package com.facebook.internal;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.login.LoginTargetApp;
import com.mbridge.msdk.MBridgeConstans;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/facebook/internal/FacebookDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "facebook-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FacebookDialogFragment extends DialogFragment {
    public Dialog a;

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        if ((this.a instanceof n1) && isResumed()) {
            Dialog dialog = this.a;
            dialog.getClass();
            ((n1) dialog).d();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        FragmentActivity activity;
        n1 n1Var;
        super.onCreate(bundle);
        if (this.a == null && (activity = getActivity()) != null) {
            Intent intent = activity.getIntent();
            intent.getClass();
            Bundle bundleM = z0.m(intent);
            final int i2 = 0;
            String string = null;
            if (bundleM != null ? bundleM.getBoolean("is_fallback", false) : false) {
                string = bundleM != null ? bundleM.getString("url") : null;
                if (g1.y(string)) {
                    com.facebook.j0 j0Var = com.facebook.j0.a;
                    activity.finish();
                    return;
                }
                final int i3 = 1;
                String str = String.format("fb%s://bridge/", Arrays.copyOf(new Object[]{com.facebook.j0.b()}, 1));
                int i4 = q.o;
                string.getClass();
                n1.b(activity);
                com.facebook.appevents.g.r();
                int i5 = n1.m;
                if (i5 == 0) {
                    com.facebook.appevents.g.r();
                    i5 = n1.m;
                }
                q qVar = new q(activity, i5);
                qVar.a = string;
                qVar.b = str;
                qVar.c = new j1(this) { // from class: com.facebook.internal.m
                    public final /* synthetic */ FacebookDialogFragment b;

                    {
                        this.b = this;
                    }

                    @Override // com.facebook.internal.j1
                    public final void a(Bundle bundle2, FacebookException facebookException) {
                        int i6 = i3;
                        FacebookDialogFragment facebookDialogFragment = this.b;
                        switch (i6) {
                            case 0:
                                FragmentActivity activity2 = facebookDialogFragment.getActivity();
                                if (activity2 != null) {
                                    Intent intent2 = activity2.getIntent();
                                    intent2.getClass();
                                    activity2.setResult(facebookException != null ? 0 : -1, z0.f(intent2, bundle2, facebookException));
                                    activity2.finish();
                                    break;
                                }
                                break;
                            default:
                                FragmentActivity activity3 = facebookDialogFragment.getActivity();
                                if (activity3 != null) {
                                    Intent intent3 = new Intent();
                                    if (bundle2 == null) {
                                        bundle2 = new Bundle();
                                    }
                                    intent3.putExtras(bundle2);
                                    activity3.setResult(-1, intent3);
                                    activity3.finish();
                                    break;
                                }
                                break;
                        }
                    }
                };
                n1Var = qVar;
            } else {
                String string2 = bundleM != null ? bundleM.getString(HandleInvocationsFromAdViewer.KEY_ACTION) : null;
                Bundle bundle2 = bundleM != null ? bundleM.getBundle(TJAdUnitConstants.String.BEACON_PARAMS) : null;
                if (g1.y(string2)) {
                    com.facebook.j0 j0Var2 = com.facebook.j0.a;
                    activity.finish();
                    return;
                }
                string2.getClass();
                AccessToken.Companion.getClass();
                AccessToken accessTokenD = com.facebook.e.d();
                if (!com.facebook.e.f()) {
                    com.facebook.appevents.g.n(activity, "context");
                    string = com.facebook.j0.b();
                }
                if (bundle2 == null) {
                    bundle2 = new Bundle();
                }
                j1 j1Var = new j1(this) { // from class: com.facebook.internal.m
                    public final /* synthetic */ FacebookDialogFragment b;

                    {
                        this.b = this;
                    }

                    @Override // com.facebook.internal.j1
                    public final void a(Bundle bundle3, FacebookException facebookException) {
                        int i6 = i2;
                        FacebookDialogFragment facebookDialogFragment = this.b;
                        switch (i6) {
                            case 0:
                                FragmentActivity activity2 = facebookDialogFragment.getActivity();
                                if (activity2 != null) {
                                    Intent intent2 = activity2.getIntent();
                                    intent2.getClass();
                                    activity2.setResult(facebookException != null ? 0 : -1, z0.f(intent2, bundle3, facebookException));
                                    activity2.finish();
                                    break;
                                }
                                break;
                            default:
                                FragmentActivity activity3 = facebookDialogFragment.getActivity();
                                if (activity3 != null) {
                                    Intent intent3 = new Intent();
                                    if (bundle3 == null) {
                                        bundle3 = new Bundle();
                                    }
                                    intent3.putExtras(bundle3);
                                    activity3.setResult(-1, intent3);
                                    activity3.finish();
                                    break;
                                }
                                break;
                        }
                    }
                };
                if (accessTokenD != null) {
                    bundle2.putString(MBridgeConstans.APP_ID, accessTokenD.getApplicationId());
                    bundle2.putString(AccessToken.ACCESS_TOKEN_KEY, accessTokenD.getToken());
                } else {
                    bundle2.putString(MBridgeConstans.APP_ID, string);
                }
                n1.b(activity);
                n1Var = new n1(activity, string2, bundle2, LoginTargetApp.FACEBOOK, j1Var);
            }
            this.a = n1Var;
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.a;
        if (dialog != null) {
            return dialog;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Intent intent = activity.getIntent();
            intent.getClass();
            activity.setResult(-1, z0.f(intent, null, null));
            activity.finish();
        }
        setShowsDialog(false);
        return super.onCreateDialog(bundle);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        Dialog dialog = getDialog();
        if (dialog != null && getRetainInstance()) {
            dialog.setDismissMessage(null);
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        Dialog dialog = this.a;
        if (dialog instanceof n1) {
            dialog.getClass();
            ((n1) dialog).d();
        }
    }
}
