package androidx.appcompat.app;

import O.I;
import O.InterfaceC0084q;
import O.J;
import O.S;
import O.p0;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.google.android.renderscript.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import l.MenuC1884k;
import m.T0;

/* loaded from: classes.dex */
public final class n implements InterfaceC0084q, l.v {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ u f4924k;

    public /* synthetic */ n(u uVar) {
        this.f4924k = uVar;
    }

    @Override // l.v
    public void e(MenuC1884k menuC1884k, boolean z5) {
        boolean z6;
        int i6;
        t tVar;
        MenuC1884k k5 = menuC1884k.k();
        int i7 = 0;
        if (k5 != menuC1884k) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6) {
            menuC1884k = k5;
        }
        u uVar = this.f4924k;
        t[] tVarArr = uVar.f4966O;
        if (tVarArr != null) {
            i6 = tVarArr.length;
        } else {
            i6 = 0;
        }
        while (true) {
            if (i7 < i6) {
                tVar = tVarArr[i7];
                if (tVar != null && tVar.f4939h == menuC1884k) {
                    break;
                } else {
                    i7++;
                }
            } else {
                tVar = null;
                break;
            }
        }
        if (tVar != null) {
            if (z6) {
                uVar.k(tVar.f4934a, tVar, k5);
                uVar.m(tVar, true);
            } else {
                uVar.m(tVar, z5);
            }
        }
    }

    @Override // O.InterfaceC0084q
    public p0 j(View view, p0 p0Var) {
        int i6;
        boolean z5;
        p0 p0Var2;
        p0 f6;
        int b2;
        int c6;
        boolean z6;
        int l2;
        boolean z7 = true;
        int i7 = 0;
        int d6 = p0Var.d();
        u uVar = this.f4924k;
        uVar.getClass();
        int d7 = p0Var.d();
        ActionBarContextView actionBarContextView = uVar.f4997y;
        if (actionBarContextView != null && (actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) uVar.f4997y.getLayoutParams();
            if (uVar.f4997y.isShown()) {
                if (uVar.f0 == null) {
                    uVar.f0 = new Rect();
                    uVar.f4983g0 = new Rect();
                }
                Rect rect = uVar.f0;
                Rect rect2 = uVar.f4983g0;
                rect.set(p0Var.b(), p0Var.d(), p0Var.c(), p0Var.a());
                ViewGroup viewGroup = uVar.f4955D;
                Method method = T0.f22465a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception unused) {
                    }
                }
                int i8 = rect.top;
                int i9 = rect.left;
                int i10 = rect.right;
                ViewGroup viewGroup2 = uVar.f4955D;
                WeakHashMap weakHashMap = S.f2213a;
                if (Build.VERSION.SDK_INT >= 23) {
                    f6 = J.a(viewGroup2);
                } else {
                    f6 = I.f(viewGroup2);
                }
                if (f6 == null) {
                    b2 = 0;
                } else {
                    b2 = f6.b();
                }
                if (f6 == null) {
                    c6 = 0;
                } else {
                    c6 = f6.c();
                }
                if (marginLayoutParams.topMargin == i8 && marginLayoutParams.leftMargin == i9 && marginLayoutParams.rightMargin == i10) {
                    z6 = false;
                } else {
                    marginLayoutParams.topMargin = i8;
                    marginLayoutParams.leftMargin = i9;
                    marginLayoutParams.rightMargin = i10;
                    z6 = true;
                }
                Context context = uVar.f4986n;
                if (i8 > 0 && uVar.f4957F == null) {
                    View view2 = new View(context);
                    uVar.f4957F = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b2;
                    layoutParams.rightMargin = c6;
                    uVar.f4955D.addView(uVar.f4957F, -1, layoutParams);
                } else {
                    View view3 = uVar.f4957F;
                    if (view3 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
                        int i11 = marginLayoutParams2.height;
                        int i12 = marginLayoutParams.topMargin;
                        if (i11 != i12 || marginLayoutParams2.leftMargin != b2 || marginLayoutParams2.rightMargin != c6) {
                            marginLayoutParams2.height = i12;
                            marginLayoutParams2.leftMargin = b2;
                            marginLayoutParams2.rightMargin = c6;
                            uVar.f4957F.setLayoutParams(marginLayoutParams2);
                        }
                    }
                }
                View view4 = uVar.f4957F;
                if (view4 == null) {
                    z7 = false;
                }
                if (z7 && view4.getVisibility() != 0) {
                    View view5 = uVar.f4957F;
                    if ((view5.getWindowSystemUiVisibility() & 8192) != 0) {
                        l2 = android.support.v4.media.session.i.l(context, R.color.abc_decor_view_status_guard_light);
                    } else {
                        l2 = android.support.v4.media.session.i.l(context, R.color.abc_decor_view_status_guard);
                    }
                    view5.setBackgroundColor(l2);
                }
                if (!uVar.f4962K && z7) {
                    d7 = 0;
                }
                int i13 = d7;
                z5 = z7;
                z7 = z6;
                i6 = i13;
            } else {
                if (marginLayoutParams.topMargin != 0) {
                    marginLayoutParams.topMargin = 0;
                    i6 = d7;
                } else {
                    i6 = d7;
                    z7 = false;
                }
                z5 = false;
            }
            if (z7) {
                uVar.f4997y.setLayoutParams(marginLayoutParams);
            }
        } else {
            i6 = d7;
            z5 = false;
        }
        View view6 = uVar.f4957F;
        if (view6 != null) {
            if (!z5) {
                i7 = 8;
            }
            view6.setVisibility(i7);
        }
        if (d6 != i6) {
            p0Var2 = p0Var.f(p0Var.b(), i6, p0Var.c(), p0Var.a());
        } else {
            p0Var2 = p0Var;
        }
        return S.k(view, p0Var2);
    }

    @Override // l.v
    public boolean q(MenuC1884k menuC1884k) {
        Window.Callback callback;
        if (menuC1884k == menuC1884k.k()) {
            u uVar = this.f4924k;
            if (uVar.f4960I && (callback = uVar.f4987o.getCallback()) != null && !uVar.f4971T) {
                callback.onMenuOpened(108, menuC1884k);
                return true;
            }
            return true;
        }
        return true;
    }
}
