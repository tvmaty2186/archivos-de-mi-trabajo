package com.facebook.login;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.FacebookActivity;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.HttpMethod;
import com.facebook.internal.SmartLoginOption;
import com.facebook.internal.g1;
import com.facebook.r0;
import com.facebook.t0;
import com.facebook.y0;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.bi2;
import defpackage.k5c;
import defpackage.ll4;
import defpackage.st1;
import defpackage.um0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/facebook/login/DeviceAuthDialog;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "com/facebook/login/h0", "com/facebook/login/j", "RequestState", "facebook-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class DeviceAuthDialog extends DialogFragment {
    public View a;
    public TextView b;
    public TextView c;
    public DeviceAuthMethodHandler d;
    public final AtomicBoolean e = new AtomicBoolean();
    public volatile r0 f;
    public volatile ScheduledFuture g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile RequestState f922h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f923i;
    public boolean j;
    public LoginClient.Request k;

    public final void j(String str, j jVar, String str2, Date date, Date date2) {
        DeviceAuthMethodHandler deviceAuthMethodHandler = this.d;
        if (deviceAuthMethodHandler != null) {
            deviceAuthMethodHandler.onSuccess(str2, com.facebook.j0.b(), str, (ArrayList) jVar.a, (ArrayList) jVar.b, (ArrayList) jVar.c, AccessTokenSource.DEVICE_AUTH, date, null, date2);
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public final View k(boolean z) {
        LayoutInflater layoutInflater = requireActivity().getLayoutInflater();
        layoutInflater.getClass();
        View viewInflate = layoutInflater.inflate(z ? R.layout.com_facebook_smart_device_dialog_fragment : R.layout.com_facebook_device_auth_dialog_fragment, (ViewGroup) null);
        viewInflate.getClass();
        View viewFindViewById = viewInflate.findViewById(R.id.progress_bar);
        viewFindViewById.getClass();
        this.a = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.confirmation_code);
        viewFindViewById2.getClass();
        this.b = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.cancel_button);
        viewFindViewById3.getClass();
        ((Button) viewFindViewById3).setOnClickListener(new View.OnClickListener() { // from class: com.facebook.login.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.l();
            }
        });
        View viewFindViewById4 = viewInflate.findViewById(R.id.com_facebook_device_auth_instructions);
        viewFindViewById4.getClass();
        TextView textView = (TextView) viewFindViewById4;
        this.c = textView;
        textView.setText(Html.fromHtml(getString(R.string.com_facebook_device_auth_instructions)));
        return viewInflate;
    }

    public final void l() {
        if (this.e.compareAndSet(false, true)) {
            RequestState requestState = this.f922h;
            if (requestState != null) {
                bi2.a(requestState.getUserCode());
            }
            DeviceAuthMethodHandler deviceAuthMethodHandler = this.d;
            if (deviceAuthMethodHandler != null) {
                deviceAuthMethodHandler.onCancel();
            }
            Dialog dialog = getDialog();
            if (dialog != null) {
                dialog.dismiss();
            }
        }
    }

    public final void m(FacebookException facebookException) {
        if (this.e.compareAndSet(false, true)) {
            RequestState requestState = this.f922h;
            if (requestState != null) {
                bi2.a(requestState.getUserCode());
            }
            DeviceAuthMethodHandler deviceAuthMethodHandler = this.d;
            if (deviceAuthMethodHandler != null) {
                deviceAuthMethodHandler.onError(facebookException);
            }
            Dialog dialog = getDialog();
            if (dialog != null) {
                dialog.dismiss();
            }
        }
    }

    public final void n(final String str, long j, Long l) {
        Date date;
        Bundle bundleF = k5c.f("fields", "id,permissions,name");
        if (j != 0) {
            date = new Date((j * 1000) + new Date().getTime());
        } else {
            date = null;
        }
        final Date date2 = l.longValue() != 0 ? new Date(l.longValue() * 1000) : null;
        AccessToken accessToken = new AccessToken(str, com.facebook.j0.b(), MBridgeConstans.ENDCARD_URL_TYPE_PL, null, null, null, null, date, null, date2, null, 1024, null);
        final Date date3 = date;
        String str2 = com.facebook.q0.j;
        com.facebook.q0 q0VarR = com.facebook.g.r(accessToken, "me", new com.facebook.n0() { // from class: com.facebook.login.g
            @Override // com.facebook.n0
            public final void a(t0 t0Var) {
                EnumSet enumSet;
                final DeviceAuthDialog deviceAuthDialog = this.a;
                final String str3 = str;
                final Date date4 = date3;
                final Date date5 = date2;
                str3.getClass();
                t0Var.getClass();
                if (deviceAuthDialog.e.get()) {
                    return;
                }
                FacebookRequestError facebookRequestError = t0Var.c;
                if (facebookRequestError != null) {
                    FacebookException exception = facebookRequestError.getException();
                    if (exception == null) {
                        exception = new FacebookException();
                    }
                    deviceAuthDialog.m(exception);
                    return;
                }
                try {
                    JSONObject jSONObject = t0Var.b;
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    final String string = jSONObject.getString("id");
                    string.getClass();
                    final j jVarA = h0.a(jSONObject);
                    String string2 = jSONObject.getString("name");
                    string2.getClass();
                    DeviceAuthDialog.RequestState requestState = deviceAuthDialog.f922h;
                    if (requestState != null) {
                        bi2.a(requestState.getUserCode());
                    }
                    com.facebook.internal.a0 a0VarB = com.facebook.internal.c0.b(com.facebook.j0.b());
                    if (!Intrinsics.b((a0VarB == null || (enumSet = a0VarB.e) == null) ? null : Boolean.valueOf(enumSet.contains(SmartLoginOption.RequireConfirm)), Boolean.TRUE) || deviceAuthDialog.j) {
                        deviceAuthDialog.j(string, jVarA, str3, date4, date5);
                        return;
                    }
                    deviceAuthDialog.j = true;
                    String string3 = deviceAuthDialog.getResources().getString(R.string.com_facebook_smart_login_confirmation_title);
                    string3.getClass();
                    String string4 = deviceAuthDialog.getResources().getString(R.string.com_facebook_smart_login_confirmation_continue_as);
                    string4.getClass();
                    String string5 = deviceAuthDialog.getResources().getString(R.string.com_facebook_smart_login_confirmation_cancel);
                    string5.getClass();
                    String str4 = String.format(string4, Arrays.copyOf(new Object[]{string2}, 1));
                    AlertDialog.Builder builder = new AlertDialog.Builder(deviceAuthDialog.getContext());
                    builder.setMessage(string3).setCancelable(true).setNegativeButton(str4, new DialogInterface.OnClickListener() { // from class: com.facebook.login.h
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i2) {
                            String str5 = string;
                            str5.getClass();
                            String str6 = str3;
                            str6.getClass();
                            deviceAuthDialog.j(str5, jVarA, str6, date4, date5);
                        }
                    }).setPositiveButton(string5, new DialogInterface.OnClickListener() { // from class: com.facebook.login.i
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i2) {
                            DeviceAuthDialog deviceAuthDialog2 = deviceAuthDialog;
                            View viewK = deviceAuthDialog2.k(false);
                            Dialog dialog = deviceAuthDialog2.getDialog();
                            if (dialog != null) {
                                dialog.setContentView(viewK);
                            }
                            LoginClient.Request request = deviceAuthDialog2.k;
                            if (request != null) {
                                deviceAuthDialog2.s(request);
                            }
                        }
                    });
                    builder.create().show();
                } catch (JSONException e) {
                    deviceAuthDialog.m(new FacebookException(e));
                }
            }
        });
        q0VarR.k(HttpMethod.GET);
        q0VarR.d = bundleF;
        q0VarR.d();
    }

    public final void o() {
        RequestState requestState = this.f922h;
        if (requestState != null) {
            requestState.setLastPoll(new Date().getTime());
        }
        Bundle bundle = new Bundle();
        RequestState requestState2 = this.f922h;
        bundle.putString("code", requestState2 != null ? requestState2.getRequestCode() : null);
        bundle.putString(AccessToken.ACCESS_TOKEN_KEY, com.facebook.j0.b() + '|' + com.facebook.j0.c());
        String str = com.facebook.q0.j;
        this.f = new com.facebook.q0(null, "device/login_status", bundle, HttpMethod.POST, new f(this, 0)).d();
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        m mVar = new m(requireActivity(), R.style.com_facebook_auth_dialog);
        mVar.setContentView(k(bi2.b() && !this.j));
        return mVar;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RequestState requestState;
        layoutInflater.getClass();
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        fragmentActivityRequireActivity.getClass();
        LoginFragment loginFragment = (LoginFragment) ((FacebookActivity) fragmentActivityRequireActivity).x;
        this.d = (DeviceAuthMethodHandler) (loginFragment != null ? loginFragment.h().getCurrentHandler() : null);
        if (bundle != null && (requestState = (RequestState) bundle.getParcelable("request_state")) != null) {
            q(requestState);
        }
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        this.f923i = true;
        this.e.set(true);
        super.onDestroyView();
        r0 r0Var = this.f;
        if (r0Var != null) {
            r0Var.cancel(true);
        }
        ScheduledFuture scheduledFuture = this.g;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
        if (this.f923i) {
            return;
        }
        l();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        if (this.f922h != null) {
            bundle.putParcelable("request_state", this.f922h);
        }
    }

    public final void p() {
        RequestState requestState = this.f922h;
        Long lValueOf = requestState != null ? Long.valueOf(requestState.getInterval()) : null;
        if (lValueOf != null) {
            this.g = DeviceAuthMethodHandler.Companion.a().schedule(new Runnable() { // from class: com.facebook.login.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.o();
                }
            }, lValueOf.longValue(), TimeUnit.SECONDS);
        }
    }

    public final void q(RequestState requestState) {
        Bitmap bitmapCreateBitmap;
        this.f922h = requestState;
        TextView textView = this.b;
        if (textView == null) {
            Intrinsics.h("confirmationCode");
            throw null;
        }
        textView.setText(requestState.getUserCode());
        String authorizationUri = requestState.getAuthorizationUri();
        bi2 bi2Var = bi2.a;
        boolean zC = false;
        if (st1.a.contains(bi2.class)) {
            bitmapCreateBitmap = null;
        } else {
            try {
                EnumMap enumMap = new EnumMap(EncodeHintType.class);
                enumMap.put(EncodeHintType.MARGIN, 2);
                try {
                    um0 um0VarZ = new ll4(13).z(authorizationUri, BarcodeFormat.QR_CODE, enumMap);
                    int i2 = um0VarZ.b;
                    int i3 = um0VarZ.a;
                    int[] iArr = new int[i2 * i3];
                    for (int i4 = 0; i4 < i2; i4++) {
                        int i5 = i4 * i3;
                        for (int i6 = 0; i6 < i3; i6++) {
                            iArr[i5 + i6] = um0VarZ.a(i6, i4) ? -16777216 : -1;
                        }
                    }
                    bitmapCreateBitmap = Bitmap.createBitmap(i3, i2, Bitmap.Config.ARGB_8888);
                    try {
                        bitmapCreateBitmap.setPixels(iArr, 0, i3, 0, 0, i3, i2);
                    } catch (WriterException unused) {
                    }
                } catch (WriterException unused2) {
                    bitmapCreateBitmap = null;
                }
            } catch (Throwable th) {
                st1.a(bi2.class, th);
            }
        }
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), bitmapCreateBitmap);
        TextView textView2 = this.c;
        if (textView2 == null) {
            Intrinsics.h("instructions");
            throw null;
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, bitmapDrawable, (Drawable) null, (Drawable) null);
        TextView textView3 = this.b;
        if (textView3 == null) {
            Intrinsics.h("confirmationCode");
            throw null;
        }
        textView3.setVisibility(0);
        View view = this.a;
        if (view == null) {
            Intrinsics.h(TJAdUnitConstants.String.PROGRESS_BAR);
            throw null;
        }
        view.setVisibility(8);
        if (!this.j) {
            String userCode = requestState.getUserCode();
            if (!st1.a.contains(bi2.class)) {
                try {
                    if (bi2.b()) {
                        zC = bi2.a.c(userCode);
                    }
                } catch (Throwable th2) {
                    st1.a(bi2.class, th2);
                }
            }
            if (zC) {
                com.facebook.appevents.k kVar = new com.facebook.appevents.k(getContext(), (String) null);
                com.facebook.j0 j0Var = com.facebook.j0.a;
                if (y0.c()) {
                    kVar.g(null, "fb_smart_login_service");
                }
            }
        }
        if (requestState.withinLastRefreshWindow()) {
            p();
        } else {
            o();
        }
    }

    public final void s(LoginClient.Request request) {
        request.getClass();
        this.k = request;
        Bundle bundle = new Bundle();
        bundle.putString(Keys.WebAuth.QUERY_SCOPE, TextUtils.join(",", request.getPermissions()));
        g1.G(bundle, Keys.WebAuth.QUERY_REDIRECT_URI, request.getDeviceRedirectUriString());
        g1.G(bundle, "target_user_id", request.getDeviceAuthTargetUserId());
        bundle.putString(AccessToken.ACCESS_TOKEN_KEY, com.facebook.j0.b() + '|' + com.facebook.j0.c());
        bi2 bi2Var = bi2.a;
        String str = null;
        if (!st1.a.contains(bi2.class)) {
            try {
                HashMap map = new HashMap();
                String str2 = Build.DEVICE;
                str2.getClass();
                map.put("device", str2);
                String str3 = Build.MODEL;
                str3.getClass();
                map.put("model", str3);
                String string = new JSONObject(map).toString();
                string.getClass();
                str = string;
            } catch (Throwable th) {
                st1.a(bi2.class, th);
            }
        }
        bundle.putString("device_info", str);
        String str4 = com.facebook.q0.j;
        new com.facebook.q0(null, "device/login", bundle, HttpMethod.POST, new f(this, 1)).d();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0002\u0018\u0000 &2\u00020\u0001:\u0001'B\t\b\u0010¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R(\u0010\u001b\u001a\u0004\u0018\u00010\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0006R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR$\u0010\u001e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\nR\"\u0010!\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010\u000eR\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\"¨\u0006("}, d2 = {"Lcom/facebook/login/DeviceAuthDialog$RequestState;", "Landroid/os/Parcelable;", "<init>", "()V", "", "getUserCode", "()Ljava/lang/String;", "userCode", "", "setUserCode", "(Ljava/lang/String;)V", "", "lastPoll", "setLastPoll", "(J)V", "", "withinLastRefreshWindow", "()Z", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "<set-?>", "authorizationUri", "Ljava/lang/String;", "getAuthorizationUri", "requestCode", "getRequestCode", "setRequestCode", "interval", "J", "getInterval", "()J", "setInterval", "Companion", "com/facebook/login/l", "facebook-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class RequestState implements Parcelable {

        @Nullable
        private String authorizationUri;
        private long interval;
        private long lastPoll;

        @Nullable
        private String requestCode;

        @Nullable
        private String userCode;

        @NotNull
        public static final l Companion = new l();

        @NotNull
        public static final Parcelable.Creator<RequestState> CREATOR = new k();

        public RequestState(Parcel parcel) {
            this.authorizationUri = parcel.readString();
            this.userCode = parcel.readString();
            this.requestCode = parcel.readString();
            this.interval = parcel.readLong();
            this.lastPoll = parcel.readLong();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Nullable
        public final String getAuthorizationUri() {
            return this.authorizationUri;
        }

        public final long getInterval() {
            return this.interval;
        }

        @Nullable
        public final String getRequestCode() {
            return this.requestCode;
        }

        @Nullable
        public final String getUserCode() {
            return this.userCode;
        }

        public final void setInterval(long j) {
            this.interval = j;
        }

        public final void setLastPoll(long lastPoll) {
            this.lastPoll = lastPoll;
        }

        public final void setRequestCode(@Nullable String str) {
            this.requestCode = str;
        }

        public final void setUserCode(@Nullable String userCode) {
            this.userCode = userCode;
            this.authorizationUri = String.format(Locale.ENGLISH, "https://facebook.com/device?user_code=%1$s&qr=1", Arrays.copyOf(new Object[]{userCode}, 1));
        }

        public final boolean withinLastRefreshWindow() {
            return this.lastPoll != 0 && (new Date().getTime() - this.lastPoll) - (this.interval * 1000) < 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel dest, int flags) {
            dest.getClass();
            dest.writeString(this.authorizationUri);
            dest.writeString(this.userCode);
            dest.writeString(this.requestCode);
            dest.writeLong(this.interval);
            dest.writeLong(this.lastPoll);
        }

        public RequestState() {
        }
    }
}
