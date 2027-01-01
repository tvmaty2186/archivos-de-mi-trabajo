package razerdp.basepopup;

import android.animation.Animator;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.util.SparseArray;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import androidx.annotation.Keep;
import defpackage.fm5;
import defpackage.ge8;
import defpackage.kg0;
import defpackage.lg0;
import defpackage.mg0;
import defpackage.p38;
import defpackage.v59;
import defpackage.zn;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Keep
public class QuickPopupConfig {
    static final Map<String, Method> INVOKE_MAP = new HashMap();
    protected int contentViewLayoutid;
    volatile boolean destroyed;
    public int flag = 151916733;
    protected Map<String, Object> invokeParams = new HashMap();
    HashMap<Integer, Pair<View.OnClickListener, Boolean>> mListenersHolderMap;
    protected lg0 mOnBlurOptionInitListener;
    protected p38 mPopupBlurOption;

    public static boolean AppendInvokeMap(String str, Class<?> cls) {
        Map<String, Method> map = INVOKE_MAP;
        if (map.containsKey(str)) {
            return true;
        }
        Method methodFindMethod = FindMethod(str, cls);
        if (methodFindMethod == null) {
            return false;
        }
        map.put(str, methodFindMethod);
        return true;
    }

    public static Method FindMethod(String str, Class<?> cls) {
        try {
            return ge8.class.getMethod(str, cls);
        } catch (Exception unused) {
            razerdp.util.log.b.b("not found", str, cls.getName());
            return null;
        }
    }

    public static QuickPopupConfig generateDefault() {
        QuickPopupConfig quickPopupConfig = new QuickPopupConfig();
        zn znVar = new zn();
        v59 v59Var = razerdp.util.animation.b.r;
        znVar.b(v59Var);
        QuickPopupConfig quickPopupConfigWithShowAnimation = quickPopupConfig.withShowAnimation(znVar.a());
        SparseArray sparseArray = new SparseArray();
        sparseArray.delete(String.valueOf(v59.class).hashCode());
        sparseArray.append(String.valueOf(v59.class).hashCode(), v59Var);
        AnimationSet animationSet = new AnimationSet(false);
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ScaleAnimation scaleAnimationA = ((razerdp.util.animation.a) sparseArray.valueAt(i2)).a(true);
            if (scaleAnimationA.isFillEnabled()) {
                animationSet.setFillEnabled(true);
            }
            if (scaleAnimationA.getFillBefore()) {
                animationSet.setFillBefore(true);
            }
            if (scaleAnimationA.getFillAfter()) {
                animationSet.setFillAfter(true);
            }
            animationSet.addAnimation(scaleAnimationA);
        }
        return quickPopupConfigWithShowAnimation.withDismissAnimation(animationSet).fadeInAndOut(true);
    }

    public static Class<?> getClass(Object obj) {
        if (obj instanceof Integer) {
            return Integer.TYPE;
        }
        if (obj instanceof Boolean) {
            return Boolean.TYPE;
        }
        if (obj instanceof Double) {
            return Double.TYPE;
        }
        if (obj instanceof Float) {
            return Float.class;
        }
        if (obj instanceof Long) {
            return Long.TYPE;
        }
        if (obj instanceof Animation) {
            return Animation.class;
        }
        if (obj instanceof Animator) {
            return Animator.class;
        }
        return obj instanceof Drawable ? Drawable.class : obj.getClass();
    }

    private void setFlag(int i2, boolean z) {
        int i3 = this.flag;
        if (z) {
            this.flag = i2 | i3;
        } else {
            this.flag = (~i2) & i3;
        }
    }

    public QuickPopupConfig alignBackground(boolean z) {
        set("setAlignBackground", Boolean.valueOf(z));
        return this;
    }

    public QuickPopupConfig alignBackgroundGravity(int i2) {
        set("setAlignBackgroundGravity", Integer.valueOf(i2));
        return this;
    }

    public QuickPopupConfig autoMirrorEnable(boolean z) {
        set("setAutoMirrorEnable", Boolean.valueOf(z));
        return this;
    }

    public QuickPopupConfig background(Drawable drawable) {
        set("setBackground", drawable);
        return this;
    }

    public QuickPopupConfig backgroundColor(int i2) {
        return background(new ColorDrawable(i2));
    }

    public QuickPopupConfig backpressEnable(boolean z) {
        set("setBackPressEnable", Boolean.valueOf(z));
        return this;
    }

    public QuickPopupConfig blurBackground(boolean z) {
        return blurBackground(z, null);
    }

    public void clear(boolean z) {
        this.destroyed = true;
        HashMap<Integer, Pair<View.OnClickListener, Boolean>> map = this.mListenersHolderMap;
        if (map != null) {
            map.clear();
        }
        this.mListenersHolderMap = null;
        this.invokeParams.clear();
        this.invokeParams = null;
    }

    public QuickPopupConfig clipChildren(boolean z) {
        set("setClipChildren", Boolean.valueOf(z));
        return this;
    }

    public QuickPopupConfig contentViewLayoutid(int i2) {
        this.contentViewLayoutid = i2;
        return this;
    }

    public QuickPopupConfig dismissListener(mg0 mg0Var) {
        set("setOnDismissListener", mg0Var);
        return this;
    }

    public QuickPopupConfig fadeInAndOut(boolean z) {
        setFlag(128, z);
        return this;
    }

    public int getContentViewLayoutid() {
        return this.contentViewLayoutid;
    }

    public Map<String, Object> getInvokeParams() {
        return this.invokeParams;
    }

    public HashMap<Integer, Pair<View.OnClickListener, Boolean>> getListenersHolderMap() {
        return this.mListenersHolderMap;
    }

    public Method getMethod(String str) {
        Map<String, Method> map = INVOKE_MAP;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        return null;
    }

    public lg0 getOnBlurOptionInitListener() {
        return null;
    }

    public p38 getPopupBlurOption() {
        return null;
    }

    public QuickPopupConfig gravity(int i2) {
        set("setPopupGravity", Integer.valueOf(i2));
        return this;
    }

    public boolean isDestroyed() {
        return this.destroyed;
    }

    public QuickPopupConfig keyBoardChangeListener(fm5 fm5Var) {
        set("setOnKeyboardChangeListener", fm5Var);
        return this;
    }

    public QuickPopupConfig keyEventListener(kg0 kg0Var) {
        set("setKeyEventListener", kg0Var);
        return this;
    }

    public QuickPopupConfig linkTo(View view) {
        set("linkTo", view);
        return this;
    }

    public QuickPopupConfig maskOffsetX(int i2) {
        set("setMaskOffsetX", Integer.valueOf(i2));
        return this;
    }

    public QuickPopupConfig maskOffsetY(int i2) {
        set("setMaskOffsetY", Integer.valueOf(i2));
        return this;
    }

    public QuickPopupConfig maxHeight(int i2) {
        set("setMaxHeight", Integer.valueOf(i2));
        return this;
    }

    public QuickPopupConfig maxWidth(int i2) {
        set("setMaxWidth", Integer.valueOf(i2));
        return this;
    }

    public QuickPopupConfig minHeight(int i2) {
        set("setMinHeight", Integer.valueOf(i2));
        return this;
    }

    public QuickPopupConfig minWidth(int i2) {
        set("setMinWidth", Integer.valueOf(i2));
        return this;
    }

    public QuickPopupConfig offsetX(int i2) {
        set("setOffsetX", Integer.valueOf(i2));
        return this;
    }

    public QuickPopupConfig offsetY(int i2) {
        set("setOffsetY", Integer.valueOf(i2));
        return this;
    }

    public QuickPopupConfig outSideDismiss(boolean z) {
        set("setOutSideDismiss", Boolean.valueOf(z));
        return this;
    }

    public QuickPopupConfig outSideTouchable(boolean z) {
        set("setOutSideTouchable", Boolean.valueOf(z));
        return this;
    }

    public QuickPopupConfig overlayNavigationBar(boolean z) {
        set("setOverlayNavigationBar", Boolean.valueOf(z));
        return this;
    }

    public QuickPopupConfig overlayNavigationBarMode(int i2) {
        set("setOverlayNavigationBarMode", Integer.valueOf(i2));
        return this;
    }

    public QuickPopupConfig overlayStatusbar(boolean z) {
        set("setOverlayStatusbar", Boolean.valueOf(z));
        return this;
    }

    public QuickPopupConfig overlayStatusbarMode(int i2) {
        set("setOverlayStatusbarMode", Integer.valueOf(i2));
        return this;
    }

    public void set(String str, Object obj) {
        if (AppendInvokeMap(str, getClass(obj))) {
            this.invokeParams.put(str, obj);
        }
    }

    public QuickPopupConfig withClick(int i2, View.OnClickListener onClickListener, boolean z) {
        if (this.mListenersHolderMap == null) {
            this.mListenersHolderMap = new HashMap<>();
        }
        this.mListenersHolderMap.put(Integer.valueOf(i2), Pair.create(onClickListener, Boolean.valueOf(z)));
        return this;
    }

    public QuickPopupConfig withDismissAnimation(Animation animation) {
        set("setDismissAnimation", animation);
        return this;
    }

    public QuickPopupConfig withDismissAnimator(Animator animator) {
        set("setDismissAnimator", animator);
        return this;
    }

    public QuickPopupConfig withShowAnimation(Animation animation) {
        set("setShowAnimation", animation);
        return this;
    }

    public QuickPopupConfig withShowAnimator(Animator animator) {
        set("setShowAnimator", animator);
        return this;
    }

    public QuickPopupConfig blurBackground(boolean z, lg0 lg0Var) {
        setFlag(16384, z);
        return this;
    }

    public QuickPopupConfig withClick(int i2, View.OnClickListener onClickListener) {
        return withClick(i2, onClickListener, false);
    }

    public QuickPopupConfig withBlurOption(p38 p38Var) {
        return this;
    }
}
