package com.luutinhit.launcher6.leftpage.widgets;

import android.content.ComponentName;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.C1553a2;
import com.luutinhit.launcher6.C1557b2;
import com.luutinhit.launcher6.CellLayout;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.LauncherModel;
import com.luutinhit.launcher6.ViewOnKeyListenerC1570f;
import g3.C1771d;
import java.util.ArrayList;

/* renamed from: com.luutinhit.launcher6.leftpage.widgets.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1605h implements com.luutinhit.launcher6.appslibrary.x, I3.r {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ View f18869k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f18870l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f18871m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f18872n;

    public /* synthetic */ C1605h(Context context, View view, E3.h hVar, ComponentName componentName) {
        this.f18870l = context;
        this.f18869k = view;
        this.f18871m = hVar;
        this.f18872n = componentName;
    }

    @Override // com.luutinhit.launcher6.appslibrary.x
    public void a() {
        C1606i.a((Context) this.f18870l, this.f18869k, (E3.h) this.f18871m, (ComponentName) this.f18872n);
    }

    @Override // I3.r
    public void b(int i6) {
        C1771d c1771d = (C1771d) this.f18870l;
        int intValue = ((Integer) ((ArrayList) this.f18871m).get(i6)).intValue();
        View view = this.f18869k;
        com.luutinhit.launcher6.L l2 = (com.luutinhit.launcher6.L) view.getLayoutParams();
        CellLayout cellLayout = (CellLayout) view.getParent().getParent();
        cellLayout.x(view);
        C1557b2 c1557b2 = (C1557b2) this.f18872n;
        if (intValue == R.string.action_increase_width) {
            if ((view.getLayoutDirection() == 1 && cellLayout.v(c1557b2.f18361o - 1, c1557b2.f18362p, 1, c1557b2.f18364r)) || !cellLayout.v(c1557b2.f18361o + c1557b2.f18363q, c1557b2.f18362p, 1, c1557b2.f18364r)) {
                l2.f17099a--;
                c1557b2.f18361o--;
            }
            l2.f17103f++;
            c1557b2.f18363q++;
        } else if (intValue == R.string.action_decrease_width) {
            l2.f17103f--;
            c1557b2.f18363q--;
        } else if (intValue == R.string.action_increase_height) {
            if (!cellLayout.v(c1557b2.f18361o, c1557b2.f18362p + c1557b2.f18364r, c1557b2.f18363q, 1)) {
                l2.f17100b--;
                c1557b2.f18362p--;
            }
            l2.g++;
            c1557b2.f18364r++;
        } else if (intValue == R.string.action_decrease_height) {
            l2.g--;
            c1557b2.f18364r--;
        }
        cellLayout.w(view);
        Rect rect = new Rect();
        int i7 = c1557b2.f18363q;
        int i8 = c1557b2.f18364r;
        Launcher launcher = c1771d.f21514l;
        ViewOnKeyListenerC1570f.a(launcher, i7, i8, rect);
        ((C1553a2) view).updateAppWidgetSize(null, rect.left, rect.top, rect.right, rect.bottom);
        view.requestLayout();
        LauncherModel.G(launcher, c1557b2);
        launcher.getDragLayer().announceForAccessibility(launcher.getString(R.string.widget_resized, Integer.valueOf(c1557b2.f18363q), Integer.valueOf(c1557b2.f18364r)));
    }

    public /* synthetic */ C1605h(C1771d c1771d, ArrayList arrayList, View view, C1557b2 c1557b2) {
        this.f18870l = c1771d;
        this.f18871m = arrayList;
        this.f18869k = view;
        this.f18872n = c1557b2;
    }
}
