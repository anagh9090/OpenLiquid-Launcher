package O;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.appcompat.widget.AppCompatEditText;
import com.google.android.renderscript.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class S {

    /* renamed from: a, reason: collision with root package name */
    public static WeakHashMap f2213a = null;

    /* renamed from: b, reason: collision with root package name */
    public static Field f2214b = null;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f2215c = false;

    /* renamed from: d, reason: collision with root package name */
    public static ThreadLocal f2216d;
    public static final int[] e = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};

    /* renamed from: f, reason: collision with root package name */
    public static final C f2217f = new Object();
    public static final E g = new E();

    public static X a(View view) {
        if (f2213a == null) {
            f2213a = new WeakHashMap();
        }
        X x2 = (X) f2213a.get(view);
        if (x2 == null) {
            X x5 = new X(view);
            f2213a.put(view, x5);
            return x5;
        }
        return x2;
    }

    public static p0 b(View view, p0 p0Var) {
        WindowInsets a6;
        int i6 = Build.VERSION.SDK_INT;
        WindowInsets g5 = p0Var.g();
        if (g5 != null) {
            if (i6 >= 30) {
                a6 = O.a(view, g5);
            } else {
                a6 = G.a(view, g5);
            }
            if (!a6.equals(g5)) {
                return p0.h(a6, view);
            }
        }
        return p0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [O.Q, java.lang.Object] */
    public static boolean c(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList = Q.f2209d;
            Q q5 = (Q) view.getTag(R.id.tag_unhandled_key_event_manager);
            Q q6 = q5;
            if (q5 == null) {
                ?? obj = new Object();
                obj.f2210a = null;
                obj.f2211b = null;
                obj.f2212c = null;
                view.setTag(R.id.tag_unhandled_key_event_manager, obj);
                q6 = obj;
            }
            if (keyEvent.getAction() == 0) {
                WeakHashMap weakHashMap = q6.f2210a;
                if (weakHashMap != null) {
                    weakHashMap.clear();
                }
                ArrayList arrayList2 = Q.f2209d;
                if (!arrayList2.isEmpty()) {
                    synchronized (arrayList2) {
                        try {
                            if (q6.f2210a == null) {
                                q6.f2210a = new WeakHashMap();
                            }
                            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                                ArrayList arrayList3 = Q.f2209d;
                                View view2 = (View) ((WeakReference) arrayList3.get(size)).get();
                                if (view2 == null) {
                                    arrayList3.remove(size);
                                } else {
                                    q6.f2210a.put(view2, Boolean.TRUE);
                                    for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                        q6.f2210a.put((View) parent, Boolean.TRUE);
                                    }
                                }
                            }
                        } finally {
                        }
                    }
                }
            }
            View a6 = q6.a(view);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (a6 != null && !KeyEvent.isModifierKey(keyCode)) {
                    if (q6.f2211b == null) {
                        q6.f2211b = new SparseArray();
                    }
                    q6.f2211b.put(keyCode, new WeakReference(a6));
                }
            }
            if (a6 != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static View.AccessibilityDelegate d(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return N.a(view);
        }
        if (!f2215c) {
            if (f2214b == null) {
                try {
                    Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                    f2214b = declaredField;
                    declaredField.setAccessible(true);
                } catch (Throwable unused) {
                    f2215c = true;
                    return null;
                }
            }
            try {
                Object obj = f2214b.get(view);
                if (obj instanceof View.AccessibilityDelegate) {
                    return (View.AccessibilityDelegate) obj;
                }
                return null;
            } catch (Throwable unused2) {
                f2215c = true;
                return null;
            }
        }
        return null;
    }

    public static ArrayList e(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            view.setTag(R.id.tag_accessibility_actions, arrayList2);
            return arrayList2;
        }
        return arrayList;
    }

    public static Rect f() {
        if (f2216d == null) {
            f2216d = new ThreadLocal();
        }
        Rect rect = (Rect) f2216d.get();
        if (rect == null) {
            rect = new Rect();
            f2216d.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    public static String[] g(AppCompatEditText appCompatEditText) {
        if (Build.VERSION.SDK_INT >= 31) {
            return P.a(appCompatEditText);
        }
        return (String[]) appCompatEditText.getTag(R.id.tag_on_receive_content_mime_types);
    }

    public static void h(int i6, View view) {
        Object tag;
        boolean z5;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            int i7 = Build.VERSION.SDK_INT;
            CharSequence charSequence = null;
            if (i7 >= 28) {
                tag = M.a(view);
            } else {
                tag = view.getTag(R.id.tag_accessibility_pane_title);
                if (!CharSequence.class.isInstance(tag)) {
                    tag = null;
                }
            }
            if (((CharSequence) tag) != null && view.isShown() && view.getWindowVisibility() == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            int i8 = 32;
            if (view.getAccessibilityLiveRegion() == 0 && !z5) {
                if (i6 == 32) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    view.onInitializeAccessibilityEvent(obtain);
                    obtain.setEventType(32);
                    obtain.setContentChangeTypes(i6);
                    obtain.setSource(view);
                    view.onPopulateAccessibilityEvent(obtain);
                    List<CharSequence> text = obtain.getText();
                    if (i7 >= 28) {
                        charSequence = M.a(view);
                    } else {
                        Object tag2 = view.getTag(R.id.tag_accessibility_pane_title);
                        if (CharSequence.class.isInstance(tag2)) {
                            charSequence = tag2;
                        }
                    }
                    text.add(charSequence);
                    accessibilityManager.sendAccessibilityEvent(obtain);
                    return;
                }
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i6);
                        return;
                    } catch (AbstractMethodError unused) {
                        view.getParent().getClass();
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
            if (!z5) {
                i8 = 2048;
            }
            obtain2.setEventType(i8);
            obtain2.setContentChangeTypes(i6);
            if (z5) {
                List<CharSequence> text2 = obtain2.getText();
                if (i7 >= 28) {
                    charSequence = M.a(view);
                } else {
                    Object tag3 = view.getTag(R.id.tag_accessibility_pane_title);
                    if (CharSequence.class.isInstance(tag3)) {
                        charSequence = tag3;
                    }
                }
                text2.add(charSequence);
                if (view.getImportantForAccessibility() == 0) {
                    view.setImportantForAccessibility(1);
                }
            }
            view.sendAccessibilityEventUnchecked(obtain2);
        }
    }

    public static void i(int i6, View view) {
        boolean z5;
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetLeftAndRight(i6);
            return;
        }
        Rect f6 = f();
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            f6.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z5 = !f6.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z5 = false;
        }
        view.offsetLeftAndRight(i6);
        if (view.getVisibility() == 0) {
            s(view);
            Object parent2 = view.getParent();
            if (parent2 instanceof View) {
                s((View) parent2);
            }
        }
        if (z5 && f6.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(f6);
        }
    }

    public static void j(int i6, View view) {
        boolean z5;
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetTopAndBottom(i6);
            return;
        }
        Rect f6 = f();
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            f6.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z5 = !f6.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z5 = false;
        }
        view.offsetTopAndBottom(i6);
        if (view.getVisibility() == 0) {
            s(view);
            Object parent2 = view.getParent();
            if (parent2 instanceof View) {
                s((View) parent2);
            }
        }
        if (z5 && f6.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(f6);
        }
    }

    public static p0 k(View view, p0 p0Var) {
        WindowInsets g5 = p0Var.g();
        if (g5 != null) {
            WindowInsets b2 = G.b(view, g5);
            if (!b2.equals(g5)) {
                return p0.h(b2, view);
            }
        }
        return p0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C0074g l(View view, C0074g c0074g) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Objects.toString(c0074g);
            view.getClass();
            view.getId();
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return P.b(view, c0074g);
        }
        R.k kVar = (R.k) view.getTag(R.id.tag_on_receive_content_listener);
        r rVar = f2217f;
        if (kVar != null) {
            C0074g a6 = R.k.a(view, c0074g);
            if (a6 == null) {
                return null;
            }
            if (view instanceof r) {
                rVar = (r) view;
            }
            return rVar.a(a6);
        }
        if (view instanceof r) {
            rVar = (r) view;
        }
        return rVar.a(c0074g);
    }

    public static void m(int i6, View view) {
        ArrayList e4 = e(view);
        for (int i7 = 0; i7 < e4.size(); i7++) {
            if (((P.e) e4.get(i7)).a() == i6) {
                e4.remove(i7);
                return;
            }
        }
    }

    public static void n(View view, P.e eVar, P.q qVar) {
        C0069b c0069b;
        if (qVar == null) {
            m(eVar.a(), view);
            h(0, view);
            return;
        }
        P.e eVar2 = new P.e(null, eVar.f2378b, null, qVar, eVar.f2379c);
        View.AccessibilityDelegate d6 = d(view);
        if (d6 == null) {
            c0069b = null;
        } else if (d6 instanceof C0068a) {
            c0069b = ((C0068a) d6).f2232a;
        } else {
            c0069b = new C0069b(d6);
        }
        if (c0069b == null) {
            c0069b = new C0069b();
        }
        p(view, c0069b);
        m(eVar2.a(), view);
        e(view).add(eVar2);
        h(0, view);
    }

    public static void o(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i6) {
        if (Build.VERSION.SDK_INT >= 29) {
            N.b(view, context, iArr, attributeSet, typedArray, i6, 0);
        }
    }

    public static void p(View view, C0069b c0069b) {
        C0068a c0068a;
        if (c0069b == null && (d(view) instanceof C0068a)) {
            c0069b = new C0069b();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        if (c0069b == null) {
            c0068a = null;
        } else {
            c0068a = c0069b.f2240l;
        }
        view.setAccessibilityDelegate(c0068a);
    }

    public static void q(View view, CharSequence charSequence) {
        boolean z5;
        new D(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28, 1).f(view, charSequence);
        E e4 = g;
        if (charSequence != null) {
            WeakHashMap weakHashMap = e4.f2201k;
            if (view.isShown() && view.getWindowVisibility() == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            weakHashMap.put(view, Boolean.valueOf(z5));
            view.addOnAttachStateChangeListener(e4);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(e4);
                return;
            }
            return;
        }
        e4.f2201k.remove(view);
        view.removeOnAttachStateChangeListener(e4);
        view.getViewTreeObserver().removeOnGlobalLayoutListener(e4);
    }

    public static void r(View view, ColorStateList colorStateList) {
        boolean z5;
        int i6 = Build.VERSION.SDK_INT;
        I.j(view, colorStateList);
        if (i6 == 21) {
            Drawable background = view.getBackground();
            if (I.c(view) == null && I.d(view) == null) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (background != null && z5) {
                if (background.isStateful()) {
                    background.setState(view.getDrawableState());
                }
                view.setBackground(background);
            }
        }
    }

    public static void s(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }
}
