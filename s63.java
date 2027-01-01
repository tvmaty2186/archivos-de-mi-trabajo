package defpackage;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.v;
import com.facebook.react.views.textinput.ReactEditText;
import com.facebook.react.views.textinput.ReactTextInputManager;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.login.email.FieldState;
import com.newleaf.app.android.victor.login.email.v2.EmailLoginActivityV2;
import com.newleaf.app.android.victor.profile.ugcPlayList.edit.UgcPlaylistEditFragment;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class s63 implements View.OnFocusChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s63(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int i2 = this.a;
        int i3 = R.drawable.bg_rs_fills_default_fill_5_stroke_line_default_line_5_corner12;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                EmailLoginActivityV2 emailLoginActivityV2 = (EmailLoginActivityV2) obj2;
                r7 r7Var = (r7) obj;
                int i4 = EmailLoginActivityV2.F;
                FieldState fieldState = z ? FieldState.FOCUSED : FieldState.NORMAL;
                ConstraintLayout constraintLayout = r7Var.r;
                constraintLayout.getClass();
                TextView textView = r7Var.y;
                textView.getClass();
                emailLoginActivityV2.K(constraintLayout, textView, fieldState);
                break;
            case 1:
                ReactTextInputManager.addEventEmitters$lambda$2((qba) obj2, (ReactEditText) obj, view, z);
                break;
            case 2:
                bf5 bf5Var = (bf5) obj2;
                UgcPlaylistEditFragment ugcPlaylistEditFragment = (UgcPlaylistEditFragment) obj;
                ConstraintLayout constraintLayout2 = bf5Var.s;
                if (z) {
                    i3 = R.drawable.bg_rs_fills_default_fill_5_stroke_line_default_line_2_corner12;
                }
                constraintLayout2.setBackgroundResource(i3);
                TextView textView2 = bf5Var.y;
                textView2.getClass();
                if (z) {
                    textView2.setVisibility(0);
                } else {
                    textView2.setVisibility(8);
                }
                ImageView imageView = bf5Var.w;
                imageView.getClass();
                if (z) {
                    imageView.setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                }
                if (z) {
                    v layoutManager = ((k24) ugcPlaylistEditFragment.k()).y.getLayoutManager();
                    LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                    if (linearLayoutManager != null) {
                        linearLayoutManager.scrollToPositionWithOffset(0, 0);
                    }
                }
                break;
            default:
                EditText editText = (EditText) obj2;
                UgcPlaylistEditFragment ugcPlaylistEditFragment2 = (UgcPlaylistEditFragment) obj;
                if (z) {
                    i3 = R.drawable.bg_rs_fills_default_fill_5_stroke_line_default_line_2_corner12;
                }
                editText.setBackgroundResource(i3);
                if (z) {
                    editText.post(new gqa(ugcPlaylistEditFragment2, 0));
                }
                break;
        }
    }
}
