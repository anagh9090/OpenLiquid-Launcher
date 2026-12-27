package V;

import O.C0069b;
import O.S;
import P.g;
import T1.j;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import f5.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import r.C2045k;

/* loaded from: classes.dex */
public abstract class b extends C0069b {

    /* renamed from: x, reason: collision with root package name */
    public static final Rect f3596x = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* renamed from: y, reason: collision with root package name */
    public static final j f3597y = new j(11);

    /* renamed from: z, reason: collision with root package name */
    public static final P2.e f3598z = new P2.e(12);

    /* renamed from: r, reason: collision with root package name */
    public final AccessibilityManager f3603r;

    /* renamed from: s, reason: collision with root package name */
    public final View f3604s;

    /* renamed from: t, reason: collision with root package name */
    public a f3605t;

    /* renamed from: n, reason: collision with root package name */
    public final Rect f3599n = new Rect();

    /* renamed from: o, reason: collision with root package name */
    public final Rect f3600o = new Rect();

    /* renamed from: p, reason: collision with root package name */
    public final Rect f3601p = new Rect();

    /* renamed from: q, reason: collision with root package name */
    public final int[] f3602q = new int[2];

    /* renamed from: u, reason: collision with root package name */
    public int f3606u = Integer.MIN_VALUE;

    /* renamed from: v, reason: collision with root package name */
    public int f3607v = Integer.MIN_VALUE;

    /* renamed from: w, reason: collision with root package name */
    public int f3608w = Integer.MIN_VALUE;

    public b(View view) {
        if (view != null) {
            this.f3604s = view;
            this.f3603r = (AccessibilityManager) view.getContext().getSystemService("accessibility");
            view.setFocusable(true);
            WeakHashMap weakHashMap = S.f2213a;
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("View may not be null");
    }

    public abstract boolean A(int i6, int i7);

    public abstract void D(int i6, g gVar);

    public final boolean F(int i6) {
        int i7;
        View view = this.f3604s;
        if ((view.isFocused() || view.requestFocus()) && (i7 = this.f3607v) != i6) {
            if (i7 != Integer.MIN_VALUE) {
                t(i7);
            }
            if (i6 == Integer.MIN_VALUE) {
                return false;
            }
            this.f3607v = i6;
            E(i6, true);
            G(i6, 8);
            return true;
        }
        return false;
    }

    public final void G(int i6, int i7) {
        View view;
        ViewParent parent;
        AccessibilityEvent obtain;
        if (i6 != Integer.MIN_VALUE && this.f3603r.isEnabled() && (parent = (view = this.f3604s).getParent()) != null) {
            if (i6 != -1) {
                obtain = AccessibilityEvent.obtain(i7);
                g z5 = z(i6);
                obtain.getText().add(z5.g());
                AccessibilityNodeInfo accessibilityNodeInfo = z5.f2382a;
                obtain.setContentDescription(accessibilityNodeInfo.getContentDescription());
                obtain.setScrollable(accessibilityNodeInfo.isScrollable());
                obtain.setPassword(accessibilityNodeInfo.isPassword());
                obtain.setEnabled(accessibilityNodeInfo.isEnabled());
                obtain.setChecked(accessibilityNodeInfo.isChecked());
                B(i6, obtain);
                if (obtain.getText().isEmpty() && obtain.getContentDescription() == null) {
                    throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
                }
                obtain.setClassName(accessibilityNodeInfo.getClassName());
                obtain.setSource(view, i6);
                obtain.setPackageName(view.getContext().getPackageName());
            } else {
                obtain = AccessibilityEvent.obtain(i7);
                view.onInitializeAccessibilityEvent(obtain);
            }
            parent.requestSendAccessibilityEvent(view, obtain);
        }
    }

    @Override // O.C0069b
    public final h b(View view) {
        if (this.f3605t == null) {
            this.f3605t = new a(this);
        }
        return this.f3605t;
    }

    @Override // O.C0069b
    public final void f(View view, g gVar) {
        this.f2239k.onInitializeAccessibilityNodeInfo(view, gVar.f2382a);
        C(gVar);
    }

    public final boolean t(int i6) {
        if (this.f3607v != i6) {
            return false;
        }
        this.f3607v = Integer.MIN_VALUE;
        E(i6, false);
        G(i6, 8);
        return true;
    }

    public final g u(int i6) {
        boolean z5;
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
        g gVar = new g(obtain);
        obtain.setEnabled(true);
        obtain.setFocusable(true);
        gVar.i("android.view.View");
        Rect rect = f3596x;
        obtain.setBoundsInParent(rect);
        obtain.setBoundsInScreen(rect);
        View view = this.f3604s;
        obtain.setParent(view);
        D(i6, gVar);
        if (gVar.g() == null && obtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Rect rect2 = this.f3600o;
        gVar.f(rect2);
        if (!rect2.equals(rect)) {
            int actions = obtain.getActions();
            if ((actions & 64) == 0) {
                if ((actions & 128) == 0) {
                    obtain.setPackageName(view.getContext().getPackageName());
                    gVar.f2383b = i6;
                    obtain.setSource(view, i6);
                    if (this.f3606u == i6) {
                        obtain.setAccessibilityFocused(true);
                        gVar.a(128);
                    } else {
                        obtain.setAccessibilityFocused(false);
                        gVar.a(64);
                    }
                    if (this.f3607v == i6) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        gVar.a(2);
                    } else if (obtain.isFocusable()) {
                        gVar.a(1);
                    }
                    obtain.setFocused(z5);
                    int[] iArr = this.f3602q;
                    view.getLocationOnScreen(iArr);
                    Rect rect3 = this.f3599n;
                    obtain.getBoundsInScreen(rect3);
                    if (rect3.equals(rect)) {
                        gVar.f(rect3);
                        rect3.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
                    }
                    Rect rect4 = this.f3601p;
                    if (view.getLocalVisibleRect(rect4)) {
                        rect4.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
                        if (rect3.intersect(rect4)) {
                            obtain.setBoundsInScreen(rect3);
                            if (!rect3.isEmpty() && view.getWindowVisibility() == 0) {
                                Object parent = view.getParent();
                                while (true) {
                                    if (parent instanceof View) {
                                        View view2 = (View) parent;
                                        if (view2.getAlpha() <= 0.0f || view2.getVisibility() != 0) {
                                            break;
                                        }
                                        parent = view2.getParent();
                                    } else if (parent != null) {
                                        gVar.f2382a.setVisibleToUser(true);
                                    }
                                }
                            }
                        }
                    }
                    return gVar;
                }
                throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            }
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
    }

    public final boolean v(MotionEvent motionEvent) {
        int i6;
        AccessibilityManager accessibilityManager = this.f3603r;
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action != 7 && action != 9) {
                if (action == 10 && (i6 = this.f3608w) != Integer.MIN_VALUE) {
                    if (i6 != Integer.MIN_VALUE) {
                        this.f3608w = Integer.MIN_VALUE;
                        G(i6, 256);
                        return true;
                    }
                } else {
                    return false;
                }
            } else {
                int w5 = w(motionEvent.getX(), motionEvent.getY());
                int i7 = this.f3608w;
                if (i7 != w5) {
                    this.f3608w = w5;
                    G(w5, 128);
                    G(i7, 256);
                }
                if (w5 == Integer.MIN_VALUE) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public abstract int w(float f6, float f7);

    public abstract void x(ArrayList arrayList);

    /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean y(int i6, Rect rect) {
        g gVar;
        boolean z5;
        Object obj;
        g gVar2;
        Object obj2;
        int lastIndexOf;
        int i7;
        int i8;
        int i9;
        ArrayList arrayList = new ArrayList();
        x(arrayList);
        C2045k c2045k = new C2045k();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            c2045k.e(((Integer) arrayList.get(i10)).intValue(), u(((Integer) arrayList.get(i10)).intValue()));
        }
        int i11 = this.f3607v;
        int i12 = Integer.MIN_VALUE;
        if (i11 == Integer.MIN_VALUE) {
            gVar = null;
        } else {
            gVar = (g) c2045k.d(i11);
        }
        j jVar = f3597y;
        P2.e eVar = f3598z;
        View view = this.f3604s;
        if (i6 != 1 && i6 != 2) {
            if (i6 != 17 && i6 != 33 && i6 != 66 && i6 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i13 = this.f3607v;
            if (i13 != Integer.MIN_VALUE) {
                z(i13).f(rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                int width = view.getWidth();
                int height = view.getHeight();
                if (i6 != 17) {
                    if (i6 != 33) {
                        if (i6 != 66) {
                            if (i6 == 130) {
                                rect2.set(0, -1, width, -1);
                            } else {
                                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                            }
                        } else {
                            rect2.set(-1, 0, -1, height);
                        }
                    } else {
                        rect2.set(0, height, width, height);
                    }
                } else {
                    rect2.set(width, 0, width, height);
                }
                Rect rect3 = new Rect(rect2);
                if (i6 == 17) {
                    if (i6 != 33) {
                        if (i6 != 66) {
                            if (i6 == 130) {
                                rect3.offset(0, -(rect2.height() + 1));
                            } else {
                                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                            }
                        } else {
                            rect3.offset(-(rect2.width() + 1), 0);
                        }
                    } else {
                        rect3.offset(0, rect2.height() + 1);
                    }
                } else {
                    rect3.offset(rect2.width() + 1, 0);
                }
                eVar.getClass();
                i8 = c2045k.f23578m;
                Rect rect4 = new Rect();
                gVar2 = null;
                for (i9 = 0; i9 < i8; i9++) {
                    g gVar3 = (g) c2045k.f23577l[i9];
                    if (gVar3 != gVar) {
                        jVar.getClass();
                        gVar3.f(rect4);
                        if (c2.a.D(i6, rect2, rect4)) {
                            if (c2.a.D(i6, rect2, rect3) && !c2.a.a(i6, rect2, rect4, rect3)) {
                                if (!c2.a.a(i6, rect2, rect3, rect4)) {
                                    int O5 = c2.a.O(i6, rect2, rect4);
                                    int Q5 = c2.a.Q(i6, rect2, rect4);
                                    int i14 = (Q5 * Q5) + (O5 * 13 * O5);
                                    int O6 = c2.a.O(i6, rect2, rect3);
                                    int Q6 = c2.a.Q(i6, rect2, rect3);
                                    if (i14 >= (Q6 * Q6) + (O6 * 13 * O6)) {
                                    }
                                }
                            }
                            rect3.set(rect4);
                            gVar2 = gVar3;
                        }
                    }
                }
            }
            Rect rect32 = new Rect(rect2);
            if (i6 == 17) {
            }
            eVar.getClass();
            i8 = c2045k.f23578m;
            Rect rect42 = new Rect();
            gVar2 = null;
            while (i9 < i8) {
            }
        } else {
            WeakHashMap weakHashMap = S.f2213a;
            if (view.getLayoutDirection() == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            eVar.getClass();
            int i15 = c2045k.f23578m;
            ArrayList arrayList2 = new ArrayList(i15);
            for (int i16 = 0; i16 < i15; i16++) {
                arrayList2.add((g) c2045k.f23577l[i16]);
            }
            Collections.sort(arrayList2, new c(z5, jVar));
            if (i6 != 1) {
                if (i6 == 2) {
                    int size = arrayList2.size();
                    if (gVar == null) {
                        lastIndexOf = -1;
                    } else {
                        lastIndexOf = arrayList2.lastIndexOf(gVar);
                    }
                    int i17 = lastIndexOf + 1;
                    if (i17 < size) {
                        obj2 = arrayList2.get(i17);
                        obj = obj2;
                    }
                    obj = null;
                } else {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
                }
            } else {
                int size2 = arrayList2.size();
                if (gVar != null) {
                    size2 = arrayList2.indexOf(gVar);
                }
                int i18 = size2 - 1;
                if (i18 >= 0) {
                    obj2 = arrayList2.get(i18);
                    obj = obj2;
                }
                obj = null;
            }
            gVar2 = (g) obj;
        }
        g gVar4 = gVar2;
        if (gVar4 != null) {
            int i19 = c2045k.f23578m;
            int i20 = 0;
            while (true) {
                if (i20 < i19) {
                    if (c2045k.f23577l[i20] == gVar4) {
                        i7 = i20;
                        break;
                    }
                    i20++;
                } else {
                    i7 = -1;
                    break;
                }
            }
            i12 = c2045k.f23576k[i7];
        }
        return F(i12);
    }

    public final g z(int i6) {
        if (i6 == -1) {
            View view = this.f3604s;
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(view);
            g gVar = new g(obtain);
            WeakHashMap weakHashMap = S.f2213a;
            view.onInitializeAccessibilityNodeInfo(obtain);
            ArrayList arrayList = new ArrayList();
            x(arrayList);
            if (obtain.getChildCount() > 0 && arrayList.size() > 0) {
                throw new RuntimeException("Views cannot have both real and virtual children");
            }
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                gVar.f2382a.addChild(view, ((Integer) arrayList.get(i7)).intValue());
            }
            return gVar;
        }
        return u(i6);
    }

    public void C(g gVar) {
    }

    public void B(int i6, AccessibilityEvent accessibilityEvent) {
    }

    public void E(int i6, boolean z5) {
    }
}
