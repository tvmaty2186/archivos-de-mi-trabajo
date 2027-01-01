package com.facebook.share.widget;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import androidx.fragment.app.Fragment;
import com.facebook.d;
import com.facebook.internal.CallbackManagerImpl$RequestCodeOffset;
import com.facebook.internal.h;
import com.newleaf.app.android.victor.R;
import defpackage.aj6;
import defpackage.mi9;
import defpackage.ri9;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class SendButton extends ShareButtonBase {
    public SendButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, "fb_send_button_create", "fb_send_button_did_tap");
    }

    @Override // com.facebook.FacebookButtonBase
    public int getDefaultRequestCode() {
        return CallbackManagerImpl$RequestCodeOffset.Message.toRequestCode();
    }

    @Override // com.facebook.FacebookButtonBase
    public int getDefaultStyleResource() {
        return R.style.com_facebook_button_send;
    }

    @Override // com.facebook.share.widget.ShareButtonBase
    public mi9 getDialog() {
        aj6 aj6Var;
        if (getFragment() != null) {
            Fragment fragment = getFragment();
            aj6Var = new aj6(new d(fragment), getRequestCode());
        } else if (getNativeFragment() != null) {
            android.app.Fragment nativeFragment = getNativeFragment();
            aj6Var = new aj6(new d(nativeFragment), getRequestCode());
        } else {
            Activity activity = getActivity();
            int requestCode = getRequestCode();
            aj6Var = new aj6(activity, requestCode);
            h.b.p(requestCode, new ri9(requestCode));
        }
        aj6Var.e = getCallbackManager();
        return aj6Var;
    }

    public SendButton(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2, "fb_send_button_create", "fb_send_button_did_tap");
    }
}
