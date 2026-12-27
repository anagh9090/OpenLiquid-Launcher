package androidx.appcompat.app;

import O.G;
import O.S;
import O.X;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import com.google.android.renderscript.R;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import k.AbstractC1845a;
import k.C1847c;
import k.C1849e;
import k0.AbstractC1854a;
import l.MenuC1884k;
import r.C2044j;

/* loaded from: classes.dex */
public final class q implements Window.Callback {

    /* renamed from: k, reason: collision with root package name */
    public final Window.Callback f4927k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ u f4928l;

    public q(u uVar, Window.Callback callback) {
        this.f4928l = uVar;
        if (callback != null) {
            this.f4927k = callback;
            return;
        }
        throw new IllegalArgumentException("Window callback may not be null");
    }

    public final boolean a(int i6, Menu menu) {
        return this.f4927k.onMenuOpened(i6, menu);
    }

    public final void b(int i6, Menu menu) {
        this.f4927k.onPanelClosed(i6, menu);
    }

    public final void c(List list, Menu menu, int i6) {
        this.f4927k.onProvideKeyboardShortcuts(list, menu, i6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b7  */
    /* JADX WARN: Type inference failed for: r2v0, types: [androidx.work.impl.constraints.trackers.h, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v10, types: [k.d, l.i, java.lang.Object, k.a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C1849e d(ActionMode.Callback callback) {
        boolean z5;
        ViewGroup viewGroup;
        Context context;
        int i6 = 1;
        boolean z6 = false;
        u uVar = this.f4928l;
        Context context2 = uVar.f4986n;
        ?? obj = new Object();
        obj.f6659l = context2;
        obj.f6658k = callback;
        obj.f6660m = new ArrayList();
        obj.f6661n = new C2044j(0);
        AbstractC1845a abstractC1845a = uVar.f4996x;
        if (abstractC1845a != null) {
            abstractC1845a.a();
        }
        g2.g gVar = new g2.g(uVar, obj, 13, z6);
        uVar.v();
        C c6 = uVar.f4990r;
        if (c6 != null) {
            B b2 = c6.f4862q;
            if (b2 != null) {
                b2.a();
            }
            c6.f4856k.setHideOnContentScrollEnabled(false);
            c6.f4859n.e();
            B b6 = new B(c6, c6.f4859n.getContext(), gVar);
            MenuC1884k menuC1884k = b6.f4842n;
            menuC1884k.w();
            try {
                if (((androidx.work.impl.constraints.trackers.h) b6.f4843o.f21504l).o(b6, menuC1884k)) {
                    c6.f4862q = b6;
                    b6.h();
                    c6.f4859n.c(b6);
                    c6.p0(true);
                } else {
                    b6 = null;
                }
                uVar.f4996x = b6;
            } finally {
                menuC1884k.v();
            }
        }
        if (uVar.f4996x == null) {
            X x2 = uVar.f4953B;
            if (x2 != null) {
                x2.b();
            }
            AbstractC1845a abstractC1845a2 = uVar.f4996x;
            if (abstractC1845a2 != null) {
                abstractC1845a2.a();
            }
            if (uVar.f4997y == null) {
                boolean z7 = uVar.f4963L;
                Context context3 = uVar.f4986n;
                if (z7) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context3.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme newTheme = context3.getResources().newTheme();
                        newTheme.setTo(theme);
                        newTheme.applyStyle(typedValue.resourceId, true);
                        C1847c c1847c = new C1847c(context3, 0);
                        c1847c.getTheme().setTo(newTheme);
                        context3 = c1847c;
                    }
                    uVar.f4997y = new ActionBarContextView(context3, null);
                    PopupWindow popupWindow = new PopupWindow(context3, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    uVar.f4998z = popupWindow;
                    c2.a.c0(popupWindow, 2);
                    uVar.f4998z.setContentView(uVar.f4997y);
                    uVar.f4998z.setWidth(-1);
                    context3.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    uVar.f4997y.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context3.getResources().getDisplayMetrics()));
                    uVar.f4998z.setHeight(-2);
                    uVar.f4952A = new m(uVar, i6);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) uVar.f4955D.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        uVar.v();
                        C c7 = uVar.f4990r;
                        if (c7 != null) {
                            context = c7.q0();
                        } else {
                            context = null;
                        }
                        if (context != null) {
                            context3 = context;
                        }
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(context3));
                        uVar.f4997y = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (uVar.f4997y != null) {
                X x5 = uVar.f4953B;
                if (x5 != null) {
                    x5.b();
                }
                uVar.f4997y.e();
                Context context4 = uVar.f4997y.getContext();
                ActionBarContextView actionBarContextView = uVar.f4997y;
                ?? obj2 = new Object();
                obj2.f21901m = context4;
                obj2.f21902n = actionBarContextView;
                obj2.f21903o = gVar;
                MenuC1884k menuC1884k2 = new MenuC1884k(actionBarContextView.getContext());
                menuC1884k2.f22200v = 1;
                obj2.f21906r = menuC1884k2;
                menuC1884k2.f22193o = obj2;
                if (((androidx.work.impl.constraints.trackers.h) gVar.f21504l).o(obj2, menuC1884k2)) {
                    obj2.h();
                    uVar.f4997y.c(obj2);
                    uVar.f4996x = obj2;
                    if (uVar.f4954C && (viewGroup = uVar.f4955D) != null) {
                        WeakHashMap weakHashMap = S.f2213a;
                        if (viewGroup.isLaidOut()) {
                            z5 = true;
                            if (!z5) {
                                uVar.f4997y.setAlpha(0.0f);
                                X a6 = S.a(uVar.f4997y);
                                a6.a(1.0f);
                                uVar.f4953B = a6;
                                a6.d(new o(i6, uVar));
                            } else {
                                uVar.f4997y.setAlpha(1.0f);
                                uVar.f4997y.setVisibility(0);
                                if (uVar.f4997y.getParent() instanceof View) {
                                    View view = (View) uVar.f4997y.getParent();
                                    WeakHashMap weakHashMap2 = S.f2213a;
                                    G.c(view);
                                }
                            }
                            if (uVar.f4998z != null) {
                                uVar.f4987o.getDecorView().post(uVar.f4952A);
                            }
                        }
                    }
                    z5 = false;
                    if (!z5) {
                    }
                    if (uVar.f4998z != null) {
                    }
                } else {
                    uVar.f4996x = null;
                }
            }
            uVar.f4996x = uVar.f4996x;
        }
        AbstractC1845a abstractC1845a3 = uVar.f4996x;
        if (abstractC1845a3 == null) {
            return null;
        }
        return obj.j(abstractC1845a3);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f4927k.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f4928l.o(keyEvent) && !this.f4927k.dispatchKeyEvent(keyEvent)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0067, code lost:
    
        if (r7 != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0039, code lost:
    
        if (r0 != false) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x006e A[RETURN] */
    @Override // android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        boolean z5;
        MenuC1884k menuC1884k;
        boolean z6;
        boolean performShortcut;
        if (!this.f4927k.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            u uVar = this.f4928l;
            uVar.v();
            C c6 = uVar.f4990r;
            if (c6 != null) {
                B b2 = c6.f4862q;
                if (b2 == null || (menuC1884k = b2.f4842n) == null) {
                    performShortcut = false;
                } else {
                    if (KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    menuC1884k.setQwertyMode(z6);
                    performShortcut = menuC1884k.performShortcut(keyCode, keyEvent, 0);
                }
            }
            t tVar = uVar.f4967P;
            if (tVar != null && uVar.z(tVar, keyEvent.getKeyCode(), keyEvent)) {
                t tVar2 = uVar.f4967P;
                if (tVar2 != null) {
                    tVar2.f4943l = true;
                }
            } else {
                if (uVar.f4967P == null) {
                    t t5 = uVar.t(0);
                    uVar.A(t5, keyEvent);
                    boolean z7 = uVar.z(t5, keyEvent.getKeyCode(), keyEvent);
                    t5.f4942k = false;
                }
                z5 = false;
                if (z5) {
                    return false;
                }
            }
            z5 = true;
            if (z5) {
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f4927k.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.f4927k.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f4927k.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.f4927k.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.f4927k.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.f4927k.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i6, Menu menu) {
        if (i6 == 0 && !(menu instanceof MenuC1884k)) {
            return false;
        }
        return this.f4927k.onCreatePanelMenu(i6, menu);
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i6) {
        return this.f4927k.onCreatePanelView(i6);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f4927k.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i6, MenuItem menuItem) {
        return this.f4927k.onMenuItemSelected(i6, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i6, Menu menu) {
        a(i6, menu);
        u uVar = this.f4928l;
        if (i6 == 108) {
            uVar.v();
            C c6 = uVar.f4990r;
            if (c6 != null && true != c6.f4865t) {
                c6.f4865t = true;
                ArrayList arrayList = c6.f4866u;
                if (arrayList.size() > 0) {
                    throw AbstractC1854a.l(0, arrayList);
                }
            }
            return true;
        }
        uVar.getClass();
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i6, Menu menu) {
        b(i6, menu);
        u uVar = this.f4928l;
        if (i6 == 108) {
            uVar.v();
            C c6 = uVar.f4990r;
            if (c6 != null && c6.f4865t) {
                c6.f4865t = false;
                ArrayList arrayList = c6.f4866u;
                if (arrayList.size() > 0) {
                    throw AbstractC1854a.l(0, arrayList);
                }
                return;
            }
            return;
        }
        if (i6 == 0) {
            t t5 = uVar.t(i6);
            if (t5.f4944m) {
                uVar.m(t5, false);
                return;
            }
            return;
        }
        uVar.getClass();
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z5) {
        this.f4927k.onPointerCaptureChanged(z5);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i6, View view, Menu menu) {
        MenuC1884k menuC1884k;
        if (menu instanceof MenuC1884k) {
            menuC1884k = (MenuC1884k) menu;
        } else {
            menuC1884k = null;
        }
        if (i6 == 0 && menuC1884k == null) {
            return false;
        }
        if (menuC1884k != null) {
            menuC1884k.f22188H = true;
        }
        boolean onPreparePanel = this.f4927k.onPreparePanel(i6, view, menu);
        if (menuC1884k != null) {
            menuC1884k.f22188H = false;
        }
        return onPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i6) {
        MenuC1884k menuC1884k = this.f4928l.t(0).f4939h;
        if (menuC1884k != null) {
            c(list, menuC1884k, i6);
        } else {
            c(list, menu, i6);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        boolean onSearchRequested;
        onSearchRequested = this.f4927k.onSearchRequested(searchEvent);
        return onSearchRequested;
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f4927k.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z5) {
        this.f4927k.onWindowFocusChanged(z5);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i6) {
        ActionMode onWindowStartingActionMode;
        this.f4928l.getClass();
        if (i6 != 0) {
            onWindowStartingActionMode = this.f4927k.onWindowStartingActionMode(callback, i6);
            return onWindowStartingActionMode;
        }
        return d(callback);
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.f4927k.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        if (Build.VERSION.SDK_INT >= 23) {
            return null;
        }
        this.f4928l.getClass();
        return d(callback);
    }
}
