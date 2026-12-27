package K2;

import I2.t;
import O.AbstractC0070c;
import O.S;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.material.navigation.NavigationView;
import java.util.ArrayList;
import java.util.WeakHashMap;
import l.C1877d;
import l.ViewOnKeyListenerC1872B;
import l.ViewOnKeyListenerC1878e;
import m.C1929n0;
import m.C1941u;
import m.J;
import m.M;

/* loaded from: classes.dex */
public final class a implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2005k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f2006l;

    public /* synthetic */ a(int i6, Object obj) {
        this.f2005k = i6;
        this.f2006l = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        boolean z5;
        boolean z6;
        Activity activity;
        boolean z7;
        boolean z8;
        int i6;
        boolean z9 = false;
        int i7 = 0;
        z9 = false;
        z9 = false;
        Object obj = this.f2006l;
        switch (this.f2005k) {
            case 0:
                NavigationView navigationView = (NavigationView) obj;
                int[] iArr = navigationView.f16286t;
                navigationView.getLocationOnScreen(iArr);
                if (iArr[1] == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                t tVar = navigationView.f16283q;
                if (tVar.f1640F != z5) {
                    tVar.f1640F = z5;
                    if (tVar.f1647l.getChildCount() == 0 && tVar.f1640F) {
                        i6 = tVar.f1642H;
                    } else {
                        i6 = 0;
                    }
                    NavigationMenuView navigationMenuView = tVar.f1646k;
                    navigationMenuView.setPadding(0, i6, 0, navigationMenuView.getPaddingBottom());
                }
                if (z5 && navigationView.f16289w) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                navigationView.setDrawTopInsetForeground(z6);
                Context context = navigationView.getContext();
                while (true) {
                    if (context instanceof ContextWrapper) {
                        if (context instanceof Activity) {
                            activity = (Activity) context;
                        } else {
                            context = ((ContextWrapper) context).getBaseContext();
                        }
                    } else {
                        activity = null;
                    }
                }
                if (activity != null) {
                    if (activity.findViewById(R.id.content).getHeight() == navigationView.getHeight()) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (Color.alpha(activity.getWindow().getNavigationBarColor()) != 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (z7 && z8 && navigationView.f16290x) {
                        z9 = true;
                    }
                    navigationView.setDrawBottomInsetForeground(z9);
                    return;
                }
                return;
            case 1:
                ViewOnKeyListenerC1878e viewOnKeyListenerC1878e = (ViewOnKeyListenerC1878e) obj;
                if (viewOnKeyListenerC1878e.a()) {
                    ArrayList arrayList = viewOnKeyListenerC1878e.f22157r;
                    if (arrayList.size() > 0 && !((C1877d) arrayList.get(0)).f22138a.f22563H) {
                        View view = viewOnKeyListenerC1878e.f22164y;
                        if (view != null && view.isShown()) {
                            int size = arrayList.size();
                            while (i7 < size) {
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                ((C1877d) obj2).f22138a.c();
                            }
                            return;
                        }
                        viewOnKeyListenerC1878e.dismiss();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ViewOnKeyListenerC1872B viewOnKeyListenerC1872B = (ViewOnKeyListenerC1872B) obj;
                if (viewOnKeyListenerC1872B.a()) {
                    C1929n0 c1929n0 = viewOnKeyListenerC1872B.f22109r;
                    if (!c1929n0.f22563H) {
                        View view2 = viewOnKeyListenerC1872B.f22114w;
                        if (view2 != null && view2.isShown()) {
                            c1929n0.c();
                            return;
                        } else {
                            viewOnKeyListenerC1872B.dismiss();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 3:
                C1941u c1941u = (C1941u) obj;
                if (c1941u.b()) {
                    if (!c1941u.isShown()) {
                        c1941u.getListPopupWindow().dismiss();
                        return;
                    }
                    c1941u.getListPopupWindow().c();
                    AbstractC0070c abstractC0070c = c1941u.f22635s;
                    if (abstractC0070c != null) {
                        abstractC0070c.i(true);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                M m5 = (M) obj;
                if (!m5.getInternalPopup().a()) {
                    m5.f22407p.l(m5.getTextDirection(), m5.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = m5.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                    return;
                }
                return;
            default:
                J j6 = (J) obj;
                M m6 = j6.f22395Q;
                j6.getClass();
                WeakHashMap weakHashMap = S.f2213a;
                if (m6.isAttachedToWindow() && m6.getGlobalVisibleRect(j6.f22393O)) {
                    j6.s();
                    j6.c();
                    return;
                } else {
                    j6.dismiss();
                    return;
                }
        }
    }
}
