package l;

import O.S;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import com.google.android.renderscript.R;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    public final Context f22248a;

    /* renamed from: b, reason: collision with root package name */
    public final MenuC1884k f22249b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f22250c;

    /* renamed from: d, reason: collision with root package name */
    public final int f22251d;
    public View e;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public v f22253h;

    /* renamed from: i, reason: collision with root package name */
    public s f22254i;

    /* renamed from: j, reason: collision with root package name */
    public t f22255j;

    /* renamed from: f, reason: collision with root package name */
    public int f22252f = 8388611;

    /* renamed from: k, reason: collision with root package name */
    public final t f22256k = new t(this);

    public u(int i6, Context context, View view, MenuC1884k menuC1884k, boolean z5) {
        this.f22248a = context;
        this.f22249b = menuC1884k;
        this.e = view;
        this.f22250c = z5;
        this.f22251d = i6;
    }

    public final s a() {
        s viewOnKeyListenerC1872B;
        if (this.f22254i == null) {
            Context context = this.f22248a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                viewOnKeyListenerC1872B = new ViewOnKeyListenerC1878e(context, this.e, this.f22251d, this.f22250c);
            } else {
                View view = this.e;
                Context context2 = this.f22248a;
                boolean z5 = this.f22250c;
                viewOnKeyListenerC1872B = new ViewOnKeyListenerC1872B(this.f22251d, context2, view, this.f22249b, z5);
            }
            viewOnKeyListenerC1872B.n(this.f22249b);
            viewOnKeyListenerC1872B.t(this.f22256k);
            viewOnKeyListenerC1872B.p(this.e);
            viewOnKeyListenerC1872B.g(this.f22253h);
            viewOnKeyListenerC1872B.q(this.g);
            viewOnKeyListenerC1872B.r(this.f22252f);
            this.f22254i = viewOnKeyListenerC1872B;
        }
        return this.f22254i;
    }

    public final boolean b() {
        s sVar = this.f22254i;
        if (sVar != null && sVar.a()) {
            return true;
        }
        return false;
    }

    public void c() {
        this.f22254i = null;
        t tVar = this.f22255j;
        if (tVar != null) {
            tVar.onDismiss();
        }
    }

    public final void d(int i6, int i7, boolean z5, boolean z6) {
        s a6 = a();
        a6.u(z6);
        if (z5) {
            int i8 = this.f22252f;
            View view = this.e;
            WeakHashMap weakHashMap = S.f2213a;
            if ((Gravity.getAbsoluteGravity(i8, view.getLayoutDirection()) & 7) == 5) {
                i6 -= this.e.getWidth();
            }
            a6.s(i6);
            a6.v(i7);
            int i9 = (int) ((this.f22248a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            a6.f22246k = new Rect(i6 - i9, i7 - i9, i6 + i9, i7 + i9);
        }
        a6.c();
    }
}
