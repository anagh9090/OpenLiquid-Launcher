package com.bumptech.glide;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.google.android.renderscript.R;
import java.util.ArrayList;
import q1.InterfaceC2024c;

/* loaded from: classes.dex */
public final class m implements p1.f {

    /* renamed from: k, reason: collision with root package name */
    public final p1.d f6844k;

    /* renamed from: l, reason: collision with root package name */
    public final View f6845l;

    public m(View view) {
        s1.f.c(view, "Argument must not be null");
        this.f6845l = view;
        this.f6844k = new p1.d(view);
    }

    @Override // p1.f
    public final void c(o1.c cVar) {
        this.f6845l.setTag(R.id.glide_custom_view_target_tag, cVar);
    }

    @Override // p1.f
    public final void d(Drawable drawable) {
    }

    @Override // p1.f
    public final void f(o1.f fVar) {
        int i6;
        p1.d dVar = this.f6844k;
        View view = dVar.f23428a;
        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int i7 = 0;
        if (layoutParams != null) {
            i6 = layoutParams.width;
        } else {
            i6 = 0;
        }
        int a6 = dVar.a(view.getWidth(), i6, paddingRight);
        View view2 = dVar.f23428a;
        int paddingBottom = view2.getPaddingBottom() + view2.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
        if (layoutParams2 != null) {
            i7 = layoutParams2.height;
        }
        int a7 = dVar.a(view2.getHeight(), i7, paddingBottom);
        if ((a6 <= 0 && a6 != Integer.MIN_VALUE) || (a7 <= 0 && a7 != Integer.MIN_VALUE)) {
            ArrayList arrayList = dVar.f23429b;
            if (!arrayList.contains(fVar)) {
                arrayList.add(fVar);
            }
            if (dVar.f23430c == null) {
                ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
                p1.c cVar = new p1.c(dVar);
                dVar.f23430c = cVar;
                viewTreeObserver.addOnPreDrawListener(cVar);
                return;
            }
            return;
        }
        fVar.l(a6, a7);
    }

    @Override // p1.f
    public final void g(o1.f fVar) {
        this.f6844k.f23429b.remove(fVar);
    }

    @Override // p1.f
    public final o1.c i() {
        Object tag = this.f6845l.getTag(R.id.glide_custom_view_target_tag);
        if (tag != null) {
            if (tag instanceof o1.c) {
                return (o1.c) tag;
            }
            throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
        }
        return null;
    }

    @Override // p1.f
    public final void j(Drawable drawable) {
        p1.d dVar = this.f6844k;
        ViewTreeObserver viewTreeObserver = dVar.f23428a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(dVar.f23430c);
        }
        dVar.f23430c = null;
        dVar.f23429b.clear();
    }

    public final String toString() {
        return "Target for: " + this.f6845l;
    }

    @Override // com.bumptech.glide.manager.k
    public final void a() {
    }

    @Override // com.bumptech.glide.manager.k
    public final void b() {
    }

    @Override // com.bumptech.glide.manager.k
    public final void onDestroy() {
    }

    @Override // p1.f
    public final void h(Drawable drawable) {
    }

    @Override // p1.f
    public final void e(Object obj, InterfaceC2024c interfaceC2024c) {
    }
}
