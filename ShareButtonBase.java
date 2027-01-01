package com.facebook.share.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.FacebookButtonBase;
import com.facebook.j0;
import com.facebook.share.model.ShareContent;
import com.facebook.v;
import defpackage.g5;
import defpackage.ij6;
import defpackage.ki9;
import defpackage.mi9;
import defpackage.zg0;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ShareButtonBase extends FacebookButtonBase {
    public static final /* synthetic */ int m = 0;
    public ShareContent j;
    public int k;
    public boolean l;

    public ShareButtonBase(Context context, AttributeSet attributeSet, int i2, String str, String str2) {
        super(context, attributeSet, i2, str, str2);
        this.k = 0;
        this.l = false;
        this.k = isInEditMode() ? 0 : getDefaultRequestCode();
        setEnabled(false);
        this.l = false;
    }

    @Override // com.facebook.FacebookButtonBase
    public void a(Context context, AttributeSet attributeSet, int i2, int i3) {
        super.a(context, attributeSet, i2, i3);
        setInternalOnClickListener(getShareOnClickListener());
    }

    public v getCallbackManager() {
        return null;
    }

    public abstract mi9 getDialog();

    @Override // com.facebook.FacebookButtonBase
    public int getRequestCode() {
        return this.k;
    }

    public ShareContent getShareContent() {
        return this.j;
    }

    public View.OnClickListener getShareOnClickListener() {
        return new g5(this, 10);
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.l = true;
    }

    public void setRequestCode(int i2) {
        int i3 = j0.j;
        if (i2 < i3 || i2 >= i3 + 100) {
            this.k = i2;
        } else {
            zg0.p(ij6.k(i2, "Request code ", " cannot be within the range reserved by the Facebook SDK."));
        }
    }

    public void setShareContent(ShareContent shareContent) {
        boolean z;
        this.j = shareContent;
        if (this.l) {
            return;
        }
        mi9 dialog = getDialog();
        ShareContent shareContent2 = getShareContent();
        if (dialog.c == null) {
            dialog.c = dialog.c();
        }
        List list = dialog.c;
        list.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((ki9) it.next()).a(shareContent2, false)) {
                z = true;
                setEnabled(z);
                this.l = false;
            }
        }
        z = false;
        setEnabled(z);
        this.l = false;
    }
}
