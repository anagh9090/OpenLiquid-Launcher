package androidx.drawerlayout.widget;

import A3.h;
import android.view.View;

/* loaded from: classes.dex */
public final class g extends V.d {

    /* renamed from: a, reason: collision with root package name */
    public final int f5947a;

    /* renamed from: b, reason: collision with root package name */
    public V.e f5948b;

    /* renamed from: c, reason: collision with root package name */
    public final h f5949c = new h(22, this);

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DrawerLayout f5950d;

    public g(DrawerLayout drawerLayout, int i6) {
        this.f5950d = drawerLayout;
        this.f5947a = i6;
    }

    @Override // V.d
    public final int a(int i6, View view) {
        DrawerLayout drawerLayout = this.f5950d;
        if (drawerLayout.checkDrawerViewAbsoluteGravity(view, 3)) {
            return Math.max(-view.getWidth(), Math.min(i6, 0));
        }
        int width = drawerLayout.getWidth();
        return Math.max(width - view.getWidth(), Math.min(i6, width));
    }

    @Override // V.d
    public final int b(View view, int i6) {
        return view.getTop();
    }

    @Override // V.d
    public final int c(View view) {
        if (this.f5950d.isDrawerView(view)) {
            return view.getWidth();
        }
        return 0;
    }

    @Override // V.d
    public final void e(int i6, int i7) {
        View findDrawerWithGravity;
        int i8 = i6 & 1;
        DrawerLayout drawerLayout = this.f5950d;
        if (i8 == 1) {
            findDrawerWithGravity = drawerLayout.findDrawerWithGravity(3);
        } else {
            findDrawerWithGravity = drawerLayout.findDrawerWithGravity(5);
        }
        if (findDrawerWithGravity != null && drawerLayout.getDrawerLockMode(findDrawerWithGravity) == 0) {
            this.f5948b.b(i7, findDrawerWithGravity);
        }
    }

    @Override // V.d
    public final void f() {
        this.f5950d.postDelayed(this.f5949c, 160L);
    }

    @Override // V.d
    public final void g(int i6, View view) {
        ((e) view.getLayoutParams()).f5940c = false;
        int i7 = 3;
        if (this.f5947a == 3) {
            i7 = 5;
        }
        DrawerLayout drawerLayout = this.f5950d;
        View findDrawerWithGravity = drawerLayout.findDrawerWithGravity(i7);
        if (findDrawerWithGravity != null) {
            drawerLayout.closeDrawer(findDrawerWithGravity);
        }
    }

    @Override // V.d
    public final void h(int i6) {
        this.f5950d.updateDrawerState(i6, this.f5948b.f3631t);
    }

    @Override // V.d
    public final void i(View view, int i6, int i7) {
        float width;
        int i8;
        int width2 = view.getWidth();
        DrawerLayout drawerLayout = this.f5950d;
        if (drawerLayout.checkDrawerViewAbsoluteGravity(view, 3)) {
            width = i6 + width2;
        } else {
            width = drawerLayout.getWidth() - i6;
        }
        float f6 = width / width2;
        drawerLayout.setDrawerViewOffset(view, f6);
        if (f6 == 0.0f) {
            i8 = 4;
        } else {
            i8 = 0;
        }
        view.setVisibility(i8);
        drawerLayout.invalidate();
    }

    @Override // V.d
    public final void j(View view, float f6, float f7) {
        int i6;
        DrawerLayout drawerLayout = this.f5950d;
        float drawerViewOffset = drawerLayout.getDrawerViewOffset(view);
        int width = view.getWidth();
        if (drawerLayout.checkDrawerViewAbsoluteGravity(view, 3)) {
            if (f6 <= 0.0f && (f6 != 0.0f || drawerViewOffset <= 0.5f)) {
                i6 = -width;
            } else {
                i6 = 0;
            }
        } else {
            int width2 = drawerLayout.getWidth();
            if (f6 < 0.0f || (f6 == 0.0f && drawerViewOffset > 0.5f)) {
                width2 -= width;
            }
            i6 = width2;
        }
        this.f5948b.q(i6, view.getTop());
        drawerLayout.invalidate();
    }

    @Override // V.d
    public final boolean k(int i6, View view) {
        DrawerLayout drawerLayout = this.f5950d;
        if (drawerLayout.isDrawerView(view) && drawerLayout.checkDrawerViewAbsoluteGravity(view, this.f5947a) && drawerLayout.getDrawerLockMode(view) == 0) {
            return true;
        }
        return false;
    }
}
