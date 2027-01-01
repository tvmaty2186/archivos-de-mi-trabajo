package androidx.fragment.app;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import defpackage.gi5;
import defpackage.j2b;
import defpackage.lu5;
import defpackage.my5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ListFragment extends Fragment {
    public final Handler a = new Handler();
    public final gi5 b = new gi5(this, 2);
    public final lu5 c = new lu5();
    public ListView d;
    public View e;
    public TextView f;
    public View g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f232h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f233i;

    public final void h() {
        if (this.d != null) {
            return;
        }
        View view = getView();
        if (view == null) {
            j2b.h("Content view not yet created");
            return;
        }
        if (view instanceof ListView) {
            this.d = (ListView) view;
        } else {
            TextView textView = (TextView) view.findViewById(16711681);
            this.f = textView;
            if (textView == null) {
                this.e = view.findViewById(R.id.empty);
            } else {
                textView.setVisibility(8);
            }
            this.g = view.findViewById(16711682);
            this.f232h = view.findViewById(16711683);
            View viewFindViewById = view.findViewById(R.id.list);
            if (!(viewFindViewById instanceof ListView)) {
                if (viewFindViewById == null) {
                    my5.h("Your content must have a ListView whose id attribute is 'android.R.id.list'");
                    return;
                } else {
                    my5.h("Content has view with id attribute 'android.R.id.list' that is not a ListView class");
                    return;
                }
            }
            ListView listView = (ListView) viewFindViewById;
            this.d = listView;
            View view2 = this.e;
            if (view2 != null) {
                listView.setEmptyView(view2);
            }
        }
        this.f233i = true;
        this.d.setOnItemClickListener(this.c);
        if (this.g != null) {
            h();
            View view3 = this.g;
            if (view3 == null) {
                j2b.h("Can't be used with a custom content view");
            } else if (this.f233i) {
                this.f233i = false;
                view3.clearAnimation();
                this.f232h.clearAnimation();
                this.g.setVisibility(0);
                this.f232h.setVisibility(8);
            }
        }
        this.a.post(this.b);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context contextRequireContext = requireContext();
        FrameLayout frameLayout = new FrameLayout(contextRequireContext);
        LinearLayout linearLayout = new LinearLayout(contextRequireContext);
        linearLayout.setId(16711682);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        linearLayout.setGravity(17);
        linearLayout.addView(new ProgressBar(contextRequireContext, null, R.attr.progressBarStyleLarge), new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(contextRequireContext);
        frameLayout2.setId(16711683);
        TextView textView = new TextView(contextRequireContext);
        textView.setId(16711681);
        textView.setGravity(17);
        frameLayout2.addView(textView, new FrameLayout.LayoutParams(-1, -1));
        ListView listView = new ListView(contextRequireContext);
        listView.setId(R.id.list);
        listView.setDrawSelectorOnTop(false);
        frameLayout2.addView(listView, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        this.a.removeCallbacks(this.b);
        this.d = null;
        this.f233i = false;
        this.f232h = null;
        this.g = null;
        this.e = null;
        this.f = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        h();
    }
}
