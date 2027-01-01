package com.google.android.exoplayer2.ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import defpackage.ab6;
import defpackage.g5;
import defpackage.iha;
import defpackage.qha;
import defpackage.vga;
import defpackage.xha;
import defpackage.zga;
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
    public boolean f982h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f983i;
    public zga j;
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
        g5 g5Var = new g5(this, 15);
        this.e = g5Var;
        this.j = new ab6(getResources());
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
        addView(layoutInflaterFrom.inflate(com.newleaf.app.android.victor.R.layout.exo_list_divider, (ViewGroup) this, false));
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
            iha ihaVar = (iha) map.get(((xha) this.f.get(i2)).b);
            int i3 = 0;
            while (true) {
                CheckedTextView[] checkedTextViewArr = this.k[i2];
                if (i3 < checkedTextViewArr.length) {
                    if (ihaVar != null) {
                        Object tag = checkedTextViewArr[i3].getTag();
                        tag.getClass();
                        this.k[i2][i3].setChecked(ihaVar.b.contains(Integer.valueOf(((qha) tag).b)));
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
        boolean z = this.f983i && arrayList.size() > 1;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            xha xhaVar = (xha) arrayList.get(i2);
            boolean z2 = this.f982h && xhaVar.c;
            CheckedTextView[][] checkedTextViewArr = this.k;
            int i3 = xhaVar.a;
            checkedTextViewArr[i2] = new CheckedTextView[i3];
            qha[] qhaVarArr = new qha[i3];
            for (int i4 = 0; i4 < xhaVar.a; i4++) {
                qhaVarArr[i4] = new qha(xhaVar, i4);
            }
            for (int i5 = 0; i5 < i3; i5++) {
                LayoutInflater layoutInflater = this.b;
                if (i5 == 0) {
                    addView(layoutInflater.inflate(com.newleaf.app.android.victor.R.layout.exo_list_divider, (ViewGroup) this, false));
                }
                CheckedTextView checkedTextView3 = (CheckedTextView) layoutInflater.inflate((z2 || z) ? R.layout.simple_list_item_multiple_choice : R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
                checkedTextView3.setBackgroundResource(this.a);
                zga zgaVar = this.j;
                qha qhaVar = qhaVarArr[i5];
                checkedTextView3.setText(((ab6) zgaVar).G(qhaVar.a.b.d[qhaVar.b]));
                checkedTextView3.setTag(qhaVarArr[i5]);
                if (xhaVar.d[i5] != 4) {
                    checkedTextView3.setFocusable(false);
                    checkedTextView3.setEnabled(false);
                } else {
                    checkedTextView3.setFocusable(true);
                    checkedTextView3.setOnClickListener(this.e);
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

    public Map<vga, iha> getOverrides() {
        return this.g;
    }

    public void setAllowAdaptiveSelections(boolean z) {
        if (this.f982h != z) {
            this.f982h = z;
            b();
        }
    }

    public void setAllowMultipleOverrides(boolean z) {
        if (this.f983i != z) {
            this.f983i = z;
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
                        iha ihaVar = (iha) map.get(((xha) arrayList.get(i2)).b);
                        if (ihaVar != null && map2.isEmpty()) {
                            map2.put(ihaVar.a, ihaVar);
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

    public void setTrackNameProvider(zga zgaVar) {
        zgaVar.getClass();
        this.j = zgaVar;
        b();
    }

    public TrackSelectionView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
