package com.bytedance.sdk.openadsdk;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.sya.jc;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class TTDislikeDialogAbstract extends Dialog implements jc.zb {
    private View dj;
    protected final jc sya;
    protected String ycx;
    protected List<FilterWord> zb;

    public TTDislikeDialogAbstract(@NonNull Context context) {
        super(context);
        jc jcVar = new jc();
        this.sya = jcVar;
        jcVar.ycx(this);
    }

    public void destroy() {
        jc jcVar = this.sya;
        if (jcVar != null) {
            jcVar.ycx();
        }
    }

    public jc getDislikeManager() {
        return this.sya;
    }

    public abstract ViewGroup.LayoutParams getLayoutParams();

    public abstract View getLayoutView();

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.dj = getLayoutView();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        View view = this.dj;
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        }
        setContentView(view, layoutParams);
    }

    public void onSuggestionSubmit(String str) {
        jc jcVar = this.sya;
        if (jcVar != null) {
            jcVar.sya(str);
        }
    }

    public void setMaterialMeta(String str, List<FilterWord> list) {
        this.ycx = str;
        this.zb = list;
        this.sya.ycx(str);
        this.sya.ycx(this.zb);
    }

    public TTDislikeDialogAbstract(@NonNull Context context, int i2) {
        super(context, i2);
        jc jcVar = new jc();
        this.sya = jcVar;
        jcVar.ycx(this);
    }
}
