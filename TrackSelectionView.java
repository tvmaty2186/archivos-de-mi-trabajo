package io.bidmachine.media3.ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import defpackage.g5;
import defpackage.h9c;
import defpackage.hha;
import defpackage.pha;
import defpackage.uga;
import defpackage.wha;
import defpackage.yga;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class TrackSelectionView extends LinearLayout {
    public final int a;
    public final LayoutInflater b;
    public final CheckedTextView c;
    public final CheckedTextView d;
    public final g5 e;
    public final ArrayList f;
    public final HashMap g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3222h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3223i;
    public yga j;
    public CheckedTextView[][] k;
    public boolean l;

    public TrackSelectionView(Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        setOrientation(1);
        setSaveFromParentEnabled(false);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        this.a = resourceId;
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.b = layoutInflaterFrom;
        g5 g5Var = new g5(this, 14);
        this.e = g5Var;
        this.j = new h9c(getResources());
        this.f = new ArrayList();
        this.g = new HashMap();
        CheckedTextView checkedTextView = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.c = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(com.newleaf.app.android.victor.R.string.exo_track_selection_none);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(g5Var);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(layoutInflaterFrom.inflate(com.newleaf.app.android.victor.R.layout.bm_exo_list_divider, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.d = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(com.newleaf.app.android.victor.R.string.exo_track_selection_auto);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(g5Var);
        addView(checkedTextView2);
    }

    public final void a() {
        this.c.setChecked(this.l);
        boolean z = this.l;
        HashMap map = this.g;
        this.d.setChecked(!z && map.size() == 0);
        for (int i2 = 0; i2 < this.k.length; i2++) {
            hha hhaVar = (hha) map.get(((wha) this.f.get(i2)).b);
            int i3 = 0;
            while (true) {
                CheckedTextView[] checkedTextViewArr = this.k[i2];
                if (i3 < checkedTextViewArr.length) {
                    if (hhaVar != null) {
                        Object tag = checkedTextViewArr[i3].getTag();
                        tag.getClass();
                        this.k[i2][i3].setChecked(hhaVar.b.contains(Integer.valueOf(((pha) tag).b)));
                    } else {
                        checkedTextViewArr[i3].setChecked(false);
                    }
                    i3++;
                }
            }
        }
    }

    public final void b() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        ArrayList arrayList = this.f;
        boolean zIsEmpty = arrayList.isEmpty();
        CheckedTextView checkedTextView = this.d;
        CheckedTextView checkedTextView2 = this.c;
        if (zIsEmpty) {
            checkedTextView2.setEnabled(false);
            checkedTextView.setEnabled(false);
            return;
        }
        checkedTextView2.setEnabled(true);
        checkedTextView.setEnabled(true);
        this.k = new CheckedTextView[arrayList.size()][];
        boolean z = this.f3223i && arrayList.size() > 1;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            wha whaVar = (wha) arrayList.get(i2);
            boolean z2 = this.f3222h && whaVar.c;
            CheckedTextView[][] checkedTextViewArr = this.k;
            int i3 = whaVar.a;
            checkedTextViewArr[i2] = new CheckedTextView[i3];
            pha[] phaVarArr = new pha[i3];
            for (int i4 = 0; i4 < whaVar.a; i4++) {
                phaVarArr[i4] = new pha(whaVar, i4);
            }
            for (int i5 = 0; i5 < i3; i5++) {
                LayoutInflater layoutInflater = this.b;
                if (i5 == 0) {
                    addView(layoutInflater.inflate(com.newleaf.app.android.victor.R.layout.bm_exo_list_divider, (ViewGroup) this, false));
                }
                CheckedTextView checkedTextView3 = (CheckedTextView) layoutInflater.inflate((z2 || z) ? R.layout.simple_list_item_multiple_choice : R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
                checkedTextView3.setBackgroundResource(this.a);
                yga ygaVar = this.j;
                pha phaVar = phaVarArr[i5];
                checkedTextView3.setText(((h9c) ygaVar).y(phaVar.a.b.d[phaVar.b]));
                checkedTextView3.setTag(phaVarArr[i5]);
                if (whaVar.a(i5)) {
                    checkedTextView3.setFocusable(true);
                    checkedTextView3.setOnClickListener(this.e);
                } else {
                    checkedTextView3.setFocusable(false);
                    checkedTextView3.setEnabled(false);
                }
                this.k[i2][i5] = checkedTextView3;
                addView(checkedTextView3);
            }
        }
        a();
    }

    public boolean getIsDisabled() {
        return this.l;
    }

    public Map<uga, hha> getOverrides() {
        return this.g;
    }

    public void setAllowAdaptiveSelections(boolean z) {
        if (this.f3222h != z) {
            this.f3222h = z;
            b();
        }
    }

    public void setAllowMultipleOverrides(boolean z) {
        if (this.f3223i != z) {
            this.f3223i = z;
            if (!z) {
                HashMap map = this.g;
                if (map.size() > 1) {
                    HashMap map2 = new HashMap();
                    int i2 = 0;
                    while (true) {
                        ArrayList arrayList = this.f;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        hha hhaVar = (hha) map.get(((wha) arrayList.get(i2)).b);
                        if (hhaVar != null && map2.isEmpty()) {
                            map2.put(hhaVar.a, hhaVar);
                        }
                        i2++;
                    }
                    map.clear();
                    map.putAll(map2);
                }
            }
            b();
        }
    }

    public void setShowDisableOption(boolean z) {
        this.c.setVisibility(z ? 0 : 8);
    }

    public void setTrackNameProvider(yga ygaVar) {
        ygaVar.getClass();
        this.j = ygaVar;
        b();
    }

    public TrackSelectionView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
