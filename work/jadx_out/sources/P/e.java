package P;

import O.AbstractC0092z;
import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;

/* loaded from: classes.dex */
public final class e {
    public static final e e = new e(1);

    /* renamed from: f, reason: collision with root package name */
    public static final e f2369f = new e(2);
    public static final e g;

    /* renamed from: h, reason: collision with root package name */
    public static final e f2370h;

    /* renamed from: i, reason: collision with root package name */
    public static final e f2371i;

    /* renamed from: j, reason: collision with root package name */
    public static final e f2372j;

    /* renamed from: k, reason: collision with root package name */
    public static final e f2373k;

    /* renamed from: l, reason: collision with root package name */
    public static final e f2374l;

    /* renamed from: m, reason: collision with root package name */
    public static final e f2375m;

    /* renamed from: n, reason: collision with root package name */
    public static final e f2376n;

    /* renamed from: a, reason: collision with root package name */
    public final Object f2377a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2378b;

    /* renamed from: c, reason: collision with root package name */
    public final Class f2379c;

    /* renamed from: d, reason: collision with root package name */
    public final q f2380d;

    static {
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction2;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction3;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction4;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction5;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction6;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction7;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction8;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction9;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction10;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction11;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction12;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction13;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction14;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction15;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction16;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction17;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction18;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction19;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction20;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction21;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction22;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction23;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction24;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction25;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction26;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction27;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction28;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction29;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction30;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction31;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction32;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction33;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction34;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction35;
        new e(4);
        new e(8);
        g = new e(16);
        new e(32);
        new e(64);
        new e(128);
        new e(256, j.class);
        new e(512, j.class);
        new e(1024, k.class);
        new e(2048, k.class);
        f2370h = new e(4096);
        f2371i = new e(8192);
        new e(16384);
        new e(32768);
        new e(65536);
        new e(131072, o.class);
        f2372j = new e(262144);
        f2373k = new e(524288);
        f2374l = new e(1048576);
        new e(2097152, p.class);
        int i6 = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction36 = null;
        if (i6 >= 23) {
            accessibilityAction = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN;
        } else {
            accessibilityAction = null;
        }
        new e(accessibilityAction, R.id.accessibilityActionShowOnScreen, null, null, null);
        if (i6 >= 23) {
            accessibilityAction35 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION;
            accessibilityAction2 = accessibilityAction35;
        } else {
            accessibilityAction2 = null;
        }
        new e(accessibilityAction2, R.id.accessibilityActionScrollToPosition, null, null, m.class);
        if (i6 >= 23) {
            accessibilityAction3 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP;
        } else {
            accessibilityAction3 = null;
        }
        f2375m = new e(accessibilityAction3, R.id.accessibilityActionScrollUp, null, null, null);
        if (i6 >= 23) {
            accessibilityAction34 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT;
            accessibilityAction4 = accessibilityAction34;
        } else {
            accessibilityAction4 = null;
        }
        new e(accessibilityAction4, R.id.accessibilityActionScrollLeft, null, null, null);
        if (i6 >= 23) {
            accessibilityAction33 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN;
            accessibilityAction5 = accessibilityAction33;
        } else {
            accessibilityAction5 = null;
        }
        f2376n = new e(accessibilityAction5, R.id.accessibilityActionScrollDown, null, null, null);
        if (i6 >= 23) {
            accessibilityAction6 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT;
        } else {
            accessibilityAction6 = null;
        }
        new e(accessibilityAction6, R.id.accessibilityActionScrollRight, null, null, null);
        if (i6 >= 29) {
            accessibilityAction32 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP;
            accessibilityAction7 = accessibilityAction32;
        } else {
            accessibilityAction7 = null;
        }
        new e(accessibilityAction7, R.id.accessibilityActionPageUp, null, null, null);
        if (i6 >= 29) {
            accessibilityAction31 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN;
            accessibilityAction8 = accessibilityAction31;
        } else {
            accessibilityAction8 = null;
        }
        new e(accessibilityAction8, R.id.accessibilityActionPageDown, null, null, null);
        if (i6 >= 29) {
            accessibilityAction9 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT;
        } else {
            accessibilityAction9 = null;
        }
        new e(accessibilityAction9, R.id.accessibilityActionPageLeft, null, null, null);
        if (i6 >= 29) {
            accessibilityAction30 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT;
            accessibilityAction10 = accessibilityAction30;
        } else {
            accessibilityAction10 = null;
        }
        new e(accessibilityAction10, R.id.accessibilityActionPageRight, null, null, null);
        if (i6 >= 23) {
            accessibilityAction29 = AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK;
            accessibilityAction11 = accessibilityAction29;
        } else {
            accessibilityAction11 = null;
        }
        new e(accessibilityAction11, R.id.accessibilityActionContextClick, null, null, null);
        if (i6 >= 24) {
            accessibilityAction28 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS;
            accessibilityAction12 = accessibilityAction28;
        } else {
            accessibilityAction12 = null;
        }
        new e(accessibilityAction12, R.id.accessibilityActionSetProgress, null, null, n.class);
        if (i6 >= 26) {
            accessibilityAction13 = AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW;
        } else {
            accessibilityAction13 = null;
        }
        new e(accessibilityAction13, R.id.accessibilityActionMoveWindow, null, null, l.class);
        if (i6 >= 28) {
            accessibilityAction27 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP;
            accessibilityAction14 = accessibilityAction27;
        } else {
            accessibilityAction14 = null;
        }
        new e(accessibilityAction14, R.id.accessibilityActionShowTooltip, null, null, null);
        if (i6 >= 28) {
            accessibilityAction26 = AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP;
            accessibilityAction15 = accessibilityAction26;
        } else {
            accessibilityAction15 = null;
        }
        new e(accessibilityAction15, R.id.accessibilityActionHideTooltip, null, null, null);
        if (i6 >= 30) {
            accessibilityAction16 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD;
        } else {
            accessibilityAction16 = null;
        }
        new e(accessibilityAction16, R.id.accessibilityActionPressAndHold, null, null, null);
        if (i6 >= 30) {
            accessibilityAction25 = AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER;
            accessibilityAction17 = accessibilityAction25;
        } else {
            accessibilityAction17 = null;
        }
        new e(accessibilityAction17, R.id.accessibilityActionImeEnter, null, null, null);
        if (i6 >= 32) {
            accessibilityAction18 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START;
        } else {
            accessibilityAction18 = null;
        }
        new e(accessibilityAction18, R.id.ALT, null, null, null);
        if (i6 >= 32) {
            accessibilityAction24 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP;
            accessibilityAction19 = accessibilityAction24;
        } else {
            accessibilityAction19 = null;
        }
        new e(accessibilityAction19, R.id.CTRL, null, null, null);
        if (i6 >= 32) {
            accessibilityAction23 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL;
            accessibilityAction20 = accessibilityAction23;
        } else {
            accessibilityAction20 = null;
        }
        new e(accessibilityAction20, R.id.FUNCTION, null, null, null);
        if (i6 >= 33) {
            accessibilityAction22 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS;
            accessibilityAction21 = accessibilityAction22;
        } else {
            accessibilityAction21 = null;
        }
        new e(accessibilityAction21, R.id.KEYCODE_0, null, null, null);
        if (i6 >= 34) {
            accessibilityAction36 = AbstractC0092z.a();
        }
        new e(accessibilityAction36, R.id.KEYCODE_3D_MODE, null, null, null);
    }

    public e(int i6) {
        this(null, i6, null, null, null);
    }

    public final int a() {
        return ((AccessibilityNodeInfo.AccessibilityAction) this.f2377a).getId();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof e)) {
            return false;
        }
        Object obj2 = ((e) obj).f2377a;
        Object obj3 = this.f2377a;
        if (obj3 == null) {
            if (obj2 != null) {
                return false;
            }
            return true;
        }
        if (!obj3.equals(obj2)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Object obj = this.f2377a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String d6 = g.d(this.f2378b);
        if (d6.equals("ACTION_UNKNOWN")) {
            Object obj = this.f2377a;
            if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                d6 = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
        }
        sb.append(d6);
        return sb.toString();
    }

    public e(int i6, Class cls) {
        this(null, i6, null, null, cls);
    }

    public e(Object obj, int i6, String str, q qVar, Class cls) {
        this.f2378b = i6;
        this.f2380d = qVar;
        if (obj == null) {
            this.f2377a = new AccessibilityNodeInfo.AccessibilityAction(i6, str);
        } else {
            this.f2377a = obj;
        }
        this.f2379c = cls;
    }
}
